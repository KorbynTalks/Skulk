package me.korbyntalks.skulk.mixin.gui;

import me.korbyntalks.modConfigUtils.utils.WorkingDirectory;
import me.korbyntalks.skulk.Skulk;
import me.korbyntalks.skulk.config.Config;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.world.LoadWorldScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

@Mixin(LoadWorldScreen.class)
public abstract class SkulkMixin_LoadWorldScreen extends Screen {
    @Shadow
    protected abstract void selectWorldFile(File file);

    @Shadow
    protected abstract void updateButtons(String[] worldNames);

    @Shadow
    private String[] worldNames;
    @Unique
    Path worldDir;
    @Unique
    String[] worlds;
    @Unique
    String[] simpleWorldNames = {"", "", "", "", ""};
    @Unique
    String lineSeparator() {
        if(System.getProperty("os.name").contains("win")) {
            return "\\";
        }

        return "/";
    }

    @Inject(method = "init", at = @At(value = "HEAD"))
    private void clearButtons(CallbackInfo ci) {
        this.buttons.clear();
    }

    @Unique
    private static String[] floorWorlds(String[] array) {
        List<String> list = new ArrayList<>();

        for(int i = 0; i < 5; i++) {
            Skulk.LOGGER.info("iteration {} (floor)", i);
            if(i < array.length) {
                if (Config.grabDebug() == 1) {
                    Skulk.LOGGER.info("Adding previous string");
                }
                list.add(array[i]);
            } else {
                if (Config.grabDebug() == 1) {
                    Skulk.LOGGER.info("Adding new string");
                }
                list.add("-");
            }
        }

        return Arrays.stream(list.toArray()).map(Object::toString).toArray(String[]::new);
    }

    @Unique
    private void loadWorldList() throws IOException {
        worldDir = Paths.get(WorkingDirectory.Get() + lineSeparator() + "saves");
        if(!Files.exists(worldDir)) {
            Files.createDirectory(worldDir);
        }

        worlds = Arrays.stream(Files.list(worldDir).toArray()).map(Object::toString).toArray(String[]::new);

        Arrays.sort(worlds);

        // Make sure there aren't more than 5 worlds in the array.
        if(worlds.length > 5) {
            worlds = Arrays.stream(worlds).limit(5).toArray(String[]::new);
        } else if(worlds.length != 5) { // Also make sure the length of the array is 5, if not, floor it to 5.
            worlds = floorWorlds(worlds);
        }

        /*
            Simplify every world (more specifically just 5 worlds, because that is the max the world screens can allow to show at once)
            in worlds array to just the filename and put them in the simpleWorldNames array. This is the names we represent
            to the user in the world screens. If we just use the strings that are in the worlds array it would show a giant
            line of text overflowing the button showing the directory the world is in, which isn't exactly pretty to look at.
        */
        for(int i = 0; i < 5; i++) {
            if (Config.grabDebug() == 1) {
                Skulk.LOGGER.info("iteration {} (Simple World Names)", i);
            }

            if(worlds[i].contains("\\")) {
                worlds[i] = worlds[i].replace("\\", "/");
            }

            int lastSlash = worlds[i].lastIndexOf(lineSeparator());
            simpleWorldNames[i] = worlds[i].substring(lastSlash + 1);

            if(Objects.equals(simpleWorldNames[i], "")) {
                simpleWorldNames[i] = "-";
            }
        }
    }

    @ModifyArg(method = "run", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screen/world/LoadWorldScreen;updateButtons([Ljava/lang/String;)V"))
    private String[] worldList(String[] worldNames) {
        try {
            loadWorldList();
            if(Config.grabDebug() == 1) {
                Skulk.LOGGER.info("Simple World names: {} World directories: {}", Arrays.toString(simpleWorldNames), Arrays.toString(worlds));
            }
            return simpleWorldNames;
        } catch (IOException e) {
            Skulk.LOGGER.warn("World list could not be loaded! {}", String.valueOf(e));
        }

        return null;
    }

    @Override
    @Unique
    protected void mouseClicked(int mouseX, int mouseY, int button) {
        if(button == 1) { // Right click
            for (Object o : this.buttons) {
                ButtonWidget buttonWidget;
                if ((buttonWidget = (ButtonWidget) o).mouseClicked(mouseX, mouseY)) {
                    this.minecraft.soundEngine.play("random.click", 1.0F, 1.0F);
                    this.minecraft.soundEngine.play("random.fizz", 0.4F, 1.0F);
                    rightButtonClicked(buttonWidget);
                }
            }
        } else if(button == 0) { // Left click
            for (Object o : this.buttons) {
                ButtonWidget buttonWidget;
                if ((buttonWidget = (ButtonWidget) o).mouseClicked(mouseX, mouseY)) {
                    this.minecraft.soundEngine.play("random.click", 1.0F, 1.0F);
                    buttonClicked(buttonWidget);
                }
            }
        }
    }

    @Unique
    private void rightButtonClicked(ButtonWidget button) {
        String selectedWorld = button.message;

        if (Objects.equals(selectedWorld, "-")) {
            return;
        } else if(button.id < 5) {
            if (Config.grabDebug() == 1) {
                Skulk.LOGGER.info("Selected world to delete: {}", selectedWorld);
            }

            Path worldPath = Paths.get(worldDir + lineSeparator() + selectedWorld);
            try {
                Files.delete(worldPath);
                this.updateButtons(worldList(this.worldNames));
            } catch (IOException e) {
                Skulk.LOGGER.warn("Something went wrong deleting {}! {}", selectedWorld, e);
            }
        }
    }

    @Inject(method = "buttonClicked", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screen/world/LoadWorldScreen;selectWorld(I)V"))
    private void loadWorldFile(ButtonWidget par1, CallbackInfo ci) {
        String selectedWorld = par1.message;

        if (Objects.equals(selectedWorld, "-")) {
            return;
        } else {
            if (Config.grabDebug() == 1) {
                Skulk.LOGGER.info("Selected world: {}", selectedWorld);
            }

            Path worldPath = Paths.get(worldDir + lineSeparator() + selectedWorld);

            if(Files.isDirectory(worldPath)) {
                Skulk.LOGGER.warn("World selected is a directory, not a file! Please choose something else, delete it, or switch your game directory.");
                return;
            } else if(Files.notExists(worldPath)) {
                Skulk.LOGGER.warn("World selected does not exist, or does not exist anymore. Did you delete it externally? (outside of the game)");
                return;
            }

            this.selectWorldFile(worldPath.toFile());
            this.minecraft.openScreen(null);
        }
    }

    @Inject(method = "selectWorldFile", at = @At(value = "HEAD"))
    private void setWorldToNull(File par1, CallbackInfo ci) {
        minecraft.world = null;
    }
}
