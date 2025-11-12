package com.deathrun.plugin.managers;

import com.deathrun.plugin.DeathrunPlugin;
import com.deathrun.plugin.enums.PlayerRole;
import com.deathrun.plugin.models.Checkpoint;
import com.deathrun.plugin.models.DeathrunGame;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Location;
import org.bukkit.entity.Player;

public class CheckpointManager {
    private final DeathrunPlugin plugin;

    public CheckpointManager(DeathrunPlugin plugin) {
        this.plugin = plugin;
    }

    public void handleCheckpoint(Player player, int checkpointNumber) {
        DeathrunGame game = plugin.getGameManager().getPlayerGame(player.getUniqueId());

        if (game == null || game.getPlayerRole(player.getUniqueId()) != PlayerRole.RUNNER) {
            return;
        }

        int currentCheckpoint = game.getPlayerCheckpoint(player.getUniqueId());

        if (checkpointNumber > currentCheckpoint) {
            game.updateCheckpoint(player.getUniqueId(), checkpointNumber);
            plugin.getStatsManager().recordCheckpoint(player);

            String message = plugin.getConfig().getString("messages.checkpoint-reached", "&aCheckpoint &e#{number} &areached!")
                .replace("{number}", String.valueOf(checkpointNumber));

            player.sendMessage(Component.text(message, NamedTextColor.GREEN));

            int xp = plugin.getConfig().getInt("rewards.checkpoint.experience", 10);
            player.giveExp(xp);
        }
    }

    public Location getLastCheckpoint(Player player) {
        DeathrunGame game = plugin.getGameManager().getPlayerGame(player.getUniqueId());

        if (game == null) {
            return null;
        }

        int checkpointNumber = game.getPlayerCheckpoint(player.getUniqueId());

        if (checkpointNumber == 0) {
            return game.getArena().getRunnerSpawn();
        }

        for (Checkpoint checkpoint : game.getArena().getCheckpoints()) {
            if (checkpoint.getNumber() == checkpointNumber) {
                return checkpoint.getLocation();
            }
        }

        return game.getArena().getRunnerSpawn();
    }

    public void respawnAtCheckpoint(Player player) {
        Location checkpoint = getLastCheckpoint(player);

        if (checkpoint != null) {
            player.teleport(checkpoint);
            player.sendMessage(Component.text("Respawning at last checkpoint...", NamedTextColor.YELLOW));
        }
    }
}
