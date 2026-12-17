package me.korbyntalks.skulk.mixin.gui;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.world.LoadWorldScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.io.File;

@Mixin(LoadWorldScreen.class)
public class SkulkMixin_LoadWorldScreen extends Screen {
    @Inject(method = "selectWorldFile", at = @At(value = "HEAD"))
    private void setWorldToNull(File par1, CallbackInfo ci) {
        minecraft.world = null;
    }
}
