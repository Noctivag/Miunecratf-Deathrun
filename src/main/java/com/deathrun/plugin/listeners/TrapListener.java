package com.deathrun.plugin.listeners;

import com.deathrun.plugin.DeathrunPlugin;
import com.deathrun.plugin.enums.PlayerRole;
import com.deathrun.plugin.models.DeathrunGame;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;

public class TrapListener implements Listener {
    private final DeathrunPlugin plugin;

    public TrapListener(DeathrunPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerInteract(PlayerInteractEvent event) {
        Player player = event.getPlayer();
        DeathrunGame game = plugin.getGameManager().getPlayerGame(player.getUniqueId());

        if (game == null) {
            return;
        }

        PlayerRole role = game.getPlayerRole(player.getUniqueId());

        if (role != PlayerRole.DEATH) {
            return;
        }

        if (event.getAction() != Action.RIGHT_CLICK_BLOCK && event.getAction() != Action.LEFT_CLICK_BLOCK) {
            return;
        }

        Block block = event.getClickedBlock();

        if (block == null) {
            return;
        }

        if (isTrapBlock(block)) {
            if (plugin.getTrapManager().canActivateTrap(player, block)) {
                plugin.getTrapManager().activateTrap(player, block);
                player.sendMessage(Component.text("Trap activated!", NamedTextColor.RED));
            } else {
                player.sendMessage(Component.text("This trap is on cooldown!", NamedTextColor.YELLOW));
            }
        }
    }

    private boolean isTrapBlock(Block block) {
        Material type = block.getType();
        return type == Material.STONE_BUTTON ||
               type == Material.OAK_BUTTON ||
               type == Material.STONE_PRESSURE_PLATE ||
               type == Material.HEAVY_WEIGHTED_PRESSURE_PLATE ||
               type == Material.LEVER;
    }
}
