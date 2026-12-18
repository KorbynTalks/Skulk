package me.korbyntalks.modConfigUtils.utils;

import java.nio.file.Path;
import java.nio.file.Paths;

public class WorkingDirectory {
    /**
     * @return Returns Minecraft's current working directory as a Path.
     */
    public static Path Get() {
        return Paths.get(System.getProperty("user.dir"));
    }
}
