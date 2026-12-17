package me.korbyntalks.skulk.mixin.block;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.block.FurnaceBlock;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import static me.korbyntalks.skulk.utils.BlockFaces.faceTowardsPlayer;

@Mixin(FurnaceBlock.class)
public abstract class SkulkMixin_FurnaceBlock {
    @ModifyArg(method = "updateFacing", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/World;setBlockMetadata(IIII)V"), index = 3)
    private static int FaceTowardsPlayer(int metadata, @Local World world) {
        return faceTowardsPlayer(world);
    }
}
