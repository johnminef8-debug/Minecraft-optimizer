package com.minecraft.optimizer.listeners;

import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

public class SystemMonitor implements Listener {
    private final JavaPlugin plugin;

    public SystemMonitor(JavaPlugin plugin) {
        this.plugin = plugin;
    }
    
    // Event listeners can be added here for future enhancements
    // such as monitoring player join/leave events, world load events, etc.
}