# DoubleDoorOpener

DoubleDoorOpener is a simple quality-of-life plugin for Paper/Spigot servers.  
It enhances Minecraft’s default door behaviour by allowing players to open or close **both doors in a pair simultaneously** with a single click.

## Overview
Normally, Minecraft players need to open each door block one at a time.  
This plugin improves the experience by detecting adjacent doors and toggling them together, making double-door entrances smoother and more immersive.  

Additionally, if a player is sneaking (crouching), only the clicked door will be toggled — giving fine control when needed.

## Features
- Open/close both doors in a pair with a single click.  
- Sneak (crouch) to open/close only the clicked door.  
- Works with all door types (wooden, iron, etc.).  
- Automatically checks adjacent blocks (left, right, up, down) for matching doors.  
- Lightweight and optimised for performance.  

## Technical
- **Minecraft:** Spigot/Paper 1.21.1  
- **Language:** Java 21  
- **Build Tool:** Maven  

## Installation
1. Build the plugin with Maven (`mvn clean package`) or use a precompiled JAR.  
2. Place the JAR into your server’s `plugins/` directory.  
3. Restart the server — the plugin requires no configuration.  
4. Enjoy seamless double-door toggling in-game.  

---

## License & Usage
This plugin was developed by **Penta** and is shown here for demonstration purposes. Rights reserved.
