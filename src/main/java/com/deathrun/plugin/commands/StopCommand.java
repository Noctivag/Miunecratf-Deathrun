package com.deathrun.plugin.commands;

import com.deathrun.plugin.DeathrunPlugin;
import com.deathrun.plugin.models.DeathrunGame;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class StopCommand implements CommandExecutor {
    private final DeathrunPlugin plugin;

    public StopCommand(DeathrunPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(Component.text("Only players can use this command!", NamedTextColor.RED));
            return true;
        }

        if (!player.hasPermission("deathrun.admin")) {
            player.sendMessage(Component.text("You don't have permission to use this command!", NamedTextColor.RED));
            return true;
        }

        DeathrunGame game = plugin.getGameManager().getPlayerGame(player.getUniqueId());

        if (game == null) {
            player.sendMessage(Component.text("You are not in a game!", NamedTextColor.RED));
            return true;
        }

        plugin.getGameManager().stopGame(game);
        player.sendMessage(Component.text("Game stopped!", NamedTextColor.GREEN));

        return true;
    }
}
