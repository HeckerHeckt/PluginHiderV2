package de.twin.invisible;

import org.bukkit.Bukkit;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.java.JavaPlugin;

public class InvisibleFoliaCore extends JavaPlugin {

    private final InvisibleListener listener = new InvisibleListener();

    @Override
    public void onEnable() {
        Bukkit.getPluginManager().registerEvents(listener, this);
    }

    @Override
    public void onDisable() {
        HandlerList.unregisterAll(listener);
    }
}