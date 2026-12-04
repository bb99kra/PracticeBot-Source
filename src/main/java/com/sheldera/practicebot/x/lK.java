package com.sheldera.practicebot.x;

import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2BooleanMap;
import it.unimi.dsi.fastutil.objects.Object2BooleanOpenHashMap;
import java.util.EnumSet;
import java.util.Set;
import net.minecraft.core.BlockPosition;
import net.minecraft.core.EnumDirection;
import net.minecraft.core.BlockPosition.MutableBlockPosition;
import net.minecraft.core.EnumDirection.EnumAxis;
import net.minecraft.core.EnumDirection.EnumDirectionLimit;
import net.minecraft.tags.TagsFluid;
import net.minecraft.util.MathHelper;
import net.minecraft.world.entity.EntityInsentient;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.level.ChunkCache;
import net.minecraft.world.level.IBlockAccess;
import net.minecraft.world.level.ICollisionAccess;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.world.level.material.FluidTypes;
import net.minecraft.world.level.pathfinder.PathDestination;
import net.minecraft.world.level.pathfinder.PathMode;
import net.minecraft.world.level.pathfinder.PathPoint;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.level.pathfinder.PathfindingContext;
import net.minecraft.world.phys.AxisAlignedBB;
import net.minecraft.world.phys.Vec3D;
import net.minecraft.world.phys.shapes.VoxelShape;

public class lK extends lM {
   private final Object2BooleanMap bOQ = new Object2BooleanOpenHashMap();
   protected float oldWaterCost;
   private final Long2ObjectMap bOR = new Long2ObjectOpenHashMap();
   private final PathPoint[] bOS = new PathPoint[EnumDirectionLimit.a.b()];
   public static final double SPACE_BETWEEN_WALL_POSTS = 0.5;

   private boolean a(PathPoint var1) {
      AxisAlignedBB var2 = this.mob.dj();
      Vec3D var3 = new Vec3D(var1.a - this.mob.dP() + var2.b() / 2.0, var1.b - this.mob.dR() + var2.c() / 2.0, var1.c - this.mob.dV() + var2.d() / 2.0);
      int var4 = MathHelper.e(var3.g() / var2.a());
      var3 = var3.c(1.0F / var4);

      for (int var5 = 1; var5 <= var4; var5++) {
         var2 = var2.c(var3);
         if (this.a(var2)) {
            return false;
         }
      }

      return true;
   }

   protected boolean canStartAt(BlockPosition var1) {
      PathType var2 = this.getCachedPathType(var1.u(), var1.v(), var1.w());
      return var2 != PathType.b && this.mvmt.getPathfindingMalus(var2) >= 0.0F;
   }

   @Override
   public void b() {
      this.mvmt.setPathfindingMalus(PathType.j, this.oldWaterCost);
      this.bOR.clear();
      this.bOQ.clear();
      super.b();
   }

   protected PathPoint findAcceptedNode(int var1, int var2, int var3, int var4, double var5, EnumDirection var7, PathType var8) {
      PathPoint var9 = null;
      MutableBlockPosition var10 = new MutableBlockPosition();
      double var11 = this.getFloorLevel(var10.d(var1, var2, var3));
      if (var11 - var5 > this.ti()) {
         return null;
      } else {
         PathType var13 = this.getCachedPathType(var1, var2, var3);
         float var14 = this.mvmt.getPathfindingMalus(var13);
         if (var14 >= 0.0F) {
            var9 = this.a(var1, var2, var3, var13, var14);
         }

         if (a(var8) && var9 != null && var9.k >= 0.0F && !this.a(var9)) {
            var9 = null;
         }

         if (var13 != PathType.c && (!this.isAmphibious() || var13 != PathType.j)) {
            if ((var9 == null || var9.k < 0.0F)
               && var4 > 0
               && (var13 != PathType.h || this.g())
               && var13 != PathType.m
               && var13 != PathType.e
               && var13 != PathType.f) {
               var9 = this.a(var1, var2, var3, var4, var5, var7, var8, var10);
            } else if (!this.isAmphibious() && var13 == PathType.j && !this.f()) {
               var9 = this.a(var1, var2, var3, var9);
            } else if (var13 == PathType.b) {
               var9 = this.aa(var1, var2, var3);
            } else if (a(var13) && var9 == null) {
               var9 = this.a(var1, var2, var3, var13);
            }
         }

         return var9;
      }
   }

   private PathPoint z(int var1, int var2, int var3) {
      PathPoint var4 = this.c(var1, var2, var3);
      var4.l = PathType.a;
      var4.k = -1.0F;
      return var4;
   }

