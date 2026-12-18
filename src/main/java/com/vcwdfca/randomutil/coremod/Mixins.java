package com.vcwdfca.randomutil.coremod;

import org.jetbrains.annotations.NotNull;

import com.gtnewhorizon.gtnhmixins.builders.IMixins;
import com.gtnewhorizon.gtnhmixins.builders.MixinBuilder;

public enum Mixins implements IMixins {

    DE(new MixinBuilder()
        .addCommonMixins(
            "deconfigintegration.draconicevolution.MixinProfileHelper",
            "deconfigintegration.draconicevolution.MixinComponentFieldButton")
        .setPhase(Phase.LATE)
        .addRequiredMod(Compat.DE)),
    EFR(new MixinBuilder().addCommonMixins("MixinEntityArmourStand")
        .setPhase(Phase.LATE)
        .addRequiredMod(Compat.EFR)),
    BUILDCRAFT(new MixinBuilder().addClientMixins("buildcraft.MixinRenderBuildingItems")
        .setPhase(Phase.LATE)
        .addRequiredMod(Compat.BuildCraft)),
    EMT(new MixinBuilder()
        .addCommonMixins(
            "deconfigintegration.emt.MixinItemElectricBootsTraveller",
            "deconfigintegration.emt.MixinItemElectricGoggles",
            "deconfigintegration.emt.MixinItemNanoGoggles",
            "deconfigintegration.emt.MixinItemQuantumGoggles")
        .setPhase(Phase.LATE)
        .addRequiredMod(Compat.DE)
        .addRequiredMod(Compat.EMT)),
    MAGIC_BEES(new MixinBuilder().addCommonMixins("MixinAlleleEffectEmpowering")
        .setPhase(Phase.LATE)
        .addRequiredMod(Compat.MagicBees)),
    THAUMIC_BOOTS(new MixinBuilder().addCommonMixins("deconfigintegration.thaumicboots.MixinItemBoots")
        .setPhase(Phase.LATE)
        .addRequiredMod(Compat.DE)
        .addRequiredMod(Compat.Thaumic_Boots));

    private final MixinBuilder builder;

    Mixins(MixinBuilder builder) {
        this.builder = builder;
    }

    @NotNull
    @Override
    public MixinBuilder getBuilder() {
        return builder;
    }
}
