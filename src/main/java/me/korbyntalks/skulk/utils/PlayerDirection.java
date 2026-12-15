package me.korbyntalks.skulk.utils;


import net.minecraft.client.entity.mob.player.ClientPlayerEntity;
import net.minecraft.entity.mob.MobEntity;

public interface PlayerDirection {
    /**
     * Returns the players current direction.
     * <div></div>
     * WARNING! This only works if "Improved Mouse Control" is enabled.
     * <div></div>
     * North: 0, South: 1, West: 2, East: 3
     */
    static int direction(MobEntity player) {
        if(player != null) {
            if(player.yaw > -20 && player.yaw < 20)
                return 0;
            if(player.yaw > 135 && player.yaw < 225)
                return 1;
            if(player.yaw > -135 && player.yaw < -45 || player.yaw > 225 && player.yaw < 315)
                return 2;
            if(player.yaw > 45 && player.yaw < 135)
                return 3;

            return 0;
        } else {
            throw new NullPointerException("Player given was Null!");
        }
    }
}
