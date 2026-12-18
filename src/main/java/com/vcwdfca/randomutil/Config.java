package com.vcwdfca.randomutil;

import java.io.File;

import net.minecraftforge.common.config.Configuration;

import com.vcwdfca.randomutil.feature.Features;

public final class Config {

    public static boolean debug;

    private Config() {}

    public static void synchronizeConfiguration(File configFile) {
        Configuration configuration = new Configuration(configFile);

        debug = configuration
            .getBoolean("debug", "general", false, "Print extra diagnostics to the log while the game runs.");

        Features.loadConfig(configuration);

        if (configuration.hasChanged()) {
            configuration.save();
        }
    }
}
