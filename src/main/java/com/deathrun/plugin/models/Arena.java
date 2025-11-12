package com.deathrun.plugin.models;

import com.deathrun.plugin.enums.DeathrunType;
import org.bukkit.Location;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Arena {
    private final String name;
    private final UUID id;
    private DeathrunType type;
    private Location runnerSpawn;
    private Location deathSpawn;
    private Location spectatorSpawn;
    private Location endPoint;
    private List<Checkpoint> checkpoints;
    private List<Location> trapLocations;
    private int maxPlayers;
    private boolean enabled;

    public Arena(String name, DeathrunType type) {
        this.name = name;
        this.id = UUID.randomUUID();
        this.type = type;
        this.checkpoints = new ArrayList<>();
        this.trapLocations = new ArrayList<>();
        this.maxPlayers = 20;
        this.enabled = true;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public UUID getId() {
        return id;
    }

    public DeathrunType getType() {
        return type;
    }

    public void setType(DeathrunType type) {
        this.type = type;
    }

    public Location getRunnerSpawn() {
        return runnerSpawn;
    }

    public void setRunnerSpawn(Location runnerSpawn) {
        this.runnerSpawn = runnerSpawn;
    }

    public Location getDeathSpawn() {
        return deathSpawn;
    }

    public void setDeathSpawn(Location deathSpawn) {
        this.deathSpawn = deathSpawn;
    }

    public Location getSpectatorSpawn() {
        return spectatorSpawn;
    }

    public void setSpectatorSpawn(Location spectatorSpawn) {
        this.spectatorSpawn = spectatorSpawn;
    }

    public Location getEndPoint() {
        return endPoint;
    }

    public void setEndPoint(Location endPoint) {
        this.endPoint = endPoint;
    }

    public List<Checkpoint> getCheckpoints() {
        return checkpoints;
    }

    public void addCheckpoint(Checkpoint checkpoint) {
        this.checkpoints.add(checkpoint);
    }

    public List<Location> getTrapLocations() {
        return trapLocations;
    }

    public void addTrapLocation(Location location) {
        this.trapLocations.add(location);
    }

    public int getMaxPlayers() {
        return maxPlayers;
    }

    public void setMaxPlayers(int maxPlayers) {
        this.maxPlayers = maxPlayers;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public boolean isSetupComplete() {
        return runnerSpawn != null && deathSpawn != null && endPoint != null;
    }
}
