package com.mortisona.shadowwar.client;

import com.mortisona.shadowwar.ShadowWarMod;
import com.mortisona.shadowwar.entity.ShadowWarEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

public final class ShadowWarClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(ShadowWarEntities.TEMIZ, TemizRenderer::new);
    }
}
