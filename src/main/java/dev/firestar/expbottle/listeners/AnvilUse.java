package dev.firestar.expbottle.listeners;

import dev.firestar.expbottle.Expbottle;
import dev.firestar.expbottle.managers.ClassManager;
import dev.firestar.expbottle.managers.ConfigManager;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.PrepareAnvilEvent;
import org.bukkit.inventory.AnvilInventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
public class AnvilUse implements Listener {
    private final Expbottle expbottle;
    private final ClassManager classManager;
    private final ConfigManager configManager;

    public AnvilUse(Expbottle expbottle) {
        this.expbottle = expbottle;
        this.classManager = expbottle.getClassManager();
        this.configManager = this.classManager.getConfigManager();
    }

    @EventHandler
    private void onPrepareAnvil(PrepareAnvilEvent e) {
        if (this.configManager.disableAnvilOnBottles) {
            AnvilInventory inv = e.getInventory();
            ItemStack left = inv.getItem(0);
            ItemStack right = inv.getItem(1);
            if (left == null) return;
            ItemMeta meta = left.getItemMeta();
            if (meta != null) {
                NamespacedKey key = new NamespacedKey("expbottle", "xp_amount");
                PersistentDataContainer container = meta.getPersistentDataContainer();
                if (container.has(key, PersistentDataType.INTEGER)){
                    e.setResult(null);
                }
            }
        }
    }
}