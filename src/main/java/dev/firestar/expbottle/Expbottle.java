package dev.firestar.expbottle;

import dev.firestar.expbottle.managers.ClassManager;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Collections;

public final class Expbottle extends JavaPlugin {
    private ClassManager classManager;

    public Expbottle() {
    }

    public void onEnable() {
        System.out.println("Made by Firestar!");
        System.out.println("Plugin inschakelen...");
        this.classManager = new ClassManager(this);
        this.classManager.registerManagers();
        this.classManager.registerCommands();
        this.classManager.registerListeners();
        System.out.println("Plugin ingeschakeld!");
    }

    public void onDisable() {
        System.out.println("Plugin uitschakelen...");
        this.classManager.setPlayers(Collections.emptyList());
        System.out.println("Plugin uitgeschakeld!");
    }

    public ClassManager getClassManager() {
        return this.classManager;
    }
}