package com.deathrun.plugin.models;

import com.deathrun.plugin.enums.GameState;
import com.deathrun.plugin.enums.PlayerRole;
import org.bukkit.entity.Player;

import java.util.*;

public class DeathrunGame {
    private final Arena arena;
    private final UUID gameId;
    private GameState state;
    private final Map<UUID, PlayerRole> players;
    private final Map<UUID, Integer> playerCheckpoints;
    private final Map<UUID, Long> playerTimes;
    private UUID deathPlayer;
    private long startTime;
    private int countdown;

    public DeathrunGame(Arena arena) {
        this.arena = arena;
        this.gameId = UUID.randomUUID();
        this.state = GameState.WAITING;
        this.players = new HashMap<>();
        this.playerCheckpoints = new HashMap<>();
        this.playerTimes = new HashMap<>();
        this.countdown = 10;
    }

    public void addPlayer(Player player, PlayerRole role) {
        players.put(player.getUniqueId(), role);
        playerCheckpoints.put(player.getUniqueId(), 0);

        if (role == PlayerRole.DEATH) {
            deathPlayer = player.getUniqueId();
        }
    }

    public void removePlayer(UUID playerId) {
        players.remove(playerId);
        playerCheckpoints.remove(playerId);
        playerTimes.remove(playerId);

        if (deathPlayer != null && deathPlayer.equals(playerId)) {
            deathPlayer = null;
        }
    }

    public PlayerRole getPlayerRole(UUID playerId) {
        return players.get(playerId);
    }

    public boolean isPlayer(UUID playerId) {
        return players.containsKey(playerId);
    }

    public void updateCheckpoint(UUID playerId, int checkpoint) {
        playerCheckpoints.put(playerId, checkpoint);
    }

    public int getPlayerCheckpoint(UUID playerId) {
        return playerCheckpoints.getOrDefault(playerId, 0);
    }

    public void startPlayerTimer(UUID playerId) {
        playerTimes.put(playerId, System.currentTimeMillis());
    }

    public long getPlayerTime(UUID playerId) {
        if (!playerTimes.containsKey(playerId)) {
            return 0;
        }
        return System.currentTimeMillis() - playerTimes.get(playerId);
    }

    public List<UUID> getRunners() {
        List<UUID> runners = new ArrayList<>();
        for (Map.Entry<UUID, PlayerRole> entry : players.entrySet()) {
            if (entry.getValue() == PlayerRole.RUNNER) {
                runners.add(entry.getKey());
            }
        }
        return runners;
    }

    public List<UUID> getSpectators() {
        List<UUID> spectators = new ArrayList<>();
        for (Map.Entry<UUID, PlayerRole> entry : players.entrySet()) {
            if (entry.getValue() == PlayerRole.SPECTATOR) {
                spectators.add(entry.getKey());
            }
        }
        return spectators;
    }

    // Getters and Setters
    public Arena getArena() {
        return arena;
    }

    public UUID getGameId() {
        return gameId;
    }

    public GameState getState() {
        return state;
    }

    public void setState(GameState state) {
        this.state = state;
    }

    public Map<UUID, PlayerRole> getPlayers() {
        return players;
    }

    public int getPlayerCount() {
        return players.size();
    }

    public UUID getDeathPlayer() {
        return deathPlayer;
    }

    public void setDeathPlayer(UUID deathPlayer) {
        this.deathPlayer = deathPlayer;
        if (deathPlayer != null) {
            players.put(deathPlayer, PlayerRole.DEATH);
        }
    }

    public long getStartTime() {
        return startTime;
    }

    public void setStartTime(long startTime) {
        this.startTime = startTime;
    }

    public int getCountdown() {
        return countdown;
    }

    public void setCountdown(int countdown) {
        this.countdown = countdown;
    }

    public void decrementCountdown() {
        this.countdown--;
    }
}
