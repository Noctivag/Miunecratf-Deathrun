package com.deathrun.plugin.enums;

public enum DeathrunType {
    CLASSIC("Classic Deathrun", "Traditional deathrun with traps", Difficulty.MEDIUM),
    SPEED("Speed Run", "Fast-paced deathrun with speed boosts", Difficulty.HARD),
    PARKOUR("Parkour Deathrun", "Parkour-focused deathrun", Difficulty.MEDIUM),
    MAZE("Deadly Maze", "Navigate through deadly mazes", Difficulty.HARD),
    OBSTACLE("Obstacle Course", "Intense obstacle course", Difficulty.HARD),
    LAVA("Lava Run", "Lava-filled deathrun", Difficulty.EXTREME),
    ICE("Ice Deathrun", "Slippery ice deathrun", Difficulty.MEDIUM),
    WATER("Aquatic Challenge", "Underwater deathrun challenge", Difficulty.HARD),
    ELYTRA("Sky Deathrun", "Flying deathrun with elytra", Difficulty.EXTREME),
    MIXED("Mixed Madness", "Combination of all types", Difficulty.EXTREME),
    NETHER("Nether Nightmare", "Dangerous nether-themed deathrun", Difficulty.EXTREME),
    END("End Dimension", "End-themed deathrun challenges", Difficulty.EXTREME);

    private final String displayName;
    private final String description;
    private final Difficulty difficulty;

    DeathrunType(String displayName, String description, Difficulty difficulty) {
        this.displayName = displayName;
        this.description = description;
        this.difficulty = difficulty;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getDescription() {
        return description;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }
}
