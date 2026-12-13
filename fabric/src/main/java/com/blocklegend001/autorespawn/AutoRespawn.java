package com.blocklegend001.autorespawn;

import com.blocklegend001.autorespawn.config.ModConfigs;
import net.fabricmc.api.ModInitializer;

public class AutoRespawn implements ModInitializer {

    @Override
    public void onInitialize() {
        CommonClass.init();
        ModConfigs.loadConfig();
    }
}
