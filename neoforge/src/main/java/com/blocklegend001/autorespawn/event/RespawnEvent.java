package com.blocklegend001.autorespawn.event;

import com.blocklegend001.autorespawn.Constants;
import com.blocklegend001.autorespawn.event.AutoRespawnEvent;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;

@EventBusSubscriber(modid = Constants.MOD_ID, value = Dist.CLIENT)

public class RespawnEvent {
    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        AutoRespawnEvent.onClientTick(Minecraft.getInstance());
    }
}