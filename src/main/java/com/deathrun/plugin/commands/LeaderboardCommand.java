package com.deathrun.plugin.commands;

import com.deathrun.plugin.DeathrunPlugin;
import com.deathrun.plugin.models.PlayerData;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Map;
import java.util.UUID;

public class LeaderboardCommand implements CommandExecutor {
    private final DeathrunPlugin plugin;

    public LeaderboardCommand(DeathrunPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        String category = args.length > 0 ? args[0].toLowerCase() : "wins";

        switch (category) {
            case "wins":
                displayWinsLeaderboard(sender);
                break;
            case "winrate":
                displayWinRateLeaderboard(sender);
                break;
            case "time":
                displayTimeLeaderboard(sender);
                break;
            case "kills":
                displayKillsLeaderboard(sender);
                break;
            default:
                sender.sendMessage(Component.text("Available categories: wins, winrate, time, kills", NamedTextColor.YELLOW));
                break;
        }

        return true;
    }

    private void displayWinsLeaderboard(CommandSender sender) {
        sender.sendMessage(Component.text("========== Top Wins ==========", NamedTextColor.GOLD));
        List<Map.Entry<UUID, PlayerData>> top = plugin.getLeaderboardManager().getTopWins(10);

        int rank = 1;
        for (Map.Entry<UUID, PlayerData> entry : top) {
            String playerName = Bukkit.getOfflinePlayer(entry.getKey()).getName();
            sender.sendMessage(Component.text(
                rank + ". " + playerName + " - " + entry.getValue().getGamesWon() + " wins",
                getRankColor(rank)
            ));
            rank++;
        }
    }

    private void displayWinRateLeaderboard(CommandSender sender) {
        sender.sendMessage(Component.text("========== Top Win Rate ==========", NamedTextColor.GOLD));
        List<Map.Entry<UUID, PlayerData>> top = plugin.getLeaderboardManager().getTopWinRate(10);

        int rank = 1;
        for (Map.Entry<UUID, PlayerData> entry : top) {
            String playerName = Bukkit.getOfflinePlayer(entry.getKey()).getName();
            sender.sendMessage(Component.text(
                rank + ". " + playerName + " - " + String.format("%.2f", entry.getValue().getWinRate()) + "%",
                getRankColor(rank)
            ));
            rank++;
        }
    }

    private void displayTimeLeaderboard(CommandSender sender) {
        sender.sendMessage(Component.text("========== Best Times ==========", NamedTextColor.GOLD));
        List<Map.Entry<UUID, PlayerData>> top = plugin.getLeaderboardManager().getTopBestTime(10);

        int rank = 1;
        for (Map.Entry<UUID, PlayerData> entry : top) {
            String playerName = Bukkit.getOfflinePlayer(entry.getKey()).getName();
            sender.sendMessage(Component.text(
                rank + ". " + playerName + " - " + formatTime(entry.getValue().getBestTime()),
                getRankColor(rank)
            ));
            rank++;
        }
    }

    private void displayKillsLeaderboard(CommandSender sender) {
        sender.sendMessage(Component.text("========== Top Death Kills ==========", NamedTextColor.GOLD));
        List<Map.Entry<UUID, PlayerData>> top = plugin.getLeaderboardManager().getTopDeathKills(10);

        int rank = 1;
        for (Map.Entry<UUID, PlayerData> entry : top) {
            String playerName = Bukkit.getOfflinePlayer(entry.getKey()).getName();
            sender.sendMessage(Component.text(
                rank + ". " + playerName + " - " + entry.getValue().getDeathKills() + " kills",
                getRankColor(rank)
            ));
            rank++;
        }
    }

    private NamedTextColor getRankColor(int rank) {
        return switch (rank) {
            case 1 -> NamedTextColor.GOLD;
            case 2 -> NamedTextColor.GRAY;
            case 3 -> NamedTextColor.DARK_RED;
            default -> NamedTextColor.YELLOW;
        };
    }

    private String formatTime(long millis) {
        long seconds = millis / 1000;
        long minutes = seconds / 60;
        seconds = seconds % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }
}
