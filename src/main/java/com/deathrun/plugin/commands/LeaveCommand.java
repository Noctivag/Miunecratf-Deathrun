package com.deathrun.plugin.commands;

import com.deathrun.plugin.DeathrunPlugin;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class LeaveCommand implements CommandExecutor {
    private final DeathrunPlugin plugin;

    public LeaveCommand(DeathrunPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(Component.text("Only players can use this command!", NamedTextColor.RED));
            return true;
        }

        if (!plugin.getGameManager().isInGame(player.getUniqueId())) {
            player.sendMessage(Component.text("You are not in a game!", NamedTextColor.RED));
            return true;
        }

        plugin.getGameManager().removePlayerFromGame(player);

        return true;
    }
}
