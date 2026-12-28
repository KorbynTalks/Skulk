package me.korbyntalks.skulk.mixin.block;

import net.minecraft.block.BlockWithBlockEntity;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.material.Material;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

import static me.korbyntalks.skulk.utils.BlockFaces.*;

@Mixin(ChestBlock.class)
public abstract class SkulkMixin_ChestBlock extends BlockWithBlockEntity {
    @Shadow
    protected abstract boolean isDoubleChest(World world, int x, int y, int z);

    protected SkulkMixin_ChestBlock(int i, Material material) {
        super(i, material);
    }

    @Unique
    boolean chestPlacedNearby = false;

    @Override
    public final void onAdded(World world, int x, int y, int z) {
        super.onAdded(world, x, y, z);
        updateFacing(world, x, y, z);
    }

    @Unique
    private static void updateFacing(World world, int x, int y, int z) {
        world.setBlockMetadata(x, y, z, faceTowardsPlayer(world));
    }

    /**
     * @author KorbynTalks
     * @reason The original method was hilariously unoptimized. And trying to do as simple as making the chest point towards the player with Injects is very unfeasible.
     * There isn't any reason to modify this either, unless you are doing what I am doing already.
     */
    @Overwrite
    public final int getSprite(World world, int x, int y, int z, int face) {
        if(face == TOP) {
            return this.sprite - 1;
        } else if(face == BOTTOM) {
            return this.sprite - 1;
        } else {
            byte var6;
            if((var6 = world.getBlockMetadata(x, y, z)) == 0) {
                updateFacing(world, x, y, z);
                var6 = world.getBlockMetadata(x, y, z);
            }

            if(face != var6) {
                return this.sprite;
            } else {
                return this.isDoubleChest(world, x, y, z) ? doubleChestSprite(world, x, y, z) : this.sprite + 1;
            }
        }
    }

    @Unique
    private int doubleChestSprite(World world, int x, int y, int z) {
        if(world.getBlock(x - 1, y, z) == this.id) {
            return faceTowardsPlayer(world) == SOUTH ? this.sprite + 16 : this.sprite + 15;
        } else if(world.getBlock(x, y, z + 1) == this.id) {
            return faceTowardsPlayer(world) == EAST ? this.sprite + 16 : this.sprite + 15;
        }
        if(world.getBlock(x, y, z - 1) == this.id) {
            return faceTowardsPlayer(world) == EAST ? this.sprite + 15 : this.sprite + 16;
        } else if(world.getBlock(x + 1, y, z) == this.id) {
            return faceTowardsPlayer(world) == SOUTH ? this.sprite + 15 : this.sprite + 16;
        }

        return this.sprite;
    }

    @Override
    @Unique
    public void neighborChanged(World world, int x, int y, int z, int neighborBlock) {
        if(neighborBlock == this.id) {
            chestPlacedNearby = true;
        }
    }
}
