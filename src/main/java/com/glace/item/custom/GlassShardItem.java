package com.glace.item.custom;

import com.glace.effect.ModDamageTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class GlassShardItem extends Item {

    public GlassShardItem(Properties properties) {
        super(properties);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack itemStack, Level level, LivingEntity entity) {
        ItemStack itemStack1 = super.finishUsingItem(itemStack, level, entity);
        if(level instanceof ServerLevel serverLevel) {
            entity.hurtServer(serverLevel, serverLevel.damageSources().source(ModDamageTypes.GLASS_SHARD_CONSUME), 6.0f);
        }
        return itemStack1;
    }
}
