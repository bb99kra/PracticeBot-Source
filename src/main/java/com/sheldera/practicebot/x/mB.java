/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.BlockPos$MutableBlockPos
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.tags.BlockTags
 *  net.minecraft.tags.FluidTags
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.monster.Slime
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.CollisionGetter
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.BaseRailBlock
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.CampfireBlock
 *  net.minecraft.world.level.block.DoorBlock
 *  net.minecraft.world.level.block.FenceGateBlock
 *  net.minecraft.world.level.block.LeavesBlock
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraft.world.level.material.FluidState
 *  net.minecraft.world.level.pathfinder.PathComputationType
 *  net.minecraft.world.level.pathfinder.PathType
 *  net.minecraft.world.level.pathfinder.PathTypeCache
 *  net.minecraft.world.level.pathfinder.PathfindingContext
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.mm;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Slime;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.CollisionGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseRailBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.level.pathfinder.PathTypeCache;
import net.minecraft.world.level.pathfinder.PathfindingContext;

public class mB
extends PathfindingContext {
    private final PathTypeCache bSQ;
    private final CollisionGetter bSR;
    private final BlockPos bSS;
    private final BlockPos.MutableBlockPos bST = new BlockPos.MutableBlockPos();

    public mB(CollisionGetter collisionGetter, LivingEntity livingEntity) {
        super(collisionGetter, (Mob)new mm((EntityType<? extends Slime>)EntityType.SLIME, livingEntity.level()));
        this.bSR = collisionGetter;
        Level level = livingEntity.level();
        this.bSQ = level instanceof ServerLevel ? ((ServerLevel)level).getPathTypeCache() : null;
        this.bSS = livingEntity.blockPosition();
    }

    public BlockState getBlockState(BlockPos blockPos) {
        return this.bSR.getBlockState(blockPos);
    }

    public PathType getPathTypeFromState(int n2, int n3, int n4) {
        BlockPos.MutableBlockPos mutableBlockPos = this.bST.set(n2, n3, n4);
        return this.bSQ == null ? mB.a((BlockGetter)this.bSR, (BlockPos)mutableBlockPos) : this.bSQ.getOrCompute((BlockGetter)this.bSR, (BlockPos)mutableBlockPos);
    }

    public CollisionGetter level() {
        return this.bSR;
    }

    public BlockPos mobPosition() {
        return this.bSS;
    }

    static PathType a(BlockGetter blockGetter, BlockPos blockPos) {
        BlockState blockState = blockGetter.getBlockState(blockPos);
        Block block = blockState.getBlock();
        if (blockState.isAir()) {
            return PathType.OPEN;
        }
        if (!(blockState.is(BlockTags.TRAPDOORS) || blockState.is((Object)Blocks.LILY_PAD) || blockState.is((Object)Blocks.BIG_DRIPLEAF))) {
            if (blockState.is((Object)Blocks.POWDER_SNOW)) {
                return PathType.POWDER_SNOW;
            }
            if (!blockState.is((Object)Blocks.CACTUS) && !blockState.is((Object)Blocks.SWEET_BERRY_BUSH)) {
                if (blockState.is((Object)Blocks.HONEY_BLOCK)) {
                    return PathType.STICKY_HONEY;
                }
                if (blockState.is((Object)Blocks.COCOA)) {
                    return PathType.COCOA;
                }
                if (!blockState.is((Object)Blocks.WITHER_ROSE) && !blockState.is((Object)Blocks.POINTED_DRIPSTONE)) {
                    FluidState fluidState = blockState.getFluidState();
                    if (fluidState.is(FluidTags.LAVA)) {
                        return PathType.LAVA;
                    }
                    if (mB.a(blockState)) {
                        return PathType.FIRE;
                    }
                    if (block instanceof DoorBlock) {
                        DoorBlock doorBlock = (DoorBlock)block;
                        if (((Boolean)blockState.getValue((Property)DoorBlock.OPEN)).booleanValue()) {
                            return PathType.DOOR_OPEN;
                        }
                        return doorBlock.type().canOpenByHand() ? PathType.DOOR_WOOD_CLOSED : PathType.DOOR_IRON_CLOSED;
                    }
                    if (block instanceof BaseRailBlock) {
                        return PathType.RAIL;
                    }
                    if (block instanceof LeavesBlock) {
                        return PathType.LEAVES;
                    }
                    if (blockState.is(BlockTags.FENCES) || blockState.is(BlockTags.WALLS) || block instanceof FenceGateBlock && !((Boolean)blockState.getValue((Property)FenceGateBlock.OPEN)).booleanValue()) {
                        return PathType.FENCE;
                    }
                    if (!blockState.isPathfindable(PathComputationType.LAND)) {
                        return PathType.BLOCKED;
                    }
                    return fluidState.is(FluidTags.WATER) ? PathType.WATER : PathType.OPEN;
                }
                return PathType.DAMAGE_CAUTIOUS;
            }
            return PathType.DAMAGING;
        }
        return PathType.TRAPDOOR;
    }

    static boolean a(BlockState blockState) {
        return blockState.is(BlockTags.FIRE) || blockState.is((Object)Blocks.LAVA) || blockState.is((Object)Blocks.MAGMA_BLOCK) || CampfireBlock.isLitCampfire((BlockState)blockState) || blockState.is((Object)Blocks.LAVA_CAULDRON);
    }
}

