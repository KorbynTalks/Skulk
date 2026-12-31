package me.korbyntalks.skulk.mixin.minecraft.gui;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.world.LoadWorldScreen;
import net.minecraft.client.gui.screen.world.SaveWorldScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Objects;

@Mixin(SaveWorldScreen.class)
public class SkulkMixin_SaveWorldScreen extends LoadWorldScreen {
    public SkulkMixin_SaveWorldScreen(Screen parent) {
        super(parent);
    }

    @WrapOperation(method = "selectWorld", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Minecraft;openScreen(Lnet/minecraft/client/gui/screen/Screen;)V"))
    private void checkIfWorldAlreadyExists(Minecraft instance, Screen screen, Operation<Void> original, @Local(argsOnly = true) int slot) {
        if(!Objects.equals(((ButtonWidget) (this.buttons.get(slot))).message, "-")) {
            this.minecraft.openScreen(null);
        } else {
            original.call(instance, screen);
        }
    }
}
