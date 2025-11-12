package com.deathrun.plugin.listeners;

import com.deathrun.plugin.DeathrunPlugin;
import com.deathrun.plugin.enums.GameState;
import com.deathrun.plugin.models.Arena;
import com.deathrun.plugin.models.Checkpoint;
import com.deathrun.plugin.models.DeathrunGame;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;

public class GameListener implements Listener {
    private final DeathrunPlugin plugin;

    public GameListener(DeathrunPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerMove(PlayerMoveEvent event) {
        Player player = event.getPlayer();
        DeathrunGame game = plugin.getGameManager().getPlayerGame(player.getUniqueId());

        if (game == null || game.getState() != GameState.ACTIVE) {
            return;
        }

        Location playerLoc = player.getLocation();

        // Check for checkpoint triggers
        checkCheckpoints(player, game, playerLoc);

        // Check for end point
        checkEndPoint(player, game, playerLoc);
    }

    private void checkCheckpoints(Player player, DeathrunGame game, Location playerLoc) {
        Arena arena = game.getArena();

        for (Checkpoint checkpoint : arena.getCheckpoints()) {
            if (!checkpoint.isEnabled()) {
                continue;
            }

            Location checkpointLoc = checkpoint.getLocation();

            if (isNear(playerLoc, checkpointLoc, 2.0)) {
                int currentCheckpoint = game.getPlayerCheckpoint(player.getUniqueId());

                if (checkpoint.getNumber() > currentCheckpoint) {
                    plugin.getCheckpointManager().handleCheckpoint(player, checkpoint.getNumber());
                }
            }
        }
    }

    private void checkEndPoint(Player player, DeathrunGame game, Location playerLoc) {
        Arena arena = game.getArena();

        if (arena.getEndPoint() == null) {
            return;
        }

        if (isNear(playerLoc, arena.getEndPoint(), 2.0)) {
            plugin.getGameManager().playerReachedEnd(player, game);
        }
    }

    private boolean isNear(Location loc1, Location loc2, double distance) {
        if (!loc1.getWorld().equals(loc2.getWorld())) {
            return false;
        }

        return loc1.distance(loc2) <= distance;
    }
}
