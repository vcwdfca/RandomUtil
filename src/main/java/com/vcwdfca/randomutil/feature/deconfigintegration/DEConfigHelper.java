package com.vcwdfca.randomutil.feature.deconfigintegration;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.item.ItemStack;

import org.jetbrains.annotations.NotNull;

import com.brandon3055.draconicevolution.common.lib.References;
import com.brandon3055.draconicevolution.common.utils.ItemConfigField;
import com.vcwdfca.randomutil.coremod.Compat;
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

    public static void addGogglesOfRevealing(List<ItemConfigField> fields, ItemStack stack, int slot) {
        if (Compat.Thaumcraft.isLoaded()) {
            fields
                .add(new ItemConfigField(References.BOOLEAN_ID, slot, "GogglesOfRevealing").readFromItem(stack, true));
        }
    }

    public static boolean enableGogglesOfRevealing(ItemStack stack) {
        if (stack.hasTagCompound() && stack.stackTagCompound.hasKey("GogglesOfRevealing")) {
            return stack.stackTagCompound.getBoolean("GogglesOfRevealing");
        }
        return true;
    }

    public static void addIC2Active(List<ItemConfigField> fields, ItemStack stack, int slot, String translationKey) {
        fields.add(
            new TranslatableItemConfigField(References.BOOLEAN_ID, slot, "active", translationKey)
                .readFromItem(stack, false));
    }

    public static void addNightVision(List<ItemConfigField> fields, ItemStack stack, int slot) {
        fields.add(
            new TranslatableItemConfigField(References.BOOLEAN_ID, slot, "Nightvision", "Nightvision")
                .readFromItem(stack, false));
    }
}
