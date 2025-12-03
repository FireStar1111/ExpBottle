package dev.firestar.expbottle.commands;

import dev.firestar.expbottle.Expbottle;
import dev.firestar.expbottle.managers.ClassManager;
import dev.firestar.expbottle.managers.ConfigManager;
import dev.firestar.expbottle.managers.ExperienceManager;
import dev.firestar.expbottle.utils.Color;
import dev.firestar.expbottle.utils.CreateBottle;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class ExpBottleCommand implements CommandExecutor, TabCompleter {
    private final Expbottle expbottle;
    private final ExperienceManager experienceManager;
    private final ClassManager classManager;
    private final ConfigManager configManager;
    private final String ADMIN_PERMISSION;
    private final String FORCE_PERMISSION;
    private final int MIN_XP;
    private final int MIN_LEVEL;
    private final int MAX_LEVEL;

    public ExpBottleCommand(Expbottle expbottle) {
        this.expbottle = expbottle;
        this.classManager = expbottle.getClassManager();
        this.experienceManager = this.classManager.getExperienceManager();
        this.configManager = this.classManager.getConfigManager();
        this.ADMIN_PERMISSION = this.configManager.ADMIN_PERMISSION;
        this.FORCE_PERMISSION = this.configManager.FORCE_PERMISSION;
        this.MIN_XP = this.configManager.Min_Exp;
        this.MIN_LEVEL = this.configManager.Min_Lvl;
        this.MAX_LEVEL = this.configManager.Max_Lvl;
    }

    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(this.configManager.commandNotFoundMessage);
            return true;
        } else if (args.length > 0 && args[0].equalsIgnoreCase("reload")) {
            if (!sender.hasPermission(this.ADMIN_PERMISSION)) {
                sender.sendMessage(this.configManager.commandNotFoundMessage);
                return true;
            } else {
                this.configManager.loadConfig();
                sender.sendMessage(Color.format("&aSuccessful reloaded!"));
                return true;
            }
        } else {
            Player player = (Player)sender;
            int totalExp = this.experienceManager.getTotalExperience(player);
            boolean force = args.length > 1 && args[1].equalsIgnoreCase("force");
            if (args.length < 1) {
                player.sendMessage(this.configManager.invalidUsageMessage);
                return true;
            } else {
                try {
                    int exp = this.parseExpArgument(args[0], player, totalExp, force);
                    if (exp < 0) {
                        return true;
                    }

                    ItemStack bottle = CreateBottle.create(exp, player, this.configManager, this.experienceManager);
                    player.getInventory().addItem(new ItemStack[]{bottle});
                    if (!force || !player.hasPermission(this.ADMIN_PERMISSION) || !player.hasPermission(this.FORCE_PERMISSION)) {
                        this.experienceManager.setTotalExperience(player, totalExp - exp);
                    }
                } catch (NumberFormatException var11) {
                    player.sendMessage(this.configManager.invalidUsageMessage);
                }

                return true;
            }
        }
    }

    private int parseExpArgument(String arg, Player player, int totalExp, boolean force) {
        if (arg.equalsIgnoreCase("all")) {
            return !this.validateXp(totalExp, player, force) ? -1 : totalExp;
        } else if (arg.toLowerCase().contains("l")) {
            int level = Integer.parseInt(arg.toLowerCase().replace("l", ""));
            return !this.validateLevel(level, player, force) ? -1 : this.experienceManager.getExperienceForLevel(level);
        } else {
            int exp = Integer.parseInt(arg);
            return !this.validateXp(exp, player, force) ? -1 : exp;
        }
    }

    private boolean validateXp(int xp, Player player, boolean force) {
        if (xp >= this.MIN_XP || force && player.hasPermission(this.ADMIN_PERMISSION)) {
            if (this.experienceManager.getTotalExperience(player) >= xp || force && player.hasPermission(this.ADMIN_PERMISSION)) {
                return true;
            } else {
                player.sendMessage(this.configManager.notEnoughExpMessage);
                return false;
            }
        } else {
            player.sendMessage(this.configManager.LessExpMessage.replace("%exp_amount%", String.valueOf(this.MIN_XP)));
            return false;
        }
    }

    private boolean validateLevel(int level, Player player, boolean force) {
        if (level >= this.MIN_LEVEL && level <= this.MAX_LEVEL || force && player.hasPermission(this.ADMIN_PERMISSION)) {
            if (player.getLevel() >= level || force && player.hasPermission(this.ADMIN_PERMISSION)) {
                return true;
            } else {
                player.sendMessage(this.configManager.notEnoughLvlMessage);
                return false;
            }
        } else {
            player.sendMessage(this.configManager.BetweenMessage.replace("%min_lvl%", String.valueOf(this.MIN_LEVEL)).replace("%max_lvl%", String.valueOf(this.MAX_LEVEL)));
            return false;
        }
    }

    public List<String> onTabComplete(CommandSender sender, Command command, String label, String[] args) {
        ArrayList<String> cmd = new ArrayList();
        if (sender.hasPermission(this.ADMIN_PERMISSION)) {
            cmd.add("reload");
        }

        return cmd;
    }
}
