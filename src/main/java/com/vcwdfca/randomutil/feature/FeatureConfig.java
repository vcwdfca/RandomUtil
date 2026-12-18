package com.vcwdfca.randomutil.feature;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import net.minecraftforge.common.config.Configuration;

public final class FeatureConfig {

    private final Configuration configuration;
    private final String category;
    private final boolean enabled;

    FeatureConfig(Configuration configuration, String category) {
        this.configuration = configuration;
        this.category = category.toLowerCase(Locale.ENGLISH);
        this.enabled = configuration
            .getBoolean("enabled", this.category, true, "Enable all features in the " + this.category + " group.");
    }

    public boolean enabled() {
        return enabled;
    }

    public boolean getBoolean(String name, boolean defaultValue, String comment) {
        return configuration.getBoolean(name, category, defaultValue, comment);
    }

    public int getInt(String name, int defaultValue, int minValue, int maxValue, String comment) {
        return configuration.getInt(name, category, defaultValue, minValue, maxValue, comment);
    }

    public String getString(String name, String defaultValue, String comment) {
        return configuration.getString(name, category, defaultValue, comment);
    }

    void finish() {
        List<String> order = new ArrayList<>();
        order.add("enabled");
        for (String name : configuration.getCategory(category)
            .getValues()
            .keySet()) {
            if (!"enabled".equals(name)) {
                order.add(name);
            }
        }
        configuration.setCategoryPropertyOrder(category, order);
    }
}
