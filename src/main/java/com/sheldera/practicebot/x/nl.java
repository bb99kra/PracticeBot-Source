package com.sheldera.practicebot.x;

import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2BooleanMap;
import it.unimi.dsi.fastutil.objects.Object2BooleanOpenHashMap;
import java.util.EnumSet;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.Direction.Axis;
import net.minecraft.core.Direction.Plane;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.CollisionGetter;
import net.minecraft.world.level.PathNavigationRegion;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.pathfinder.Node;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.level.pathfinder.PathfindingContext;
import net.minecraft.world.level.pathfinder.Target;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

public class nl extends nn {
   private final Object2BooleanMap bWP = new Object2BooleanOpenHashMap();
   protected float oldWaterCost;
   private final Long2ObjectMap bWQ = new Long2ObjectOpenHashMap();
   private final Node[] bWR = new Node[Plane.HORIZONTAL.length()];
   public static final double SPACE_BETWEEN_WALL_POSTS = 0.5;

   private boolean a(Node var1) {
      AABB var2 = this.mob.getBoundingBox();
      Vec3 var3 = new Vec3(
         var1.x - this.mob.getX() + var2.getXsize() / 2.0, var1.y - this.mob.getY() + var2.getYsize() / 2.0, var1.z - this.mob.getZ() + var2.getZsize() / 2.0
      );
      int var4 = Mth.ceil(var3.length() / var2.getSize());
      var3 = var3.scale(1.0F / var4);

      for (int var5 = 1; var5 <= var4; var5++) {
         var2 = var2.move(var3);
         if (this.a(var2)) {
            return false;
         }
      }

      return true;
   }

   protected boolean canStartAt(BlockPos var1) {
      PathType var2 = this.getCachedPathType(var1.getX(), var1.getY(), var1.getZ());
      return var2 != PathType.OPEN && this.mvmt.getPathfindingMalus(var2) >= 0.0F;
   }

   @Override
   public void done() {
      this.mvmt.setPathfindingMalus(PathType.WATER, this.oldWaterCost);
      this.bWQ.clear();
      this.bWP.clear();
      super.done();
   }

   protected Node findAcceptedNode(int var1, int var2, int var3, int var4, double var5, Direction var7, PathType var8) {
      Node var9 = null;
      MutableBlockPos var10 = new MutableBlockPos();
      double var11 = this.getFloorLevel(var10.set(var1, var2, var3));
      if (var11 - var5 > this.ti()) {
         return null;
      } else {
         PathType var13 = this.getCachedPathType(var1, var2, var3);
         float var14 = this.mvmt.getPathfindingMalus(var13);
         if (var14 >= 0.0F) {
            var9 = this.b(var1, var2, var3, var13, var14);
         }

         if (a(var8) && var9 != null && var9.costMalus >= 0.0F && !this.a(var9)) {
            var9 = null;
         }

         if (var13 != PathType.WALKABLE && (!this.isAmphibious() || var13 != PathType.WATER)) {
            if ((var9 == null || var9.costMalus < 0.0F)
               && var4 > 0
               && (var13 != PathType.FENCE || this.canWalkOverFences())
               && var13 != PathType.UNPASSABLE_RAIL
               && var13 != PathType.TRAPDOOR
               && var13 != PathType.POWDER_SNOW) {
               var9 = this.a(var1, var2, var3, var4, var5, var7, var8, var10);
            } else if (!this.isAmphibious() && var13 == PathType.WATER && !this.canFloat()) {
               var9 = this.a(var1, var2, var3, var9);
            } else if (var13 == PathType.OPEN) {
               var9 = this.ac(var1, var2, var3);
            } else if (a(var13) && var9 == null) {
               var9 = this.b(var1, var2, var3, var13);
            }
         }

         return var9;
      }
   }

   private Node ab(int var1, int var2, int var3) {
      Node var4 = this.getNode(var1, var2, var3);
      var4.type = PathType.BLOCKED;
      var4.costMalus = -1.0F;
      return var4;
   }

   protected PathType getCachedPathType(int var1, int var2, int var3) {
      return (PathType)this.bWQ
         .computeIfAbsent(BlockPos.asLong(var1, var2, var3), var4 -> this.getPathTypeOfMob(this.currentContext, var1, var2, var3, this.mob));
   }

