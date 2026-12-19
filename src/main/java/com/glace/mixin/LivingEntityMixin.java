package com.glace.mixin;

import com.glace.effect.ModEffects;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {

    @Inject(method = "heal(F)V", at = @At("HEAD"), cancellable = true)
    private void tntmania$noHeal(float amount, CallbackInfo ci) {
        if(((LivingEntity) (Object) this).hasEffect(ModEffects.BLEEDING)) {
            ci.cancel();
        }
    }
}
