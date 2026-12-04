package com.sheldera.practicebot.x;

import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

public final class si {
   private static final int cVw = 3;
   private static final long cVx = 250L;
   private static final double[][] cVy = new double[][]{
      {0.0, 0.0}, {0.3, 0.0}, {-0.3, 0.0}, {0.0, 0.3}, {0.0, -0.3}, {0.2, 0.2}, {-0.2, 0.2}, {0.2, -0.2}, {-0.2, -0.2}
   };
   private final rl cVz;

   public si(rl var1) {
      this.cVz = var1;
   }

   public void k(Player var1, sR var2) {
      double var3 = var1.getHealth();
      if (var3 < var2.cww - 0.5) {
         var2.daf = 0;
      } else {
         var2.daf++;
      }

      var2.cww = var3;
   }

   public boolean C(Player var1) {
      return this.d(var1, this.cVz.z0(var1));
   }

   public boolean d(Player var1, boolean var2) {
      Location var3 = var1.getLocation();
      World var4 = var3.getWorld();
      if (var4 == null) {
         return var1.isOnGround();
      } else if (var2) {
         return false;
      } else {
         double var5 = var1.getVelocity().getY();
         if (var5 < -0.4) {
            return false;
         } else {
            double var7 = var3.getY();
            int var9 = (int)Math.floor(var7 - 0.05);

            for (double[] var13 : cVy) {
               Block var14 = this.cVz.c(var4, (int)Math.floor(var3.getX() + var13[0]), var9, (int)Math.floor(var3.getZ() + var13[1]));
               if (var14.getType().isSolid()) {
                  double var15 = var14.getY() + 1.0;
                  if (var7 >= var15 - 0.03 && var7 <= var15 + 0.3) {
                     return true;
                  }
               }
            }

            return var1.isOnGround();
         }
      }
   }

   public void a(Player var1, sR var2, Vector var3, long var4, boolean var6) {
      double var7 = var3.length();
      double var9 = Math.sqrt(var3.getX() * var3.getX() + var3.getZ() * var3.getZ());
      if (var2.cew) {
         if (var6 && var9 < 0.4) {
            var2.cew = false;
            var2.daa = 0L;
            var2.dae = false;
            var2.ddC = false;
            var2.dab = var3.clone();
            var2.ddB = var7;
         } else {
            if (var4 - var2.daa > 2500L) {
               var2.cew = false;
               var2.daa = 0L;
               var2.dae = false;
               var2.ddC = false;
            }

            var2.dab = var3.clone();
            var2.ddB = var7;
         }
      } else if (var6 && var4 - var2.dew < 250L) {
         var2.dab = var3.clone();
         var2.ddB = var7;
      } else {
         boolean var11 = false;
         boolean var12 = var4 - var2.dac < 400L;
         if (var2.dab != null && !var12) {
            double var13 = var3.getY() - var2.dab.getY();
            double var15 = Math.sqrt(var2.dab.getX() * var2.dab.getX() + var2.dab.getZ() * var2.dab.getZ());
            double var17 = var9 - var15;
            if (var13 > 0.7) {
               var11 = true;
               var2.ddC = true;
            }

            if (var17 > 0.7) {
               var11 = true;
               var2.ddC = true;
            }
         }

         if ((var3.getY() > 0.9 || var7 > 1.3) && !var12) {
            var11 = true;
            var2.ddC = true;
         }

         if (var11) {
            var2.cew = true;
            var2.daa = var4;
            var2.cZZ = 0;
            var2.ceb = 0;
            var2.ddH = 0;
         }

         var2.dab = var3.clone();
         var2.ddB = var7;
      }
   }
}
