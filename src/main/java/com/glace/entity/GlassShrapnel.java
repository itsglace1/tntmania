package com.glace.entity;

import com.glace.effect.ModDamageTypes;
import com.glace.effect.ModEffects;
import com.glace.item.ModItems;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import org.jetbrains.annotations.Nullable;

public class GlassShrapnel extends ThrowableItemProjectile {
    public GlassShrapnel(EntityType<? extends ThrowableItemProjectile> type, Level level) {
        super(type, level);
    }

    public GlassShrapnel(Level level, double x, double y, double z, @Nullable LivingEntity owner) {
        super(ModEntities.GLASS_SHRAPNEL, x, y, z, level, new ItemStack(ModItems.GLASS_SHARD));
        setOwner(owner);
    }

    @Override
    protected Item getDefaultItem() {
        return ModItems.GLASS_SHARD;
    }

    @Override
    protected void onHitEntity(EntityHitResult hitResult) {
        super.onHitEntity(hitResult);
        if(level() instanceof ServerLevel serverLevel) {
            Entity target = hitResult.getEntity();
            DamageSource source = damageSources().source(ModDamageTypes.GLASS_SHARD, this, getOwner());
            target.hurtServer(serverLevel, source, 10.0f);
            if (target instanceof LivingEntity living) {
                living.addEffect(new MobEffectInstance(ModEffects.BLEEDING, 140 + random.nextInt(161), 0), getOwner());
            }

        }
    }

    @Override
    protected void onHit(HitResult hitResult) {
        super.onHit(hitResult);
        if (!this.level().isClientSide()) {
            this.level().broadcastEntityEvent(this, (byte)3);
            level().playSound(null, getX(), getY(), getZ(), SoundEvents.GLASS_BREAK, SoundSource.NEUTRAL, 0.4f, 1.0f);
            this.discard();
        }
    }

    @Override
    public void handleEntityEvent(final byte id) {
        if (id == 3) {
            ParticleOptions particle = this.getParticle();

            for (int i = 0; i < 8; i++) {
                this.level().addParticle(particle, this.getX(), this.getY(), this.getZ(), 0.0, 0.0, 0.0);
            }
        }
    }

    private ParticleOptions getParticle() {
        ItemStack item = this.getItem();
        return item.isEmpty() ? new BlockParticleOption(ParticleTypes.BLOCK, Blocks.GLASS.defaultBlockState()) : new ItemParticleOption(ParticleTypes.ITEM, ItemStackTemplate.fromNonEmptyStack(item));
    }
}
