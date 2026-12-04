package com.sheldera.practicebot.x;

import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.FluidCollisionMode;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.EnderCrystal;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.Vector;

public final class sN {
   private static final int cZh = 8192;
   private static final int cZi = 4096;
   private static final double[][] cZj = new double[][]{{0.3, 0.5, 0.0}, {-0.3, 0.5, 0.0}, {0.0, 0.5, 0.3}, {0.0, 0.5, -0.3}, {0.0, 0.2, 0.0}, {0.0, 0.8, 0.0}};
   private static final double[][] cZk = new double[][]{
      {0.0, 0.0, 0.0}, {0.28, 0.0, 0.0}, {-0.28, 0.0, 0.0}, {0.0, 0.0, 0.28}, {0.0, 0.0, -0.28}, {0.0, 0.28, 0.0}, {0.0, -0.28, 0.0}
   };
   private final sL cZl = new sL(8192);
   private final ThreadLocal<sO> cZm = ThreadLocal.withInitial(sO::new);
   private final rl cZn;

   public sN() {
      this(null);
   }

   public sN(rl var1) {
      this.cZn = var1;
   }

   public boolean a(Player var1, Location var2, qQ var3) {
      if (var1 != null && var2 != null && var3 != null) {
         Location var4 = var1.getEyeLocation();
         if (var4.getWorld() != null && var2.getWorld() != null && var4.getWorld().equals(var2.getWorld())) {
            Vector var5 = var4.getDirection();
            Vector var6 = var2.toVector().subtract(var4.toVector());
            return d(var5, var6, var3.HH());
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   static boolean d(Vector var0, Vector var1, double var2) {
      if (var2 >= 359.99) {
         return true;
      } else if (!(var2 <= 0.0) && var0 != null && var1 != null) {
         double var4 = var1.lengthSquared();
         double var6 = var0.lengthSquared();
         if (!(var4 < 1.0E-4) && !(var6 < 1.0E-4)) {
            double var8 = var0.dot(var1) / Math.sqrt(var6 * var4);
            double var10 = Math.cos(Math.toRadians(var2 * 0.5 + 1.0E-4));
            return var8 >= var10;
         } else {
            return true;
         }
      } else {
         return false;
      }
   }

   public boolean a(Player var1, Block var2, qQ var3) {
      return var2 != null && this.a(var1, var2.getLocation().add(0.5, 0.5, 0.5), var3);
   }

   public boolean n(Location var1, Location var2) {
      if (this.b(var1, var2.getX(), var2.getY() + 0.5, var2.getZ())) {
         return true;
      } else {
         int var3 = 0;

         for (double[] var7 : cZj) {
            if (this.b(var1, var2.getX() + var7[0], var2.getY() + var7[1], var2.getZ() + var7[2])) {
               if (++var3 >= 2) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   public boolean aa(Block var1) {
      if (var1 != null && var1.getWorld() != null) {
         int var2 = Bukkit.getCurrentTick();
         sO var3 = this.cW(var2);
         sP var4 = new sP(var1.getWorld().getUID(), var1.getX(), var1.getY(), var1.getZ());
         Boolean var5 = var3.cZo.get(var4);
         if (var5 != null) {
            return var5;
         } else {
            Location var6 = var1.getLocation().add(0.5, 0.5, 0.5);
            if (!Bukkit.isOwnedByCurrentRegion(var6, 1)) {
               return false;
            } else {
               boolean var7 = true;

               for (Entity var9 : var1.getWorld().getNearbyEntities(var6, 0.5, 0.5, 0.5)) {
                  if (Bukkit.isOwnedByCurrentRegion(var9) && (var9 instanceof Player || var9 instanceof EnderCrystal)) {
                     var7 = false;
                     break;
                  }
               }

               if (var3.cZo.size() < 4096) {
                  var3.cZo.put(var4, var7);
               }

               return var7;
            }
         }
      } else {
         return false;
      }
   }

   public double h(Location var1, Location var2) {
      double var3 = var1.getX() - var2.getX();
      double var5 = var1.getZ() - var2.getZ();
      return Math.sqrt(var3 * var3 + var5 * var5);
   }

   public boolean o(Location var1, Location var2) {
      return var1 != null && var2 != null && var1.getWorld() != null && var1.getWorld() == var2.getWorld()
         ? this.b(var1, var2.getX(), var2.getY(), var2.getZ())
         : false;
   }

   public boolean b(Location var1, double var2, double var4, double var6) {
      if (var1 != null && var1.getWorld() != null) {
         double var8 = var2 - var1.getX();
         double var10 = var4 - var1.getY();
         double var12 = var6 - var1.getZ();
         double var14 = var8 * var8 + var10 * var10 + var12 * var12;
         if (var14 < 0.01) {
            return true;
         } else {
            double var16 = Math.sqrt(var14);
            int var18 = Bukkit.getCurrentTick();
            UUID var19 = var1.getWorld().getUID();
            int var20 = sL.an(var1.getX());
            int var21 = sL.an(var1.getY());
            int var22 = sL.an(var1.getZ());
            int var23 = sL.an(var2);
            int var24 = sL.an(var4);
            int var25 = sL.an(var6);
            int var26 = sL.an(var16);
            int var27 = this.cZl
               .a(var18, var19, var20, var21, var22, var23, var24, var25, var26, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, 1);
            if (var27 != -1) {
               return var27 == 1;
            } else {
               RayTraceResult var28 = var1.getWorld()
                  .rayTraceBlocks(var1, new Vector(var8 / var16, var10 / var16, var12 / var16), var16, FluidCollisionMode.NEVER, true);
               boolean var29 = var28 == null;
               this.cZl
                  .a(
                     var18,
                     var19,
                     var20,
                     var21,
                     var22,
                     var23,
                     var24,
                     var25,
                     var26,
                     Integer.MIN_VALUE,
                     Integer.MIN_VALUE,
                     Integer.MIN_VALUE,
                     Integer.MIN_VALUE,
                     1,
                     var29
                  );
               return var29;
            }
         }
      } else {
         return false;
      }
   }

   public boolean a(Player var1, Block var2, double var3, BlockFace[] var5, sK var6) {
      Location var7 = var1.getEyeLocation();
      double var8 = var3 * var3;

      for (BlockFace var13 : var5) {
         Block var14 = this.cZn == null ? var2.getRelative(var13) : this.cZn.a(var2, var13);
         if (var14.getType().isSolid() && !var6.ab(var14)) {
            double var15 = var2.getX() + 0.5 + var13.getModX() * 0.5;
            double var17 = var2.getY() + 0.5 + var13.getModY() * 0.5;
            double var19 = var2.getZ() + 0.5 + var13.getModZ() * 0.5;
            if (a(var7, var15, var17, var19) <= var8 && this.a(var7, var15, var17, var19, var14, null, true)) {
               return true;
            }
         }
      }

      return false;
   }

   public boolean a(Location var1, Block var2, double var3) {
      double var5 = var2.getX() + 0.5;
      double var7 = var2.getY() + 0.5;
      double var9 = var2.getZ() + 0.5;
      double var11 = var3 * var3;

      for (double[] var16 : cZk) {
         double var17 = var5 + var16[0];
         double var19 = var7 + var16[1];
         double var21 = var9 + var16[2];
         if (a(var1, var17, var19, var21) <= var11 && this.a(var1, var17, var19, var21, var2, null, true)) {
            return true;
         }
      }

      return false;
   }

   public boolean b(Location var1, Location var2, Block var3) {
      return var1 != null && var2 != null && var3 != null && var1.getWorld() != null && var1.getWorld() == var2.getWorld()
         ? this.a(var1, var2.getX(), var2.getY(), var2.getZ(), var3, null, true)
         : false;
   }

   private boolean a(Location var1, double var2, double var4, double var6, Block var8, BlockFace var9, boolean var10) {
      if (var1 != null && var8 != null && var1.getWorld() != null && var1.getWorld() == var8.getWorld()) {
         double var11 = var2 - var1.getX();
         double var13 = var4 - var1.getY();
         double var15 = var6 - var1.getZ();
         double var17 = var11 * var11 + var13 * var13 + var15 * var15;
         double var19 = Math.sqrt(var17);
         if (var19 < 0.1) {
            return true;
         } else {
            int var21 = Bukkit.getCurrentTick();
            UUID var22 = var1.getWorld().getUID();
            int var23 = sL.an(var1.getX());
            int var24 = sL.an(var1.getY());
            int var25 = sL.an(var1.getZ());
            int var26 = sL.an(var2);
            int var27 = sL.an(var4);
            int var28 = sL.an(var6);
            int var29 = sL.an(var19 + 0.02);
            int var30 = var9 == null ? Integer.MIN_VALUE : var9.ordinal();
            int var31 = var10 ? 1 : 0;
            int var32 = this.cZl.a(var21, var22, var23, var24, var25, var26, var27, var28, var29, var8.getX(), var8.getY(), var8.getZ(), var30, var31);
            if (var32 != -1) {
               return var32 == 1;
            } else {
               RayTraceResult var33 = var1.getWorld()
                  .rayTraceBlocks(var1, new Vector(var11 / var19, var13 / var19, var15 / var19), var19 + 0.02, FluidCollisionMode.NEVER, true);
               boolean var34;
               if (var33 == null) {
                  var34 = true;
               } else {
                  Block var35 = var33.getHitBlock();
                  var34 = var35 != null
                     && var35.getWorld().equals(var8.getWorld())
                     && var35.getX() == var8.getX()
                     && var35.getY() == var8.getY()
                     && var35.getZ() == var8.getZ();
               }

               this.cZl.a(var21, var22, var23, var24, var25, var26, var27, var28, var29, var8.getX(), var8.getY(), var8.getZ(), var30, var31, var34);
               return var34;
            }
         }
      } else {
         return false;
      }
   }

   private sO cW(int var1) {
      sO var2 = this.cZm.get();
      if (var2.tick != var1) {
         var2.tick = var1;
         var2.cZo.clear();
      }

      return var2;
   }

   private static double a(Location var0, double var1, double var3, double var5) {
      double var7 = var1 - var0.getX();
      double var9 = var3 - var0.getY();
      double var11 = var5 - var0.getZ();
      return var7 * var7 + var9 * var9 + var11 * var11;
   }
}
