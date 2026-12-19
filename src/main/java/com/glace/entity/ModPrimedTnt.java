package com.glace.entity;

import com.glace.block.custom.ModTntBlock;
import com.glace.block.custom.TNTSettings;
import com.glace.mixin.PrimedTntAccessor;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityReference;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gamerules.GameRules;
import org.jetbrains.annotations.Nullable;

public class ModPrimedTnt extends PrimedTnt {
    public ModPrimedTnt(EntityType<? extends PrimedTnt> type, Level level) {
        super(type, level);
    }
    public ModPrimedTnt(Level level, double x, double y, double z, @Nullable LivingEntity owner, ModTntBlock block) {
        this(ModEntities.ENTITY_TYPE, level);
        this.setPos(x, y, z);
        double rot = level.getRandom().nextDouble() * (double)((float)Math.PI * 2F);
            this.setDeltaMovement(-Math.sin(rot) * 0.02, (double)0.2F, -Math.cos(rot) * 0.02);
        this.setFuse(block.getSettings().fuse());
        this.xo = x;
        this.yo = y;
        this.zo = z;
        ((PrimedTntAccessor) this).tntmania$setOwner(EntityReference.of(owner));
        setBlockState(block.defaultBlockState());
        
    }

    public TNTSettings getSettings() {
        if(getBlockState().getBlock() instanceof ModTntBlock tntBlock) {
            return tntBlock.getSettings();
        } else {
            return TNTSettings.DEFAULT;
        }

    }

    protected void explode() {
        Level var2 = this.level();
        if (var2 instanceof ServerLevel level) {
            if ((Boolean)level.getGameRules().get(GameRules.TNT_EXPLODES)) {
                this.level().explode(this, Explosion.getDefaultDamageSource(this.level(), this), new TntExplosionCalculator(getSettings().damageMultiplier(), getSettings().knockbackMultiplier()), this.getX(), this.getY((double)0.0625F), this.getZ(), getSettings().power(), false, getSettings().breaksBlocks() ? Level.ExplosionInteraction.TNT: Level.ExplosionInteraction.NONE);
                if(getBlockState().getBlock() instanceof ModTntBlock modTntBlock) {
                    modTntBlock.onPrimedExplode(level, this);
                }
            }
        }
    }

    @Override
    public void tick() {
        this.handlePortal();
        this.applyGravity();
        this.move(MoverType.SELF, this.getDeltaMovement());
        this.applyEffectsFromBlocks();
        this.setDeltaMovement(this.getDeltaMovement().scale((double)this.getAirDrag()));
        if (this.onGround() && getSettings().bounciness() > 0) {
            this.setDeltaMovement(this.getDeltaMovement().multiply(0.7, (double)1.0F, 0.7));
        } else if(this.onGround()) {
            this.setDeltaMovement(this.getDeltaMovement().multiply(0.7, (double)-0.5F, 0.7));
        }

        int fuse = this.getFuse() - 1;
        this.setFuse(fuse);
        if (fuse <= 0) {
            this.discard();
            if (!this.level().isClientSide()) {
                this.explode();
            }
        } else {
            this.updateFluidInteraction();
            if (this.level().isClientSide()) {
                this.level().addParticle(ParticleTypes.SMOKE, this.getX(), this.getY() + (double)0.5F, this.getZ(), (double)0.0F, (double)0.0F, (double)0.0F);
            }
        }
    }

    @Override
    protected double getEntityBounciness() {
        return getSettings().bounciness();
    }
}
