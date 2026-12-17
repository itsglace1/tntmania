package com.glace.entity;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.ExplosionDamageCalculator;

public class TntExplosionCalculator extends ExplosionDamageCalculator {
    private final float dmgMultiplier;
    private final float kbMultiplier;
    public TntExplosionCalculator(float damageMultiplier, float knockbackMultiplier) {
        dmgMultiplier = damageMultiplier;
        kbMultiplier = knockbackMultiplier;
    }

    @Override
    public float getEntityDamageAmount(Explosion explosion, Entity entity, float exposure) {
        return super.getEntityDamageAmount(explosion, entity, exposure) * dmgMultiplier;
    }

    @Override
    public float getKnockbackMultiplier(Entity entity) {
        return super.getKnockbackMultiplier(entity) * kbMultiplier;
    }
}
