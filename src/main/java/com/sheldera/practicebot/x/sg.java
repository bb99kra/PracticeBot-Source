package com.sheldera.practicebot.x;

import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

final class sg {
   private final so cVp;
   private final rl cVq;

   sg(so var1) {
      this.cVp = var1;
      this.cVq = var1.HZ();
   }

   boolean a(Player var1, Vector var2, double var3) {
      return this.cVp.KT().b(var1, var2, var3, true);
   }

   Vector a(Player var1, Vector var2, sR var3) {
      rl var4 = this.cVp.HZ();
      if (var1 != null && var2 != null && !(var2.lengthSquared() < 0.01)) {
         Vector var5 = var2.clone().setY(0).normalize();
         Vector var6 = null;
         double var7 = -999.0;
         Vector var9 = var3 != null && var3.deu != null ? var3.deu.clone().setY(0.0) : null;
         if (var9 != null && var9.lengthSquared() > 0.01) {
            var9.normalize();
         } else {
            var9 = null;
         }

         double[] var10 = new double[]{35.0, -35.0, 55.0, -55.0, 75.0, -75.0, 95.0, -95.0, 115.0, -115.0, 145.0, -145.0};

         for (double var14 : var10) {
            Vector var16 = var4.d(var5.clone(), Math.toRadians(var14)).setY(0);
            if (!(var16.lengthSquared() < 0.01)) {
               var16.normalize();
               sm var17 = this.cVp.KT().a(var1, var16, 0.9, true);
               if (var17.KO()) {
                  sm var18 = this.cVp.KT().a(var1, var16, 1.8, true);
                  double var19 = var16.dot(var5) * 3.2;
                  var19 += var18.KO() ? 6.0 : 1.5 + var18.KR() * 1.5;
                  var19 -= Math.abs(var18.KQ()) * 1.2;
                  if (var9 != null) {
                     var19 += Math.max(-1.0, var9.dot(var16)) * 3.0;
                  }

                  if (var19 > var7) {
                     var7 = var19;
                     var6 = var16;
                  }
               }
            }
         }

         return var6;
      } else {
         return null;
      }
   }

   boolean a(ud var1, Player var2, Player var3, Vector var4, sR var5, long var6) {
      rl var8 = this.cVp.HZ();
      if (var2 != null && var3 != null && var4 != null && !(var4.lengthSquared() < 0.01)) {
         World var9 = var2.getWorld();
         Vector var10 = var4.clone().setY(0.0);
         if (var9 != null && var10.lengthSquared() > 0.01) {
            var10.normalize();
            double var11 = this.cVp.HZ().h(var2.getLocation(), var3.getLocation());
            double var13 = Math.max(0.35, Math.min(1.35, var11));
            boolean var15 = this.cVp.KT().b(var2, var10, var13, true);
            if (var15) {
               var5.deu = null;
               var5.dev = 0L;
               return false;
            }
         }

         Vector var16;
         if (var5.deu != null && var6 < var5.dev) {
            var16 = var5.deu.clone();
            if (!this.a(var2, var16, 0.9)) {
               var5.deu = null;
               var5.dev = 0L;
               var16 = null;
            }
         } else {
            var16 = null;
         }

         if (var16 == null) {
            var16 = this.a(var2, var4, var5);
            if (var16 == null || var16.lengthSquared() < 0.01) {
               var16 = var8.ac(var2, var3);
            }

            if (var16 == null || var16.lengthSquared() < 0.01) {
               return false;
            }

            var5.deu = var16.clone();
            var5.dev = var6 + 700L;
         }

         this.cVp.a(var1, var5, sS.BYPASS, var6);
         var16.setY(0);
         if (var16.lengthSquared() < 0.01) {
            return false;
         } else {
            var16.normalize();
            if (var6 - var5.dew < 50L) {
               return true;
            } else {
               Vector var12 = var2.getVelocity();
               var12.setX(var12.getX() * 0.55 + var16.getX() * 0.19);
               var12.setZ(var12.getZ() * 0.55 + var16.getZ() * 0.19);
               var2.setVelocity(var12);
               var5.cZA = var6;
               var5.dew = var6;
               return true;
            }
         }
      } else {
         return false;
      }
   }

