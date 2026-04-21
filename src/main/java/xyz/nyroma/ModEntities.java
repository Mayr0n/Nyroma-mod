package xyz.nyroma;

import com.geckolib.animatable.GeoEntity;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import xyz.nyroma.entities.HammerheadSharkEntity;

import java.util.Arrays;
import java.util.List;

public class ModEntities {
    public static EntityType<HammerheadSharkEntity> HSHARK;

    private static <T extends Entity> EntityType<T> register(String name, EntityType.Builder<T> builder) {
        ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(NyromaMod.MOD_ID, name));
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, key, builder.build(key));
    }

    public static void registerModEntityTypes() {
         HSHARK = register(
                "hshark",
                EntityType.Builder.of(HammerheadSharkEntity::new, MobCategory.WATER_CREATURE)
                        .sized(3.0f, 1.5f)
        );
        NyromaMod.LOGGER.info("Registering EntityTypes for " + NyromaMod.MOD_ID);
    }

    public static void registerAttributes() {
        FabricDefaultAttributeRegistry.register(HSHARK, HammerheadSharkEntity.createAttributes());
    }

    public static void initialize(){
        registerModEntityTypes();
        registerAttributes();
    }
}
