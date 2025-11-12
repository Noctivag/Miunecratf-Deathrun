package com.deathrun.plugin.enums;

public enum PlayerRole {
    RUNNER("Runner", "Reach the end without dying"),
    DEATH("Death", "Activate traps to eliminate runners"),
    SPECTATOR("Spectator", "Watch the game");

    private final String displayName;
    private final String description;

    PlayerRole(String displayName, String description) {
        this.displayName = displayName;
        this.description = description;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getDescription() {
        return description;
    }
}
