package me.korbyntalks.skulk;

import me.korbyntalks.skulk.config.Config;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.awt.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Objects;

public class Skulk implements ModInitializer {
    public static final String MOD_ID = "skulk";

    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Skulked inside the Indev src...");

        try {
            Config.initializeConfig();
        } catch (IOException e) {
            LOGGER.warn("Something went wrong when initializing the config. Using default values.");
        }

        if (Config.grabBetacraftProxy() == 1) {
            if(Config.grabDebug() == 1) {
                Skulk.LOGGER.info("Using Betacraft Proxy.");
            }

            System.setProperty("http.proxyHost", "betacraft.ee");
            System.setProperty("http.proxyPort", "11702");
        }

        if(Objects.equals(System.getProperty("os.name"), "Linux")) {
            try {
                Process p = Runtime.getRuntime().exec("uname -a");
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(p.getInputStream()));

                if(bufferedReader.readLine().contains("7.0.0-56-generic #56-Ubuntu")) {
                    Skulk.LOGGER.warn("It looks like you might be using Linux Mint 27 Adrian.\n" +
                            "There is a bug that happens when you are in a Wayland session that makes the mouse gets unlocked everytime you try to punch/swing while playing windowed mode.\n" +
                            "This is not my/the mods fault. Please report to the Mint developers if you can about this issue.\n" +
                            "For now, please play the game in a x11 session, or play in fullscreen by pressing F11 on your Keyboard.\nplease keep in mind that closing the game on x11 causes you to get logged out. This is also not my fault.");
                }
            } catch (IOException e) {
                Skulk.LOGGER.error("Something went wrong when trying to get the users Linux Distro name. {}", String.valueOf(e));
            }
        }
    }
}
