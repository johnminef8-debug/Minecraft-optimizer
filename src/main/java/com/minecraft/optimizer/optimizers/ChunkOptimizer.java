package com.minecraft.optimizer.optimizers;

import org.bukkit.Bukkit;
import org.bukkit.Chunk;
import org.bukkit.World;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitTask;

public class ChunkOptimizer {
    private final JavaPlugin plugin;
    private BukkitTask optimizationTask;
    private int chunksUnloaded = 0;
    private static final long CHUNK_UNLOAD_INTERVAL = 30; // ticks = 1.5 seconds

    public ChunkOptimizer(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    public void startOptimization() {
        optimizationTask = Bukkit.getScheduler().runTaskTimerAsynchronously(
            plugin,
            this::optimizeChunks,
            CHUNK_UNLOAD_INTERVAL,
            CHUNK_UNLOAD_INTERVAL
        );
        plugin.getLogger().info("[ChunkOptimizer] Started - Unloading empty chunks every 1.5 seconds");
    }

    private void optimizeChunks() {
        for (World world : Bukkit.getWorlds()) {
            Chunk[] chunks = world.getLoadedChunks();
            for (Chunk chunk : chunks) {
                if (isChunkEmpty(chunk)) {
                    chunk.unload();
                    chunksUnloaded++;
                }
            }
        }
    }

    private boolean isChunkEmpty(Chunk chunk) {
        return chunk.getEntities().length == 0;
    }

    public void stopOptimization() {
        if (optimizationTask != null) {
            optimizationTask.cancel();
        }
    }

    public int getChunksUnloaded() {
        return chunksUnloaded;
    }

    public void resetStats() {
        chunksUnloaded = 0;
    }
}