   protected PathType getCachedPathType(int var1, int var2, int var3) {
      return (PathType)this.bOR.computeIfAbsent(BlockPosition.a(var1, var2, var3), var4 -> this.getPathTypeOfMob(this.b, var1, var2, var3, this.mob));
   }

   private PathPoint a(int var1, int var2, int var3, PathType var4) {
      PathPoint var5 = this.c(var1, var2, var3);
      var5.i = true;
      var5.l = var4;
      var5.k = var4.a();
      return var5;
   }

   protected double getFloorLevel(BlockPosition var1) {
      ICollisionAccess var2 = this.b.a();
      return (this.f() || this.isAmphibious()) && var2.b_(var1).a(TagsFluid.a) ? var1.v() + 0.5 : getFloorLevel(var2, var1);
   }

   private double ti() {
      return Math.max(1.125, (double)this.mob.eg());
   }

   public int a(PathPoint[] var1, PathPoint var2) {
      int var3 = 0;
      int var4 = 0;
      PathType var5 = this.getCachedPathType(var2.a, var2.b + 1, var2.c);
      PathType var6 = this.getCachedPathType(var2.a, var2.b, var2.c);
      if (this.mvmt.getPathfindingMalus(var5) >= 0.0F && var6 != PathType.w) {
         var4 = MathHelper.b(Math.max(1.0F, this.mob.eg()));
      }

      double var7 = this.getFloorLevel(new BlockPosition(var2.a, var2.b, var2.c));

      for (EnumDirection var10 : EnumDirectionLimit.a) {
         PathPoint var11 = this.findAcceptedNode(var2.a + var10.j(), var2.b, var2.c + var10.l(), var4, var7, var10, var6);
         this.bOS[var10.e()] = var11;
         if (this.isNeighborValid(var11, var2)) {
            var1[var3++] = var11;
         }
      }

      for (EnumDirection var14 : EnumDirectionLimit.a) {
         EnumDirection var15 = var14.h();
         if (this.isDiagonalValid(var2, this.bOS[var14.e()], this.bOS[var15.e()])) {
            PathPoint var12 = this.findAcceptedNode(var2.a + var14.j() + var15.j(), var2.b, var2.c + var14.l() + var15.l(), var4, var7, var14, var6);
            if (this.isDiagonalValid(var12)) {
               var1[var3++] = var12;
            }
         }
      }

      return var3;
   }

   private PathPoint a(int var1, int var2, int var3, PathType var4, float var5) {
      PathPoint var6 = this.c(var1, var2, var3);
      var6.l = var4;
      var6.k = Math.max(var6.k, var5);
      return var6;
   }

   public PathType a(PathfindingContext var1, int var2, int var3, int var4) {
      return getPathTypeStatic(var1, new MutableBlockPosition(var2, var3, var4));
   }

   public PathType getPathTypeOfMob(PathfindingContext var1, int var2, int var3, int var4, EntityLiving var5) {
      Set var6 = this.getPathTypeWithinMobBB(var1, var2, var3, var4);
      if (var6.contains(PathType.h)) {
         return PathType.h;
      } else if (var6.contains(PathType.m)) {
         return PathType.m;
      } else {
         PathType var7 = PathType.a;

         for (PathType var9 : var6) {
            if (this.mvmt.getPathfindingMalus(var9) < 0.0F) {
               return var9;
            }

            if (this.mvmt.getPathfindingMalus(var9) >= this.mvmt.getPathfindingMalus(var7)) {
               var7 = var9;
            }
         }

         return this.e <= 1 && var7 != PathType.b && this.mvmt.getPathfindingMalus(var7) == 0.0F && this.a(var1, var2, var3, var4) == PathType.b
            ? PathType.b
            : var7;
      }
   }

   public PathType a(PathfindingContext var1, int var2, int var3, int var4, EntityInsentient var5) {
      Set var6 = this.getPathTypeWithinMobBB(var1, var2, var3, var4);
      if (var6.contains(PathType.h)) {
         return PathType.h;
      } else if (var6.contains(PathType.m)) {
         return PathType.m;
      } else {
         PathType var7 = PathType.a;

         for (PathType var9 : var6) {
            if (var5.a(var9) < 0.0F) {
               return var9;
            }

            if (var5.a(var9) >= var5.a(var7)) {
               var7 = var9;
            }
         }

         return this.e <= 1 && var7 != PathType.b && var5.a(var7) == 0.0F && this.a(var1, var2, var3, var4) == PathType.b ? PathType.b : var7;
      }
   }

