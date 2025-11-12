package com.deathrun.plugin.commands;

import com.deathrun.plugin.DeathrunPlugin;
import com.deathrun.plugin.models.PlayerData;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class StatsCommand implements CommandExecutor {
    private final DeathrunPlugin plugin;

    public StatsCommand(DeathrunPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        OfflinePlayer target;

        if (args.length == 0) {
            if (!(sender instanceof Player)) {
                sender.sendMessage(Component.text("Please specify a player!", NamedTextColor.RED));
                return true;
            }
            target = (Player) sender;
        } else {
            target = Bukkit.getOfflinePlayer(args[0]);
            if (!target.hasPlayedBefore() && !target.isOnline()) {
                sender.sendMessage(Component.text("Player not found!", NamedTextColor.RED));
                return true;
            }
        }

        PlayerData data = plugin.getStatsManager().getStats(target.getUniqueId());

        sender.sendMessage(Component.text("========== Statistics for " + target.getName() + " ==========", NamedTextColor.GOLD));
        sender.sendMessage(Component.text("Games Played: " + data.getGamesPlayed(), NamedTextColor.YELLOW));
        sender.sendMessage(Component.text("Games Won: " + data.getGamesWon(), NamedTextColor.GREEN));
        sender.sendMessage(Component.text("Games Lost: " + data.getGamesLost(), NamedTextColor.RED));
        sender.sendMessage(Component.text("Win Rate: " + String.format("%.2f", data.getWinRate()) + "%", NamedTextColor.AQUA));
        sender.sendMessage(Component.text("Checkpoints Reached: " + data.getCheckpointsReached(), NamedTextColor.YELLOW));
        sender.sendMessage(Component.text("Death Kills: " + data.getDeathKills(), NamedTextColor.RED));

        if (data.getBestTime() != Long.MAX_VALUE) {
            sender.sendMessage(Component.text("Best Time: " + formatTime(data.getBestTime()), NamedTextColor.GOLD));
        }

        return true;
    }

    private String formatTime(long millis) {
        long seconds = millis / 1000;
        long minutes = seconds / 60;
        seconds = seconds % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }
}
