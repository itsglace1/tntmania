package com.glace.client;

import com.glace.entity.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.renderer.entity.TntRenderer;

public class TNTManiaClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		EntityRendererRegistry.register(ModEntities.ENTITY_TYPE, TntRenderer::new);
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.
	}
}