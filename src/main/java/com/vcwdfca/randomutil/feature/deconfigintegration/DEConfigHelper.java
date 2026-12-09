package com.vcwdfca.randomutil.feature.deconfigintegration;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.item.ItemStack;

import org.jetbrains.annotations.NotNull;

import com.brandon3055.draconicevolution.common.lib.References;
import com.brandon3055.draconicevolution.common.utils.ItemConfigField;
import com.vcwdfca.randomutil.feature.deconfigintegration.bridge.EnumerableItemConfigField;
import com.vcwdfca.randomutil.feature.deconfigintegration.bridge.TranslatableItemConfigField;

public final class DEConfigHelper {

    @NotNull
    public static List<ItemConfigField> getItemBootsConfigFields(ItemStack stack, int slot) {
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
}
