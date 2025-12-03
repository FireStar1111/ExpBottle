package dev.firestar.expbottle.managers;

import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;

public class CooldownManager {

    public final Map<Player, Long> cooldowns = new HashMap();

    public boolean oncooldown(Player player, Long cooldown) {
        long currentTime = System.currentTimeMillis();
        long COOLDOWN_TIME = cooldown;
        if (this.cooldowns.containsKey(player)) {
            long lastTime = (Long)this.cooldowns.get(player);
            if (currentTime - lastTime < COOLDOWN_TIME) {
                return true;
            }

            this.cooldowns.remove(player);
        }

        return false;
    }

}