   boolean a(ud var1, Player var2, Player var3, Location var4, sR var5, long var6) {
      rl var8 = this.cVp.HZ();
      if (var1 != null
         && var2 != null
         && var3 != null
         && var4 != null
         && var5 != null
         && var4.getWorld() != null
         && var4.getWorld().equals(var2.getWorld())
         && !var5.cew
         && !var5.dae
         && !var5.del
         && !var8.z0(var2)
         && var8.C(var2)
         && !var8.n(var2.getEyeLocation(), var4)) {
         Vector var9 = var4.toVector().subtract(var2.getLocation().toVector()).setY(0.0);
         if (var9.lengthSquared() < 0.01) {
            return false;
         } else {
            var9.normalize();
            Vector var10 = var3.getLocation().toVector().subtract(var2.getLocation().toVector()).setY(0.0);
            if (var10.lengthSquared() > 0.01) {
               var10.normalize();
            } else {
               var10 = var9.clone();
            }

            Vector var11 = null;
            double var12 = -999.0;
            double[] var14 = new double[]{62.0, -62.0, 82.0, -82.0};

            for (double var18 : var14) {
               Vector var20 = var8.d(var9.clone(), Math.toRadians(var18)).setY(0.0);
               if (!(var20.lengthSquared() < 0.01)) {
                  var20.normalize();
                  if (this.a(var2, var20, 0.9)) {
                     Location var21 = var2.getEyeLocation().clone().add(var20.clone().multiply(0.85));
                     Location var22 = var2.getEyeLocation().clone().add(var20.clone().multiply(1.25));
                     boolean var23 = var8.n(var21, var4);
                     boolean var24 = var8.n(var22, var4);
                     if (var23 || var24) {
                        boolean var25 = this.a(var2, var20, 1.8);
                        double var26 = (var23 ? 7.0 : 3.0) + (var25 ? 3.0 : 0.5) + var20.dot(var10) * 0.8 - (this.d(var2, var20) ? 8.0 : 0.0);
                        if (var26 > var12) {
                           var12 = var26;
                           var11 = var20;
                        }
                     }
                  }
               }
            }

            if (var11 == null) {
               return false;
            } else {
               this.cVp.a(var1, var5, sS.BYPASS, var6);
               var5.deu = var11.clone();
               var5.dev = var6 + 700L;
               if (var6 - var5.dew >= 50L) {
                  Vector var28 = var2.getVelocity();
                  var28.setX(var28.getX() * 0.55 + var11.getX() * 0.18);
                  var28.setZ(var28.getZ() * 0.55 + var11.getZ() * 0.18);
                  var2.setSprinting(true);
                  var2.setVelocity(var28);
                  var5.cZA = var6;
                  var5.ddG = var6;
                  var5.dew = var6;
               }

               return true;
            }
         }
      } else {
         return false;
      }
   }

   boolean c(Player var1, Vector var2) {
      if (var2 != null && !(var2.lengthSquared() < 0.01)) {
         Location var3 = var1.getLocation();
         World var4 = var3.getWorld();
         if (var4 == null) {
            return false;
         } else {
            Vector var5 = var2.clone().setY(0).normalize();
            Location var6 = var3.clone().add(var5.multiply(0.5));
            Block var7 = this.cVq.ak(var6);
            Block var8 = this.cVq.a(var7, BlockFace.UP);
            return var7.getType().isSolid() && var8.getType().isSolid();
         }
      } else {
         return false;
      }
   }

   boolean d(Player var1, Vector var2) {
      if (var2 != null && !(var2.lengthSquared() < 0.01)) {
         Location var3 = var1.getLocation();
         Vector var4 = var2.clone().setY(0).normalize();
         Location var5 = var3.clone().add(var4.multiply(1.0));
         Block var6 = this.cVq.ak(var5);
         Block var7 = this.cVq.a(var6, BlockFace.DOWN);
         Block var8 = this.cVq.a(var7, BlockFace.DOWN);
         return !var6.getType().isSolid() && !var7.getType().isSolid() && !var8.getType().isSolid();
      } else {
         return false;
      }
   }

   boolean a(Player var1, Player var2, sR var3, double var4) {
      rl var6 = this.cVp.HZ();
      if (!(var4 < 4.0) && !(var4 > 10.0)) {
         long var7 = var6.o(var1.getEyeLocation(), var2.getEyeLocation()) ? 600L : Math.max(900L, 600L);
         return var3.dai > var7;
      } else {
         return false;
      }
   }

   boolean S(Player var1) {
      rl var2 = this.cVp.HZ();
      Location var3 = var1.getLocation();
      World var4 = var3.getWorld();
      if (var4 == null) {
         return var1.isOnGround();
      } else if (var2.z0(var1)) {
         return false;
      } else {
         double[][] var5 = new double[][]{{0.0, 0.0}, {0.3, 0.0}, {-0.3, 0.0}, {0.0, 0.3}, {0.0, -0.3}, {0.2, 0.2}, {-0.2, 0.2}, {0.2, -0.2}, {-0.2, -0.2}};

         for (double[] var9 : var5) {
            Location var10 = var3.clone().add(var9[0], -0.1, var9[1]);
            Block var11 = var2.ak(var10);
            if (var11.getType().isSolid()) {
               double var12 = var11.getY() + 1.0;
               if (var3.getY() >= var12 - 0.1 && var3.getY() <= var12 + 0.5) {
                  return true;
               }
            }
         }

         return var1.isOnGround();
      }
   }

   boolean B(Player var1) {
      rl var2 = this.cVp.HZ();
      Location var3 = var1.getLocation();
      Block var4 = var2.c(var3.getWorld(), var3.getBlockX(), (int)Math.floor(var3.getY() - 0.1), var3.getBlockZ());
      Block var5 = var2.a(var3, 0, -1, 0);
      return var2.s(var4.getType()) || var2.s(var5.getType());
   }

   boolean b(Player var1, Player var2, double var3) {
      return !this.B(var1) ? false : !(var3 > 5.0);
   }
}
