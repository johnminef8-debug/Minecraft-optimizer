package com.minecraft.optimizer.optimizers;

import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Item;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitTask;

public class EntityOptimizer {
    private final JavaPlugin plugin;
    private BukkitTask optimizationTask;
    private int entitiesRemoved = 0;
    private static final long ENTITY_CHECK_INTERVAL = 60; // ticks = 3 seconds
    private static final long ITEM_LIFESPAN = 300000; // 5 minutes in ms
    private static final double PLAYER_DISTANCE = 64.0;

    public EntityOptimizer(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    public void startOptimization() {
        optimizationTask = Bukkit.getScheduler().runTaskTimer(
            plugin,
            this::optimizeEntities,
            ENTITY_CHECK_INTERVAL,
            ENTITY_CHECK_INTERVAL
        );
        plugin.getLogger().info("[EntityOptimizer] Started - Removing old items and distant mobs every 3 seconds");
    }

    private void optimizeEntities() {
        for (World world : Bukkit.getWorlds()) {
            for (Entity entity : world.getEntities()) {
                // Remove old items
                if (entity instanceof Item) {
                    Item item = (Item) entity;
                    if (item.getPickupDelay() > 0 && 
                        System.currentTimeMillis() - item.getTicksLived() * 50 > ITEM_LIFESPAN) {
                        item.remove();
                        entitiesRemoved++;
                    }
                }
                
                // Remove distant mobs
                if (entity instanceof LivingEntity && !(entity instanceof Player)) {
                    LivingEntity mob = (LivingEntity) entity;
                    boolean nearPlayer = false;
                    
                    for (Player player : Bukkit.getOnlinePlayers()) {
                        if (mob.getWorld() == player.getWorld() && 
                            mob.getLocation().distance(player.getLocation()) < PLAYER_DISTANCE) {
                            nearPlayer = true;
                            break;
                        }
                    }
                    
                    if (!nearPlayer && mob.getHealth() > 0) {
                        mob.remove();
                        entitiesRemoved++;
                    }
                }
            }
        }
    }

    public void stopOptimization() {
        if (optimizationTask != null) {
            optimizationTask.cancel();
        }
    }

    public int getEntitiesRemoved() {
        return entitiesRemoved;
    }

    public void resetStats() {
        entitiesRemoved = 0;
    }
}