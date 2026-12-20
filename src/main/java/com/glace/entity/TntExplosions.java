package com.glace.entity;

import com.glace.block.custom.ModTntBlock;
import com.glace.block.custom.TNTSettings;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gamerules.GameRules;

public class TntExplosions {

    public static void explode(ServerLevel level, Entity entity, double x, double y, double z, TNTSettings tntSettings) {
            entity.level().explode(entity, Explosion.getDefaultDamageSource(entity.level(), entity), new TntExplosionCalculator(tntSettings.damageMultiplier(), tntSettings.knockbackMultiplier()), x, y, z, tntSettings.power(), false, tntSettings.breaksBlocks() ? Level.ExplosionInteraction.TNT : Level.ExplosionInteraction.NONE);
    }
}
