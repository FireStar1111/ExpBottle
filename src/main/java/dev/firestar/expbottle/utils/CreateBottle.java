package dev.firestar.expbottle.utils;

import dev.firestar.expbottle.managers.ConfigManager;
import dev.firestar.expbottle.managers.ExperienceManager;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.Arrays;

public class CreateBottle {

    public static ItemStack create(int exp, Player player, ConfigManager configManager, ExperienceManager experienceManager) {
        ItemStack bottle = new ItemStack(Material.EXPERIENCE_BOTTLE);
        ItemMeta meta = bottle.getItemMeta();
        String formattedExp = experienceManager.formatExp(exp, configManager);
        if ((long)exp >= configManager.rareBottleMinimumExp) {
            meta.setDisplayName(Color.format(configManager.bottleName + " " + formattedExp));
        } else {
            meta.setDisplayName(Color.format(configManager.bottleName + " " + formattedExp));
        }

        if (configManager.ownerBottle) {
            meta.setLore(Arrays.asList(Color.format(configManager.ownerBottleLore.replace("%player%", player.getName()))));
        }

        NamespacedKey key = new NamespacedKey("expbottle", "xp_amount");
        meta.getPersistentDataContainer().set(key, PersistentDataType.INTEGER, exp);
        bottle.setItemMeta(meta);
        return bottle;
    }
}