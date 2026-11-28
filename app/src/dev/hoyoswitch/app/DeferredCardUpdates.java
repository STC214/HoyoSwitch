package dev.hoyoswitch.app;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/** Main-thread queue: cancellation must not discard a different page's pending paint. */
final class DeferredCardUpdates {
    private final Set<GameProfile> pages = new LinkedHashSet<>();

    void defer(GameProfile page) { pages.add(page); }
    void rendered(GameProfile page) { pages.remove(page); }
    boolean hasPending() { return !pages.isEmpty(); }
    void clear() { pages.clear(); }

    List<GameProfile> ready(boolean blocked) {
        return blocked ? new ArrayList<>() : new ArrayList<>(pages);
    }
}
