package com.vcwdfca.randomutil.coremod.mixins.buildcraft;

import net.minecraft.tileentity.TileEntity;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.vcwdfca.randomutil.feature.bc.BCFeature;

import buildcraft.builders.TileFiller;
import buildcraft.core.render.RenderBuildingItems;

@SuppressWarnings("UnusedMixin")
@Mixin(value = RenderBuildingItems.class, remap = false)
public class MixinRenderBuildingItems {

    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void randomutil$disableFillerParticles(TileEntity tile, double x, double y, double z, CallbackInfo ci) {
        if (BCFeature.disableFillerParticles && tile instanceof TileFiller) {
            ci.cancel();
        }
    }
}
