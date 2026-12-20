package com.glace.effect.custom;

import com.glace.effect.ModDamageTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

public class BleedingEffect extends MobEffect {

    public BleedingEffect() {
        super(MobEffectCategory.HARMFUL, 0x8A0303);
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int tickCount, int amplification) {
        if(tickCount % Math.max(1, 30 >> amplification) == 0) {
            return true;
        }
        return super.shouldApplyEffectTickThisTick(tickCount, amplification);
    }

    @Override
    public boolean applyEffectTick(ServerLevel serverLevel, LivingEntity mob, int amplification) {
        mob.hurtServer(serverLevel, serverLevel.damageSources().source(ModDamageTypes.BLEEDING), 1.0f);
        return true;
    }
}
