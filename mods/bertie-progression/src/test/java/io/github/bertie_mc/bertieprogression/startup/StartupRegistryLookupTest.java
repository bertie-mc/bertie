package io.github.bertie_mc.bertieprogression.startup;

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletionException;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

class StartupRegistryLookupTest {
    @AfterEach
    void drainPendingLookups() {
        StartupRegistryLookup.completePending();
    }

    @Test
    void constructionDoesNotTraverseRegistriesWhileOtherModsMutateThem() throws Exception {
        Map<String, String> registries = new HashMap<>();
        var calls = new AtomicInteger();
        var lookup = StartupRegistryLookup.deferUntilGeneration(() -> {
            calls.incrementAndGet();
            return Map.copyOf(registries);
        });
        var registration = new Thread(() -> {
            for (int i = 0; i < 1000; i++) registries.put("mod_" + i, "registered");
        });
        registration.start();
        registration.join();
        assertEquals(0, calls.get());
        assertFalse(lookup.isDone());
        StartupRegistryLookup.completePending();
        assertEquals(1000, lookup.join().size());
        assertEquals(1, calls.get());
    }

    @Test
    void completingAgainDoesNotRebuildSnapshots() {
        var calls = new AtomicInteger();
        var lookup = StartupRegistryLookup.deferUntilGeneration(calls::incrementAndGet);
        StartupRegistryLookup.completePending();
        StartupRegistryLookup.completePending();
        assertEquals(1, lookup.join());
        assertEquals(1, calls.get());
    }

    @Test
    void invalidDataPreservesItsCauseAndDoesNotStrandOtherProviders() {
        var original = new IllegalStateException("invalid registry data");
        var invalid = StartupRegistryLookup.deferUntilGeneration(() -> {
            throw original;
        });
        var valid = StartupRegistryLookup.deferUntilGeneration(() -> "ready");
        assertFalse(invalid.isDone());
        StartupRegistryLookup.completePending();
        var failure = assertThrows(CompletionException.class, invalid::join);
        assertSame(original, failure.getCause());
        assertEquals("ready", valid.join());
    }
}
