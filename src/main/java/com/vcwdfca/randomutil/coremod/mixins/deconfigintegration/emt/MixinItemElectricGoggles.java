package com.vcwdfca.randomutil.coremod.mixins.deconfigintegration.emt;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.brandon3055.draconicevolution.common.utils.IConfigurableItem;
import com.brandon3055.draconicevolution.common.utils.ItemConfigField;
import com.vcwdfca.randomutil.feature.deconfigintegration.DEConfigHelper;
import com.vcwdfca.randomutil.feature.deconfigintegration.bridge.DEConfigurableExt;

import emt.item.armor.goggles.ItemElectricGoggles;

/**
 * steal from
 * <a href=
 * "https://github.com/Drathonix/DEConfig-Integration/blob/main/src/main/java/com/drathonix/deconfigintegration/mixins/emt/MixinItemElectricGoggles.java">this</a>
 * under MIT
 */
@SuppressWarnings("UnusedMixin")
@Mixin(ItemElectricGoggles.class)
public class MixinItemElectricGoggles implements DEConfigurableExt, IConfigurableItem {

    @Override
    public List<ItemConfigField> getFields(ItemStack stack, int slot) {
        List<ItemConfigField> fields = new ArrayList<>();
        DEConfigHelper.addGogglesOfRevealing(fields, stack, slot);
        return fields;
    }

    @Override
    public boolean hasProfiles() {
        return false;
    }

    @Inject(method = "showNodes", at = @At("HEAD"), cancellable = true, remap = false)
    public void supportToggling(ItemStack itemstack, EntityLivingBase player, CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(DEConfigHelper.enableGogglesOfRevealing(itemstack));
    }
}
