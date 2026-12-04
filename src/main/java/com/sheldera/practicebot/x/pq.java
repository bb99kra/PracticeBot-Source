package com.sheldera.practicebot.x;

import org.bukkit.FluidCollisionMode;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.Vector;

public final class pq {
   private pq() {
   }

   public static boolean i(Player var0, Player var1) {
      if (var0 != null && var1 != null && var0.getWorld() != null && var0.getWorld() == var1.getWorld()) {
         Location var2 = var0.getEyeLocation();
         Location var3 = var1.getEyeLocation();
         Vector var4 = var3.toVector().subtract(var2.toVector());
         double var5 = var4.length();
         if (var5 < 0.15) {
            return true;
         } else {
            RayTraceResult var7 = var2.getWorld().rayTraceBlocks(var2, var4.normalize(), Math.max(0.0, var5 - 0.35), FluidCollisionMode.NEVER, true);
            return var7 == null || var7.getHitBlock() == null;
         }
      } else {
         return false;
      }
   }
}
