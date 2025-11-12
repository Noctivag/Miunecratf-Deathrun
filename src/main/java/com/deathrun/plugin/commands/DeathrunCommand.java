package com.deathrun.plugin.commands;

import com.deathrun.plugin.DeathrunPlugin;
import com.deathrun.plugin.enums.DeathrunType;
import com.deathrun.plugin.models.Arena;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class DeathrunCommand implements CommandExecutor {
    private final DeathrunPlugin plugin;

    public DeathrunCommand(DeathrunPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (args.length == 0) {
            sendHelp(sender);
            return true;
        }

        switch (args[0].toLowerCase()) {
            case "help":
                sendHelp(sender);
                break;
            case "list":
                listArenas(sender);
                break;
            case "types":
                listTypes(sender);
                break;
            case "info":
                if (args.length < 2) {
                    sender.sendMessage(Component.text("Usage: /deathrun info <arena>", NamedTextColor.RED));
                    return true;
                }
                showArenaInfo(sender, args[1]);
                break;
            default:
                sender.sendMessage(Component.text("Unknown subcommand. Use /deathrun help", NamedTextColor.RED));
                break;
        }

        return true;
    }

    private void sendHelp(CommandSender sender) {
        sender.sendMessage(Component.text("========== Deathrun Commands ==========", NamedTextColor.GOLD));
        sender.sendMessage(Component.text("/deathrun help - Show this help menu", NamedTextColor.YELLOW));
        sender.sendMessage(Component.text("/deathrun list - List all arenas", NamedTextColor.YELLOW));
        sender.sendMessage(Component.text("/deathrun types - Show all deathrun types", NamedTextColor.YELLOW));
        sender.sendMessage(Component.text("/deathrun info <arena> - Show arena info", NamedTextColor.YELLOW));
        sender.sendMessage(Component.text("/drjoin <arena> - Join a deathrun", NamedTextColor.YELLOW));
        sender.sendMessage(Component.text("/drleave - Leave current deathrun", NamedTextColor.YELLOW));
        sender.sendMessage(Component.text("/drstats [player] - View statistics", NamedTextColor.YELLOW));
        sender.sendMessage(Component.text("/drleaderboard - View leaderboards", NamedTextColor.YELLOW));

        if (sender.hasPermission("deathrun.admin")) {
            sender.sendMessage(Component.text("\n=== Admin Commands ===", NamedTextColor.RED));
            sender.sendMessage(Component.text("/drcreate <name> <type> - Create arena", NamedTextColor.YELLOW));
            sender.sendMessage(Component.text("/drdelete <name> - Delete arena", NamedTextColor.YELLOW));
            sender.sendMessage(Component.text("/drstart <arena> - Start a game", NamedTextColor.YELLOW));
            sender.sendMessage(Component.text("/drstop - Stop current game", NamedTextColor.YELLOW));
            sender.sendMessage(Component.text("/drsetspawn <runner|death> - Set spawn", NamedTextColor.YELLOW));
            sender.sendMessage(Component.text("/drcheckpoint add <number> - Add checkpoint", NamedTextColor.YELLOW));
        }
    }

    private void listArenas(CommandSender sender) {
        var arenas = plugin.getArenaManager().getAllArenas();

        if (arenas.isEmpty()) {
            sender.sendMessage(Component.text("No arenas available!", NamedTextColor.RED));
            return;
        }

        sender.sendMessage(Component.text("Available Arenas:", NamedTextColor.GOLD));
        for (Arena arena : arenas) {
            Component status = arena.isSetupComplete() ?
                Component.text("✓", NamedTextColor.GREEN) :
                Component.text("✗", NamedTextColor.RED);

            sender.sendMessage(Component.text()
                .append(status)
                .append(Component.text(" " + arena.getName() + " - ", NamedTextColor.YELLOW))
                .append(Component.text(arena.getType().getDisplayName(), arena.getType().getDifficulty().getColor()))
                .build());
        }
    }

    private void listTypes(CommandSender sender) {
        sender.sendMessage(Component.text("========== Deathrun Types ==========", NamedTextColor.GOLD));

        for (DeathrunType type : DeathrunType.values()) {
            sender.sendMessage(Component.text()
                .append(Component.text(type.getDisplayName() + " ", type.getDifficulty().getColor()))
                .append(Component.text("(" + type.getDifficulty().getDisplayName() + ")", NamedTextColor.GRAY))
                .build());
            sender.sendMessage(Component.text("  " + type.getDescription(), NamedTextColor.GRAY));
        }
    }

    private void showArenaInfo(CommandSender sender, String arenaName) {
        Arena arena = plugin.getArenaManager().getArena(arenaName);

        if (arena == null) {
            sender.sendMessage(Component.text("Arena not found!", NamedTextColor.RED));
            return;
        }

        sender.sendMessage(Component.text("========== Arena Info ==========", NamedTextColor.GOLD));
        sender.sendMessage(Component.text("Name: " + arena.getName(), NamedTextColor.YELLOW));
        sender.sendMessage(Component.text("Type: " + arena.getType().getDisplayName(), NamedTextColor.YELLOW));
        sender.sendMessage(Component.text("Difficulty: " + arena.getType().getDifficulty().getDisplayName(), arena.getType().getDifficulty().getColor()));
        sender.sendMessage(Component.text("Max Players: " + arena.getMaxPlayers(), NamedTextColor.YELLOW));
        sender.sendMessage(Component.text("Checkpoints: " + arena.getCheckpoints().size(), NamedTextColor.YELLOW));
        sender.sendMessage(Component.text("Setup Complete: " + (arena.isSetupComplete() ? "Yes" : "No"), arena.isSetupComplete() ? NamedTextColor.GREEN : NamedTextColor.RED));
    }
}
