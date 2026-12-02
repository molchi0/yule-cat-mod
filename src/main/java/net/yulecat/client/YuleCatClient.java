package net.yulecat.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.yulecat.registry.ModEntities;

public class YuleCatClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(ModEntities.YULE_CAT, YuleCatRenderer::new);
    }
}
