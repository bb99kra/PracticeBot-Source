package com.sheldera.practicebot.x;

import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.util.BoundingBox;
import org.bukkit.util.Vector;

public final class qi {
   private static final double cHB = 0.095;
   private static final double cHC = 0.125;
   private static final double cHD = 0.2;
   private static final double cHE = 0.04F;
   private static final double cHF = 0.24;
   private static final double cHG = 0.42;
   private static final double cHH = 1.3;
   private static final ThreadLocal<ql> cHI = ThreadLocal.withInitial(ql::new);

   private qi() {
   }

   public static qj a(qk var0, double var1) {
      return switch (var0) {
         case APPROACH -> var1 < 1.7
            ? new qj(-0.82, 0.62, false)
            : (var1 < 2.2 ? new qj(-0.42, 0.88, false) : (var1 < 2.7 ? new qj(0.04, 0.96, false) : new qj(1.0, 0.24, true)));
         case STRAFE -> var1 > 2.75 ? new qj(0.82, 0.55, false) : (var1 < 2.15 ? new qj(-0.72, 0.7, false) : new qj(0.12, 0.92, false));
         case RETREAT -> new qj(-1.0, 0.45, false);
         case HOLD -> new qj(0.0, 0.0, false);
      };
   }

   public static boolean g1(Player var0) {
      if (var0 == null) {
         return false;
      } else {
         boolean var1 = var0.isInWater();
         boolean var2 = var0.isUnderWater();
         BoundingBox var3 = var0.getBoundingBox();
         ql var4 = cHI.get();
         int var5 = var0.getTicksLived();
         if (!var4.a(var0, var0.getWorld(), var5, var3, var1, var2)) {
            var4.b(var0, var0.getWorld(), var5, var3, var1, var2);
         } else if (var4.cHP) {
            return var4.cHQ;
         }

         boolean var6 = var1 || var2 || a(var0, var3);
         var4.cHQ = var6;
         var4.cHP = true;
         return var6;
      }
   }

   private static boolean a(Player var0, BoundingBox var1) {
      double[] var2 = d(var1.getMinX(), var1.getMaxX());
      double[] var3 = d(var1.getMinZ(), var1.getMaxZ());
      double var4 = var1.getMinY() + 0.02;
      double var6 = Math.max(var4, var1.getMaxY() - 0.02);

      for (double var11 : var2) {
         for (double var16 : var3) {
            if (p(var0.getWorld().getBlockAt(floor(var11), floor(var4), floor(var16)))) {
               return true;
            }
         }
      }

      for (double var18 = var4 + 0.48; var18 <= var6 + 1.0E-5; var18 += 0.48) {
         if (p(var0.getWorld().getBlockAt(floor(var1.getCenterX()), floor(Math.min(var18, var6)), floor(var1.getCenterZ())))) {
            return true;
         }
      }

      return p(var0.getWorld().getBlockAt(floor(var1.getCenterX()), floor(var6), floor(var1.getCenterZ())));
   }

   private static int floor(double var0) {
      return (int)Math.floor(var0);
   }

   public static boolean h0(Player var0) {
      if (var0 == null) {
         return false;
      } else {
         boolean var1 = var0.isInWater();
         boolean var2 = var0.isUnderWater();
         BoundingBox var3 = var0.getBoundingBox();
         ql var4 = cHI.get();
         int var5 = var0.getTicksLived();
         if (!var4.a(var0, var0.getWorld(), var5, var3, var1, var2)) {
            var4.b(var0, var0.getWorld(), var5, var3, var1, var2);
         } else if (var4.cHR) {
            return var4.cHS;
         }

         boolean var6 = g1(var0) && h1(var0);
         if (var6) {
            Location var7 = var0.getLocation();
            var6 = p(var7.clone().add(0.0, 0.12, 0.0).getBlock())
               && p(var7.clone().add(0.0, 0.9, 0.0).getBlock())
               && p(var7.clone().add(0.0, 1.55, 0.0).getBlock());
         }

         var4.cHS = var6;
         var4.cHR = true;
         return var6;
      }
   }

   private static double[] d(double var0, double var2) {
      double var4 = Math.min(0.02, Math.max(0.0, (var2 - var0) * 0.1));
      return new double[]{var0 + var4, (var0 + var2) * 0.5, var2 - var4};
   }

   private static boolean h1(Player var0) {
      return var0.isUnderWater() || p(var0.getEyeLocation().getBlock());
   }

   private static boolean p(Block var0) {
      return qr.p(var0);
   }

