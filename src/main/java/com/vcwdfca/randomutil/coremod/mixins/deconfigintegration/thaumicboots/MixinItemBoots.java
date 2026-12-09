package com.vcwdfca.randomutil.coremod.mixins.deconfigintegration.thaumicboots;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.item.ItemStack;

import org.spongepowered.asm.mixin.Mixin;

import com.brandon3055.draconicevolution.common.lib.References;
import com.brandon3055.draconicevolution.common.utils.IConfigurableItem;
import com.brandon3055.draconicevolution.common.utils.ItemConfigField;
import com.vcwdfca.randomutil.feature.deconfigintegration.bridge.DEConfigurableExt;
import com.vcwdfca.randomutil.feature.deconfigintegration.bridge.EnumerableItemConfigField;
import com.vcwdfca.randomutil.feature.deconfigintegration.bridge.TranslatableItemConfigField;

import thaumicboots.api.ItemBoots;

@SuppressWarnings("UnusedMixin")
@Mixin(value = ItemBoots.class, remap = false)
public class MixinItemBoots implements DEConfigurableExt, IConfigurableItem {

    @Override
    public List<ItemConfigField> getFields(ItemStack stack, int slot) {
        List<ItemConfigField> fields = new ArrayList<>();
        fields.add(
            new TranslatableItemConfigField(References.BOOLEAN_ID, slot, "inertiacanceling", "boots.inertia")
                .readFromItem(stack, false));
        fields.add(
            new TranslatableItemConfigField(References.BOOLEAN_ID, slot, "step", "boots.step")
                .readFromItem(stack, true));
        fields.add(
            new TranslatableItemConfigField(References.BOOLEAN_ID, slot, "omni", "boots.omni")
                .readFromItem(stack, true));
        fields.add(
            new EnumerableItemConfigField(References.DOUBLE_ID, slot, "speed", "boots.speed")
                .setMinMaxAndIncromente(0D, 1D, 0.05D)
                .setModifier("PERCENT")
                .readFromItem(stack, 1D));
        fields.add(
            new EnumerableItemConfigField(References.DOUBLE_ID, slot, "jump", "boots.jump")
                .setMinMaxAndIncromente(0D, 1D, 0.05D)
                .setModifier("PERCENT")
                .readFromItem(stack, 1D));
        return fields;
    }

    @Override
    public boolean hasProfiles() {
        return false;
    }
}
