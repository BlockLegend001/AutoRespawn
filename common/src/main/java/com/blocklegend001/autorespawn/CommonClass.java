package com.blocklegend001.autorespawn;

import com.blocklegend001.autorespawn.platform.Services;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Items;

public class CommonClass {

    public static void init() {
        if (Services.PLATFORM.isModLoaded("autorespawn")) {

            Constants.LOG.info("AutoRespawn Loaded!");
        }
    }
}