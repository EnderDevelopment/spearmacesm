package com.enderdevelopment.plugin;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/**
 * Handles /spearmace start.
 */
public final class CommandHandler implements CommandExecutor {

    private final Main plugin;
    private final ConfigManager config;
    private final PlayerManager players;
    private final ItemFactory items;

    public CommandHandler(Main plugin, ConfigManager config, PlayerManager players, ItemFactory items) {
        this.plugin = plugin;
        this.config = config;
        this.players = players;
        this.items = items;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 0 || !args[0].equalsIgnoreCase("start")) {
            sender.sendMessage(net.kyori.adventure.text.Component.text(
                    "Usage: /spearmace start", net.kyori.adventure.text.format.NamedTextColor.RED));
            return true;
        }

        if (plugin.isGameRunning()) {
            sender.sendMessage(net.kyori.adventure.text.Component.text(
                    "SpearMace SMP is already running!", net.kyori.adventure.text.format.NamedTextColor.YELLOW));
            return true;
        }

        String starterName = sender instanceof Player player ? player.getName() : "Console";

        plugin.startGame();
        // Track every online player and hand out the starting kit.
        for (Player player : Bukkit.getOnlinePlayers()) {
            players.add(player, config.getDefaultTier());
            for (org.bukkit.inventory.ItemStack item : items.buildKit(config.getDefaultTier())) {
                player.getInventory().addItem(item);
            }
            player.updateInventory();
        }

        // Coloured broadcast to every player.
        Bukkit.getServer().sendMessage(Messages.format(config.getBroadcastPrefix(), null)
                .append(Messages.format(config.getBroadcastMessage(), starterName)));
        return true;
    }
}
