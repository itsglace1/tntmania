package com.glace.effect;

import com.glace.TNTMania;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageType;

public class ModDamageTypes {
    public static final ResourceKey<DamageType> BLEEDING = ResourceKey.create(Registries.DAMAGE_TYPE, TNTMania.id("bleeding"));
    public static final ResourceKey<DamageType> GLASS_SHARD_CONSUME = ResourceKey.create(Registries.DAMAGE_TYPE, TNTMania.id("glass_shard_consume"));
    public static final ResourceKey<DamageType> GLASS_SHARD = ResourceKey.create(Registries.DAMAGE_TYPE, TNTMania.id("glass_shard"));

}
