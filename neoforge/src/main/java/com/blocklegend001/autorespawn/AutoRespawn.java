package com.blocklegend001.autorespawn;

import com.blocklegend001.autorespawn.config.ModConfigs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(Constants.MOD_ID)
public class AutoRespawn {

    public AutoRespawn(IEventBus eventBus) {
        CommonClass.init();
        ModConfigs.loadConfig();
    }
}