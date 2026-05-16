package com.minecraft.optimizer.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import com.minecraft.optimizer.MinecraftOptimizer;

public class OptimizerCommand implements CommandExecutor {
    private final MinecraftOptimizer plugin;

    public OptimizerCommand(MinecraftOptimizer plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!sender.hasPermission("optimizer.admin")) {
            sender.sendMessage("\u00a7cYou do not have permission to use this command!");
            return true;
        }

        if (args.length == 0) {
            showStats(sender);
            return true;
        }

        String subcommand = args[0].toLowerCase();
        
        switch (subcommand) {
            case "stats":
                showStats(sender);
                break;
            case "reset":
                resetStats(sender);
                break;
            case "help":
                showHelp(sender);
                break;
            default:
                sender.sendMessage("\u00a7cUnknown subcommand. Use /optim help for commands.");
        }
        return true;
    }

    private void showStats(CommandSender sender) {
        sender.sendMessage("\u00a76========== \u00a7bMinecraftOptimizer Stats \u00a76==========");
        sender.sendMessage("\u00a7e\ud83d\udcca Chunk Stats: \u00a7a" + plugin.getChunkOptimizer().getChunksUnloaded() + " chunks unloaded");
        sender.sendMessage("\u00a7e\ud83d\udcca Entity Stats: \u00a7a" + plugin.getEntityOptimizer().getEntitiesRemoved() + " entities removed");
        sender.sendMessage("\u00a7e\ud83d\udcca Tick Stats: \u00a7a" + String.format("%.2f", plugin.getTickOptimizer().getAverageTps()) + " TPS");
        sender.sendMessage("\u00a7e\ud83d\udcca Lag Warnings: \u00a7a" + plugin.getTickOptimizer().getLagWarnings());
        sender.sendMessage("\u00a7e\ud83d\udcbe Memory Stats:");
        sender.sendMessage("   \u00a7a- Free: " + formatBytes(plugin.getMemoryOptimizer().getFreeMemory()));
        sender.sendMessage("   \u00a7a- Total: " + formatBytes(plugin.getMemoryOptimizer().getTotalMemory()));
        sender.sendMessage("   \u00a7a- Freed: " + formatBytes(plugin.getMemoryOptimizer().getMemoryFreed()));
        sender.sendMessage("\u00a76=====================================");
    }

    private void resetStats(CommandSender sender) {
        plugin.getChunkOptimizer().resetStats();
        plugin.getEntityOptimizer().resetStats();
        plugin.getTickOptimizer().resetStats();
        plugin.getMemoryOptimizer().resetStats();
        sender.sendMessage("\u00a7a\u2713 All statistics have been reset!");
    }

    private void showHelp(CommandSender sender) {
        sender.sendMessage("\u00a76========== \u00a7bMinecraftOptimizer Help \u00a76==========");
        sender.sendMessage("\u00a7e/optim stats \u00a77- Show optimization statistics");
        sender.sendMessage("\u00a7e/optim reset \u00a77- Reset all statistics");
        sender.sendMessage("\u00a7e/optim help \u00a77- Show this help message");
        sender.sendMessage("\u00a76=====================================");
    }

    private String formatBytes(long bytes) {
        if (bytes <= 0) return "0 B";
        final String[] units = new String[]{"B", "KB", "MB", "GB"};
        int digitGroups = (int) (Math.log10(bytes) / Math.log10(1024));
        return String.format("%.2f %s", bytes / Math.pow(1024, digitGroups), units[digitGroups]);
    }
}