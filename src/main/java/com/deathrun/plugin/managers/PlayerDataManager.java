package com.deathrun.plugin.managers;

import com.deathrun.plugin.DeathrunPlugin;
import com.deathrun.plugin.models.PlayerData;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class PlayerDataManager {
    private final DeathrunPlugin plugin;
    private final Map<UUID, PlayerData> playerData;

    public PlayerDataManager(DeathrunPlugin plugin) {
        this.plugin = plugin;
        this.playerData = new HashMap<>();
    }

    public PlayerData getPlayerData(UUID playerId) {
        return playerData.computeIfAbsent(playerId, PlayerData::new);
    }

    public void removePlayerData(UUID playerId) {
        playerData.remove(playerId);
    }

    public Map<UUID, PlayerData> getAllPlayerData() {
        return playerData;
    }

    public void savePlayerData(UUID playerId) {
        // Save to database or file
        // Implementation depends on chosen storage method
    }

    public void loadPlayerData(UUID playerId) {
        // Load from database or file
        // Implementation depends on chosen storage method
    }

    public void saveAll() {
        for (UUID playerId : playerData.keySet()) {
            savePlayerData(playerId);
        }
    }
}
