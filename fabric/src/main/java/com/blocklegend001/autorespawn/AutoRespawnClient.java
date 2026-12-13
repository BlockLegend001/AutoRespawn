package com.blocklegend001.autorespawn;

import com.blocklegend001.autorespawn.event.AutoRespawnEvent;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public class AutoRespawnClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(AutoRespawnEvent::onClientTick);
    }
}
