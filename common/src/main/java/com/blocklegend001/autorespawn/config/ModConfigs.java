package com.blocklegend001.autorespawn.config;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class ModConfigs {
    private static final Path CONFIG_FILE = Path.of("config", "autorespawn-common.toml");

    public static int respawnDelay = 2000;

    public static void loadConfig() {
        if (!Files.exists(CONFIG_FILE)) {
            saveConfig();
            return;
        }

        try {
            for (String line : Files.readAllLines(CONFIG_FILE)) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue;

                String[] parts = line.split("=", 2);
                if (parts.length == 2 && parts[0].trim().equals("respawnDelay")) {
                    respawnDelay = Math.max(0, Integer.parseInt(parts[1].trim()));
                }
            }
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
        }
    }

    public static void saveConfig() {
        List<String> lines = List.of(
                "# Delay (in milliseconds) before respawn | Set to '0' for instant respawn | Default 2000",
                "respawnDelay = " + respawnDelay
        );

        try {
            Files.createDirectories(CONFIG_FILE.getParent());
            Files.write(CONFIG_FILE, lines);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}