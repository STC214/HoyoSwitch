package dev.hoyoswitch.app;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class PageStateCacheTest {
    public static void main(String[] args) throws IOException {
        Path dir = Files.createTempDirectory("page-cache-test-");
        Path file = dir.resolve("pages.bin");
        try {
            for (int size : new int[]{1, 30, 150}) {
                PageStateCache.State state = new PageStateCache.State();
                state.selected = "fixture.game";
                PageStateCache.Page page = new PageStateCache.Page();
                page.anchor = "card-0";
                page.offset = -7;
                page.scrollY = 42;
                for (int i = 0; i < size; i++) {
                    PageStateCache.Card card = new PageStateCache.Card();
                    card.id = "card-" + i;
                    card.name = "备注-" + i;
                    card.createdAt = 123;
                    page.cards.add(card);
                }
                state.pages.put(state.selected, page);
                PageStateCache.Page other = new PageStateCache.Page();
                other.scrollY = 8;
                state.pages.put("other.game", other);
                state.pages.put("third.game", new PageStateCache.Page());
                PageStateCache.save(file, state, false);
                PageStateCache.State restored = PageStateCache.read(file);
                if (restored.pages.get(state.selected).cards.size() != size
                        || restored.pages.get(state.selected).offset != -7
                        || !restored.selected.equals(state.selected)
                        || restored.pages.size() != 3 || restored.pages.get("other.game").scrollY != 8
                        || !restored.pages.get("third.game").cards.isEmpty()) {
                    throw new AssertionError("State did not round trip");
                }
            }
            PageStateCache.save(file, new PageStateCache.State(), false);
            if (!Files.exists(file)) {
                throw new AssertionError("An uncertain empty read deleted the cache");
            }
            long stale = PageStateCache.nextRevision();
            PageStateCache.nextRevision();
            PageStateCache.saveLatest(file, new PageStateCache.State(), true, stale);
            if (!Files.exists(file)) throw new AssertionError("Stale activity erased newer cache");
            PageStateCache.save(file, new PageStateCache.State(), true);
            if (Files.exists(file)) {
                throw new AssertionError("Confirmed empty did not clear cache");
            }
            Files.write(file, new byte[]{0, 1, 2});
            try {
                PageStateCache.read(file);
                throw new AssertionError("Corrupt cache accepted");
            } catch (IOException expected) {
                // Cache damage never touches the real snapshot store.
            }
            try (java.io.RandomAccessFile oversized = new java.io.RandomAccessFile(file.toFile(), "rw")) {
                oversized.setLength(8 * 1024 * 1024 + 1);
            }
            try {
                PageStateCache.read(file);
                throw new AssertionError("Oversized cache accepted");
            } catch (IOException expected) {
                // Bounded before allocating the contents.
            }
            System.out.println("Page startup cache: PASS (1/30/150 cards, corruption, empty policy)");
        } finally {
            Files.deleteIfExists(file);
            Files.deleteIfExists(dir);
        }
    }
}
