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

public class CreateCommand implements CommandExecutor {
    private final DeathrunPlugin plugin;

    public CreateCommand(DeathrunPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(Component.text("Only players can use this command!", NamedTextColor.RED));
            return true;
        }

        if (!player.hasPermission("deathrun.create")) {
            player.sendMessage(Component.text("You don't have permission to create arenas!", NamedTextColor.RED));
            return true;
        }

        if (args.length < 2) {
            player.sendMessage(Component.text("Usage: /drcreate <name> <type>", NamedTextColor.RED));
            player.sendMessage(Component.text("Available types: CLASSIC, SPEED, PARKOUR, MAZE, OBSTACLE, LAVA, ICE, WATER, ELYTRA, MIXED, NETHER, END", NamedTextColor.YELLOW));
            return true;
        }

        String name = args[0];

        if (plugin.getArenaManager().arenaExists(name)) {
            player.sendMessage(Component.text("An arena with this name already exists!", NamedTextColor.RED));
            return true;
        }

        DeathrunType type;
        try {
            type = DeathrunType.valueOf(args[1].toUpperCase());
        } catch (IllegalArgumentException e) {
            player.sendMessage(Component.text("Invalid deathrun type!", NamedTextColor.RED));
            player.sendMessage(Component.text("Available types: CLASSIC, SPEED, PARKOUR, MAZE, OBSTACLE, LAVA, ICE, WATER, ELYTRA, MIXED, NETHER, END", NamedTextColor.YELLOW));
            return true;
        }

        Arena arena = plugin.getArenaManager().createArena(name, type);

        if (arena == null) {
            player.sendMessage(Component.text("Failed to create arena!", NamedTextColor.RED));
            return true;
        }

        player.sendMessage(Component.text("Arena created successfully!", NamedTextColor.GREEN));
        player.sendMessage(Component.text("Next steps:", NamedTextColor.YELLOW));
        player.sendMessage(Component.text("1. Set runner spawn: /drsetspawn runner", NamedTextColor.GRAY));
        player.sendMessage(Component.text("2. Set death spawn: /drsetspawn death", NamedTextColor.GRAY));
        player.sendMessage(Component.text("3. Add checkpoints: /drcheckpoint add <number>", NamedTextColor.GRAY));

        return true;
    }
}