   private Node b(int var1, int var2, int var3, PathType var4) {
      Node var5 = this.getNode(var1, var2, var3);
      var5.closed = true;
      var5.type = var4;
      var5.costMalus = var4.getMalus();
      return var5;
   }

   protected double getFloorLevel(BlockPos var1) {
      CollisionGetter var2 = this.currentContext.level();
      return (this.canFloat() || this.isAmphibious()) && var2.getFluidState(var1).is(FluidTags.WATER) ? var1.getY() + 0.5 : getFloorLevel(var2, var1);
   }

   private double ti() {
      return Math.max(1.125, (double)this.mob.maxUpStep());
   }

   public int getNeighbors(Node[] var1, Node var2) {
      int var3 = 0;
      int var4 = 0;
      PathType var5 = this.getCachedPathType(var2.x, var2.y + 1, var2.z);
      PathType var6 = this.getCachedPathType(var2.x, var2.y, var2.z);
      if (this.mvmt.getPathfindingMalus(var5) >= 0.0F && var6 != PathType.STICKY_HONEY) {
         var4 = Mth.floor(Math.max(1.0F, this.mob.maxUpStep()));
      }

      double var7 = this.getFloorLevel(new BlockPos(var2.x, var2.y, var2.z));

      for (Direction var10 : Plane.HORIZONTAL) {
         Node var11 = this.findAcceptedNode(var2.x + var10.getStepX(), var2.y, var2.z + var10.getStepZ(), var4, var7, var10, var6);
         this.bWR[var10.get2DDataValue()] = var11;
         if (this.isNeighborValid(var11, var2)) {
            var1[var3++] = var11;
         }
      }

      for (Direction var14 : Plane.HORIZONTAL) {
         Direction var15 = var14.getClockWise();
         if (this.isDiagonalValid(var2, this.bWR[var14.get2DDataValue()], this.bWR[var15.get2DDataValue()])) {
            Node var12 = this.findAcceptedNode(
               var2.x + var14.getStepX() + var15.getStepX(), var2.y, var2.z + var14.getStepZ() + var15.getStepZ(), var4, var7, var14, var6
            );
            if (this.isDiagonalValid(var12)) {
               var1[var3++] = var12;
            }
         }
      }

      return var3;
   }

   private Node b(int var1, int var2, int var3, PathType var4, float var5) {
      Node var6 = this.getNode(var1, var2, var3);
      var6.type = var4;
      var6.costMalus = Math.max(var6.costMalus, var5);
      return var6;
   }

   public PathType getPathType(PathfindingContext var1, int var2, int var3, int var4) {
      return getPathTypeStatic(var1, new MutableBlockPos(var2, var3, var4));
   }

   public PathType getPathTypeOfMob(PathfindingContext var1, int var2, int var3, int var4, LivingEntity var5) {
      Set var6 = this.getPathTypeWithinMobBB(var1, var2, var3, var4);
      if (var6.size() == 1) {
         return (PathType)var6.iterator().next();
      } else if (var6.contains(PathType.FENCE)) {
         return PathType.FENCE;
      } else if (var6.contains(PathType.UNPASSABLE_RAIL)) {
         return PathType.UNPASSABLE_RAIL;
      } else {
         PathType var7 = PathType.BLOCKED;
         float var8 = this.mvmt.getPathfindingMalus(var7);

         for (PathType var10 : var6) {
            float var11 = this.mvmt.getPathfindingMalus(var10);
            if (var11 < 0.0F) {
               return var10;
            }

            if (var11 >= var8) {
               var8 = var11;
               var7 = var10;
            }
         }

         PathType var14 = this.getPathType(var1, var2, var3, var4);
         boolean var15 = this.entityWidth > 1;
         if (var15) {
            boolean var12 = this.mvmt.getPathfindingMalus(var14) < var8;
            boolean var13 = var12 && this.mvmt.getPathfindingMalus(PathType.BIG_MOBS_CLOSE_TO_DANGER) < var8;
            return var13 ? PathType.BIG_MOBS_CLOSE_TO_DANGER : var7;
         } else {
            return var14 == PathType.OPEN && var7 != PathType.OPEN && var8 == 0.0F ? PathType.OPEN : var7;
         }
      }
   }

