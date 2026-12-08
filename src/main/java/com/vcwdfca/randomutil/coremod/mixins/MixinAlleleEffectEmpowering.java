package com.vcwdfca.randomutil.coremod.mixins;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.google.common.primitives.Shorts;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;

import magicbees.bees.allele.effect.AlleleEffectEmpowering;

@SuppressWarnings("UnusedMixin")
@Mixin(value = AlleleEffectEmpowering.class, remap = false)
public class MixinAlleleEffectEmpowering {

    @ModifyExpressionValue(
        method = "doEffectAccelerated",
        at = @At(value = "INVOKE", target = "Ljava/lang/Math;min(II)I"))
    private static int saturateToShort(int original) {
        return Shorts.saturatedCast(original);
    }
}
