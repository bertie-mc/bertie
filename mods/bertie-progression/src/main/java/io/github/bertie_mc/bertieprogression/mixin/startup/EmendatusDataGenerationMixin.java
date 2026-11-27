package io.github.bertie_mc.bertieprogression.mixin.startup;

import com.mojang.logging.LogUtils;
import io.github.bertie_mc.bertieprogression.startup.StartupRegistryLookup;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(targets = "com.ridanisaurus.emendatusenigmatica.datagen.EEDataGenerator", remap = false)
public abstract class EmendatusDataGenerationMixin {
    @Inject(method = "run", at = @At("HEAD"), require = 1)
    private void bertie$lookupAfterRegistration(CallbackInfo callback) {
        StartupRegistryLookup.completePending();
        LogUtils.getLogger()
                .info(
                        "Emendatus registry lookups completed at data generation on {}",
                        Thread.currentThread().getName());
    }
}
