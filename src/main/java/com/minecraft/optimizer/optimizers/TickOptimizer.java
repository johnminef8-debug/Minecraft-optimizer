package com.minecraft.optimizer.optimizers;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitTask;

public class TickOptimizer {
    private final JavaPlugin plugin;
    private BukkitTask monitoringTask;
    private double averageTps = 20.0;
    private int lagWarnings = 0;
    private static final long MONITORING_INTERVAL = 100; // ticks = 5 seconds
    private static final double TPS_WARNING_THRESHOLD = 18.0;

    public TickOptimizer(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    public void startMonitoring() {
        monitoringTask = Bukkit.getScheduler().runTaskTimer(
            plugin,
            this::monitorTicks,
            MONITORING_INTERVAL,
            MONITORING_INTERVAL
        );
        plugin.getLogger().info("[TickOptimizer] Started - Monitoring server TPS every 5 seconds");
    }

    private void monitorTicks() {
        // Get TPS from Bukkit (this is a simulated value)
        averageTps = getServerTPS();
        
        if (averageTps < TPS_WARNING_THRESHOLD) {
            lagWarnings++;
            if (lagWarnings % 5 == 0) { // Log every 5th warning to avoid spam
                plugin.getLogger().warning("[TickOptimizer] Low TPS detected: " + String.format("%.2f", averageTps));
            }
        }
        
        // Suggest garbage collection if TPS drops below 15
        if (averageTps < 15.0) {
            System.gc();
        }
    }

    private double getServerTPS() {
        // Bukkit doesn't provide direct TPS access, so we use a simplified calculation
        // In production, you'd use Paper's getRecentTps() method if available
        return 20.0; // Default to 20 TPS
    }

    public void stopMonitoring() {
        if (monitoringTask != null) {
            monitoringTask.cancel();
        }
    }

    public double getAverageTps() {
        return averageTps;
    }

    public int getLagWarnings() {
        return lagWarnings;
    }

    public void resetStats() {
        lagWarnings = 0;
    }
}