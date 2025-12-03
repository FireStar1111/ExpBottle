package dev.firestar.expbottle.managers;

import dev.firestar.expbottle.Expbottle;
import dev.firestar.expbottle.commands.ExpBottleCommand;
import dev.firestar.expbottle.listeners.AnvilUse;
import dev.firestar.expbottle.listeners.UseBottle;
import lombok.Getter;
import lombok.Setter;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;

public class ClassManager {

    private final Expbottle expbottle;
    @Getter
    private ExperienceManager experienceManager;
    @Getter
    private ConfigManager configManager;
    @Setter
    @Getter
    private List<Player> players = new ArrayList();
    @Getter
    private CooldownManager cooldownManager;

    public ClassManager(Expbottle expbottle) {
        this.expbottle = expbottle;
    }

    public void registerCommands() {
        this.expbottle.getCommand("expbottle").setExecutor(new ExpBottleCommand(this.expbottle));
    }

    public void registerListeners() {
        this.expbottle.getServer().getPluginManager().registerEvents(new UseBottle(this.expbottle), this.expbottle);
        this.expbottle.getServer().getPluginManager().registerEvents(new AnvilUse(this.expbottle), this.expbottle);
    }

    public void registerManagers() {
        this.experienceManager = new ExperienceManager(this.expbottle);
        this.configManager = new ConfigManager(this.expbottle);
        this.cooldownManager = new CooldownManager();
    }

}
