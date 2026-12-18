package com.vcwdfca.randomutil.coremod;

import org.jetbrains.annotations.NotNull;

import com.gtnewhorizon.gtnhmixins.builders.ITargetMod;
import com.gtnewhorizon.gtnhmixins.builders.TargetModBuilder;

import cpw.mods.fml.common.Loader;

public enum Compat implements ITargetMod {

    DE("DraconicEvolution"),
    EFR("etfuturum"),
    BuildCraft("BuildCraft|Builders"),
    MagicBees("MagicBees"),
    Thaumcraft("Thaumcraft"),
    Thaumic_Boots("thaumicboots"),
    EMT("EMT");

    private final TargetModBuilder builder;
    private final String modid;

    Compat(String modid) {
        this.builder = new TargetModBuilder().setModId(modid);
        this.modid = modid;
    }

    @Override
    @NotNull
    public TargetModBuilder getBuilder() {
        return this.builder;
    }

    public boolean isLoaded() {
        return Loader.isModLoaded(modid);
    }
}
