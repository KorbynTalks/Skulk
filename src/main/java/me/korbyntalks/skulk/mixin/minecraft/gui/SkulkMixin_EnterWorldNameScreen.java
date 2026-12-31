package me.korbyntalks.skulk.mixin.minecraft.gui;

import me.korbyntalks.modConfigUtils.utils.WorkingDirectory;
import me.korbyntalks.skulk.Skulk;
import net.minecraft.client.ClientWorldStorage;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.world.EnterWorldNameScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Mixin(EnterWorldNameScreen.class)
public class SkulkMixin_EnterWorldNameScreen extends Screen {
    @Shadow
    private String name;

    @Inject(method = "buttonClicked", at = @At(value = "INVOKE", target = "Ljava/lang/String;trim()Ljava/lang/String;"))
    private void writeWorldFile(ButtonWidget par1, CallbackInfo ci) throws FileNotFoundException {
        Path worldDir = Paths.get(WorkingDirectory.Get() + "/saves/");
        if(Files.notExists(worldDir)) {
            try {
                Files.createDirectory(worldDir);
            } catch (IOException e) {
                Skulk.LOGGER.warn("saves directory could not be created! {}", String.valueOf(e));
            }
        }
        File worldDestination = Paths.get(worldDir + "/" + this.name + ".mclevel").toFile();

        FileOutputStream outputStream = new FileOutputStream(worldDestination);

        new ClientWorldStorage(this.minecraft, this.minecraft.progressRenderer).save(this.minecraft.world, outputStream);
        try {
            outputStream.close();
        } catch (IOException e) {
            Skulk.LOGGER.warn("OutputStream does not want to close for whatever reason. {}", String.valueOf(e));
        }
    }
}
