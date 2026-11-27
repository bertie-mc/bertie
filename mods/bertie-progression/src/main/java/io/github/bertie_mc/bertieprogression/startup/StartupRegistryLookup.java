package io.github.bertie_mc.bertieprogression.startup;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.Supplier;

public final class StartupRegistryLookup {
    private static final ConcurrentLinkedQueue<Runnable> PENDING = new ConcurrentLinkedQueue<>();

    public static <T> CompletableFuture<T> deferUntilGeneration(Supplier<T> factory) {
        var lookup = new CompletableFuture<T>();
        PENDING.add(() -> {
            try {
                lookup.complete(factory.get());
            } catch (Throwable failure) {
                lookup.completeExceptionally(failure);
            }
        });
        return lookup;
    }

    /** Resource-pack discovery runs after parallel mod construction and registry setup. */
    public static synchronized void completePending() {
        Runnable pending;
        while ((pending = PENDING.poll()) != null) pending.run();
    }

    private StartupRegistryLookup() {}
}
