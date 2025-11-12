package com.deathrun.plugin.listeners;

import com.deathrun.plugin.DeathrunPlugin;
import com.deathrun.plugin.enums.GameState;
import com.deathrun.plugin.enums.PlayerRole;
import com.deathrun.plugin.models.DeathrunGame;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.scheduler.BukkitRunnable;

public class PlayerListener implements Listener {
    private final DeathrunPlugin plugin;

    public PlayerListener(DeathrunPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        Player player = event.getPlayer();
        if (plugin.getGameManager().isInGame(player.getUniqueId())) {
            plugin.getGameManager().removePlayerFromGame(player);
        }
    }

    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent event) {
        Player player = event.getEntity();
        DeathrunGame game = plugin.getGameManager().getPlayerGame(player.getUniqueId());

        if (game == null) {
            return;
        }

        event.setCancelled(true);

        PlayerRole role = game.getPlayerRole(player.getUniqueId());

        if (role == PlayerRole.RUNNER) {
            handleRunnerDeath(player, game, event);
        } else if (role == PlayerRole.DEATH) {
            handleDeathPlayerDeath(player, game);
        }
    }

    private void handleRunnerDeath(Player player, DeathrunGame game, PlayerDeathEvent event) {
        if (game.getState() != GameState.ACTIVE) {
            return;
        }

        Player killer = player.getKiller();
        EntityDamageEvent.DamageCause cause = player.getLastDamageCause() != null ?
            player.getLastDamageCause().getCause() : EntityDamageEvent.DamageCause.CUSTOM;

        player.sendMessage(Component.text("You died! Respawning at last checkpoint...", NamedTextColor.RED));

        // Check if death player gets a kill
        if (shouldCountAsDeathKill(cause) && game.getDeathPlayer() != null) {
            Player deathPlayer = plugin.getServer().getPlayer(game.getDeathPlayer());
            if (deathPlayer != null) {
                plugin.getStatsManager().recordDeathKill(deathPlayer);
                deathPlayer.sendMessage(Component.text("You eliminated " + player.getName() + "!", NamedTextColor.GREEN));
            }
        }

        // Respawn at checkpoint after delay
        new BukkitRunnable() {
            @Override
            public void run() {
                player.setHealth(20);
                player.setFoodLevel(20);
                player.setFireTicks(0);
                plugin.getCheckpointManager().respawnAtCheckpoint(player);
            }
        }.runTaskLater(plugin, plugin.getConfig().getInt("game.respawn-delay-seconds", 3) * 20L);
    }

    private void handleDeathPlayerDeath(Player player, DeathrunGame game) {
        player.sendMessage(Component.text("Death players cannot die!", NamedTextColor.YELLOW));
        player.setHealth(20);
        player.setFoodLevel(20);
        player.setFireTicks(0);

        if (game.getArena().getDeathSpawn() != null) {
            player.teleport(game.getArena().getDeathSpawn());
        }
    }

    private boolean shouldCountAsDeathKill(EntityDamageEvent.DamageCause cause) {
        return cause == EntityDamageEvent.DamageCause.LAVA ||
               cause == EntityDamageEvent.DamageCause.FIRE ||
               cause == EntityDamageEvent.DamageCause.FIRE_TICK ||
               cause == EntityDamageEvent.DamageCause.FALL ||
               cause == EntityDamageEvent.DamageCause.SUFFOCATION ||
               cause == EntityDamageEvent.DamageCause.DROWNING ||
               cause == EntityDamageEvent.DamageCause.BLOCK_EXPLOSION ||
               cause == EntityDamageEvent.DamageCause.ENTITY_EXPLOSION;
    }

    @EventHandler
    public void onPlayerRespawn(PlayerRespawnEvent event) {
        Player player = event.getPlayer();
        DeathrunGame game = plugin.getGameManager().getPlayerGame(player.getUniqueId());

        if (game != null) {
            event.setRespawnLocation(plugin.getCheckpointManager().getLastCheckpoint(player));
        }
    }

    @EventHandler
    public void onPlayerDamage(EntityDamageEvent event) {
        if (!(event.getEntity() instanceof Player player)) {
            return;
        }

        DeathrunGame game = plugin.getGameManager().getPlayerGame(player.getUniqueId());

        if (game == null) {
            return;
        }

        PlayerRole role = game.getPlayerRole(player.getUniqueId());

        // Death players take no damage
        if (role == PlayerRole.DEATH) {
            event.setCancelled(true);
        }

        // Spectators take no damage
        if (role == PlayerRole.SPECTATOR) {
            event.setCancelled(true);
        }
    }
}