   public Set getPathTypeWithinMobBB(PathfindingContext var1, int var2, int var3, int var4) {
      EnumSet var5 = EnumSet.noneOf(PathType.class);

      for (int var6 = 0; var6 < this.e; var6++) {
         for (int var7 = 0; var7 < this.f; var7++) {
            for (int var8 = 0; var8 < this.g; var8++) {
               int var9 = var6 + var2;
               int var10 = var7 + var3;
               int var11 = var8 + var4;
               PathType var12 = this.a(var1, var9, var10, var11);
               BlockPosition var13 = this.mob.dK();
               boolean var14 = this.d();
               if (var12 == PathType.s && this.e() && var14) {
                  var12 = PathType.d;
               }

               if (var12 == PathType.r && !var14) {
                  var12 = PathType.a;
               }

               if (var12 == PathType.l
                  && this.a(var1, var13.u(), var13.v(), var13.w()) != PathType.l
                  && this.a(var1, var13.u(), var13.v() - 1, var13.w()) != PathType.l) {
                  var12 = PathType.m;
               }

               var5.add(var12);
            }
         }
      }

      return var5;
   }

   public PathPoint a() {
      MutableBlockPosition var1 = new MutableBlockPosition();
      int var2 = this.mob.dQ();
      IBlockData var3 = this.b.a(var1.b(this.mob.dP(), var2, this.mob.dV()));
      if (!this.mob.a(var3.y())) {
         if (this.f() && this.mob.by()) {
            while (true) {
               if (!var3.a(Blocks.J) && var3.y() != FluidTypes.c.a(false)) {
                  var2--;
                  break;
               }

               var3 = this.b.a(var1.b(this.mob.dP(), ++var2, this.mob.dV()));
            }
         } else if (this.mob.aV()) {
            var2 = MathHelper.c(this.mob.dR() + 0.5);
         } else {
            var1.b(this.mob.dP(), this.mob.dR() + 1.0, this.mob.dV());

            while (var1.v() > this.b.a().K_()) {
               var2 = var1.v();
               var1.q(var1.v() - 1);
               IBlockData var4 = this.b.a(var1);
               if (!var4.l() && !var4.a(PathMode.a)) {
                  break;
               }
            }
         }
      } else {
         while (this.mob.a(var3.y())) {
            var3 = this.b.a(var1.b(this.mob.dP(), ++var2, this.mob.dV()));
         }

         var2--;
      }

      BlockPosition var6 = this.mob.dK();
      if (!this.canStartAt(var1.d(var6.u(), var2, var6.w()))) {
         AxisAlignedBB var5 = this.mob.dj();
         if (this.canStartAt(var1.b(var5.a, var2, var5.c))
            || this.canStartAt(var1.b(var5.a, var2, var5.f))
            || this.canStartAt(var1.b(var5.d, var2, var5.c))
            || this.canStartAt(var1.b(var5.d, var2, var5.f))) {
            return this.getStartNode(var1);
         }
      }

      return this.getStartNode(new BlockPosition(var6.u(), var2, var6.w()));
   }

   protected PathPoint getStartNode(BlockPosition var1) {
      PathPoint var2 = this.b(var1);
      var2.l = this.getCachedPathType(var2.a, var2.b, var2.c);
      var2.k = this.mvmt.getPathfindingMalus(var2.l);
      return var2;
   }

   public PathDestination a(double var1, double var3, double var5) {
      return this.b(var1, var3, var5);
   }

   private boolean a(AxisAlignedBB var1) {
      return this.bOQ.computeIfAbsent(var1, var2 -> !this.b.a().a(this.mob, var1));
   }

   protected boolean isAmphibious() {
      return false;
   }

   protected boolean isDiagonalValid(PathPoint var1) {
      return var1 != null && !var1.i && var1.l != PathType.d ? var1.k >= 0.0F : false;
   }

   protected boolean isDiagonalValid(PathPoint var1, PathPoint var2, PathPoint var3) {
      if (var3 == null || var2 == null || var3.b > var1.b || var2.b > var1.b) {
         return false;
      } else if (var2.l != PathType.d && var3.l != PathType.d) {
         boolean var4 = var3.l == PathType.h && var2.l == PathType.h && this.mob.dF() < 0.5;
         return (var3.b < var1.b || var3.k >= 0.0F || var4) && (var2.b < var1.b || var2.k >= 0.0F || var4);
      } else {
         return false;
      }
   }

   protected boolean isNeighborValid(PathPoint var1, PathPoint var2) {
      return var1 != null && !var1.i && (var1.k >= 0.0F || var2.k < 0.0F);
   }

