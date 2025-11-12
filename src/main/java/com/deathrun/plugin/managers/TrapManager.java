package com.deathrun.plugin.managers;

import com.deathrun.plugin.DeathrunPlugin;
import com.deathrun.plugin.enums.PlayerRole;
import com.deathrun.plugin.models.DeathrunGame;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class TrapManager {
    private final DeathrunPlugin plugin;
    private final Map<Location, Long> activatedTraps;

    public TrapManager(DeathrunPlugin plugin) {
        this.plugin = plugin;
        this.activatedTraps = new HashMap<>();
    }

    public boolean canActivateTrap(Player player, Block block) {
        DeathrunGame game = plugin.getGameManager().getPlayerGame(player.getUniqueId());

        if (game == null) {
            return false;
        }

        PlayerRole role = game.getPlayerRole(player.getUniqueId());
        if (role != PlayerRole.DEATH) {
            return false;
        }

        Location loc = block.getLocation();
        if (activatedTraps.containsKey(loc)) {
            long lastActivated = activatedTraps.get(loc);
            long cooldown = 5000; // 5 seconds cooldown

            if (System.currentTimeMillis() - lastActivated < cooldown) {
                return false;
            }
        }

        return isTrapBlock(block);
    }

    public void activateTrap(Player player, Block block) {
        if (!canActivateTrap(player, block)) {
            return;
        }

        Location loc = block.getLocation();
        activatedTraps.put(loc, System.currentTimeMillis());

        Material trapType = block.getType();

        switch (trapType) {
            case STONE_BUTTON:
            case OAK_BUTTON:
                activateButtonTrap(block);
                break;
            case STONE_PRESSURE_PLATE:
            case HEAVY_WEIGHTED_PRESSURE_PLATE:
                activatePressurePlateTrap(block);
                break;
            case LEVER:
                activateLeverTrap(block);
                break;
            default:
                break;
        }
    }

    private boolean isTrapBlock(Block block) {
        Material type = block.getType();
        return type == Material.STONE_BUTTON ||
               type == Material.OAK_BUTTON ||
               type == Material.STONE_PRESSURE_PLATE ||
               type == Material.HEAVY_WEIGHTED_PRESSURE_PLATE ||
               type == Material.LEVER;
    }

    private void activateButtonTrap(Block block) {
        // Implement button trap logic
        // Example: spawn TNT, open trapdoors, etc.
    }

    private void activatePressurePlateTrap(Block block) {
        // Implement pressure plate trap logic
    }

    private void activateLeverTrap(Block block) {
        // Implement lever trap logic
    }

    public void clearTraps() {
        activatedTraps.clear();
    }
}
