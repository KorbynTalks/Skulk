package me.korbyntalks.skulk.mixin.minecraft;

import net.minecraft.client.Minecraft;
import net.minecraft.client.MinecraftApplet;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftApplet.class)
public abstract class SkulkMixin_MinecraftApplet {
    @Shadow
    private Minecraft minecraft;

    @Inject(method = "stop", at = @At(value = "TAIL"))
    private void stopMinecraftOnWindowClose(CallbackInfo ci) {
        minecraft.shutdown();
    }
}
