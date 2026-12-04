package com.sheldera.practicebot.x;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.AbstractMap.SimpleEntry;
import java.util.Map.Entry;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.PathNavigationRegion;
import net.minecraft.world.level.pathfinder.BinaryHeap;
import net.minecraft.world.level.pathfinder.Node;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.level.pathfinder.PathFinder;
import net.minecraft.world.level.pathfinder.Target;

public class no extends PathFinder {
   private final int bWT;
   private final Node[] bWU = new Node[32];
   private final nl bWV;
   private final BinaryHeap bWW = new BinaryHeap();

   public no(nl var1, int var2) {
      super(var1, var2);
      this.bWV = var1;
      this.bWT = var2;
   }

   private Path a(Node var1, List<Entry<Target, BlockPos>> var2, float var3, int var4, float var5) {
      var1.g = 0.0F;
      var1.h = this.a(var1, var2);
      var1.f = var1.h;
      this.bWW.clear();
      this.bWW.insert(var1);
      int var6 = 0;
      ArrayList var7 = Lists.newArrayListWithExpectedSize(var2.size());
      int var8 = (int)(this.bWT * var5);

      while (!this.bWW.isEmpty()) {
         if (++var6 >= var8) {
            break;
         }

         Node var9 = this.bWW.pop();
         var9.closed = true;
         int var10 = 0;

         for (int var11 = var2.size(); var10 < var11; var10++) {
            Entry var12 = (Entry)var2.get(var10);
            Target var13 = (Target)var12.getKey();
            if (var9.distanceManhattan(var13) <= var4) {
               var13.setReached();
               var7.add(var12);
            }
         }

         if (!var7.isEmpty()) {
            break;
         }

         if (!(var9.distanceTo(var1) >= var3)) {
            var10 = this.bWV.getNeighbors(this.bWU, var9);

            for (int var18 = 0; var18 < var10; var18++) {
               Node var20 = this.bWU[var18];
               float var22 = this.distance(var9, var20);
               var20.walkedDistance = var9.walkedDistance + var22;
               float var14 = var9.g + var22 + var20.costMalus;
               if (var20.walkedDistance < var3 && (!var20.inOpenSet() || var14 < var20.g)) {
                  var20.cameFrom = var9;
                  var20.g = var14;
                  var20.h = this.a(var20, var2) * 1.5F;
                  if (var20.inOpenSet()) {
                     this.bWW.changeCost(var20, var20.g + var20.h);
                  } else {
                     var20.f = var20.g + var20.h;
                     this.bWW.insert(var20);
                  }
               }
            }
         }
      }

      Path var15 = null;
      boolean var17 = var7.isEmpty();
      Comparator var19 = var17
         ? Comparator.comparingInt(Path::getNodeCount)
         : Comparator.comparingDouble(Path::getDistToTarget).thenComparingInt(Path::getNodeCount);

      for (Entry var23 : !var17 ? var2 : (gw.DISABLE_MC_NAVIGATION_FALLBACK.asBoolean() ? List.of() : var7)) {
         Path var24 = this.a(((Target)var23.getKey()).getBestNode(), (BlockPos)var23.getValue(), !var17);
         if (var15 == null || var19.compare(var24, var15) < 0) {
            var15 = var24;
         }
      }

      return var15;
   }

   public Path findPath(PathNavigationRegion var1, LivingEntity var2, Set<BlockPos> var3, float var4, int var5, float var6) {
      this.bWW.clear();
      this.bWV.prepare(var1, var2);
      Node var7 = this.bWV.getStart();
      if (var7 == null) {
         return null;
      } else {
         ArrayList var8 = Lists.newArrayList();

         for (BlockPos var10 : var3) {
            var8.add(new SimpleEntry<>(this.bWV.getTarget(var10.getX(), var10.getY(), var10.getZ()), var10));
         }

         Path var11 = this.a(var7, var8, var4, var5, var6);
         this.bWV.done();
         return var11;
      }
   }

   public Path findPath(PathNavigationRegion var1, Mob var2, Set<BlockPos> var3, float var4, int var5, float var6) {
      this.bWW.clear();
      this.bWV.prepare(var1, var2);
      Node var7 = this.bWV.getStart();
      if (var7 == null) {
         return null;
      } else {
         ArrayList var8 = Lists.newArrayList();

         for (BlockPos var10 : var3) {
            var8.add(new SimpleEntry<>(this.bWV.getTarget(var10.getX(), var10.getY(), var10.getZ()), var10));
         }

         Path var11 = this.a(var7, var8, var4, var5, var6);
         this.bWV.done();
         return var11;
      }
   }

   private float a(Node var1, List<Entry<Target, BlockPos>> var2) {
      float var3 = Float.MAX_VALUE;
      int var4 = 0;

      for (int var5 = var2.size(); var4 < var5; var4++) {
         Target var6 = (Target)((Entry)var2.get(var4)).getKey();
         float var7 = var1.distanceTo(var6);
         var6.updateBest(var7, var1);
         var3 = Math.min(var7, var3);
      }

      return var3;
   }

   private Path a(Node var1, BlockPos var2, boolean var3) {
      ArrayList var4 = new ArrayList();
      Node var5 = var1;
      var4.add(0, var1);

      while (var5.cameFrom != null) {
         var5 = var5.cameFrom;
         var4.add(0, var5);
      }

      return new Path(var4, var2, var3);
   }
}
