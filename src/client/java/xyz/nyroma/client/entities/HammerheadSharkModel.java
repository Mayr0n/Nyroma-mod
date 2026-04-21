package xyz.nyroma.client.entities;

import com.geckolib.model.GeoModel;
import com.geckolib.renderer.base.GeoRenderState;
import net.minecraft.resources.Identifier;
import xyz.nyroma.entities.HammerheadSharkEntity;

public class HammerheadSharkModel extends GeoModel<HammerheadSharkEntity> {

    @Override
    public Identifier getAnimationResource(HammerheadSharkEntity entity) {
        return Identifier.fromNamespaceAndPath("nyroma", "hshark");
    }

    @Override
    public Identifier getModelResource(GeoRenderState geoRenderState) {
        return Identifier.fromNamespaceAndPath("nyroma", "hshark");
    }

    @Override
    public Identifier getTextureResource(GeoRenderState geoRenderState) {
        return Identifier.fromNamespaceAndPath("nyroma", "hshark");
    }
}
