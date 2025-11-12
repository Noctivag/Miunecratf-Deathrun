package com.deathrun.plugin.commands;

import com.deathrun.plugin.DeathrunPlugin;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class DeleteCommand implements CommandExecutor {
    private final DeathrunPlugin plugin;

    public DeleteCommand(DeathrunPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (!sender.hasPermission("deathrun.admin")) {
            sender.sendMessage(Component.text("You don't have permission to delete arenas!", NamedTextColor.RED));
            return true;
        }

        if (args.length == 0) {
            sender.sendMessage(Component.text("Usage: /drdelete <arena>", NamedTextColor.RED));
            return true;
        }

        String name = args[0];

        if (!plugin.getArenaManager().arenaExists(name)) {
            sender.sendMessage(Component.text("Arena not found!", NamedTextColor.RED));
            return true;
        }

        if (plugin.getArenaManager().deleteArena(name)) {
            sender.sendMessage(Component.text("Arena deleted successfully!", NamedTextColor.GREEN));
        } else {
            sender.sendMessage(Component.text("Failed to delete arena!", NamedTextColor.RED));
        }

        return true;
    }
}
