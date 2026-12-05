package com.fpsboost;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.minecraft.client.Options;
import net.minecraft.client.ParticleStatus;

public class FpsBoostClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientLifecycleEvents.CLIENT_STARTED.register(client -> {
            Options o = client.options;
            o.renderDistance().set(4);
            o.simulationDistance().set(5);
            o.ambientOcclusion().set(false);
            o.particles().set(ParticleStatus.MINIMAL);
            o.entityDistanceScaling().set(0.5);
            o.biomeBlendRadius().set(0);
            o.enableVsync().set(false);
            o.framerateLimit().set(120);
            o.save();
        });
    }
}
