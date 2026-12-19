package com.glace.entity;

import com.glace.TNTMania;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class ModEntities {
    public static final ResourceKey<EntityType<?>> ENTITY_TYPE_RESOURCE_KEY = ResourceKey.create(BuiltInRegistries.ENTITY_TYPE.key(), TNTMania.id("primed_tnt"));
    public static final ResourceKey<EntityType<?>> GLASS_SHRAPNEL_RESOURCE_KEY = ResourceKey.create(BuiltInRegistries.ENTITY_TYPE.key(), TNTMania.id("glass_shrapnel"));
    public static final EntityType<ModPrimedTnt> ENTITY_TYPE = Registry.register(BuiltInRegistries.ENTITY_TYPE, ENTITY_TYPE_RESOURCE_KEY, EntityType.Builder.<ModPrimedTnt>of(ModPrimedTnt::new, MobCategory.MISC).sized(0.98f, 0.98f).fireImmune().build(ENTITY_TYPE_RESOURCE_KEY));
    public static final EntityType<GlassShrapnel> GLASS_SHRAPNEL = Registry.register(BuiltInRegistries.ENTITY_TYPE, GLASS_SHRAPNEL_RESOURCE_KEY, EntityType.Builder.<GlassShrapnel>of(GlassShrapnel::new, MobCategory.MISC).sized(0.25f, 0.25f).clientTrackingRange(4).updateInterval(10).fireImmune().build(GLASS_SHRAPNEL_RESOURCE_KEY));

    public static void init() {
        TNTMania.LOGGER.info("Registering Entities");
    }
}
