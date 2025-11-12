package com.deathrun.plugin.managers;

import com.deathrun.plugin.DeathrunPlugin;
import com.deathrun.plugin.models.PlayerData;

import java.util.*;
import java.util.stream.Collectors;

public class LeaderboardManager {
    private final DeathrunPlugin plugin;

    public LeaderboardManager(DeathrunPlugin plugin) {
        this.plugin = plugin;
    }

    public List<Map.Entry<UUID, PlayerData>> getTopWins(int limit) {
        return plugin.getPlayerDataManager().getAllPlayerData().entrySet().stream()
            .sorted((e1, e2) -> Integer.compare(e2.getValue().getGamesWon(), e1.getValue().getGamesWon()))
            .limit(limit)
            .collect(Collectors.toList());
    }

    public List<Map.Entry<UUID, PlayerData>> getTopWinRate(int limit) {
        return plugin.getPlayerDataManager().getAllPlayerData().entrySet().stream()
            .filter(e -> e.getValue().getGamesPlayed() >= 5)
            .sorted((e1, e2) -> Double.compare(e2.getValue().getWinRate(), e1.getValue().getWinRate()))
            .limit(limit)
            .collect(Collectors.toList());
    }

    public List<Map.Entry<UUID, PlayerData>> getTopBestTime(int limit) {
        return plugin.getPlayerDataManager().getAllPlayerData().entrySet().stream()
            .filter(e -> e.getValue().getBestTime() != Long.MAX_VALUE)
            .sorted((e1, e2) -> Long.compare(e1.getValue().getBestTime(), e2.getValue().getBestTime()))
            .limit(limit)
            .collect(Collectors.toList());
    }

    public List<Map.Entry<UUID, PlayerData>> getTopDeathKills(int limit) {
        return plugin.getPlayerDataManager().getAllPlayerData().entrySet().stream()
            .sorted((e1, e2) -> Integer.compare(e2.getValue().getDeathKills(), e1.getValue().getDeathKills()))
            .limit(limit)
            .collect(Collectors.toList());
    }

    public int getPlayerRank(UUID playerId, String category) {
        List<Map.Entry<UUID, PlayerData>> leaderboard;

        switch (category.toLowerCase()) {
            case "wins":
                leaderboard = getTopWins(Integer.MAX_VALUE);
                break;
            case "winrate":
                leaderboard = getTopWinRate(Integer.MAX_VALUE);
                break;
            case "time":
                leaderboard = getTopBestTime(Integer.MAX_VALUE);
                break;
            case "kills":
                leaderboard = getTopDeathKills(Integer.MAX_VALUE);
                break;
            default:
                return -1;
        }

        for (int i = 0; i < leaderboard.size(); i++) {
            if (leaderboard.get(i).getKey().equals(playerId)) {
                return i + 1;
            }
        }

        return -1;
    }
}
