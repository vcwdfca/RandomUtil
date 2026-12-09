package com.vcwdfca.randomutil.coremod;

import org.jetbrains.annotations.NotNull;

import com.gtnewhorizon.gtnhmixins.builders.ITargetMod;
import com.gtnewhorizon.gtnhmixins.builders.TargetModBuilder;

public enum Compat implements ITargetMod {

    DE("DraconicEvolution"),
    EFR("etfuturum"),
    MagicBees("MagicBees"),
    Thaumic_Boots("thaumicboots"),
    EMT("EMT");

    private final TargetModBuilder builder;

    Compat(String modid) {
        this.builder = new TargetModBuilder().setModId(modid);
    }

    @Override
    @NotNull
    public TargetModBuilder getBuilder() {
        return this.builder;
    }
}
