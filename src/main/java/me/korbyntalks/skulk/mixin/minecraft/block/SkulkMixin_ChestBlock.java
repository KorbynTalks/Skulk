package me.korbyntalks.skulk.mixin.minecraft.block;

import me.korbyntalks.skulk.config.Config;
import net.minecraft.block.Block;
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

    @Override
    public final void onAdded(World world, int x, int y, int z) {
        super.onAdded(world, x, y, z);
        updateFacing(world, x, y, z);
    }

    @Unique
    private static void updateFacing(World world, int x, int y, int z) {
        int nearBlockmZ = world.getBlock(x, y, z - 1);
        int nearBlockpZ = world.getBlock(x, y, z + 1);
        int nearBlockmX = world.getBlock(x - 1, y, z);
        int nearBlockpX = world.getBlock(x + 1, y, z);
        byte direction = 3;
        if (Block.IS_SOLID[nearBlockpZ] && !Block.IS_SOLID[nearBlockmZ]) {
            direction = 2;
        }

        if (Block.IS_SOLID[nearBlockmX] && !Block.IS_SOLID[nearBlockpX]) {
            direction = 5;
        }

        if (Block.IS_SOLID[nearBlockpX] && !Block.IS_SOLID[nearBlockmX]) {
            direction = 4;
        }

        if(Config.grabBlockRotation() == 1) {
            direction = (byte)faceTowardsPlayer(world);
        }

        world.setBlockMetadata(x, y, z, direction);
    }

    /**
     * @author KorbynTalks
     * @reason The original method was completely unreadable to me,
     * so I could not find a spot where I can do the modifications I want.
     */
    @Overwrite
    public final int getSprite(World world, int x, int y, int z, int face) {
        if(face == TOP) {
            return this.sprite - 1;
        } else if(face == BOTTOM) {
            return this.sprite - 1;
        } else {
            byte b;
            if((b = world.getBlockMetadata(x, y, z)) == 0) {
                updateFacing(world, x, y, z);
                b = world.getBlockMetadata(x, y, z);
            }
            byte backFace;
            if(b == NORTH) {
                backFace = (byte)(b + 1);
            } else if(b == SOUTH) {
                backFace = (byte)(b - 1);
            } else if(b == WEST) {
                backFace = (byte)(b + 1);
            } else {
                backFace = (byte)(b - 1);
            }

            if(face == backFace) {
                if(this.isDoubleChest(world, x, y, z)) {
                    if(world.getBlock(x + 1, y, z) == this.id) {
                        return world.getBlockMetadata(x, y, z) == NORTH ? this.sprite + 31 : this.sprite + 32;
                    } else if(world.getBlock(x - 1, y, z) == this.id) {
                        return world.getBlockMetadata(x, y, z) == NORTH ? this.sprite + 32 : this.sprite + 31;
                    }
                    if(world.getBlock(x, y, z + 1) == this.id) {
                        return world.getBlockMetadata(x, y, z) == EAST ? this.sprite + 31 : this.sprite + 32;
                    } else if(world.getBlock(x, y, z - 1) == this.id) {
                        return world.getBlockMetadata(x, y, z) == EAST ? this.sprite + 32 : this.sprite + 31;
                    }
                }
                return this.sprite;
            }

            if(face != b) {
                return this.sprite;
            } else {
                if(this.isDoubleChest(world, x, y, z)) {
                    checkIfRotationsAreDifferent(world, x, y, z);
                    return doubleChestSprite(world, x, y, z, face);
                }
                return this.sprite + 1;
            }
        }
    }

    @Unique
    private void checkIfRotationsAreDifferent(World world, int x, int y, int z) {
        // These statements literally go off-screen* for me 💀 but they make sense (to me) so don't touch!
        if (world.getBlockMetadata(x, y, z) != world.getBlockMetadata(x + 1, y, z) && world.getBlock(x + 1, y, z) == this.id) {
            world.setBlockMetadata(x, y, z, world.getBlockMetadata(x + 1, y, z));
        } else if(world.getBlockMetadata(x, y, z) != world.getBlockMetadata(x - 1, y, z) && world.getBlock(x - 1, y, z) == this.id) {
            world.setBlockMetadata(x, y, z, world.getBlockMetadata(x - 1, y, z));
        }
        if (world.getBlockMetadata(x, y, z) != world.getBlockMetadata(x, y, z + 1) && world.getBlock(x, y, z + 1) == this.id) {
            world.setBlockMetadata(x, y, z, world.getBlockMetadata(x, y, z + 1));
        } else if(world.getBlockMetadata(x, y, z) != world.getBlockMetadata(x, y, z - 1) && world.getBlock(x, y, z - 1) == this.id) {
            world.setBlockMetadata(x, y, z, world.getBlockMetadata(x, y, z - 1));
        }
    }

    @Unique
    private int doubleChestSprite(World world, int x, int y, int z, int face) {
        if(world.getBlock(x - 1, y, z) == this.id) {
            return face == SOUTH ? this.sprite + 16 : this.sprite + 15;
        } else if(world.getBlock(x, y, z + 1) == this.id) {
            return face == WEST ? this.sprite + 15 : this.sprite + 16;
        }
        if(world.getBlock(x, y, z - 1) == this.id) {
            return face == WEST ? this.sprite + 16 : this.sprite + 15;
        } else if(world.getBlock(x + 1, y, z) == this.id) {
            return face == SOUTH ? this.sprite + 15 : this.sprite + 16;
        }

        return this.sprite;
    }
}
