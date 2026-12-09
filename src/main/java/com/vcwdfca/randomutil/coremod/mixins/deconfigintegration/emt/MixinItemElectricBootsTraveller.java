package com.vcwdfca.randomutil.coremod.mixins.deconfigintegration.emt;

import java.util.List;

import net.minecraft.item.ItemStack;

import org.spongepowered.asm.mixin.Mixin;

import com.brandon3055.draconicevolution.common.utils.IConfigurableItem;
import com.brandon3055.draconicevolution.common.utils.ItemConfigField;
import com.vcwdfca.randomutil.feature.deconfigintegration.DEConfigHelper;
import com.vcwdfca.randomutil.feature.deconfigintegration.bridge.DEConfigurableExt;

import emt.item.armor.boots.ItemElectricBootsTraveller;

@SuppressWarnings("UnusedMixin")
@Mixin(value = ItemElectricBootsTraveller.class, remap = false)
public class MixinItemElectricBootsTraveller implements DEConfigurableExt, IConfigurableItem {

    @Override
    public List<ItemConfigField> getFields(ItemStack stack, int slot) {
        return DEConfigHelper.getItemBootsConfigFields(stack, slot);
    }

    @Override
    public boolean hasProfiles() {
        return false;
    }
}
