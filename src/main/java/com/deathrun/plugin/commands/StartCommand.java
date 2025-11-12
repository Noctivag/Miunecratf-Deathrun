package com.deathrun.plugin.commands;

import com.deathrun.plugin.DeathrunPlugin;
import com.deathrun.plugin.models.Arena;
import com.deathrun.plugin.models.DeathrunGame;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class StartCommand implements CommandExecutor {
    private final DeathrunPlugin plugin;

    public StartCommand(DeathrunPlugin plugin) {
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

        if (args.length == 0) {
            player.sendMessage(Component.text("Usage: /drstart <arena>", NamedTextColor.RED));
            return true;
        }

        Arena arena = plugin.getArenaManager().getArena(args[0]);

        if (arena == null) {
            player.sendMessage(Component.text("Arena not found!", NamedTextColor.RED));
            return true;
        }

        if (!arena.isSetupComplete()) {
            player.sendMessage(Component.text("Arena setup is not complete!", NamedTextColor.RED));
            return true;
        }

        DeathrunGame game = plugin.getGameManager().createGame(arena);
        player.sendMessage(Component.text("Game created! Players can now join with /drjoin " + arena.getName(), NamedTextColor.GREEN));

        return true;
    }
}
