package me.server.craftblocker;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public class CraftBlocker extends JavaPlugin {

    @Override
    public void onEnable() {
        saveDefaultConfig();
        Bukkit.getPluginManager().registerEvents(new CraftListener(this), this);
        getLogger().info("CraftBlocker enabled");
    }
}