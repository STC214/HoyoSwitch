package dev.hoyoswitch.app;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Display-only startup cache. Deliberately has no credential or authentication fields. */
final class PageStateCache {
    private static final int MAGIC = 0x48504731;
    static final int MAX_CARDS = 1000;
    private static final long MAX_BYTES = 8 * 1024 * 1024;
    private static final java.util.concurrent.atomic.AtomicLong REVISION =
            new java.util.concurrent.atomic.AtomicLong();

    static long nextRevision() {
        return REVISION.incrementAndGet();
    }

    static synchronized void saveLatest(Path file, State state, boolean confirmedEmpty, long revision)
            throws IOException {
        if (revision == REVISION.get()) save(file, state, confirmedEmpty);
    }

    static final class Card {
        String id = "";
        String name = "";
        long createdAt;
        long lastUsedAt;
    }

    static final class Page {
        final List<Card> cards = new ArrayList<>();
        String anchor = "";
        int offset;
        int scrollY;
    }

    static final class State {
        String selected = "";
        final Map<String, Page> pages = new LinkedHashMap<>();
    }

    static State read(Path file) throws IOException {
        State result = new State();
        if (!Files.exists(file)) {
            return result;
        }
        if (Files.size(file) > MAX_BYTES) throw new IOException("Page cache is too large");
        try (DataInputStream input = new DataInputStream(Files.newInputStream(file))) {
            if (input.readInt() != MAGIC) {
                throw new IOException("Unknown page cache format");
            }
            result.selected = input.readUTF();
            int count = bounded(input.readInt(), 3);
            for (int i = 0; i < count; i++) {
                String pkg = input.readUTF();
                Page page = new Page();
                if (result.pages.put(pkg, page) != null) {
                    throw new IOException("Duplicate page cache key");
                }
                page.anchor = input.readUTF();
                page.offset = input.readInt();
                page.scrollY = Math.max(0, input.readInt());
                int cards = bounded(input.readInt(), MAX_CARDS);
                java.util.Set<String> ids = new java.util.HashSet<>();
                for (int j = 0; j < cards; j++) {
                    Card card = new Card();
                    card.id = input.readUTF();
                    card.name = input.readUTF();
                    card.createdAt = input.readLong();
                    card.lastUsedAt = input.readLong();
                    if (!card.id.matches("[A-Za-z0-9_-]+") || !ids.add(card.id)) {
                        throw new IOException("Invalid page cache card id");
                    }
                    page.cards.add(card);
                }
            }
            if (input.read() != -1) {
                throw new IOException("Trailing page cache data");
            }
        }
        return result;
    }

    static void save(Path file, State state, boolean confirmedEmpty) throws IOException {
        int cards = 0;
        for (Page page : state.pages.values()) {
            cards += page.cards.size();
        }
        if (cards == 0) {
            if (confirmedEmpty) {
                Files.deleteIfExists(file);
            }
            return;
        }
        bounded(state.pages.size(), 3);
        Files.createDirectories(file.getParent());
        Path temp = Files.createTempFile(file.getParent(), "pages-", ".tmp");
        try {
            try (FileOutputStream raw = new FileOutputStream(temp.toFile());
                 DataOutputStream output = new DataOutputStream(raw)) {
                output.writeInt(MAGIC);
                output.writeUTF(state.selected);
                output.writeInt(state.pages.size());
                for (Map.Entry<String, Page> item : state.pages.entrySet()) {
                    Page page = item.getValue();
                    bounded(page.cards.size(), MAX_CARDS);
                    output.writeUTF(item.getKey());
                    output.writeUTF(page.anchor);
                    output.writeInt(page.offset);
                    output.writeInt(page.scrollY);
                    output.writeInt(page.cards.size());
                    for (Card card : page.cards) {
                        output.writeUTF(card.id);
                        output.writeUTF(card.name);
                        output.writeLong(card.createdAt);
                        output.writeLong(card.lastUsedAt);
                    }
                }
                output.flush();
                raw.getFD().sync();
            }
            if (Files.size(temp) > MAX_BYTES) throw new IOException("Page cache is too large");
            Files.move(temp, file, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } finally {
            Files.deleteIfExists(temp);
        }
    }

    private static int bounded(int value, int max) throws IOException {
        if (value < 0 || value > max) {
            throw new IOException("Page cache limit exceeded");
        }
        return value;
    }
}
