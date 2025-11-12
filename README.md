# Minecraft Deathrun Plugin

A next-level Minecraft Deathrun plugin for Paper 1.21.1 with 12+ unique game modes!

## Features

### 🎮 12 Different Deathrun Types
1. **Classic Deathrun** - Traditional deathrun with traps (Medium)
2. **Speed Run** - Fast-paced deathrun with speed boosts (Hard)
3. **Parkour Deathrun** - Parkour-focused challenges (Medium)
4. **Deadly Maze** - Navigate through deadly mazes (Hard)
5. **Obstacle Course** - Intense obstacle challenges (Hard)
6. **Lava Run** - Lava-filled deathrun (Extreme)
7. **Ice Deathrun** - Slippery ice challenges (Medium)
8. **Aquatic Challenge** - Underwater deathrun (Hard)
9. **Sky Deathrun** - Flying with elytra (Extreme)
10. **Mixed Madness** - Combination of all types (Extreme)
11. **Nether Nightmare** - Nether-themed deathrun (Extreme)
12. **End Dimension** - End-themed challenges (Extreme)

### 🎯 Core Features
- **Death/Runner Role System** - Players are assigned roles (Death activates traps, Runners try to reach the end)
- **Advanced Checkpoint System** - Unlimited checkpoints with auto-save
- **Timer & Statistics Tracking** - Track completion times, wins, losses, and more
- **Leaderboards** - Multiple leaderboard categories (Wins, Win Rate, Best Time, Death Kills)
- **Trap Management** - Death players can activate various traps with cooldown system
- **Spectator Mode** - Watch the action after elimination
- **Respawn System** - Automatic respawn at last checkpoint
- **Configurable** - Extensive configuration options

### 📊 Statistics System
- Games Played
- Games Won/Lost
- Win Rate
- Checkpoints Reached
- Best Completion Time
- Death Player Kills

### 🏆 Leaderboards
- Top Wins
- Top Win Rate
- Best Times
- Top Death Kills

## Commands

### Player Commands
- `/deathrun help` - Show help menu
- `/deathrun list` - List all arenas
- `/deathrun types` - Show all deathrun types
- `/deathrun info <arena>` - Show arena information
- `/drjoin <arena>` - Join a deathrun
- `/drleave` - Leave current deathrun
- `/drstats [player]` - View statistics
- `/drleaderboard [category]` - View leaderboards (wins, winrate, time, kills)

### Admin Commands
- `/drcreate <name> <type>` - Create a new arena
- `/drdelete <name>` - Delete an arena
- `/drstart <arena>` - Start a game
- `/drstop` - Stop current game
- `/drsetspawn <arena> <runner|death|spectator|end>` - Set spawn points
- `/drcheckpoint <arena> add <number>` - Add a checkpoint

## Permissions

- `deathrun.*` - All permissions (default: op)
- `deathrun.admin` - Administrative permissions (default: op)
- `deathrun.play` - Permission to play (default: true)
- `deathrun.create` - Permission to create arenas (default: op)
- `deathrun.vip` - VIP features (default: false)

## Setup Guide

### Creating an Arena

1. **Create the arena structure** in your world
2. **Create the arena** with command:
   ```
   /drcreate MyArena CLASSIC
   ```
3. **Set the runner spawn point**:
   ```
   /drsetspawn MyArena runner
   ```
4. **Set the death spawn point**:
   ```
   /drsetspawn MyArena death
   ```
5. **Set the end point**:
   ```
   /drsetspawn MyArena end
   ```
6. **Add checkpoints** (optional but recommended):
   ```
   /drcheckpoint MyArena add 1
   /drcheckpoint MyArena add 2
   /drcheckpoint MyArena add 3
   ```
7. **Start the game**:
   ```
   /drstart MyArena
   ```

### Configuration

Edit `config.yml` to customize:
- Max players per game
- Minimum players to start
- Countdown duration
- Respawn delay
- Death player percentage
- Enable/disable statistics and leaderboards
- Reward amounts
- Custom messages

## Requirements

- Paper 1.21.1 or higher
- Java 21

## Installation

1. Download the plugin JAR file
2. Place it in your server's `plugins` folder
3. Restart your server
4. Configure the plugin in `plugins/MinecraftDeathrun/config.yml`
5. Create arenas and start playing!

## Building from Source

```bash
git clone <repository-url>
cd Miunecratf-Deathrun
mvn clean package
```

The compiled JAR will be in the `target` folder.

## Game Mechanics

### Runner Role
- Start at runner spawn
- Navigate through the deathrun course
- Avoid traps activated by Death player
- Reach checkpoints to save progress
- Get to the end point to win
- Respawn at last checkpoint on death

### Death Role
- Start at death spawn
- Activate traps to eliminate runners
- Traps have cooldown periods
- Get points for eliminating runners
- Cannot die or take damage

### Spectator Role
- Watch the game
- Cannot interact with the world
- Assigned after elimination (if enabled)

## Trap System

Traps can be activated by Death players using:
- Buttons (Stone, Wood, etc.)
- Pressure Plates
- Levers

Each trap has a 5-second cooldown after activation.

## Support

For issues, feature requests, or questions, please open an issue on the GitHub repository.

## License

This plugin is provided as-is for Minecraft server use.

---

**Enjoy your next-level Deathrun experience! 🎮**
