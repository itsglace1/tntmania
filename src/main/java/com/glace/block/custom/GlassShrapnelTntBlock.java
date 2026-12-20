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
        double startAngle = level.getRandom().nextDouble() * 2 * Math.PI;
        for(int i = 0; i < 40; i++) {
            double alpha = startAngle + i * (2 * Math.PI / 40);
            double y = 0.15  + level.getRandom().nextDouble() * 0.5;
            double r = Math.sqrt(1 - y * y);
            double speed = 0.5 + level.getRandom().nextDouble() * 0.2;
            GlassShrapnel shard = new GlassShrapnel(level, tnt.getX(), tnt.getY() + 0.5, tnt.getZ(), tnt.getOwner());
            shard.shoot(r * Math.cos(alpha), y, r * Math.sin(alpha), (float)speed, 0);
            level.addFreshEntity(shard);
        }
    }
}
