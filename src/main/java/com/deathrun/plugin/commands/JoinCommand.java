package com.deathrun.plugin.commands;

import com.deathrun.plugin.DeathrunPlugin;
import com.deathrun.plugin.enums.GameState;
import com.deathrun.plugin.models.Arena;
import com.deathrun.plugin.models.DeathrunGame;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class JoinCommand implements CommandExecutor {
    private final DeathrunPlugin plugin;

    public JoinCommand(DeathrunPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(Component.text("Only players can use this command!", NamedTextColor.RED));
            return true;
        }

        if (!player.hasPermission("deathrun.play")) {
            player.sendMessage(Component.text("You don't have permission to play!", NamedTextColor.RED));
            return true;
        }

        if (args.length == 0) {
            player.sendMessage(Component.text("Usage: /drjoin <arena>", NamedTextColor.RED));
            return true;
        }

        if (plugin.getGameManager().isInGame(player.getUniqueId())) {
            player.sendMessage(Component.text("You are already in a game!", NamedTextColor.RED));
            return true;
        }

        Arena arena = plugin.getArenaManager().getArena(args[0]);

        if (arena == null) {
            player.sendMessage(Component.text("Arena not found!", NamedTextColor.RED));
            return true;
        }

        DeathrunGame game = findOrCreateGame(arena);

        if (game == null) {
            player.sendMessage(Component.text("No available game found!", NamedTextColor.RED));
            return true;
        }

        plugin.getGameManager().addPlayerToGame(player, game);

        return true;
    }

    private DeathrunGame findOrCreateGame(Arena arena) {
        // Find an existing game that's waiting or starting
        for (DeathrunGame game : plugin.getGameManager().getActiveGames()) {
            if (game.getArena().equals(arena) &&
                (game.getState() == GameState.WAITING || game.getState() == GameState.STARTING) &&
                game.getPlayerCount() < arena.getMaxPlayers()) {
                return game;
            }
        }

        // Create a new game
        return plugin.getGameManager().createGame(arena);
    }
}