   public PathType getPathTypeOfMob(PathfindingContext var1, int var2, int var3, int var4, Mob var5) {
      Set var6 = this.getPathTypeWithinMobBB(var1, var2, var3, var4);
      if (var6.size() == 1) {
         return (PathType)var6.iterator().next();
      } else if (var6.contains(PathType.FENCE)) {
         return PathType.FENCE;
      } else if (var6.contains(PathType.UNPASSABLE_RAIL)) {
         return PathType.UNPASSABLE_RAIL;
      } else {
         PathType var7 = PathType.BLOCKED;
         float var8 = var5.getPathfindingMalus(var7);

         for (PathType var10 : var6) {
            float var11 = var5.getPathfindingMalus(var10);
            if (var11 < 0.0F) {
               return var10;
            }

            if (var11 >= var8) {
               var8 = var11;
               var7 = var10;
            }
         }

         PathType var14 = this.getPathType(var1, var2, var3, var4);
         boolean var15 = this.entityWidth > 1;
         if (var15) {
            boolean var12 = var5.getPathfindingMalus(var14) < var8;
            boolean var13 = var12 && var5.getPathfindingMalus(PathType.BIG_MOBS_CLOSE_TO_DANGER) < var8;
            return var13 ? PathType.BIG_MOBS_CLOSE_TO_DANGER : var7;
         } else {
            return var14 == PathType.OPEN && var7 != PathType.OPEN && var8 == 0.0F ? PathType.OPEN : var7;
         }
      }
   }

   public Set<PathType> getPathTypeWithinMobBB(PathfindingContext var1, int var2, int var3, int var4) {
      EnumSet var5 = EnumSet.noneOf(PathType.class);

      for (int var6 = 0; var6 < this.entityWidth; var6++) {
         for (int var7 = 0; var7 < this.entityHeight; var7++) {
            for (int var8 = 0; var8 < this.entityDepth; var8++) {
               int var9 = var6 + var2;
               int var10 = var7 + var3;
               int var11 = var8 + var4;
               PathType var12 = this.getPathType(var1, var9, var10, var11);
               BlockPos var13 = this.mob.blockPosition();
               boolean var14 = this.canPassDoors();
               if (var12 == PathType.DOOR_WOOD_CLOSED && this.canOpenDoors() && var14) {
                  var12 = PathType.WALKABLE_DOOR;
               }

               if (var12 == PathType.DOOR_OPEN && !var14) {
                  var12 = PathType.BLOCKED;
               }

               if (var12 == PathType.RAIL
                  && this.getPathType(var1, var13.getX(), var13.getY(), var13.getZ()) != PathType.RAIL
                  && this.getPathType(var1, var13.getX(), var13.getY() - 1, var13.getZ()) != PathType.RAIL) {
                  var12 = PathType.UNPASSABLE_RAIL;
               }

               var5.add(var12);
            }
         }
      }

      return var5;
   }

