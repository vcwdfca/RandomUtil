package com.vcwdfca.randomutil.coremod.mixins.deconfigintegration.draconicevolution;

import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.brandon3055.draconicevolution.common.utils.IConfigurableItem;
import com.vcwdfca.randomutil.feature.deconfigintegration.bridge.DEConfigurableExt;

/**
 * steal from
 * <a href=
 * "https://github.com/Drathonix/DEConfig-Integration/blob/main/src/main/java/com/drathonix/deconfigintegration/mixins/draconicevolution/MixinProfileHelper.java">this</a>
 * under MIT
 */
@SuppressWarnings("UnusedMixin")
@Mixin(value = IConfigurableItem.ProfileHelper.class, remap = false)
public class MixinProfileHelper {

    @Inject(
        method = "getProfileCompound",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/nbt/NBTTagCompound;hasKey(Ljava/lang/String;)Z",
            ordinal = 0,
            shift = At.Shift.BEFORE),
        cancellable = true)
    private static void useItemTag(ItemStack stack, CallbackInfoReturnable<NBTTagCompound> cir) {
        if (stack != null && stack.getItem() instanceof DEConfigurableExt ext) {
            cir.setReturnValue(ext.deci$getConfigurableTag(stack));
        }
    }
}
