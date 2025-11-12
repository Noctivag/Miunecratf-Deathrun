package com.deathrun.plugin.managers;

import com.deathrun.plugin.DeathrunPlugin;
import com.deathrun.plugin.enums.GameState;
import com.deathrun.plugin.enums.PlayerRole;
import com.deathrun.plugin.models.Arena;
import com.deathrun.plugin.models.DeathrunGame;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.title.Title;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.time.Duration;
import java.util.*;

public class GameManager {
    private final DeathrunPlugin plugin;
    private final Map<UUID, DeathrunGame> activeGames;
    private final Map<UUID, UUID> playerGameMap;

    public GameManager(DeathrunPlugin plugin) {
        this.plugin = plugin;
        this.activeGames = new HashMap<>();
        this.playerGameMap = new HashMap<>();
    }

    public DeathrunGame createGame(Arena arena) {
        DeathrunGame game = new DeathrunGame(arena);
        activeGames.put(game.getGameId(), game);
        return game;
    }

    public void addPlayerToGame(Player player, DeathrunGame game) {
        if (game.getPlayerCount() >= game.getArena().getMaxPlayers()) {
            player.sendMessage(Component.text("This deathrun is full!", NamedTextColor.RED));
            return;
        }

        PlayerRole role = determineRole(game);
        game.addPlayer(player, role);
        playerGameMap.put(player.getUniqueId(), game.getGameId());

        player.sendMessage(Component.text("You joined the deathrun as a " + role.getDisplayName() + "!", NamedTextColor.GREEN));

        if (game.getState() == GameState.WAITING && game.getPlayerCount() >= plugin.getConfig().getInt("settings.min-players-to-start", 2)) {
            startCountdown(game);
        }
    }

    private PlayerRole determineRole(DeathrunGame game) {
        int totalPlayers = game.getPlayerCount();
        int deathPercentage = plugin.getConfig().getInt("game.death-player-percentage", 20);

        if (game.getDeathPlayer() == null && totalPlayers > 0) {
            int chance = new Random().nextInt(100);
            if (chance < deathPercentage) {
                return PlayerRole.DEATH;
            }
        }
        return PlayerRole.RUNNER;
    }

    public void removePlayerFromGame(Player player) {
        UUID gameId = playerGameMap.remove(player.getUniqueId());
        if (gameId != null) {
            DeathrunGame game = activeGames.get(gameId);
            if (game != null) {
                game.removePlayer(player.getUniqueId());
                player.sendMessage(Component.text("You left the deathrun!", NamedTextColor.YELLOW));

                if (game.getPlayerCount() == 0) {
                    stopGame(game);
                }
            }
        }
    }

    private void startCountdown(DeathrunGame game) {
        game.setState(GameState.STARTING);

        new BukkitRunnable() {
            @Override
            public void run() {
                if (game.getState() != GameState.STARTING) {
                    cancel();
                    return;
                }

                if (game.getCountdown() <= 0) {
                    startGame(game);
                    cancel();
                    return;
                }

                broadcastToGame(game, Component.text("Game starting in " + game.getCountdown() + " seconds...", NamedTextColor.YELLOW));
                game.decrementCountdown();
            }
        }.runTaskTimer(plugin, 0L, 20L);
    }

    public void startGame(DeathrunGame game) {
        game.setState(GameState.ACTIVE);
        game.setStartTime(System.currentTimeMillis());

        broadcastToGame(game, Component.text("The deathrun has started! Good luck!", NamedTextColor.GREEN));

        for (UUID playerId : game.getPlayers().keySet()) {
            Player player = Bukkit.getPlayer(playerId);
            if (player != null) {
                teleportToSpawn(player, game);
                setupPlayer(player, game);
                game.startPlayerTimer(playerId);
            }
        }

        startGameLoop(game);
    }

    private void teleportToSpawn(Player player, DeathrunGame game) {
        PlayerRole role = game.getPlayerRole(player.getUniqueId());
        if (role == PlayerRole.RUNNER && game.getArena().getRunnerSpawn() != null) {
            player.teleport(game.getArena().getRunnerSpawn());
        } else if (role == PlayerRole.DEATH && game.getArena().getDeathSpawn() != null) {
            player.teleport(game.getArena().getDeathSpawn());
        }
    }

