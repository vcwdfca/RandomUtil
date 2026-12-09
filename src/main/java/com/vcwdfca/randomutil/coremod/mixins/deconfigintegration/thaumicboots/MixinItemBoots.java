package com.vcwdfca.randomutil.coremod.mixins.deconfigintegration.thaumicboots;

import java.util.List;

import net.minecraft.item.ItemStack;

import org.spongepowered.asm.mixin.Mixin;

import com.brandon3055.draconicevolution.common.utils.IConfigurableItem;
import com.brandon3055.draconicevolution.common.utils.ItemConfigField;
import com.vcwdfca.randomutil.feature.deconfigintegration.DEConfigHelper;
import com.vcwdfca.randomutil.feature.deconfigintegration.bridge.DEConfigurableExt;

import thaumicboots.api.ItemBoots;

@SuppressWarnings("UnusedMixin")
@Mixin(value = ItemBoots.class, remap = false)
public class MixinItemBoots implements DEConfigurableExt, IConfigurableItem {

    @Override
    public List<ItemConfigField> getFields(ItemStack stack, int slot) {
        return DEConfigHelper.getItemBootsConfigFields(stack, slot);
    }

    @Override
    public boolean hasProfiles() {
        return false;
    }
}
