package com.sheldera.practicebot.x;

import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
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
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.level.pathfinder.PathTypeCache;
import net.minecraft.world.level.pathfinder.PathfindingContext;

public class np extends PathfindingContext {
   private final PathTypeCache bWX;
   private final CollisionGetter bWY;
   private final BlockPos bWZ;
   private final MutableBlockPos bXa = new MutableBlockPos();

   public np(CollisionGetter var1, LivingEntity var2) {
      super(var1, new na(EntityTypes.SLIME, var2.level()));
      this.bWY = var1;
      Level var3 = var2.level();
      if (var3 instanceof ServerLevel) {
         this.bWX = ((ServerLevel)var3).getPathTypeCache();
      } else {
         this.bWX = null;
      }

      this.bWZ = var2.blockPosition();
   }

   public BlockState getBlockState(BlockPos var1) {
      return this.bWY.getBlockState(var1);
   }

   public PathType getPathTypeFromState(int var1, int var2, int var3) {
      MutableBlockPos var4 = this.bXa.set(var1, var2, var3);
      return this.bWX == null ? a(this.bWY, var4) : this.bWX.getOrCompute(this.bWY, var4);
   }

   public CollisionGetter level() {
      return this.bWY;
   }

   public BlockPos mobPosition() {
      return this.bWZ;
   }

   static PathType a(BlockGetter var0, BlockPos var1) {
      BlockState var2 = var0.getBlockState(var1);
      Block var3 = var2.getBlock();
      if (var2.isAir()) {
         return PathType.OPEN;
      } else if (var2.is(BlockTags.TRAPDOORS) || var2.is(Blocks.LILY_PAD) || var2.is(Blocks.BIG_DRIPLEAF)) {
         return PathType.TRAPDOOR;
      } else if (var2.is(Blocks.POWDER_SNOW)) {
         return PathType.POWDER_SNOW;
      } else if (var2.is(Blocks.CACTUS) || var2.is(Blocks.SWEET_BERRY_BUSH)) {
         return PathType.DAMAGING;
      } else if (var2.is(Blocks.HONEY_BLOCK)) {
         return PathType.STICKY_HONEY;
      } else if (var2.is(Blocks.COCOA)) {
         return PathType.COCOA;
      } else if (!var2.is(Blocks.WITHER_ROSE) && !var2.is(Blocks.POINTED_DRIPSTONE)) {
         FluidState var4 = var2.getFluidState();
         if (var4.is(FluidTags.LAVA)) {
            return PathType.LAVA;
         } else if (a(var2)) {
            return PathType.FIRE;
         } else if (var3 instanceof DoorBlock var5) {
            if ((Boolean)var2.getValue(DoorBlock.OPEN)) {
               return PathType.DOOR_OPEN;
            } else {
               return var5.type().canOpenByHand() ? PathType.DOOR_WOOD_CLOSED : PathType.DOOR_IRON_CLOSED;
            }
         } else if (var3 instanceof BaseRailBlock) {
            return PathType.RAIL;
         } else if (var3 instanceof LeavesBlock) {
            return PathType.LEAVES;
         } else if (!var2.is(BlockTags.FENCES)
            && !var2.is(BlockTags.WALLS)
            && (!(var3 instanceof FenceGateBlock) || (Boolean)var2.getValue(FenceGateBlock.OPEN))) {
            if (!var2.isPathfindable(PathComputationType.LAND)) {
               return PathType.BLOCKED;
            } else {
               return var4.is(FluidTags.WATER) ? PathType.WATER : PathType.OPEN;
            }
         } else {
            return PathType.FENCE;
         }
      } else {
         return PathType.DAMAGE_CAUTIOUS;
      }
   }

   static boolean a(BlockState var0) {
      return var0.is(BlockTags.FIRE)
         || var0.is(Blocks.LAVA)
         || var0.is(Blocks.MAGMA_BLOCK)
         || CampfireBlock.isLitCampfire(var0)
         || var0.is(Blocks.LAVA_CAULDRON);
   }
}
