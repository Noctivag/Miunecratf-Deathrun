package com.deathrun.plugin.commands;

import com.deathrun.plugin.DeathrunPlugin;
import com.deathrun.plugin.models.Arena;
import com.deathrun.plugin.models.Checkpoint;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class CheckpointCommand implements CommandExecutor {
    private final DeathrunPlugin plugin;

    public CheckpointCommand(DeathrunPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(Component.text("Only players can use this command!", NamedTextColor.RED));
            return true;
        }

        if (!player.hasPermission("deathrun.admin")) {
            player.sendMessage(Component.text("You don't have permission to manage checkpoints!", NamedTextColor.RED));
            return true;
        }

        if (args.length < 3) {
            player.sendMessage(Component.text("Usage: /drcheckpoint <arena> add <number>", NamedTextColor.RED));
            return true;
        }

        String arenaName = args[0];
        Arena arena = plugin.getArenaManager().getArena(arenaName);

        if (arena == null) {
            player.sendMessage(Component.text("Arena not found!", NamedTextColor.RED));
            return true;
        }

        if (!args[1].equalsIgnoreCase("add")) {
            player.sendMessage(Component.text("Usage: /drcheckpoint <arena> add <number>", NamedTextColor.RED));
            return true;
        }

        int number;
        try {
            number = Integer.parseInt(args[2]);
        } catch (NumberFormatException e) {
            player.sendMessage(Component.text("Invalid checkpoint number!", NamedTextColor.RED));
            return true;
        }

        Checkpoint checkpoint = new Checkpoint(number, player.getLocation());
        arena.addCheckpoint(checkpoint);

        plugin.getArenaManager().saveArenas();

        player.sendMessage(Component.text("Checkpoint #" + number + " added!", NamedTextColor.GREEN));

        return true;
    }
}
