package com.glace.mixin;

import com.glace.block.custom.ModTntBlock;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.FireBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(FireBlock.class)
public class FireBlockMixin {

    @WrapOperation(method = "checkBurnOut", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/TntBlock;prime(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;)Z"))
    private boolean tntmania$checkBurnOut(Level level, BlockPos pos, Operation<Boolean> operation, @Local BlockState oldState) {
        if(oldState.getBlock() instanceof ModTntBlock modTntBlock) {
            return modTntBlock.primeCustom(level, pos, null);
        } else {
            return operation.call(level,pos);
        }
    }
}