    private void setupPlayer(Player player, DeathrunGame game) {
        player.setHealth(20);
        player.setFoodLevel(20);
        player.getInventory().clear();
        player.setGameMode(GameMode.ADVENTURE);

        PlayerRole role = game.getPlayerRole(player.getUniqueId());

        Title title = Title.title(
            Component.text("You are a " + role.getDisplayName(), role == PlayerRole.DEATH ? NamedTextColor.RED : NamedTextColor.GREEN),
            Component.text(role.getDescription(), NamedTextColor.GRAY),
            Title.Times.times(Duration.ofMillis(500), Duration.ofSeconds(3), Duration.ofMillis(500))
        );
        player.showTitle(title);
    }

    private void startGameLoop(DeathrunGame game) {
        new BukkitRunnable() {
            @Override
            public void run() {
                if (game.getState() != GameState.ACTIVE) {
                    cancel();
                    return;
                }

                checkWinConditions(game);
            }
        }.runTaskTimer(plugin, 0L, 20L);
    }

    private void checkWinConditions(DeathrunGame game) {
        List<UUID> runners = game.getRunners();

        if (runners.isEmpty()) {
            endGame(game, false);
        }
    }

    public void playerReachedEnd(Player player, DeathrunGame game) {
        if (game.getPlayerRole(player.getUniqueId()) != PlayerRole.RUNNER) {
            return;
        }

        long completionTime = game.getPlayerTime(player.getUniqueId());

        Title winTitle = Title.title(
            Component.text("YOU WON!", NamedTextColor.GOLD),
            Component.text("Completion time: " + formatTime(completionTime), NamedTextColor.YELLOW),
            Title.Times.times(Duration.ofMillis(500), Duration.ofSeconds(3), Duration.ofMillis(500))
        );
        player.showTitle(winTitle);

        plugin.getStatsManager().recordWin(player, completionTime);
        endGame(game, true);
    }

    public void endGame(DeathrunGame game, boolean runnersWon) {
        game.setState(GameState.ENDING);

        Component message = runnersWon ?
            Component.text("Runners win!", NamedTextColor.GREEN) :
            Component.text("Death player wins!", NamedTextColor.RED);

        broadcastToGame(game, message);

        for (UUID playerId : game.getPlayers().keySet()) {
            Player player = Bukkit.getPlayer(playerId);
            if (player != null) {
                plugin.getStatsManager().recordGame(player, runnersWon);
            }
        }

        new BukkitRunnable() {
            @Override
            public void run() {
                stopGame(game);
            }
        }.runTaskLater(plugin, 100L);
    }

    public void stopGame(DeathrunGame game) {
        game.setState(GameState.FINISHED);

        for (UUID playerId : new ArrayList<>(game.getPlayers().keySet())) {
            Player player = Bukkit.getPlayer(playerId);
            if (player != null) {
                playerGameMap.remove(playerId);
                player.sendMessage(Component.text("The deathrun has ended!", NamedTextColor.YELLOW));
            }
        }

        activeGames.remove(game.getGameId());
    }

    public void stopAllGames() {
        for (DeathrunGame game : new ArrayList<>(activeGames.values())) {
            stopGame(game);
        }
    }

    private void broadcastToGame(DeathrunGame game, Component message) {
        for (UUID playerId : game.getPlayers().keySet()) {
            Player player = Bukkit.getPlayer(playerId);
            if (player != null) {
                player.sendMessage(message);
            }
        }
    }

    private String formatTime(long millis) {
        long seconds = millis / 1000;
        long minutes = seconds / 60;
        seconds = seconds % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }

    public DeathrunGame getPlayerGame(UUID playerId) {
        UUID gameId = playerGameMap.get(playerId);
        return gameId != null ? activeGames.get(gameId) : null;
    }

    public DeathrunGame getGame(UUID gameId) {
        return activeGames.get(gameId);
    }

    public boolean isInGame(UUID playerId) {
        return playerGameMap.containsKey(playerId);
    }

    public Collection<DeathrunGame> getActiveGames() {
        return activeGames.values();
    }
}
