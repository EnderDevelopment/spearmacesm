package com.enderdevelopment.plugin;

import org.bukkit.configuration.file.FileConfiguration;

import java.util.HashMap;
import java.util.Map;

/**
 * Loads config.yml values: broadcast messages and tier model data.
 */
public final class ConfigManager {

    private final FileConfiguration config;
    private final Map<String, Map<Integer, Integer>> modelData = new HashMap<>();

    public ConfigManager(FileConfiguration config) {
        this.config = config;
        loadTiers("mace");
        loadTiers("spear");
    }

    private void loadTiers(String type) {
        Map<Integer, Integer> tiers = new HashMap<>();
        var section = config.getConfigurationSection("kit." + type + ".tiers");
        if (section != null) {
            for (String key : section.getKeys(false)) {
                try {
                    tiers.put(Integer.parseInt(key), section.getInt(key));
                } catch (NumberFormatException ignored) {
                    // Skip malformed tier keys.
                }
            }
        }
        modelData.put(type, tiers);
    }

    public int getDefaultTier() {
        return config.getInt("kit.default-tier", 1);
    }

    /** Custom model data for a type at a tier; falls back to nearest lower tier or 1000/2000. */
    public int getModelData(String type, int tier) {
        Map<Integer, Integer> tiers = modelData.getOrDefault(type, Map.of());
        if (tiers.containsKey(tier)) {
            return tiers.get(tier);
        }
        int best = 0;
        int result = "mace".equals(type) ? 1000 : 2000;
        for (Map.Entry<Integer, Integer> entry : tiers.entrySet()) {
            if (entry.getKey() <= tier && entry.getKey() > best) {
                best = entry.getKey();
                result = entry.getValue();
            }
        }
        return result;
    }

    public String getBroadcastMessage() {
        return config.getString("broadcast.message", "SpearMace SMP has started!");
    }

    public String getBroadcastPrefix() {
        return config.getString("broadcast.prefix", "[SpearMace] ");
    }

    public String getJoinMessage() {
        return config.getString("broadcast.join-message", "{player} joined the battle!");
    }

    public String getDeathMessage() {
        return config.getString("broadcast.death-message", "{player} died and received a fresh kit!");
    }
}
