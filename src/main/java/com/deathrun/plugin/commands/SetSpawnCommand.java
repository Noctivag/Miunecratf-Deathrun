package com.deathrun.plugin.commands;

import com.deathrun.plugin.DeathrunPlugin;
import com.deathrun.plugin.models.Arena;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class SetSpawnCommand implements CommandExecutor {
    private final DeathrunPlugin plugin;

    public SetSpawnCommand(DeathrunPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(Component.text("Only players can use this command!", NamedTextColor.RED));
            return true;
        }

        if (!player.hasPermission("deathrun.admin")) {
            player.sendMessage(Component.text("You don't have permission to set spawns!", NamedTextColor.RED));
            return true;
        }

        if (args.length < 2) {
            player.sendMessage(Component.text("Usage: /drsetspawn <arena> <runner|death|spectator|end>", NamedTextColor.RED));
            return true;
        }

        String arenaName = args[0];
        Arena arena = plugin.getArenaManager().getArena(arenaName);

        if (arena == null) {
            player.sendMessage(Component.text("Arena not found!", NamedTextColor.RED));
            return true;
        }

        String type = args[1].toLowerCase();

        switch (type) {
            case "runner":
                arena.setRunnerSpawn(player.getLocation());
                player.sendMessage(Component.text("Runner spawn set!", NamedTextColor.GREEN));
                break;
            case "death":
                arena.setDeathSpawn(player.getLocation());
                player.sendMessage(Component.text("Death spawn set!", NamedTextColor.GREEN));
                break;
            case "spectator":
                arena.setSpectatorSpawn(player.getLocation());
                player.sendMessage(Component.text("Spectator spawn set!", NamedTextColor.GREEN));
                break;
            case "end":
                arena.setEndPoint(player.getLocation());
                player.sendMessage(Component.text("End point set!", NamedTextColor.GREEN));
                break;
            default:
                player.sendMessage(Component.text("Invalid spawn type! Use: runner, death, spectator, or end", NamedTextColor.RED));
                return true;
        }

        plugin.getArenaManager().saveArenas();

        return true;
    }
}
