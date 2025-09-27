package com.violetsmc.doubleDoorOpener;

import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.data.type.Door;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class DoubleDoorOpener extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
    }

    @EventHandler
    public void onPlayerInteract(PlayerInteractEvent event) {
        Block block = event.getClickedBlock();

        // Check if the block is a door
        if (block != null && block.getType().toString().endsWith("_DOOR")) {
            // Check if the player is sneaking (crouching)
            if (event.getPlayer().isSneaking()) {
                // If the player is sneaking, just open/close this door without triggering adjacent doors
                openDoor(block, !((Door) block.getBlockData()).isOpen());
                return;  // Exit the method
            }

            Door doorData = (Door) block.getBlockData();
            boolean isOpen = doorData.isOpen();

            // Check adjacent blocks (left, right, up, down)
            Block[] adjacentBlocks = {
                    block.getRelative(-1, 0, 0), // Left
                    block.getRelative(1, 0, 0),  // Right
                    block.getRelative(0, 0, -1),  // North
                    block.getRelative(0, 0, 1),   // South
                    block.getRelative(0, 1, 0),   // Up
                    block.getRelative(0, -1, 0)   // Down
            };

            // Open or close each adjacent door
            for (Block adjacentBlock : adjacentBlocks) {
                if (adjacentBlock.getType().toString().endsWith("_DOOR")) {
                    openDoor(adjacentBlock, !isOpen);
                }
            }

            // Open or close the clicked door
            openDoor(block, !isOpen);
        }
    }

    private void openDoor(Block doorBlock, boolean open) {
        if (doorBlock.getBlockData() instanceof Door) {
            Door doorData = (Door) doorBlock.getBlockData();
            doorData.setOpen(open); // Set the door to open or close
            doorBlock.setBlockData(doorData, true); // Update the door's state
        }
    }
}
