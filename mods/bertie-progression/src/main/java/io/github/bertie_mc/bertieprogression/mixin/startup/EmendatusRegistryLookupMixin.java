package io.github.bertie_mc.bertieprogression.mixin.startup;

import io.github.bertie_mc.bertieprogression.startup.StartupRegistryLookup;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Supplier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Pseudo
@Mixin(targets = "com.ridanisaurus.emendatusenigmatica.loader.EELoader", remap = false)
public abstract class EmendatusRegistryLookupMixin {
    // Constructor-thread execution still races with registration by other mods.
    @Redirect(
            method = "lambda$registerDatagen$2",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Ljava/util/concurrent/CompletableFuture;supplyAsync(Ljava/util/function/Supplier;Ljava/util/concurrent/Executor;)Ljava/util/concurrent/CompletableFuture;"),
            require = 1)
    private <T> CompletableFuture<T> bertie$lookupBeforeProviders(Supplier<T> factory, Executor executor) {
        return StartupRegistryLookup.deferUntilGeneration(factory);
    }
}
