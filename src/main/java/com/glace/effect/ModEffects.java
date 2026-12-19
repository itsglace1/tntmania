package com.glace.effect;

import com.glace.TNTMania;
import com.glace.effect.custom.BleedingEffect;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;

public class ModEffects {
    public static final Holder<MobEffect> BLEEDING = Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT, TNTMania.id("bleeding"), new BleedingEffect());

    public static void init() {
        TNTMania.LOGGER.info("Registering effects");
    }
}
