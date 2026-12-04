package com.sheldera.practicebot.x;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.util.BoundingBox;
import org.bukkit.util.Vector;

final class sl {
   private static final double cVP = 0.45;
   private static final double cVQ = 0.6;
   private static final double cVR = 1.25;
   private static final double cVS = 1.0E-4;
   private final rl cVT;

   sl(rl var1) {
      this.cVT = var1;
   }

   sm a(Player var1, Vector var2, double var3, boolean var5) {
      if (var1 != null && var2 != null && !(var2.lengthSquared() < 1.0E-4) && !(var3 <= 0.0)) {
         Location var6 = var1.getLocation();
         World var7 = var6.getWorld();
         if (var7 == null) {
            return sm.KN();
         } else {
            Vector var8 = var2.clone().setY(0.0);
            if (var8.lengthSquared() < 1.0E-4) {
               return sm.KN();
            } else {
               var8.normalize();
               double var9 = Math.min(3.0, var3);
               int var11 = Math.max(1, (int)Math.ceil(var9 / 0.45));
               double var12 = var6.getY();
               double var14 = var12;
               double var16 = 0.0;

               for (int var18 = 1; var18 <= var11; var18++) {
                  double var19 = var9 * var18 / var11;
                  double var21 = var6.getX() + var8.getX() * var19;
                  double var23 = var6.getZ() + var8.getZ() * var19;
                  sn var25 = this.a(var7, var21, var23, var12);
                  if (var25 == null
                     || aa(var25.JI().getType())
                     || var5 && this.cVT.r(var25.JI().getType())
                     || this.b(var7, var21, var25.KS(), var23)
                     || !this.a(var1, var7, var21, var25.KS(), var23)) {
                     return new sm(false, var12, var12 - var14, var16);
                  }

                  var12 = var25.KS();
                  var16 = var19;
               }

               return new sm(true, var12, var12 - var14, var16);
            }
         }
      } else {
         return sm.KN();
      }
   }

   boolean b(Player var1, Vector var2, double var3, boolean var5) {
      return this.a(var1, var2, var3, var5).KO();
   }

   private sn a(World var1, double var2, double var4, double var6) {
      int var8 = floor(var2);
      int var9 = floor(var4);
      int var10 = floor(var6 + 0.6);
      int var11 = floor(var6 - 1.25 - 0.01);
      sn var12 = null;

      for (int var13 = var10; var13 >= var11; var13--) {
         Block var14 = this.cVT.c(var1, var8, var13, var9);
         if (!var14.isPassable()) {
            for (BoundingBox var16 : var14.getCollisionShape().getBoundingBoxes()) {
               BoundingBox var17 = var16.clone().shift(var8, var13, var9);
               if (!(var2 < var17.getMinX() - 1.0E-4)
                  && !(var2 > var17.getMaxX() + 1.0E-4)
                  && !(var4 < var17.getMinZ() - 1.0E-4)
                  && !(var4 > var17.getMaxZ() + 1.0E-4)) {
                  double var18 = var17.getMaxY();
                  double var20 = var18 - var6;
                  if (!(var20 > 0.6001) && !(var20 < -1.2501) && (var12 == null || var18 > var12.KS())) {
                     var12 = new sn(var14, var18);
                  }
               }
            }
         }
      }

      return var12;
   }

   private boolean a(Player var1, World var2, double var3, double var5, double var7) {
      BoundingBox var9 = var1.getBoundingBox();
      double var10 = Math.max(0.25, (var9.getMaxX() - var9.getMinX()) * 0.5);
      double var12 = Math.max(0.25, (var9.getMaxZ() - var9.getMinZ()) * 0.5);
      double var14 = Math.max(1.75, var9.getMaxY() - var9.getMinY());
      BoundingBox var16 = new BoundingBox(var3 - var10 + 0.01, var5 + 0.001, var7 - var12 + 0.01, var3 + var10 - 0.01, var5 + var14, var7 + var12 - 0.01);

      for (int var17 = floor(var16.getMinX()); var17 <= floor(var16.getMaxX()); var17++) {
         for (int var18 = floor(var16.getMinY()); var18 <= floor(var16.getMaxY()); var18++) {
            for (int var19 = floor(var16.getMinZ()); var19 <= floor(var16.getMaxZ()); var19++) {
               Block var20 = this.cVT.c(var2, var17, var18, var19);
               if (!var20.isPassable()) {
                  for (BoundingBox var22 : var20.getCollisionShape().getBoundingBoxes()) {
                     if (var22.clone().shift(var17, var18, var19).overlaps(var16)) {
                        return false;
                     }
                  }
               }
            }
         }
      }

      return true;
   }

   private boolean b(World var1, double var2, double var4, double var6) {
      int var8 = floor(var2);
      int var9 = floor(var6);
      int var10 = floor(var4 + 0.05);
      return aa(this.cVT.c(var1, var8, var10, var9).getType()) || aa(this.cVT.c(var1, var8, var10 + 1, var9).getType());
   }

   static boolean aa(Material var0) {
      return var0 == Material.LAVA
         || var0 == Material.FIRE
         || var0 == Material.SOUL_FIRE
         || var0 == Material.CACTUS
         || var0 == Material.MAGMA_BLOCK
         || var0 == Material.CAMPFIRE
         || var0 == Material.SOUL_CAMPFIRE
         || var0 == Material.COBWEB
         || var0 == Material.POWDER_SNOW
         || var0 == Material.SWEET_BERRY_BUSH
         || var0 == Material.WITHER_ROSE
         || var0 == Material.POINTED_DRIPSTONE;
   }

   private static int floor(double var0) {
      return (int)Math.floor(var0);
   }
}
