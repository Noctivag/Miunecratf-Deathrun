package com.deathrun.plugin.models;

import org.bukkit.Location;

public class Checkpoint {
    private final int number;
    private final Location location;
    private boolean enabled;

    public Checkpoint(int number, Location location) {
        this.number = number;
        this.location = location;
        this.enabled = true;
    }

    public int getNumber() {
        return number;
    }

    public Location getLocation() {
        return location;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }
}
