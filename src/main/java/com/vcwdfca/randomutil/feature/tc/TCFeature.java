package com.vcwdfca.randomutil.feature.tc;

import com.vcwdfca.randomutil.command.SubCommands;
import com.vcwdfca.randomutil.feature.Feature;
import com.vcwdfca.randomutil.feature.FeatureConfig;
import com.vcwdfca.randomutil.feature.FeatureDef;
import com.vcwdfca.randomutil.network.QueryClient;

@FeatureDef
public final class TCFeature implements Feature {

    public static boolean enableQuery = true;

    public static boolean allowQueryOthers = true;

    public static boolean allowOfflineQuery = false;

    public static boolean requireOpForOffline = true;

    @Override
    public String id() {
        return "thaum";
    }

    @Override
    public void loadConfig(FeatureConfig config) {
        enableQuery = config.getBoolean(
            "enableQuery",
            enableQuery,
            "Allow clients to ask this server which Thaumcraft research a player is missing.");
        allowQueryOthers = config
            .getBoolean("allowQueryOthers", allowQueryOthers, "Allow querying a player other than yourself.");
        allowOfflineQuery = config.getBoolean(
            "allowOfflineQuery",
            allowOfflineQuery,
            "Allow querying offline players by reading their .thaum file from the save.");
        requireOpForOffline = config.getBoolean(
            "requireOpForOffline",
            requireOpForOffline,
            "Only permission level 2 or higher may query offline players.");
    }

    @Override
    public void init() {
        SubCommands.register(TCResearchCommand.INSTANCE);
    }

    @Override
    public void clientInit() {
        QueryClient.register();
    }
}
