package com.glace.block.custom;

import com.glace.entity.GlassShrapnel;
import com.glace.entity.ModPrimedTnt;
import net.minecraft.server.level.ServerLevel;

public class GlassShrapnelTntBlock extends ModTntBlock {


    public GlassShrapnelTntBlock(Properties properties, TNTSettings tntSettings) {
        super(properties, tntSettings);
    }

    @Override
    public void onPrimedExplode(ServerLevel level, ModPrimedTnt tnt) {
        for(int i = 0; i < 24; i++) {
            double alpha = level.getRandom().nextDouble() * 2 * (Math.PI);
            double y = -0.2 + level.getRandom().nextDouble() * 1.2;
            double r = Math.sqrt(1 - y * y);
            double speed = 0.8 + level.getRandom().nextDouble() * 0.4;
            GlassShrapnel shard = new GlassShrapnel(level, tnt.getX(), tnt.getY() + 0.5, tnt.getZ(), tnt.getOwner());
            shard.shoot(r * Math.cos(alpha), y, r * Math.sin(alpha), (float)speed, 0);
            level.addFreshEntity(shard);
        }
    }
}
