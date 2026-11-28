package dev.hoyoswitch.app;

import android.content.ContextWrapper;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/** Offline regressions for damaged manifests, deferred pages and main-thread construction. */
public final class ReviewRegressionTest {
    public static void main(String[] args) throws Exception {
        SnapshotStore.Snapshot healthy = new SnapshotStore.Snapshot();
        healthy.game = GameProfile.STARRAIL;
        healthy.id = "healthy-card";
        healthy.name = "healthy";
        File damagedDir = new File("damaged-card");
        SnapshotStore.Snapshot damaged = SnapshotStore.readDisplayCard(GameProfile.STARRAIL,
                damagedDir, (game, directory) -> { throw new IOException("fixture read failure"); });
        SnapshotStore.Snapshot restoredHealthy = SnapshotStore.readDisplayCard(GameProfile.STARRAIL,
                new File(healthy.id), (game, directory) -> healthy);
        check(restoredHealthy == healthy, "a damaged neighbour replaced the healthy model");
        check(!damaged.manifestError.isEmpty() && damaged.entries.isEmpty()
                && damaged.loginName.isEmpty() && damaged.passwordEnc.isEmpty(),
                "damaged placeholder acquired actionable data");
        check(!MainActivity.manifestsComplete(Arrays.asList(healthy, damaged)),
                "partial page counted as a confirmed complete scan");
        check(MainActivity.manifestsComplete(Collections.singletonList(healthy)), "healthy page rejected");
        SnapshotStore.Snapshot copy = SnapshotStore.copyForAction(damaged);
        check(copy.manifestError.equals(damaged.manifestError), "error state lost when copying card");
        Object signature = MainActivity.cardDisplaySignature(Collections.singletonList(copy), null,
                GameProfile.STARRAIL, Collections.emptyMap(), false, true, false, 0);
        copy.manifestError = "";
        check(!signature.equals(MainActivity.cardDisplaySignature(Collections.singletonList(copy), null,
                GameProfile.STARRAIL, Collections.emptyMap(), false, true, false, 0)),
                "repairing a manifest did not invalidate its view signature");

        DeferredCardUpdates updates = new DeferredCardUpdates();
        updates.defer(GameProfile.STARRAIL);
        updates.defer(GameProfile.ZZZ);
        updates.defer(GameProfile.STARRAIL);
        check(updates.ready(true).isEmpty() && updates.hasPending(), "blocked paint lost queued pages");
        check(updates.ready(false).size() == 2, "cancel did not expose every deferred page");
        updates.rendered(GameProfile.STARRAIL);
        check(updates.hasPending() && updates.ready(false).get(0) == GameProfile.ZZZ,
                "painting one page discarded a hidden page");
        updates.rendered(GameProfile.ZZZ);
        check(!updates.hasPending(), "completed paint permanently blocked another drag");

        // Allocate only the Android test double without executing stub framework constructors.
        Class<?> unsafeClass = Class.forName("sun.misc.Unsafe");
        Field field = unsafeClass.getDeclaredField("theUnsafe");
        field.setAccessible(true);
        Object unsafe = field.get(null);
        TestContext context = (TestContext) unsafeClass.getMethod("allocateInstance", Class.class)
                .invoke(unsafe, TestContext.class);
        FutureTask<SnapshotStore> construct = new FutureTask<>(() -> new SnapshotStore(context));
        Thread caller = new Thread(construct, "simulated-main-construction");
        caller.setDaemon(true);
        synchronized (SnapshotStore.LOCK) {
            caller.start();
            check(construct.get(2, TimeUnit.SECONDS) != null,
                    "constructor waited for background snapshot lock");
        }
        caller.join(2000);
        System.out.println("Review regressions: PASS (manifest isolation, deferred pages, nonblocking construction)");
    }

    public static final class TestContext extends ContextWrapper {
        private TestContext() { super(null); }
        @Override public File getFilesDir() { return new File(System.getProperty("java.io.tmpdir")); }
    }

    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
}
