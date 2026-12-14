package com.enderdevelopment.plugin;

import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * SpearMace SMP plugin entry point.
 */
public final class Main extends JavaPlugin {

    private boolean gameRunning;
    private PlayerManager players;
    private ItemFactory items;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        ConfigManager config = new ConfigManager(getConfig());
        players = new PlayerManager();
        items = new ItemFactory(this, config);

        PluginCommand command = getCommand("spearmace");
        if (command != null) {
            command.setExecutor(new CommandHandler(this, config, players, items));
        }

        BukkitRegistration.register(this, config, players, items);

        getLogger().info("SpearMace SMP enabled. Use /spearmace start to begin the game.");
    }

    @Override
    public void onDisable() {
        if (players != null) {
            players.clear();
        }
        gameRunning = false;
    }

    public boolean isGameRunning() {
        return gameRunning;
    }

    public void startGame() {
        gameRunning = true;
    }

    private static final class BukkitRegistration {
        static void register(Main plugin, ConfigManager config, PlayerManager players, ItemFactory items) {
            plugin.getServer().getPluginManager().registerEvents(
                    new KitListener(plugin, config, players, items), plugin);
        }
    }
}
