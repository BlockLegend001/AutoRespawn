package com.blocklegend001.autorespawn.event;

import com.blocklegend001.autorespawn.config.ModConfigs;
import net.minecraft.client.Minecraft;

public class AutoRespawnEvent {
    private static long deathTime = 0;
    private static boolean wasDead = false;

    public static void onClientTick(Minecraft client) {
        if (client.player != null && client.player.isDeadOrDying()) {
            handleRespawn(client);
        } else {
            resetDeathState();
        }
    }

    private static void handleRespawn(Minecraft client) {
        if (!wasDead) {
            deathTime = System.currentTimeMillis();
            wasDead = true;
        }

        if (System.currentTimeMillis() - deathTime >= ModConfigs.respawnDelay) {
            if (client.player != null) {
                client.player.respawn();
                client.gui.setScreen(null);
                resetDeathState();
            }
        }
    }

    private static void resetDeathState() {
        deathTime = 0;
        wasDead = false;
    }
}