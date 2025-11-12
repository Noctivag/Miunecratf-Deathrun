package com.deathrun.plugin.models;

import java.util.UUID;

public class PlayerData {
    private final UUID playerId;
    private int gamesPlayed;
    private int gamesWon;
    private int gamesLost;
    private int checkpointsReached;
    private long totalPlayTime;
    private long bestTime;
    private int deathKills;

    public PlayerData(UUID playerId) {
        this.playerId = playerId;
        this.gamesPlayed = 0;
        this.gamesWon = 0;
        this.gamesLost = 0;
        this.checkpointsReached = 0;
        this.totalPlayTime = 0;
        this.bestTime = Long.MAX_VALUE;
        this.deathKills = 0;
    }

    // Getters
    public UUID getPlayerId() {
        return playerId;
    }

    public int getGamesPlayed() {
        return gamesPlayed;
    }

    public int getGamesWon() {
        return gamesWon;
    }

    public int getGamesLost() {
        return gamesLost;
    }

    public int getCheckpointsReached() {
        return checkpointsReached;
    }

    public long getTotalPlayTime() {
        return totalPlayTime;
    }

    public long getBestTime() {
        return bestTime;
    }

    public int getDeathKills() {
        return deathKills;
    }

    public double getWinRate() {
        if (gamesPlayed == 0) return 0.0;
        return (double) gamesWon / gamesPlayed * 100;
    }

    // Setters
    public void incrementGamesPlayed() {
        this.gamesPlayed++;
    }

    public void incrementGamesWon() {
        this.gamesWon++;
    }

    public void incrementGamesLost() {
        this.gamesLost++;
    }

    public void incrementCheckpoints() {
        this.checkpointsReached++;
    }

    public void addPlayTime(long time) {
        this.totalPlayTime += time;
    }

    public void updateBestTime(long time) {
        if (time < this.bestTime) {
            this.bestTime = time;
        }
    }

    public void incrementDeathKills() {
        this.deathKills++;
    }
}
