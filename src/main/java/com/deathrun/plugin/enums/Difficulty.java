package com.deathrun.plugin.enums;

import net.kyori.adventure.text.format.NamedTextColor;

public enum Difficulty {
    EASY("Easy", NamedTextColor.GREEN),
    MEDIUM("Medium", NamedTextColor.YELLOW),
    HARD("Hard", NamedTextColor.GOLD),
    EXTREME("Extreme", NamedTextColor.RED),
    IMPOSSIBLE("Impossible", NamedTextColor.DARK_RED);

    private final String displayName;
    private final NamedTextColor color;

    Difficulty(String displayName, NamedTextColor color) {
        this.displayName = displayName;
        this.color = color;
    }

    public String getDisplayName() {
        return displayName;
    }

    public NamedTextColor getColor() {
        return color;
    }
}
