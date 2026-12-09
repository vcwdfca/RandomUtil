package com.vcwdfca.randomutil.coremod;

import org.jetbrains.annotations.NotNull;

import com.gtnewhorizon.gtnhmixins.builders.IMixins;
import com.gtnewhorizon.gtnhmixins.builders.MixinBuilder;

public enum Mixins implements IMixins {

    DE(new MixinBuilder().addCommonMixins("deconfigintegration.draconicevolution.MixinProfileHelper")
        .setPhase(Phase.LATE)
        .addRequiredMod(Compat.DE)),
    EFR(new MixinBuilder().addCommonMixins("MixinEntityArmourStand")
        .setPhase(Phase.LATE)
        .addRequiredMod(Compat.EFR)),
    EMT(new MixinBuilder().addCommonMixins("deconfigintegration.emt.MixinItemElectricBootsTraveller")
        .setPhase(Phase.LATE)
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
