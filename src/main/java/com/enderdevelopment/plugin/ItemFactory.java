package com.enderdevelopment.plugin;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.List;

/**
 * Builds the SpearMace kit: an unbreakable mace and spear whose
 * custom model data depends on the current tier.
 */
public final class ItemFactory {

    public static final String TYPE_MACE = "spearmace_mace";
    public static final String TYPE_SPEAR = "spearmace_spear";

    private final NamespacedKey typeKey;
    private final ConfigManager config;

    public ItemFactory(Main plugin, ConfigManager config) {
        this.typeKey = new NamespacedKey(plugin, "spearmace_type");
        this.config = config;
    }

    /** Builds one kit item, or null if the material is invalid. */
    public ItemStack build(String type, int tier) {
        Material material;
        String name;
        if (TYPE_MACE.equals(type)) {
            material = Material.MACE;
            name = "Mace";
        } else if (TYPE_SPEAR.equals(type)) {
            material = Material.TRIDENT;
            name = "Spear";
        } else {
            return null;
        }

        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();
        if (meta == null) {
            return null;
        }

        int modelData = config.getModelData(type, tier);
        meta.setCustomModelData(modelData);

        meta.displayName(Component.text(name)
                .color(NamedTextColor.GOLD)
                .decoration(TextDecoration.ITALIC, false));

        meta.lore(List.of(
                Component.text("Tier " + tier)
                        .color(NamedTextColor.YELLOW)
                        .decoration(TextDecoration.ITALIC, false),
                Component.text("SpearMace SMP kit item")
                        .color(NamedTextColor.GRAY)
                        .decoration(TextDecoration.ITALIC, false)));

        meta.setUnbreakable(true);

        meta.getPersistentDataContainer().set(typeKey, PersistentDataType.STRING, type);

        item.setItemMeta(meta);
        return item;
    }

    /** Builds the full kit for the given tier. */
    public List<ItemStack> buildKit(int tier) {
        ItemStack mace = build(TYPE_MACE, tier);
        ItemStack spear = build(TYPE_SPEAR, tier);
        if (mace == null || spear == null) {
            return List.of();
        }
        return List.of(mace, spear);
    }

    /** Returns true when the item is one of our kit items of the given type. */
    public boolean isKitItem(ItemStack item, String type) {
        if (item == null || item.getType() == Material.AIR || !item.hasItemMeta()) {
            return false;
        }
        ItemMeta meta = item.getItemMeta();
        if (meta == null) {
            return false;
        }
        String stored = meta.getPersistentDataContainer().get(typeKey, PersistentDataType.STRING);
        return stored != null && stored.equals(type);
    }

    /** Rebuilds the item at the new tier if it is a kit item, else returns the input. */
    public ItemStack upgrade(ItemStack item, int newTier) {
        if (isKitItem(item, TYPE_MACE)) {
            return build(TYPE_MACE, newTier);
        }
        if (isKitItem(item, TYPE_SPEAR)) {
            return build(TYPE_SPEAR, newTier);
        }
        return item;
    }
}