   public Node getStart() {
      MutableBlockPos var1 = new MutableBlockPos();
      int var2 = this.mob.getBlockY();
      BlockState var3 = this.currentContext.getBlockState(var1.set(this.mob.getX(), var2, this.mob.getZ()));
      if (!this.mob.canStandOnFluid(var3.getFluidState())) {
         if (this.canFloat() && this.mob.isInWater()) {
            while (true) {
               if (!var3.is(Blocks.WATER) && var3.getFluidState() != Fluids.WATER.getSource(false)) {
                  var2--;
                  break;
               }

               PathfindingContext var9 = this.currentContext;
               double var10 = this.mob.getX();
               var3 = var9.getBlockState(var1.set(var10, ++var2, this.mob.getZ()));
            }
         } else if (this.mob.onGround()) {
            var2 = Mth.floor(this.mob.getY() + 0.5);
         } else {
            var1.set(this.mob.getX(), this.mob.getY() + 1.0, this.mob.getZ());

            while (var1.getY() > this.currentContext.level().getMinY()) {
               var2 = var1.getY();
               var1.setY(var1.getY() - 1);
               BlockState var7 = this.currentContext.getBlockState(var1);
               if (!var7.isAir() && !var7.isPathfindable(PathComputationType.LAND)) {
                  break;
               }
            }
         }
      } else {
         while (this.mob.canStandOnFluid(var3.getFluidState())) {
            PathfindingContext var4 = this.currentContext;
            double var5 = this.mob.getX();
            var3 = var4.getBlockState(var1.set(var5, ++var2, this.mob.getZ()));
         }

         var2--;
      }

      BlockPos var11 = this.mob.blockPosition();
      if (!this.canStartAt(var1.set(var11.getX(), var2, var11.getZ()))) {
         AABB var8 = this.mob.getBoundingBox();
         if (this.canStartAt(var1.set(var8.minX, var2, var8.minZ))
            || this.canStartAt(var1.set(var8.minX, var2, var8.maxZ))
            || this.canStartAt(var1.set(var8.maxX, var2, var8.minZ))
            || this.canStartAt(var1.set(var8.maxX, var2, var8.maxZ))) {
            return this.getStartNode(var1);
         }
      }

      return this.getStartNode(new BlockPos(var11.getX(), var2, var11.getZ()));
   }

   protected Node getStartNode(BlockPos var1) {
      Node var2 = this.getNode(var1);
      var2.type = this.getCachedPathType(var2.x, var2.y, var2.z);
      var2.costMalus = this.mvmt.getPathfindingMalus(var2.type);
      return var2;
   }

   public Target getTarget(double var1, double var3, double var5) {
      return this.getTargetNodeAt(var1, var3, var5);
   }

   private boolean a(AABB var1) {
      return this.bWP.computeIfAbsent(var1, var2 -> !this.currentContext.level().noCollision(this.mob, var1));
   }

   protected boolean isAmphibious() {
      return false;
   }

   protected boolean isDiagonalValid(Node var1) {
      return var1 != null && !var1.closed && var1.type != PathType.WALKABLE_DOOR && var1.costMalus >= 0.0F;
   }

