package com.deathrun.plugin;

import com.deathrun.plugin.commands.*;
import com.deathrun.plugin.listeners.*;
import com.deathrun.plugin.managers.*;
import org.bukkit.plugin.java.JavaPlugin;

public class DeathrunPlugin extends JavaPlugin {

    private static DeathrunPlugin instance;

    private GameManager gameManager;
    private ArenaManager arenaManager;
    private PlayerDataManager playerDataManager;
    private StatsManager statsManager;
    private LeaderboardManager leaderboardManager;
    private CheckpointManager checkpointManager;
    private TrapManager trapManager;

    @Override
    public void onEnable() {
        instance = this;

        // Save default config
        saveDefaultConfig();

        // Initialize managers
        initializeManagers();

        // Register commands
        registerCommands();

        // Register listeners
        registerListeners();

        getLogger().info("MinecraftDeathrun plugin has been enabled!");
        getLogger().info("Loaded with 10+ deathrun types!");
    }

    @Override
    public void onDisable() {
        // Stop all active games
        if (gameManager != null) {
            gameManager.stopAllGames();
        }

        // Save all data
        if (statsManager != null) {
            statsManager.saveAll();
        }

        getLogger().info("MinecraftDeathrun plugin has been disabled!");
    }

    private void initializeManagers() {
        this.arenaManager = new ArenaManager(this);
        this.playerDataManager = new PlayerDataManager(this);
        this.statsManager = new StatsManager(this);
        this.leaderboardManager = new LeaderboardManager(this);
        this.checkpointManager = new CheckpointManager(this);
        this.trapManager = new TrapManager(this);
        this.gameManager = new GameManager(this);

        getLogger().info("All managers initialized successfully!");
    }

    private void registerCommands() {
        getCommand("deathrun").setExecutor(new DeathrunCommand(this));
        getCommand("drstart").setExecutor(new StartCommand(this));
        getCommand("drstop").setExecutor(new StopCommand(this));
        getCommand("drjoin").setExecutor(new JoinCommand(this));
        getCommand("drleave").setExecutor(new LeaveCommand(this));
        getCommand("drcreate").setExecutor(new CreateCommand(this));
        getCommand("drdelete").setExecutor(new DeleteCommand(this));
        getCommand("drsetspawn").setExecutor(new SetSpawnCommand(this));
        getCommand("drcheckpoint").setExecutor(new CheckpointCommand(this));
        getCommand("drstats").setExecutor(new StatsCommand(this));
        getCommand("drleaderboard").setExecutor(new LeaderboardCommand(this));

        getLogger().info("All commands registered!");
    }

    private void registerListeners() {
        getServer().getPluginManager().registerEvents(new PlayerListener(this), this);
        getServer().getPluginManager().registerEvents(new GameListener(this), this);
        getServer().getPluginManager().registerEvents(new TrapListener(this), this);

        getLogger().info("All listeners registered!");
    }

    // Getters
    public static DeathrunPlugin getInstance() {
        return instance;
    }

    public GameManager getGameManager() {
        return gameManager;
    }

    public ArenaManager getArenaManager() {
        return arenaManager;
    }

    public PlayerDataManager getPlayerDataManager() {
        return playerDataManager;
    }

    public StatsManager getStatsManager() {
        return statsManager;
    }

    public LeaderboardManager getLeaderboardManager() {
        return leaderboardManager;
    }

    public CheckpointManager getCheckpointManager() {
        return checkpointManager;
    }

    public TrapManager getTrapManager() {
        return trapManager;
    }
}
