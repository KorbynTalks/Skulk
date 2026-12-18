package me.korbyntalks.skulk.mixin.block;

import me.korbyntalks.skulk.Skulk;
import net.minecraft.block.BlockWithBlockEntity;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.material.Material;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

import java.util.Arrays;

import static me.korbyntalks.skulk.utils.BlockFaces.*;

@Mixin(ChestBlock.class)
public abstract class SkulkMixin_ChestBlock extends BlockWithBlockEntity {
    @Shadow
    protected abstract boolean isDoubleChest(World world, int x, int y, int z);

    protected SkulkMixin_ChestBlock(int i, Material material) {
        super(i, material);
    }

    @Unique
    boolean neighborChanged = false;

    @Unique
    int initialPlacement = 0;

    @Unique
    int initialFace = NORTH;

    /**
     * @author KorbynTalks
     * @reason The original method was hilariously unoptimized. And trying to do as simple as making the chest point towards the player with Injects is very unfeasible.
     * There isn't any reason to modify this either, unless you are doing what I am doing already.
     */
    @Overwrite
    public final int getSprite(World world, int x, int y, int z, int face) {
        if(face == TOP) {
            return this.sprite - 1;
        }
        if(face == BOTTOM) {
            return this.sprite - 1;
        }

        if(initialPlacement == 0) {
            if(face == faceTowardsPlayer(world) && !isDoubleChest(world, x, y, z)) {
                initialFace = face;
                return this.sprite + 1;
            }
            if(face == faceTowardsPlayer(world) && isDoubleChest(world, x, y, z)) {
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
            }
            initialPlacement++;
        } else if(neighborChanged) {
            if(face == faceTowardsPlayer(world) && !isDoubleChest(world, x, y, z)) {
                return this.sprite + 1;
            }
            if(face == faceTowardsPlayer(world) && isDoubleChest(world, x, y, z)) {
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
            }
            neighborChanged = false;
        }
        if(face == initialFace) {
            return this.sprite + 1;
        }

        return this.sprite;
    }

    @Override
    @Unique
    public void neighborChanged(World world, int x, int y, int z, int neighborBlock) {
        Skulk.LOGGER.info("Neighbor changed");
        if(neighborBlock == this.id) {
            neighborChanged = true;
        }
    }
//    @Override
//    @Unique
//    public void onRemoved(World world, int x, int y, int z) {
//        if(isDoubleChest(world, x, y, z)) {
//            initialPlacement = 0;
//        }
//    }
}