   public static void a(ud var0, Player var1, Location var2, nM var3, qj var4, int var5, double var6, boolean var8, long var9) {
      if (var0 != null && var1 != null && var3 != null && var4 != null) {
         if (var0.NX().isNavigating()) {
            var0.NX().cancelNavigation();
         }

         ub var11 = var0.ah(ub.class);
         if (var11 != null && var11.getFollowing() != null) {
            var11.follow(null);
         }

         Location var12 = var1.getLocation();
         Location var13 = var2 == null ? var12 : var2;
         boolean var14 = g1(var1);
         var3.ceY = var14;
         m(var1, var3);
         boolean var15 = h1(var1);
         boolean var16 = var2 != null && ag(var13);
         qj var17 = var16 ? a(var14, var4) : var4;
         Vector var18 = var13.toVector().subtract(var12.toVector()).setY(0.0);
         if (var18.lengthSquared() < 1.0E-5) {
            var18 = var12.getDirection().setY(0.0);
         }

         if (var18.lengthSquared() < 1.0E-5) {
            var18 = new Vector(0.0, 0.0, 1.0);
         }

         var18.normalize();
         Vector var19 = var1.getEyeLocation().getDirection().setY(0.0);
         if (var19.lengthSquared() < 1.0E-5) {
            var19 = var18.clone();
         }

         var19.normalize();
         if (var17.GA() > 0.35 && var19.dot(var18) < 0.45) {
            var19 = var18.clone();
         }

         Vector var20 = new Vector(-var19.getZ(), 0.0, var19.getX()).multiply(var5 < 0 ? -1.0 : 1.0);
         boolean var21 = var1.isSneaking();
         double var22 = Math.hypot(var17.GA(), var17.Gw());
         boolean var24 = var16 && d(var12, var18);
         boolean var25 = !var24 && a(var14, var15, var21, var8, var17.GB(), var17.GA(), var22);
         Vector var26 = var19.clone().multiply(var17.GA()).add(var20.multiply(var17.Gw() * Math.max(0.0, var6)));
         if (var26.lengthSquared() > 1.0) {
            var26.normalize();
         }

         double var27 = (var25 ? 0.125 : 0.095) * (var8 ? 0.2 : 1.0);
         var26.multiply(var27);
         Vector var29 = var1.getVelocity();
         boolean var30 = a(var3, var9);
         if (!var30) {
            var29.setX(var29.getX() * 0.58 + var26.getX() * 0.42);
            var29.setZ(var29.getZ() * 0.58 + var26.getZ() * 0.42);
            c(var29, var27);
         }

         if (var21) {
            var29.setY(Math.min(var29.getY(), -0.08));
         }

         var1.setSprinting(var25);
         var3.cfb = var1.isSwimming();
         double var31 = var13.getY() - var12.getY();
         if (var24 && !var21 && !var30) {
            Vector var33 = var18.clone().multiply(0.24);
            var29.setX(var33.getX());
            var29.setZ(var33.getZ());
            var29.setY(Math.max(var29.getY(), 0.42));
         }

         boolean var34 = !var30 && (var24 || a(var14, var15, var16, var31));
         if (var34 && !var24) {
            var29.setY(af(var29.getY()));
         }

         var1.setJumping(var34);
         var1.setVelocity(var29);
      }
   }

   static boolean a(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, double var5, double var7) {
      return var0 && var1 && var4 && var5 > 0.05 && var7 > 0.35 && !var2 && !var3;
   }

   static boolean a(nM var0, long var1) {
      return var0 != null && (var0.an(var1) || var0.aq(var1));
   }

   static boolean a(boolean var0, boolean var1, boolean var2, double var3) {
      return var0 && var3 > 0.65 && (var1 || var2);
   }

   static qj a(boolean var0, qj var1) {
      return var0 ? new qj(1.0, 0.0, true) : var1;
   }

   static double af(double var0) {
      return var0 < 0.04F ? var0 + 0.04F : var0;
   }

   public static void m(Player var0, nM var1) {
      if (var0 != null && var1 != null && g1(var0)) {
         var1.ceY = true;
         var0.setGravity(true);
         var0.setFallDistance(0.0F);
         var1.cfb = var0.isSwimming();
      }
   }

   public static void n(Player var0, nM var1) {
      if (var0 != null && var1 != null && !g1(var0)) {
         var1.cfb = false;
         var1.ceZ = 0L;
         var1.cfa = 0L;
      }
   }

   private static boolean d(Location var0, Vector var1) {
      Location var2 = var0.clone().add(var1.clone().multiply(1.3));
      Block var3 = var2.getBlock();
      Block var4 = var2.clone().add(0.0, -0.35, 0.0).getBlock();
      Block var5 = var3.getType().isSolid() ? var3 : (var4.getType().isSolid() ? var4 : null);
      if (var5 == null) {
         return false;
      } else {
         Block var6 = var5.getRelative(BlockFace.UP);
         Block var7 = var6.getRelative(BlockFace.UP);
         return var6.isPassable() && var7.isPassable();
      }
   }

   private static boolean ag(Location var0) {
      return !p(var0.getBlock()) && !p(var0.clone().add(0.0, 0.9, 0.0).getBlock());
   }

   private static void c(Vector var0, double var1) {
      double var3 = var0.getX() * var0.getX() + var0.getZ() * var0.getZ();
      if (!(var3 <= var1 * var1) && !(var3 < 1.0E-8)) {
         double var5 = var1 / Math.sqrt(var3);
         var0.setX(var0.getX() * var5);
         var0.setZ(var0.getZ() * var5);
      }
   }
}
