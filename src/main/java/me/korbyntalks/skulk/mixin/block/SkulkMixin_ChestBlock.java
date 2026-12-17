package me.korbyntalks.skulk.mixin.block;

import me.korbyntalks.skulk.utils.PlayerDirection;
import net.minecraft.block.BlockWithBlockEntity;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.material.Material;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

import static me.korbyntalks.skulk.utils.BlockFaces.TOP;
import static me.korbyntalks.skulk.utils.BlockFaces.BOTTOM;

@Mixin(ChestBlock.class)
public abstract class SkulkMixin_ChestBlock extends BlockWithBlockEntity {
    @Shadow
    protected abstract boolean isDoubleChest(World world, int x, int y, int z);

    @Shadow
    public abstract boolean canBePlaced(World world, int x, int y, int z);

    protected SkulkMixin_ChestBlock(int i, Material material) {
        super(i, material);
    }

    /**
     * @author KorbynTalks
     * @reason The original method was hilariously unoptimized. And trying to do as simple as making the chest point towards the player with Injects is very unfeasible. There isn't any reason to modify this either, unless you are doing what I am doing already.
     */
    @Overwrite
    public final int getSprite(World world, int x, int y, int z, int face) {
        if(face == TOP) {
            return this.sprite - 1;
        }
        if(face == BOTTOM) {
            return this.sprite - 1;
        }

        if(face == FaceTowardsPlayer(world) && !isDoubleChest(world, x, y, z)) {
            return this.sprite + 1;
        }

        return this.sprite;
    }

    @Unique
    private static int FaceTowardsPlayer(World world) {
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

        return 3;
        // South: 3, North: 2, West: 4, East: 5
    }
}
