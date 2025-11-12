package com.deathrun.plugin.managers;

import com.deathrun.plugin.DeathrunPlugin;
import com.deathrun.plugin.models.PlayerData;
import org.bukkit.entity.Player;

import java.util.UUID;

public class StatsManager {
    private final DeathrunPlugin plugin;

    public StatsManager(DeathrunPlugin plugin) {
        this.plugin = plugin;
    }

    public void recordGame(Player player, boolean won) {
        PlayerData data = plugin.getPlayerDataManager().getPlayerData(player.getUniqueId());
        data.incrementGamesPlayed();

        if (won) {
            data.incrementGamesWon();
        } else {
            data.incrementGamesLost();
        }
    }

    public void recordWin(Player player, long completionTime) {
        PlayerData data = plugin.getPlayerDataManager().getPlayerData(player.getUniqueId());
        data.incrementGamesWon();
        data.updateBestTime(completionTime);
        data.addPlayTime(completionTime);
    }

    public void recordCheckpoint(Player player) {
        PlayerData data = plugin.getPlayerDataManager().getPlayerData(player.getUniqueId());
        data.incrementCheckpoints();
    }

    public void recordDeathKill(Player player) {
        PlayerData data = plugin.getPlayerDataManager().getPlayerData(player.getUniqueId());
        data.incrementDeathKills();
    }

    public PlayerData getStats(UUID playerId) {
        return plugin.getPlayerDataManager().getPlayerData(playerId);
    }

    public void saveAll() {
        plugin.getPlayerDataManager().saveAll();
    }
}
