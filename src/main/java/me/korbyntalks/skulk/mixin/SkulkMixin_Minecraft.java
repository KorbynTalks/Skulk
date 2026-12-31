package me.korbyntalks.skulk.mixin;

import me.korbyntalks.skulk.Skulk;
import me.korbyntalks.skulk.config.Config;
import net.minecraft.client.Minecraft;
import org.lwjgl.LWJGLException;
import org.lwjgl.opengl.Display;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.awt.*;

@Mixin(Minecraft.class)
public abstract class SkulkMixin_Minecraft {
    @Shadow
    public int width;
    @Shadow
    public int height;

    @Shadow
    private boolean fullscreen;

    @Shadow
    public Canvas canvas;

    @Shadow
    protected abstract void resize(int width, int height);

    @Inject(method = "shutdown", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/sound/SoundEngine;shutdown()V", shift = At.Shift.BEFORE))
    private void fullyShutdown(CallbackInfo ci) {
        System.exit(0);
    }

    @Redirect(method = "lockMouse", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Mouse;lock()V"))
    private void lockMouse(net.minecraft.client.Mouse instance) {
        org.lwjgl.input.Mouse.setCursorPosition(width / 2, height / 2);
        org.lwjgl.input.Mouse.setGrabbed(true);
    }

    /**
     * @author KorbynTalks
     * @reason Original method was overly complicated. Also, this fixes Windows issues.
     */
    @Overwrite
    private void unlockMouse() {
        org.lwjgl.input.Mouse.setGrabbed(false);
    }

    /**
     * @author KorbynTalks
     * @reason It just sucked, also no reason to modify except fixing the weird behavior it used to have which is what I am already doing.
     * Can you tell I am getting tired of making these?
     */
    @Overwrite
    public final void toggleFullscreen() {
        this.fullscreen = !this.fullscreen;

        if(this.fullscreen) {
            if (Config.grabDebug() == 1) {
                Skulk.LOGGER.info("Entering fullscreen.");
            }
            try {
                Display.setFullscreen(true);
            } catch (LWJGLException e) {
                Skulk.LOGGER.error("Something went wrong when going into fullscreen! {}", String.valueOf(e));
            } finally {
                this.width = Display.getWidth();
                this.height = Display.getHeight();

                this.resize(this.width, this.height);
            }
        } else {
            if (Config.grabDebug() == 1) {
                Skulk.LOGGER.info("Exiting fullscreen.");
            }
            try {
                Display.setFullscreen(false);
            } catch (LWJGLException e) {
                Skulk.LOGGER.error("Something went wrong when exiting fullscreen! {}", String.valueOf(e));
            } finally {
                this.width = this.canvas.getWidth();
                this.height = this.canvas.getHeight();

                this.resize(this.width, this.height);
            }
        }
    }
}