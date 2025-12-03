package dev.firestar.expbottle.managers;

import dev.firestar.expbottle.Expbottle;
import dev.firestar.expbottle.utils.Number;
import org.bukkit.entity.Player;

public class ExperienceManager {
    private final Expbottle expbottle;

    public ExperienceManager(Expbottle expbottle) {
        this.expbottle = expbottle;
    }

    public int getTotalExperience(Player player) {
        int level = player.getLevel();
        int expInBar = (int)(player.getExp() * (float)player.getExpToLevel());
        return this.getExpToLevel(level) + expInBar;
    }

    public void setTotalExperience(Player player, int totalExp) {
        player.setExp(0.0F);
        player.setLevel(0);
        player.setTotalExperience(0);

        int level;
        for(level = 0; this.getExpToLevel(level + 1) <= totalExp; ++level) {
        }

        player.setLevel(level);
        int expInBar = totalExp - this.getExpToLevel(level);
        if (expInBar < 0) {
            expInBar = 0;
        }

        player.setExp((float)expInBar / (float)player.getExpToLevel());
    }

    public int getExpToLevel(int level) {
        if (level <= 16) {
            return level * level + 6 * level;
        } else {
            return level <= 31 ? (int)((double)2.5F * (double)level * (double)level - (double)40.5F * (double)level + (double)360.0F) : (int)((double)4.5F * (double)level * (double)level - (double)162.5F * (double)level + (double)2220.0F);
        }
    }

    public int getExperienceForLevel(int level) {
        return this.getExpToLevel(level);
    }

    public String formatExp(int exp, ConfigManager configManager) {
        String formattedExp = configManager.formattedBottles ? (configManager.format == ',' ? dev.firestar.expbottle.utils.Number.formatWithThousandSeparatorUs(exp) : (configManager.format == '.' ? dev.firestar.expbottle.utils.Number.formatWithThousandSeparatorUs(exp) : Number.formatWithThousandSeparatorUs(exp))) : String.valueOf(exp);
        return formattedExp;
    }
}
