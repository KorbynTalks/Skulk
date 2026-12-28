package me.korbyntalks.skulk.config;

import me.korbyntalks.modConfigUtils.Value;
import me.korbyntalks.modConfigUtils.modConfigUtils;
import me.korbyntalks.skulk.Skulk;

import java.io.IOException;

public class Config {
    public static String sensitivity = new Value().ConfValue("Sensitivity", 0.25);
    public static String improvedMouse = new Value().ConfValue("Improved Mouse Control", 1);
    public static String quitGameButtons = new Value().ConfValue("Quit Game Buttons", 1);
    public static String betacraftProxy = new Value().ConfValue("Betacraft Proxy", 1);
    public static String everlastingMusic = new Value().ConfValue("Music Fade Out Fix", 1);
    public static String blockRotation = new Value().ConfValue("Blocks Point Toward You", 0);
    public static String debugMode = new Value().ConfValue("debug", 0);

    @SuppressWarnings("SameReturnValue")
    static String modName() { return Skulk.MOD_ID; }

    public static void initializeConfig() throws IOException {
        modConfigUtils.initializeModConfig(modName());

        if(!modConfigUtils.configValueExists(sensitivity, modName())) {
            modConfigUtils.createConfigValue(sensitivity, modName());
        } else {
            sensitivity = modConfigUtils.readConfigValue(sensitivity, modName());
        }

        if(!modConfigUtils.configValueExists(improvedMouse, modName())) {
            modConfigUtils.createConfigValue(improvedMouse, modName());
        } else {
            improvedMouse = modConfigUtils.readConfigValue(improvedMouse, modName());
        }

        if(!modConfigUtils.configValueExists(quitGameButtons, modName())) {
            modConfigUtils.createConfigValue(quitGameButtons, modName());
        } else {
            quitGameButtons = modConfigUtils.readConfigValue(quitGameButtons, modName());
        }

        if(!modConfigUtils.configValueExists(betacraftProxy, modName())) {
            modConfigUtils.createConfigValue(betacraftProxy, modName());
        } else {
            betacraftProxy = modConfigUtils.readConfigValue(betacraftProxy, modName());
        }

        if(!modConfigUtils.configValueExists(everlastingMusic, modName())) {
            modConfigUtils.createConfigValue(everlastingMusic, modName());
        } else {
            everlastingMusic = modConfigUtils.readConfigValue(everlastingMusic, modName());
        }

        if(!modConfigUtils.configValueExists(blockRotation, modName())) {
            modConfigUtils.createConfigValue(blockRotation, modName());
        } else {
            blockRotation = modConfigUtils.readConfigValue(blockRotation, modName());
        }

        if(!modConfigUtils.configValueExists(debugMode, modName())) {
            modConfigUtils.createConfigValue(debugMode, modName());
        } else {
            debugMode = modConfigUtils.readConfigValue(debugMode, modName());
        }
    }

    public static double grabSensitivity() {
        double finalValue;

        try {
            finalValue = Double.parseDouble(sensitivity.replaceAll("[^0-9.]", ""));
        } catch (NumberFormatException e) {
            finalValue = 0.25;
        }

        if(finalValue > 2.00) {
            finalValue = 2.00;
        } else if(finalValue < 0.01) {
            finalValue = 0.01;
        }

        return finalValue;
    }

    public static int grabImprovedMouse() {
        int finalValue;

        try {
            finalValue = Integer.parseInt(improvedMouse.replaceAll("[^0-9]", ""));
        } catch (NumberFormatException e) {
            finalValue = 1;
        }

        if(finalValue > 1) {
            finalValue = 1;
        } else if(finalValue < 0) {
            finalValue = 0;
        }

        return finalValue;
    }

    public static int grabQuitGameButtons() {
        int finalValue;

        try {
            finalValue = Integer.parseInt(quitGameButtons.replaceAll("[^0-9]", ""));
        } catch (NumberFormatException e) {
            finalValue = 1;
        }

        if(finalValue > 1) {
            finalValue = 1;
        } else if(finalValue < 0) {
            finalValue = 0;
        }

        return finalValue;
    }

    public static int grabBetacraftProxy() {
        int finalValue;

        try {
            finalValue = Integer.parseInt(betacraftProxy.replaceAll("[^0-9]", ""));
        } catch (NumberFormatException e) {
            finalValue = 1;
        }

        if(finalValue > 1) {
            finalValue = 1;
        } else if(finalValue < 0) {
            finalValue = 0;
        }

        return finalValue;
    }

    public static int grabEverlastingMusic() {
        int finalValue;

        try {
            finalValue = Integer.parseInt(everlastingMusic.replaceAll("[^0-9]", ""));
        } catch (NumberFormatException e) {
            finalValue = 1;
        }

        if(finalValue > 1) {
            finalValue = 1;
        } else if(finalValue < 0) {
            finalValue = 0;
        }

        return finalValue;
    }

    public static int grabBlockRotation() {
        int finalValue;

        try {
            finalValue = Integer.parseInt(blockRotation.replaceAll("[^0-9]", ""));
        } catch (NumberFormatException e) {
            finalValue = 1;
        }

        if(finalValue > 1) {
            finalValue = 1;
        } else if(finalValue < 0) {
            finalValue = 0;
        }

        return finalValue;
    }

    public static int grabDebug() {
        int finalValue;

        try {
            finalValue = Integer.parseInt(debugMode.replaceAll("[^0-9]", ""));
        } catch (NumberFormatException e) {
            finalValue = 0;
        }

        if(finalValue > 1) {
            finalValue = 1;
        } else if(finalValue < 0) {
            finalValue = 0;
        }

        return finalValue;
    }
}
