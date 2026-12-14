package com.enderdevelopment.plugin;

import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Tracks players already in the game and their tier.
 */
public final class PlayerManager {

    private final Map<UUID, Integer> tiers = new HashMap<>();

    /** Marks the player as in-game with the default tier if they are new. */
    public void add(Player player, int defaultTier) {
        tiers.putIfAbsent(player.getUniqueId(), defaultTier);
    }

    public boolean isActive(Player player) {
        return tiers.containsKey(player.getUniqueId());
    }

    public int getTier(Player player) {
        return tiers.getOrDefault(player.getUniqueId(), 1);
    }

    public void setTier(Player player, int tier) {
        tiers.put(player.getUniqueId(), tier);
    }

    public void clear() {
        tiers.clear();
    }
}
