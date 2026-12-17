package com.glace.entity;

import com.glace.TNTMania;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class ModEntities {
    public static final ResourceKey<EntityType<?>> ENTITY_TYPE_RESOURCE_KEY = ResourceKey.create(BuiltInRegistries.ENTITY_TYPE.key(), TNTMania.id("primed_tnt"));
    public static final EntityType<ModPrimedTnt> ENTITY_TYPE = Registry.register(BuiltInRegistries.ENTITY_TYPE, ENTITY_TYPE_RESOURCE_KEY, EntityType.Builder.<ModPrimedTnt>of(ModPrimedTnt::new, MobCategory.MISC).sized(0.98f, 0.98f).fireImmune().build(ENTITY_TYPE_RESOURCE_KEY));

    public static void init() {
        TNTMania.LOGGER.info("Registering Entities");
    }
}
