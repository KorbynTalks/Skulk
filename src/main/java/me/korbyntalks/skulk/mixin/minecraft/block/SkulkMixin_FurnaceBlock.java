package me.korbyntalks.skulk.mixin.minecraft.block;

import com.llamalad7.mixinextras.sugar.Local;
import me.korbyntalks.skulk.config.Config;
import me.korbyntalks.skulk.utils.BlockFaces;
import net.minecraft.block.FurnaceBlock;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(FurnaceBlock.class)
public abstract class SkulkMixin_FurnaceBlock {
    @ModifyArg(method = "updateFacing", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/World;setBlockMetadata(IIII)V"), index = 3)
    private static int faceTowardsPlayer(int metadata, @Local(argsOnly = true) World world) {
        return Config.grabBlockRotation() == 1 ? BlockFaces.faceTowardsPlayer(world) : metadata;
    }
}
