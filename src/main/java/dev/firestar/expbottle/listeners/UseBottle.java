package dev.firestar.expbottle.listeners;

import dev.firestar.expbottle.Expbottle;
import dev.firestar.expbottle.managers.ClassManager;
import dev.firestar.expbottle.managers.ConfigManager;
import dev.firestar.expbottle.managers.ExperienceManager;
import org.bukkit.*;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

public class UseBottle implements Listener {
    private final Expbottle expbottle;
    private final ClassManager classManager;
    private final ExperienceManager experienceManager;
    private final ConfigManager configManager;

    public UseBottle(Expbottle expbottle) {
        this.expbottle = expbottle;
        this.classManager = expbottle.getClassManager();
        this.experienceManager = this.classManager.getExperienceManager();
        this.configManager = this.classManager.getConfigManager();
    }

    @EventHandler
    public void onInteract(PlayerInteractEvent event) {
        Player player = event.getPlayer();
        ItemStack item = event.getItem();
        if (item != null && item.hasItemMeta() && item.getItemMeta().hasDisplayName()) {
            ItemMeta meta = item.getItemMeta();
            NamespacedKey key = new NamespacedKey("expbottle", "xp_amount");
            PersistentDataContainer container = meta.getPersistentDataContainer();
            if (container.has(key, PersistentDataType.INTEGER) && (event.getAction().equals(Action.RIGHT_CLICK_AIR) || event.getAction().equals(Action.RIGHT_CLICK_BLOCK))) {
                event.setCancelled(true);
                if (this.configManager.cooldown) {
                    if (this.classManager.getCooldownManager().oncooldown(player, this.configManager.cooldownInMillies)) {
                        return;
                    }

                    this.classManager.getCooldownManager().cooldowns.put(player, System.currentTimeMillis());
                }

                int exp = (Integer)container.get(key, PersistentDataType.INTEGER);
                int amount = item.getAmount();
                int slot = player.getInventory().getHeldItemSlot();
                if (amount == 1) {
                    player.getInventory().setItem(slot, (ItemStack)null);
                } else {
                    item.setAmount(amount - 1);
                    player.getInventory().setItem(slot, item);
                }

                player.getInventory().getHeldItemSlot();
                player.giveExp(exp);
                Location bottleLocation = player.getLocation();
                player.setRotation(bottleLocation.getYaw(), bottleLocation.getPitch());
                if ((long)exp >= this.configManager.rareBottleMinimumExp) {
                    if (this.configManager.rareSoundEffect) {
                        player.getWorld().playSound(player.getLocation(), Sound.valueOf(this.configManager.soundEffectRareType), 1.0F, 1.0F);
                    }
                } else if (this.configManager.normalSoundEffect) {
                    player.getWorld().playSound(player.getLocation(), Sound.valueOf(this.configManager.soundEffectNormalType), 1.0F, 1.0F);
                }

                if (this.configManager.particleEffect) {
                    player.getWorld().spawnParticle(Particle.valueOf(this.configManager.particleEffectType), player.getLocation().add((double)0.0F, (double)1.0F, (double)0.0F), 10);
                }

                String formattedExp = this.experienceManager.formatExp(exp, this.configManager);
                player.sendMessage(this.configManager.usingBottleMessage.replace("%exp_amount%", formattedExp));
            }
        }

    }
}
