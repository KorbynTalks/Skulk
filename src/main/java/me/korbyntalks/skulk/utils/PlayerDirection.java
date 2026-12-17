package me.korbyntalks.skulk.utils;

import net.minecraft.entity.mob.MobEntity;

public interface PlayerDirection {
    /**
     * Returns the players current direction.
     * <div></div>
     * North: 0, South: 1, West: 2, East: 3
     */
    static int direction(MobEntity player) {
        if(player != null) {
            if(fixedPlayerYaw(player) > -45 && fixedPlayerYaw(player) < 45)
                return 0;
            if(fixedPlayerYaw(player) > 135 && fixedPlayerYaw(player) < 180.1f || fixedPlayerYaw(player) > -180.1f && fixedPlayerYaw(player) < -135)
                return 1;
            if(fixedPlayerYaw(player) > -135 && fixedPlayerYaw(player) < -45)
                return 2;
            if(fixedPlayerYaw(player) > 45 && fixedPlayerYaw(player) < 135)
                return 3;

            return 0;
        } else {
            throw new NullPointerException("\nThe end is Nigh\nThe end is Null.\n\nPlayer given was Null.");
        }
    }

    /**
     * @param player The Player
     * @return Players yaw if it didn't go under -180 and over 180.
     */
    static float fixedPlayerYaw(MobEntity player) {
        if(player != null) {
            float currentPlayerYaw = player.yaw;
            while(currentPlayerYaw < -180.0f) {
                currentPlayerYaw += 360.0f;
            }
            while(currentPlayerYaw > 180.0f) {
                currentPlayerYaw -= 360.0f;
            }

            return currentPlayerYaw;
        } else {
            throw new NullPointerException("\nThe end is Nigh\nThe end is Null.\n\nPlayer given was Null.");
        }
    }
}
