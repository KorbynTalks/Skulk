package me.korbyntalks.skulk.mixin.block;

import com.llamalad7.mixinextras.sugar.Local;
import me.korbyntalks.skulk.utils.PlayerDirection;
import net.minecraft.block.FurnaceBlock;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(FurnaceBlock.class)
public abstract class SkulkMixin_FurnaceBlock {
    @ModifyArg(method = "updateFacing", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/World;setBlockMetadata(IIII)V"), index = 3)
    private static int FaceTowardsPlayer(int metadata, @Local World world) {
        if(PlayerDirection.direction(world.player) == 0) {
            return 2;
        }
        if(PlayerDirection.direction(world.player) == 1) {
            return 3;
        }
        if(PlayerDirection.direction(world.player) == 2) {
            return 4;
        }
        if(PlayerDirection.direction(world.player) == 3) {
            return 5;
        }

        return metadata;
        // South: 3, North: 2, West: 4, East: 5
    }
}
