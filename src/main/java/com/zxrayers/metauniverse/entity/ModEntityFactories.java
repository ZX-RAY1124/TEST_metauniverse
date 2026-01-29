package com.zxrayers.metauniverse.entity;

import com.zxrayers.metauniverse.MetaUniverse;
import net.minecraft.client.render.entity.EntityRendererFactories;
import net.minecraft.client.render.entity.FlyingItemEntityRenderer;

public class ModEntityFactories {
    static {
        EntityRendererFactories.register(EntityRegistry.THROW_FIREWORK, FlyingItemEntityRenderer::new);
    }
    public static void init(){
        MetaUniverse.LOGGER.info("[MOD] Making render for Entity...");
    }
}
