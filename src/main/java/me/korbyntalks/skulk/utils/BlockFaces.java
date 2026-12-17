package me.korbyntalks.skulk.utils;

import net.minecraft.world.World;

public interface BlockFaces {
    int BOTTOM = 0;
    int TOP = 1;
    int NORTH = 2;
    int SOUTH = 3;
    int WEST = 4;
    int EAST = 5;

    /**
     * @param world The current world.
     * @return Block face that is facing towards the player.
     */
    static int faceTowardsPlayer(World world) {
        switch (PlayerDirection.direction(world.player)) {
            case 1:
                return SOUTH;
            case 2:
                return WEST;
            case 3:
                return EAST;
            default:
                return NORTH;
        }
    }
}
