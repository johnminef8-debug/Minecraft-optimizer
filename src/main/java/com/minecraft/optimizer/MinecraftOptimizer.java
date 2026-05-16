package com.minecraft.optimizer;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import com.minecraft.optimizer.optimizers.*;
import com.minecraft.optimizer.commands.OptimizerCommand;
import com.minecraft.optimizer.listeners.SystemMonitor;

public class MinecraftOptimizer extends JavaPlugin {
    private static MinecraftOptimizer instance;
    
    private ChunkOptimizer chunkOptimizer;
    private EntityOptimizer entityOptimizer;
    private TickOptimizer tickOptimizer;
    private MemoryOptimizer memoryOptimizer;

    @Override
    public void onEnable() {
        instance = this;
        
        getLogger().info("========================================");
        getLogger().info("MinecraftOptimizer v" + getDescription().getVersion() + " Enabled");
        getLogger().info("========================================");
        
        // Save default config
        saveDefaultConfig();
        
        // Initialize optimizers
        initializeOptimizers();
        
        // Register commands
        registerCommands();
        
        // Register listeners
        registerListeners();
        
        getLogger().info("All optimizations activated!");
    }

    @Override
    public void onDisable() {
        getLogger().info("========================================");
        getLogger().info("MinecraftOptimizer Disabled");
        getLogger().info("========================================");
    }

    private void initializeOptimizers() {
        // Initialize with 20 ticks per second (Minecraft standard)
        tickOptimizer = new TickOptimizer(this);
        chunkOptimizer = new ChunkOptimizer(this);
        entityOptimizer = new EntityOptimizer(this);
        memoryOptimizer = new MemoryOptimizer(this);
        
        // Start optimization tasks
        tickOptimizer.startMonitoring();
        chunkOptimizer.startOptimization();
        entityOptimizer.startOptimization();
        memoryOptimizer.startOptimization();
    }

    private void registerCommands() {
        getCommand("optim").setExecutor(new OptimizerCommand(this));
    }

    private void registerListeners() {
        Bukkit.getPluginManager().registerEvents(new SystemMonitor(this), this);
    }

    public static MinecraftOptimizer getInstance() {
        return instance;
    }

    public ChunkOptimizer getChunkOptimizer() {
        return chunkOptimizer;
    }

    public EntityOptimizer getEntityOptimizer() {
        return entityOptimizer;
    }

    public TickOptimizer getTickOptimizer() {
        return tickOptimizer;
    }

    public MemoryOptimizer getMemoryOptimizer() {
        return memoryOptimizer;
    }
}