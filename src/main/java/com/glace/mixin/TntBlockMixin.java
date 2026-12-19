package com.glace.mixin;

import com.glace.block.custom.ModTntBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.TntBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(TntBlock.class)
public class TntBlockMixin {

    @Inject(method = "prime(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/LivingEntity;)Z", at = @At("HEAD"), cancellable = true)
    private static void tntmania$handler(Level level, BlockPos pos, LivingEntity source, CallbackInfoReturnable<Boolean> cir) {
        if(level.getBlockState(pos).getBlock() instanceof ModTntBlock tntBlock) {
            cir.setReturnValue(tntBlock.primeCustom(level,pos,source));
        }
    }
}