   protected boolean isDiagonalValid(Node var1, Node var2, Node var3) {
      if (var3 == null || var2 == null || var3.y > var1.y || var2.y > var1.y) {
         return false;
      } else if (var2.type != PathType.WALKABLE_DOOR && var3.type != PathType.WALKABLE_DOOR) {
         if (!(this.mob.getBbWidth() > 1.0F) || !(var2.costMalus > 0.0F) && !(var3.costMalus > 0.0F)) {
            boolean var4 = var3.type == PathType.FENCE && var2.type == PathType.FENCE && this.mob.getBbWidth() < 0.5;
            return (var3.y < var1.y || var3.costMalus >= 0.0F || var4) && (var2.y < var1.y || var2.costMalus >= 0.0F || var4);
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   protected boolean isNeighborValid(Node var1, Node var2) {
      return var1 != null && !var1.closed && (var1.costMalus >= 0.0F || var2.costMalus < 0.0F);
   }

   @Override
   public void prepare(PathNavigationRegion var1, LivingEntity var2) {
      super.prepare(var1, var2);
      this.oldWaterCost = this.mvmt.getPathfindingMalus(PathType.WATER);
   }

   @Override
   public void prepare(PathNavigationRegion var1, Mob var2) {
      super.prepare(var1, var2);
      var2.onPathfindingStart();
      this.oldWaterCost = this.mvmt.getPathfindingMalus(PathType.WATER);
   }

   private Node ac(int var1, int var2, int var3) {
      for (int var4 = var2 - 1; var4 >= this.mob.level().getMinY(); var4--) {
         if (var2 - var4 > this.mob.getMaxFallDistance()) {
            return this.ab(var1, var4, var3);
         }

         PathType var5 = this.getCachedPathType(var1, var4, var3);
         float var6 = this.mvmt.getPathfindingMalus(var5);
         if (var5 != PathType.OPEN) {
            if (var6 >= 0.0F) {
               return this.b(var1, var4, var3, var5, var6);
            }

            return this.ab(var1, var4, var3);
         }
      }

      return this.ab(var1, var2, var3);
   }

   private Node a(int var1, int var2, int var3, Node var4) {
      var2--;

      while (var2 > this.mob.level().getMinY()) {
         PathType var5 = this.getCachedPathType(var1, var2, var3);
         if (var5 != PathType.WATER) {
            return var4;
         }

         var4 = this.b(var1, var2, var3, var5, this.mvmt.getPathfindingMalus(var5));
         var2--;
      }

      return var4;
   }

   private Node a(int var1, int var2, int var3, int var4, double var5, Direction var7, PathType var8, MutableBlockPos var9) {
      Node var10 = this.findAcceptedNode(var1, var2 + 1, var3, var4 - 1, var5, var7, var8);
      if (var10 == null) {
         return null;
      } else if (this.mob.getBbWidth() >= 1.0F) {
         return var10;
      } else if (var10.type != PathType.OPEN && var10.type != PathType.WALKABLE) {
         return var10;
      } else {
         double var11 = var1 - var7.getStepX() + 0.5;
         double var13 = var3 - var7.getStepZ() + 0.5;
         double var15 = this.mob.getBbWidth() / 2.0;
         AABB var17 = new AABB(
            var11 - var15,
            this.getFloorLevel(var9.set(var11, var2 + 1, var13)) + 0.001,
            var13 - var15,
            var11 + var15,
            this.mob.getBbHeight() + this.getFloorLevel(var9.set(var10.x, var10.y, var10.z)) - 0.002,
            var13 + var15
         );
         return this.a(var17) ? null : var10;
      }
   }

   public static PathType checkNeighbourBlocks(PathfindingContext var0, int var1, int var2, int var3, PathType var4) {
      for (int var5 = -1; var5 <= 1; var5++) {
         for (int var6 = -1; var6 <= 1; var6++) {
            for (int var7 = -1; var7 <= 1; var7++) {
               if (var5 != 0 || var7 != 0) {
                  PathType var8 = var0.getPathTypeFromState(var1 + var5, var2 + var6, var3 + var7);
                  if (var8 == PathType.DAMAGING) {
                     return PathType.DAMAGING_IN_NEIGHBOR;
                  }

                  if (var8 == PathType.FIRE || var8 == PathType.LAVA) {
                     return PathType.FIRE_IN_NEIGHBOR;
                  }

                  if (var8 == PathType.WATER) {
                     return PathType.WATER_BORDER;
                  }

                  if (var8 == PathType.DAMAGE_CAUTIOUS) {
                     return PathType.DAMAGE_CAUTIOUS;
                  }
               }
            }
         }
      }

      return var4;
   }

   private static boolean a(PathType var0) {
      return var0 == PathType.FENCE || var0 == PathType.DOOR_WOOD_CLOSED || var0 == PathType.DOOR_IRON_CLOSED;
   }

   public static double getFloorLevel(BlockGetter var0, BlockPos var1) {
      BlockPos var2 = var1.below();
      VoxelShape var3 = var0.getBlockState(var2).getCollisionShape(var0, var2);
      return var2.getY() + (var3.isEmpty() ? 0.0 : var3.max(Axis.Y));
   }

   public static PathType getPathTypeStatic(PathfindingContext var0, MutableBlockPos var1) {
      int var2 = var1.getX();
      int var3 = var1.getY();
      int var4 = var1.getZ();
      PathType var5 = var0.getPathTypeFromState(var2, var3, var4);
      if (var5 == PathType.OPEN && var3 >= var0.level().getMinY() + 1) {
         return switch (var0.getPathTypeFromState(var2, var3 - 1, var4)) {
            case OPEN, WATER, LAVA, WALKABLE -> PathType.OPEN;
            case FIRE -> PathType.FIRE;
            case DAMAGING -> PathType.DAMAGING;
            case STICKY_HONEY -> PathType.STICKY_HONEY;
            case POWDER_SNOW -> PathType.ON_TOP_OF_POWDER_SNOW;
            case DAMAGE_CAUTIOUS -> PathType.DAMAGE_CAUTIOUS;
            case TRAPDOOR -> PathType.ON_TOP_OF_TRAPDOOR;
            default -> checkNeighbourBlocks(var0, var2, var3, var4, PathType.WALKABLE);
         };
      } else {
         return var5;
      }
   }
}
