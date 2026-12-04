package com.sheldera.nexusnpc.api.ai.goals;

import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.nexusnpc.api.astar.pathfinder.MinecraftBlockExaminer;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.practicebot.x.bg;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import java.util.Random;
import java.util.function.Function;
import java.util.function.Supplier;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.event.Listener;

public class WanderGoal implements Behavior, Listener {
   private int delay;
   private int apZ;
   private Function<Block, Boolean> filter;
   private boolean aqa;
   private int aqb;
   private final NPC aqc;
   private boolean pathfind;
   private boolean apl;
   private final Function<NPC, Location> aqd;
   private Location apT;
   private int xrange;
   private int yrange;
   private static final Random aqe = new Random();

   WanderGoal(
      NPC var1,
      boolean var2,
      int var3,
      int var4,
      Supplier<bg<Boolean>> var5,
      Supplier<Object> var6,
      int var7,
      Function<Block, Boolean> var8,
      Function<NPC, Location> var9
   ) {
      this.aqc = var1;
      this.pathfind = var2;
      this.xrange = var3;
      this.yrange = var4;
      this.delay = var7;
      this.aqd = var9;
      this.filter = var8 == null ? var3x -> {
         if (!var1.jn().iI().iP() || !MinecraftBlockExaminer.c(var3x.getRelative(BlockFace.UP)) && !MinecraftBlockExaminer.c(var3x.getRelative(0, 2, 0))) {
            if (var6 != null) {
               Object var4x = var6.get();
               if (var4x != null) {
                  try {
                     if (!((ProtectedRegion)var4x).contains(BukkitAdapter.asBlockVector(var3x.getLocation()))) {
                        return false;
                     }
                  } catch (Throwable var6x) {
                     var6x.printStackTrace();
                  }
               }
            }

            if (var5 != null) {
               long[] var7x = new long[]{var3x.getX(), var3x.getY(), var3x.getZ()};
               if (var5.get() != null && !((bg)var5.get()).k(var7x, var7x).hasNext()) {
                  return false;
               }
            }

            return true;
         } else {
            return false;
         }
      } : var8;
   }

   private Location jr() {
      return this.aqd != null
         ? this.aqd.apply(this.aqc)
         : MinecraftBlockExaminer.a(this.aqc.nr(), this.pathfind ? this.xrange : 1, this.pathfind ? this.yrange : 1, this.filter, aqe);
   }

   public void pause() {
      this.apl = true;
      if (this.apT != null) {
         if (this.pathfind) {
            this.aqc.jn().cancelNavigation();
         } else {
            this.aqc.h(null);
         }
      }
   }

   @Override
   public void reset() {
      this.apT = null;
      this.aqb = 0;
      this.apZ = this.delay;
      this.aqa = false;
   }

   @Override
   public BehaviorStatus run() {
      if (!this.apl && !this.aqa) {
         if (this.pathfind) {
            if (!this.aqc.jn().isNavigating()) {
               return BehaviorStatus.SUCCESS;
            }
         } else {
            if (this.apT.getWorld() != this.aqc.jw().getWorld()) {
               return BehaviorStatus.SUCCESS;
            }

            if (!(this.aqc.jw().getLocation().distance(this.apT) >= 0.1)) {
               return BehaviorStatus.SUCCESS;
            }

            this.aqc.h(this.apT);
            if (this.aqb-- <= 0) {
               this.aqc.h(null);
               return BehaviorStatus.SUCCESS;
            }
         }

         return BehaviorStatus.RUNNING;
      } else {
         return BehaviorStatus.SUCCESS;
      }
   }

   public void setDelay(int var1) {
      this.delay = var1;
      this.apZ = var1;
      this.aqa = true;
   }

   public void v(boolean var1) {
      this.pathfind = var1;
      this.aqa = true;
   }

   public void s(int var1, int var2) {
      this.xrange = var1;
      this.yrange = var2;
      this.aqa = true;
   }

   @Override
   public boolean shouldExecute() {
      if (this.aqc.nv() && !this.aqc.jn().isNavigating() && !this.apl && this.apZ-- <= 0) {
         Location var1 = this.jr();
         if (var1 == null) {
            return false;
         } else {
            if (this.pathfind) {
               this.aqc.jn().setTarget(var1);
               this.aqc.jn().iK().a(null);
               this.aqc.jn().iK().a(var1x -> this.aqa = true);
            } else {
               Random var2 = new Random();
               var1.setX(var1.getX() + var2.nextDouble() * 0.5);
               var1.setZ(var1.getZ() + var2.nextDouble() * 0.5);
               this.aqb = 20 + var2.nextInt(20);
            }

            this.apT = var1;
            return true;
         }
      } else {
         return false;
      }
   }

   public void js() {
      this.apl = false;
   }

   public static WanderGoal$Builder ab(NPC var0) {
      return new WanderGoal$Builder(var0);
   }
}