   @Override
   public void prepare(ChunkCache var1, EntityLiving var2) {
      super.prepare(var1, var2);
      this.oldWaterCost = this.mvmt.getPathfindingMalus(PathType.j);
   }

   @Override
   public void a(ChunkCache var1, EntityInsentient var2) {
      super.a(var1, var2);
      this.oldWaterCost = this.mvmt.getPathfindingMalus(PathType.j);
   }

   private PathPoint aa(int var1, int var2, int var3) {
      for (int var4 = var2 - 1; var4 >= this.mob.ao().K_(); var4--) {
         if (var2 - var4 > this.mob.cW()) {
            return this.z(var1, var4, var3);
         }

         PathType var5 = this.getCachedPathType(var1, var4, var3);
         float var6 = this.mvmt.getPathfindingMalus(var5);
         if (var5 != PathType.b) {
            if (var6 >= 0.0F) {
               return this.a(var1, var4, var3, var5, var6);
            }

            return this.z(var1, var4, var3);
         }
      }

      return this.z(var1, var2, var3);
   }

   private PathPoint a(int var1, int var2, int var3, PathPoint var4) {
      var2--;

      while (var2 > this.mob.ao().K_()) {
         PathType var5 = this.getCachedPathType(var1, var2, var3);
         if (var5 != PathType.j) {
            return var4;
         }

         var4 = this.a(var1, var2, var3, var5, this.mvmt.getPathfindingMalus(var5));
         var2--;
      }

      return var4;
   }

   private PathPoint a(int var1, int var2, int var3, int var4, double var5, EnumDirection var7, PathType var8, MutableBlockPosition var9) {
      PathPoint var10 = this.findAcceptedNode(var1, var2 + 1, var3, var4 - 1, var5, var7, var8);
      if (var10 == null) {
         return null;
      } else if (!(this.mob.dF() >= 1.0F) && (var10.l == PathType.b || var10.l == PathType.c)) {
         double var11 = var1 - var7.j() + 0.5;
         double var13 = var3 - var7.l() + 0.5;
         double var15 = this.mob.dF() / 2.0;
         AxisAlignedBB var17 = new AxisAlignedBB(
            var11 - var15,
            this.getFloorLevel(var9.b(var11, var2 + 1, var13)) + 0.001,
            var13 - var15,
            var11 + var15,
            this.mob.dG() + this.getFloorLevel(var9.b(var10.a, var10.b, var10.c)) - 0.002,
            var13 + var15
         );
         return this.a(var17) ? null : var10;
      } else {
         return var10;
      }
   }

   public static PathType checkNeighbourBlocks(PathfindingContext var0, int var1, int var2, int var3, PathType var4) {
      for (int var5 = -1; var5 <= 1; var5++) {
         for (int var6 = -1; var6 <= 1; var6++) {
            for (int var7 = -1; var7 <= 1; var7++) {
               if (var5 != 0 || var7 != 0) {
                  PathType var8 = var0.a(var1 + var5, var2 + var6, var3 + var7);
                  if (var8 == PathType.q) {
                     return PathType.p;
                  }

                  if (var8 == PathType.o || var8 == PathType.i) {
                     return PathType.n;
                  }

                  if (var8 == PathType.j) {
                     return PathType.k;
                  }

                  if (var8 == PathType.y) {
                     return PathType.y;
                  }
               }
            }
         }
      }

      return var4;
   }

   private static boolean a(PathType var0) {
      return var0 == PathType.h || var0 == PathType.s || var0 == PathType.t;
   }

   public static double getFloorLevel(IBlockAccess var0, BlockPosition var1) {
      BlockPosition var2 = var1.e();
      VoxelShape var3 = var0.a_(var2).g(var0, var2);
      return var2.v() + (var3.c() ? 0.0 : var3.c(EnumAxis.b));
   }

   public static PathType getPathTypeStatic(PathfindingContext var0, MutableBlockPosition var1) {
      int var2 = var1.u();
      int var3 = var1.v();
      int var4 = var1.w();
      PathType var5 = var0.a(var2, var3, var4);
      if (var5 == PathType.b && var3 >= var0.a().K_() + 1) {
         return switch (var0.a(var2, var3 - 1, var4)) {
            case b, j, i, c -> PathType.b;
            case o -> PathType.o;
            case q -> PathType.q;
            case w -> PathType.w;
            case f -> PathType.g;
            case y -> PathType.y;
            case e -> PathType.z;
            default -> checkNeighbourBlocks(var0, var2, var3, var4, PathType.c);
         };
      } else {
         return var5;
      }
   }
}
