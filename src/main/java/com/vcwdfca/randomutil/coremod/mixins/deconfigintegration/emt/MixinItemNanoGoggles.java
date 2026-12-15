package com.vcwdfca.randomutil.coremod.mixins.deconfigintegration.emt;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.item.ItemStack;

import org.spongepowered.asm.mixin.Mixin;

import com.brandon3055.draconicevolution.common.utils.ItemConfigField;
import com.vcwdfca.randomutil.feature.deconfigintegration.DEConfigHelper;

import emt.item.armor.goggles.ItemNanoGoggles;

/**
 * steal from
 * <a href=
 * "https://github.com/Drathonix/DEConfig-Integration/blob/main/src/main/java/com/drathonix/deconfigintegration/mixins/emt/MixinItemNanoGoggles.java">this</a>
 * under MIT
 */
@SuppressWarnings("UnusedMixin")
@Mixin(ItemNanoGoggles.class)
public class MixinItemNanoGoggles extends MixinItemElectricGoggles {

    @Override
    public List<ItemConfigField> getFields(ItemStack stack, int slot) {
        List<ItemConfigField> fields = new ArrayList<>();
        DEConfigHelper.addGogglesOfRevealing(fields, stack, slot);
        DEConfigHelper.addIC2Active(fields, stack, slot, "Nightvision");
        return fields;
    }
}
