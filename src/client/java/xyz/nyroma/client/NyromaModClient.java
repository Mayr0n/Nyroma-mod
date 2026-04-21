package xyz.nyroma.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.renderer.entity.EntityRenderers;
import xyz.nyroma.ModEntities;
import xyz.nyroma.client.entities.HammerheadSharkRenderer;

public class NyromaModClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.
		EntityRenderers.register(ModEntities.HSHARK, HammerheadSharkRenderer::new);
	}
}