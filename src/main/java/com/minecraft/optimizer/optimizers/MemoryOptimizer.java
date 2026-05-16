package com.minecraft.optimizer.optimizers;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitTask;

public class MemoryOptimizer {
    private final JavaPlugin plugin;
    private BukkitTask optimizationTask;
    private long memoryFreed = 0;
    private static final long MEMORY_CHECK_INTERVAL = 200; // ticks = 10 seconds
    private static final long MEMORY_THRESHOLD = 512 * 1024 * 1024; // 512 MB

    public MemoryOptimizer(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    public void startOptimization() {
        optimizationTask = Bukkit.getScheduler().runTaskTimerAsynchronously(
            plugin,
            this::optimizeMemory,
            MEMORY_CHECK_INTERVAL,
            MEMORY_CHECK_INTERVAL
        );
        plugin.getLogger().info("[MemoryOptimizer] Started - Memory management enabled");
    }

    private void optimizeMemory() {
        Runtime runtime = Runtime.getRuntime();
        long freeMemory = runtime.freeMemory();
        long maxMemory = runtime.maxMemory();
        long usedMemory = runtime.totalMemory() - freeMemory;
        
        // Trigger GC if memory usage is above threshold
        if (freeMemory < MEMORY_THRESHOLD) {
            long beforeGC = freeMemory;
            System.gc();
            long afterGC = runtime.freeMemory();
            memoryFreed += (afterGC - beforeGC);
            
            if (plugin.getLogger() != null) {
                plugin.getLogger().info("[MemoryOptimizer] Garbage collection triggered. Memory freed: " + 
                    formatBytes(afterGC - beforeGC));
            }
        }
    }

    public void stopOptimization() {
        if (optimizationTask != null) {
            optimizationTask.cancel();
        }
    }

    public long getMemoryFreed() {
        return memoryFreed;
    }

    public long getTotalMemory() {
        return Runtime.getRuntime().totalMemory();
    }

    public long getFreeMemory() {
        return Runtime.getRuntime().freeMemory();
    }

    public void resetStats() {
        memoryFreed = 0;
    }

    private String formatBytes(long bytes) {
        if (bytes <= 0) return "0 B";
        final String[] units = new String[]{"B", "KB", "MB", "GB"};
        int digitGroups = (int) (Math.log10(bytes) / Math.log10(1024));
        return String.format("%.2f %s", bytes / Math.pow(1024, digitGroups), units[digitGroups]);
    }
}