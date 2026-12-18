package com.vcwdfca.randomutil.feature.bc;

import com.vcwdfca.randomutil.feature.Feature;
import com.vcwdfca.randomutil.feature.FeatureConfig;
import com.vcwdfca.randomutil.feature.FeatureDef;

@FeatureDef
public class BCFeature implements Feature {

    private static final boolean DEFAULT_DISABLE_FILLER_PARTICLES = true;

    public static boolean disableFillerParticles = DEFAULT_DISABLE_FILLER_PARTICLES;

    @Override
    public String id() {
        return "bc";
    }

    @Override
    public void loadConfig(FeatureConfig config) {
        boolean disable = config.getBoolean(
            "disableFillerParticles",
            DEFAULT_DISABLE_FILLER_PARTICLES,
            "Disable the red build-tool items launched by the filler while it is working.");
        disableFillerParticles = config.enabled() && disable;
    }
}
