package com.vcwdfca.randomutil.feature.deconfigintegration.bridge;

import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;

import org.jetbrains.annotations.NotNull;

/**
 * steal from
 * <a href=
 * "https://github.com/Drathonix/DEConfig-Integration/blob/main/src/main/java/com/drathonix/deconfigintegration/bridge/DEConfigurableExt.java">this</a>
 * under MIT
 */
public interface DEConfigurableExt {

    default @NotNull NBTTagCompound deci$getConfigurableTag(@NotNull ItemStack stack) {
        if (!stack.hasTagCompound()) {
            return new NBTTagCompound();
        }
        return stack.stackTagCompound;
    }
}
