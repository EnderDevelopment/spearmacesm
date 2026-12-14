package com.enderdevelopment.plugin;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * Gives the mace and spear kit when the game is running:
 * on join and on death (respawn).
 */
public final class KitListener implements Listener {

    private final Main plugin;
    private final ConfigManager config;
    private final PlayerManager players;
    private final ItemFactory items;

    public KitListener(Main plugin, ConfigManager config, PlayerManager players, ItemFactory items) {
        this.plugin = plugin;
        this.config = config;
        this.players = players;
        this.items = items;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        if (!plugin.isGameRunning()) {
            return;
        }
        players.add(player, config.getDefaultTier());
        giveKit(player);
        player.sendMessage(Messages.format(config.getJoinMessage(), player.getName()));
    }

    @EventHandler
    public void onDeath(PlayerDeathEvent event) {
        Player player = event.getEntity();
        if (!plugin.isGameRunning() || !players.isActive(player)) {
            return;
        }
        player.sendMessage(Messages.format(config.getDeathMessage(), player.getName()));
        // Kit is delivered on respawn, one tick later.
        plugin.getServer().getScheduler().runTaskLater(plugin,
                () -> giveKit(player), 1L);
    }

    /** Gives the kit, dropping nothing; only adds items that are missing. */
    private void giveKit(Player player) {
        int tier = players.getTier(player);
        List<ItemStack> kit = new ArrayList<>(items.buildKit(tier));
        if (kit.isEmpty()) {
            return;
        }
        // Remove mace/spear duplicates so players don't stack kits.
        for (ItemStack content : player.getInventory().getContents()) {
            kit.removeIf(item -> items.isKitItem(content, ItemFactory.TYPE_MACE)
                    && items.isKitItem(item, ItemFactory.TYPE_MACE)
                    || items.isKitItem(content, ItemFactory.TYPE_SPEAR)
                    && items.isKitItem(item, ItemFactory.TYPE_SPEAR));
        }
        if (kit.isEmpty()) {
            return;
        }
        HashMap<Integer, ItemStack> leftover =
                player.getInventory().addItem(kit.toArray(new ItemStack[0]));
        for (ItemStack drop : leftover.values()) {
            player.getWorld().dropItemNaturally(player.getLocation(), drop);
        }
        player.updateInventory();
    }
}
