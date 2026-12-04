package com.sheldera.practicebot.x;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import net.minecraft.core.BlockPosition;
import net.minecraft.util.profiling.GameProfilerFiller;
import net.minecraft.util.profiling.Profiler;
import net.minecraft.util.profiling.metrics.MetricCategory;
import net.minecraft.world.entity.EntityInsentient;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.level.ChunkCache;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.level.pathfinder.PathDestination;
import net.minecraft.world.level.pathfinder.PathEntity;
import net.minecraft.world.level.pathfinder.PathPoint;
import net.minecraft.world.level.pathfinder.Pathfinder;

public class lN extends Pathfinder {
   private final int bOU;
   private final PathPoint[] bOV = new PathPoint[32];
   private final lK bOW;
   private final Path bOX = new Path();

   public lN(lK var1, int var2) {
      super(var1, var2);
      this.bOW = var1;
      this.bOU = var2;
   }

   private PathEntity a(PathPoint var1, Map<PathDestination, BlockPosition> var2, float var3, int var4, float var5) {
      GameProfilerFiller var6 = Profiler.a();
      var6.a(bOY);
      var6.a(MetricCategory.a);
      Set var7 = var2.keySet();
      var1.e = 0.0F;
      var1.f = this.a(var1, var7);
      var1.g = var1.f;
      this.bOX.a();
      this.bOX.a(var1);
      ImmutableSet var8 = ImmutableSet.of();
      int var9 = 0;
      HashSet var10 = Sets.newHashSetWithExpectedSize(var7.size());
      int var11 = (int)(this.bOU * var5);

      while (!this.bOX.e()) {
         if (++var9 >= var11) {
            break;
         }

         PathPoint var12 = this.bOX.c();
         var12.i = true;

         for (PathDestination var14 : var7) {
            if (var12.d(var14) <= var4) {
               var14.e();
               var10.add(var14);
            }
         }

         if (!var10.isEmpty()) {
            break;
         }

         if (!(var12.a(var1) >= var3)) {
            int var20 = this.bOW.a(this.bOV, var12);

            for (int var15 = 0; var15 < var20; var15++) {
               PathPoint var16 = this.bOV[var15];
               float var17 = this.a(var12, var16);
               var16.j = var12.j + var17;
               float var18 = var12.e + var17 + var16.k;
               if (var16.j < var3 && (!var16.c() || var18 < var16.e)) {
                  var16.h = var12;
                  var16.e = var18;
                  var16.f = this.a(var16, var7) * 1.5F;
                  if (var16.c()) {
                     this.bOX.a(var16, var16.e + var16.f);
                  } else {
                     var16.g = var16.e + var16.f;
                     this.bOX.a(var16);
                  }
               }
            }
         }
      }

      Optional var19 = !var10.isEmpty()
         ? var10.stream().map(var2x -> this.a(var2x.d(), (BlockPosition)var2.get(var2x), true)).min(Comparator.comparingInt(PathEntity::e))
         : this.getFallbackDestinations(var2, var7);
      var6.c();
      return var19.isEmpty() ? null : (PathEntity)var19.get();
   }

   public PathEntity findPath(ChunkCache var1, EntityLiving var2, Set<BlockPosition> var3, float var4, int var5, float var6) {
      this.bOX.a();
      this.bOW.prepare(var1, var2);
      PathPoint var7 = this.bOW.a();
      if (var7 == null) {
         return null;
      } else {
         Map var8 = var3.stream().collect(Collectors.toMap(var1x -> this.bOW.a(var1x.u(), var1x.v(), var1x.w()), Function.identity()));
         PathEntity var9 = this.a(var7, var8, var4, var5, var6);
         this.bOW.b();
         return var9;
      }
   }

   public PathEntity a(ChunkCache var1, EntityInsentient var2, Set<BlockPosition> var3, float var4, int var5, float var6) {
      this.bOX.a();
      this.bOW.a(var1, var2);
      PathPoint var7 = this.bOW.a();
      if (var7 == null) {
         return null;
      } else {
         Map var8 = var3.stream().collect(Collectors.toMap(var1x -> this.bOW.a(var1x.u(), var1x.v(), var1x.w()), Function.identity()));
         PathEntity var9 = this.a(var7, var8, var4, var5, var6);
         this.bOW.b();
         return var9;
      }
   }

   private float a(PathPoint var1, Set<PathDestination> var2) {
      float var3 = Float.MAX_VALUE;

      for (PathDestination var6 : var2) {
         float var4 = var1.a(var6);
         var6.a(var4, var1);
         var3 = Math.min(var4, var3);
      }

      return var3;
   }

   public Optional<PathEntity> getFallbackDestinations(Map<PathDestination, BlockPosition> var1, Set<PathDestination> var2) {
      return gw.DISABLE_MC_NAVIGATION_FALLBACK.asBoolean()
         ? Optional.empty()
         : var2.stream()
            .map(var2x -> this.a(var2x.d(), (BlockPosition)var1.get(var2x), false))
            .min(Comparator.comparingDouble(PathEntity::m).thenComparingInt(PathEntity::e));
   }

   private PathEntity a(PathPoint var1, BlockPosition var2, boolean var3) {
      ArrayList var4 = new ArrayList();
      PathPoint var5 = var1;
      var4.add(0, var1);

      while (var5.h != null) {
         var5 = var5.h;
         var4.add(0, var5);
      }

      return new PathEntity(var4, var2, var3);
   }
}
