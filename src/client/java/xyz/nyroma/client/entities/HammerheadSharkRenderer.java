package xyz.nyroma.client.entities;

import com.geckolib.renderer.GeoEntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import xyz.nyroma.entities.HammerheadSharkEntity;

public class HammerheadSharkRenderer extends GeoEntityRenderer<HammerheadSharkEntity, EntityRenderState> {

    public HammerheadSharkRenderer(EntityRendererProvider.Context context) {
        super(context, new HammerheadSharkModel());
    }
}
