package dev.firestar.expbottle.managers;

import dev.firestar.expbottle.Expbottle;
import dev.firestar.expbottle.utils.Color;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;

public class ConfigManager {
    private final Expbottle plugin;
    private FileConfiguration config;
    public boolean cooldown;
    public Long cooldownInMillies;
    public boolean formattedBottles;
    public boolean normalSoundEffect;
    public String soundEffectNormalType;
    public boolean rareSoundEffect;
    public String soundEffectRareType;
    public boolean particleEffect;
    public String particleEffectType;
    public long rareBottleMinimumExp;
    public boolean disableAnvilOnBottles;
    public char format;
    public String bottleName;
    public boolean ownerBottle;
    public String ownerBottleLore;
    public int Min_Exp;
    public int Min_Lvl;
    public int Max_Lvl;
    public String usingBottleMessage;
    public String anvilDisabledMessage;
    public String invalidUsageMessage;
    public String commandNotFoundMessage;
    public String LessExpMessage;
    public String BetweenMessage;
    public String notEnoughExpMessage;
    public String notEnoughLvlMessage;
    public String ADMIN_PERMISSION;
    public String FORCE_PERMISSION;

    public ConfigManager(Expbottle expbottle) {
        this.plugin = expbottle;
        this.loadConfig();
        this.cooldown = this.getConfigBoolean("settings.cooldown", true);
        this.cooldownInMillies = this.getConfigLong("settings.cooldownInMillies", 100L);
        this.formattedBottles = this.getConfigBoolean("settings.formattedBottles", true);
        this.normalSoundEffect = this.getConfigBoolean("settings.normalSoundEffect", true);
        this.soundEffectNormalType = this.getConfigString("settings.soundEffectNormalType", "ENTITY_PLAYER_LEVELUP");
        this.rareSoundEffect = this.getConfigBoolean("settings.rareSoundEffect", true);
        this.soundEffectRareType = this.getConfigString("settings.soundEffectRareType", "UI_TOAST_CHALLENGE_COMPLETE");
        this.particleEffect = this.getConfigBoolean("settings.particleEffect", true);
        this.particleEffectType = this.getConfigString("settings.particleEffectType", "HAPPY_VILLAGER");
        this.rareBottleMinimumExp = this.getConfigLong("settings.rareBottleMinimumExp", 242845L);
        this.disableAnvilOnBottles = this.getConfigBoolean("settings.disableAnvilOnBottles", true);
        this.format = this.getConfigChar("settings.format", ',');
        this.bottleName = this.getConfigString("settings.bottleName", "&5Experience bottle").trim();
        this.ownerBottle = this.getConfigBoolean("settings.ownerBottle", true);
        this.ownerBottleLore = Color.format(this.getConfigString("settings.ownerBottleLore", "&7Made by %player%"));
        this.Min_Exp = this.getConfigInt("settings.Min_Exp", 10);
        this.Min_Lvl = this.getConfigInt("settings.Min_Lvl", 2);
        this.Max_Lvl = this.getConfigInt("settings.Max_Lvl", 9999);
        this.anvilDisabledMessage = Color.format(this.getConfigString("messages.anvilDisabledMessage", "&cYou cannot enchant this item!"));
        this.usingBottleMessage = Color.format(this.getConfigString("messages.usingBottleMessage", "&aYou have received&e%exp_amount% &aXP from the experience bottle."));
        this.invalidUsageMessage = Color.format(this.getConfigString("messages.invalidUsageMessage", "cInvalid input! Use <number>l, 'all', or a specific XP amount."));
        this.commandNotFoundMessage = Color.format(this.getConfigString("messages.commandNotFoundMessage", "&cCommand not found!"));
        this.LessExpMessage = Color.format(this.getConfigString("messages.LessExpMessage", "&cYou can't make bottles with less than &e%exp_amount% XP!"));
        this.BetweenMessage = Color.format(this.getConfigString("messages.BetweenMessage", "&cLevel must be between &e%min_lvl% &cand &e%max_lvl%!"));
        this.notEnoughExpMessage = Color.format(this.getConfigString("messages.notEnoughExpMessage", "&cYou don't have enough XP to make this bottle!"));
        this.notEnoughLvlMessage = Color.format(this.getConfigString("messages.notEnoughLvlMessage", "&cYou don't have enough levels to make this bottle!"));
        this.ADMIN_PERMISSION = this.getConfigString("permissions.ADMIN_PERMISSION", "Expbottle.Admin");
        this.FORCE_PERMISSION = this.getConfigString("permissions.FORCE_PERMISSION", "ExpBottle.Force");
    }

    public void loadConfig() {
        File configFile = new File(this.plugin.getDataFolder(), "config.yml");
        if (!configFile.exists()) {
            configFile.getParentFile().mkdirs();
            this.plugin.saveResource("config.yml", false);
        }

        this.config = YamlConfiguration.loadConfiguration(configFile);
    }

    public String getConfigString(String path, String Default) {
        return this.config.getString(path, Default);
    }

    public int getConfigInt(String path, int Default) {
        return this.config.getInt(path, Default);
    }

    public long getConfigLong(String path, Long Default) {
        return this.config.getLong(path, Default);
    }

    public boolean getConfigBoolean(String path, boolean Default) {
        return this.config.getBoolean(path, Default);
    }

    public char getConfigChar(String path, char Default) {
        Object value = this.config.get(path);
        String strValue;
        return value instanceof String && (strValue = (String)value).length() == 1 ? strValue.charAt(0) : Default;
    }
}

