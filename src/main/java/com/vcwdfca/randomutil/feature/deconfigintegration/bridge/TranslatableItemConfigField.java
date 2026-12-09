package com.vcwdfca.randomutil.feature.deconfigintegration.bridge;

import net.minecraft.util.StatCollector;

import com.brandon3055.draconicevolution.common.utils.ItemConfigField;

/**
 * steal from
 * <a href=
 * "https://github.com/Drathonix/DEConfig-Integration/blob/main/src/main/java/com/drathonix/deconfigintegration/bridge/TranslatableItemConfigField.java">this</a>
 * under MIT
 */
public class TranslatableItemConfigField extends ItemConfigField {

    private final String translationKey;
    private boolean useKeyDirectly;

    public TranslatableItemConfigField(int datatype, int slot, String nbtName, String translationKey) {
        super(datatype, slot, nbtName);
        this.translationKey = translationKey;
    }

    public TranslatableItemConfigField useKeyDirectly() {
        this.useKeyDirectly = true;
        return this;
    }

    @Override
    public String getLocalizedName() {
        return StatCollector
            .translateToLocal(useKeyDirectly ? translationKey : "button.de." + translationKey + ".name");
    }
}
