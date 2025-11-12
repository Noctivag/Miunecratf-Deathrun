package com.deathrun.plugin.managers;

import com.deathrun.plugin.DeathrunPlugin;
import com.deathrun.plugin.enums.DeathrunType;
import com.deathrun.plugin.models.Arena;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.*;

public class ArenaManager {
    private final DeathrunPlugin plugin;
    private final Map<String, Arena> arenas;
    private final File arenasFile;

    public ArenaManager(DeathrunPlugin plugin) {
        this.plugin = plugin;
        this.arenas = new HashMap<>();
        this.arenasFile = new File(plugin.getDataFolder(), "arenas.yml");
        loadArenas();
    }

    public Arena createArena(String name, DeathrunType type) {
        if (arenas.containsKey(name.toLowerCase())) {
            return null;
        }

        Arena arena = new Arena(name, type);
        arenas.put(name.toLowerCase(), arena);
        saveArenas();
        return arena;
    }

    public boolean deleteArena(String name) {
        Arena arena = arenas.remove(name.toLowerCase());
        if (arena != null) {
            saveArenas();
            return true;
        }
        return false;
    }

    public Arena getArena(String name) {
        return arenas.get(name.toLowerCase());
    }

    public Collection<Arena> getAllArenas() {
        return arenas.values();
    }

    public List<Arena> getArenasByType(DeathrunType type) {
        List<Arena> result = new ArrayList<>();
        for (Arena arena : arenas.values()) {
            if (arena.getType() == type) {
                result.add(arena);
            }
        }
        return result;
    }

    public boolean arenaExists(String name) {
        return arenas.containsKey(name.toLowerCase());
    }

    private void loadArenas() {
        if (!arenasFile.exists()) {
            return;
        }

        FileConfiguration config = YamlConfiguration.loadConfiguration(arenasFile);
        // Load arena data from config
        // This is a simplified version - full implementation would serialize/deserialize all arena data
        plugin.getLogger().info("Loaded " + arenas.size() + " arenas");
    }

    public void saveArenas() {
        try {
            FileConfiguration config = new YamlConfiguration();
            // Save arena data to config
            // This is a simplified version - full implementation would serialize all arena data
            config.save(arenasFile);
        } catch (IOException e) {
            plugin.getLogger().severe("Failed to save arenas: " + e.getMessage());
        }
    }
}
