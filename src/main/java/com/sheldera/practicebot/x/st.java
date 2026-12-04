package com.sheldera.practicebot.x;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.entity.EnderCrystal;
import org.bukkit.entity.EnderPearl;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

public final class st {
   private static final long cWW = 110L;
   private static final double cWX = 0.65;
   private static final int cWY = 24;
   private static final int cWZ = 12;
   private final rl cXa;

   public st(rl var1) {
      this.cXa = var1;
   }

   private boolean a(Player var1, Player var2, sR var3, long var4, String var6, double var7) {
      boolean var9 = var3 != null && (var3.ddR || var3.ddu || var3.daG || var3.daC || var3.dai > 1800L || this.cXa.g(var1, var3));
      if (!var9 && var2 != null) {
         var9 = var2.getHealth() <= 6.0 || var7 >= 24.0;
      }

      return this.cXa.b(var1, var6, var9);
   }

   public boolean c(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      if (!this.a(var5, var4, var6)) {
         return false;
      } else if (this.c(var5, var4, var6)) {
         return false;
      } else if (this.l(var5, var6)) {
         return false;
      } else if (this.d(var2, var3, var5)) {
         return false;
      } else {
         Location var8 = var2.getLocation();
         Location var9 = var3.getLocation();
         double var10 = var8.distance(var9);
         if (var10 < 3.0) {
            return false;
         } else {
            boolean var12 = var5.dai > 1400L || this.cXa.a(var2, var3, var5, var10) || this.g(var2, var5);
            sr var13 = sp.s(var4);
            if (!var12 && var10 < var13.KY()) {
               return false;
            } else if (!this.a(var2, var3, var5, var6, "pearl-engage", var10)) {
               return false;
            } else if (this.t(var2, var3, var4, var5, var6)) {
               return false;
            } else if (this.d(var2, var3, var4, var5, var6)) {
               return false;
            } else {
               Location var14;
               Vector var15;
               if (!var3.isOnGround() && this.v1(var3) > 2.0) {
                  if (!this.g(var4)) {
                     return false;
                  }

                  se var30 = this.d(var2.getEyeLocation(), var3);
                  if (var30 == null || var30.cVg || !var30.cVd && !(var30.cVc <= 0.65)) {
                     return false;
                  }

                  var15 = this.a(var30.cVb, var13);
                  var14 = var3.getLocation().add(0.0, 1.0, 0.0);
               } else {
                  int var16 = Math.max(3, Math.min(20, (int)Math.round(var10 / 1.5) + 2));
                  Location var17 = this.cXa.r(var3, var16);
                  Location var18 = var17 == null ? var9.clone() : var17.clone().subtract(0.0, 1.0, 0.0);
                  Vector var19 = var18.toVector().subtract(var9.toVector()).multiply(var13.KZ());
                  Location var20 = var9.clone().add(var19);
                  Vector var21 = var20.toVector().subtract(var8.toVector());
                  var21.setY(0);
                  if (var21.lengthSquared() < 0.01) {
                     return false;
                  }

                  var21.normalize();
                  double var22 = var4.Hs() == qT.EASY ? 3.2 : 2.7;
                  Location var24 = var20.clone().subtract(var21.clone().multiply(var22));
                  double var25 = var13.La();
                  if (var25 > 0.0) {
                     double var27 = (this.cXa.Ib().nextDouble() * 2.0 - 1.0) * var25;
                     Vector var29 = new Vector(-var21.getZ(), 0.0, var21.getX()).multiply(var27);
                     var24.add(var29);
                  }

                  var14 = this.a(var2.getWorld(), var24, var24.getY() - 1.0);
                  if (var14 == null) {
                     return false;
                  }

                  if (!var12 && Math.abs(var14.getY() - var8.getY()) > 6.0) {
                     return false;
                  }

                  if (this.cXa.h(var8, var14) < 4.0) {
                     return false;
                  }

                  var15 = this.p(var2.getEyeLocation(), var14);
                  if (var15 == null) {
                     var15 = this.q(var2.getEyeLocation(), var14);
                  }
               }

               return var15 != null && this.p(var15) ? this.a(var1, var2, var3, var4, var5, var14, var15) : false;
            }
         }
      }
   }

   public boolean d(Player var1, Player var2, qQ var3, sR var4, long var5) {
      if (var1 != null && var2 != null && var1.isValid() && var2.isValid() && !var1.isDead() && !var2.isDead()) {
         if (!var1.getWorld().equals(var2.getWorld())) {
            return false;
         } else {
            double var7 = var1.getLocation().distance(var2.getLocation());
            boolean var9 = var7 <= 7.5 || this.q(var4, var5);
            if (!var9) {
               return false;
            } else {
               double var10 = this.a(var1, var2, var3, var4, var5);
               if (this.k(var3)) {
                  sb var12 = this.b(var1, var2, var3, var4, var5);
                  if (var12 != null && this.a(var3, var4, var2, var5, 120L) && this.a(var12, var10, var1, var2, var3, var4, var5)) {
                     return true;
                  }
               }

               boolean var13 = this.a(var1, var2, var3, var4, var5, 120L);
               if (this.q(var4, var5) && var13) {
                  return true;
               } else {
                  return var10 > 2.25 && var13 ? true : this.d(var4, var3, var5) && var7 <= 4.75 && this.a(var1, var2, var3) > 4.0;
               }
            }
         }
      } else {
         return false;
      }
   }

   public boolean a(qQ var1, sR var2, Player var3, long var4, long var6) {
      if (!var2.dbS && !var2.dbT && !var2.daB && !var2.dbC) {
         long var8 = Math.max(110L, this.a(var1, this.y1(var3)));
         return var4 + var6 - var2.dbK >= var8;
      } else {
         return true;
      }
   }

   public boolean a(Player var1, Player var2, qQ var3, sR var4, long var5, long var7) {
      if ((var4.daB || var4.daJ || var4.dbC || var5 < var4.deh) && this.g(var1, var2, var3, var4, var5)) {
         return true;
      } else if (this.h(var1, var2, var3, var4, var5)) {
         long var11 = this.b(var3, this.y1(var2));
         return var5 + var7 - var4.cZv >= var11;
      } else if (!this.i(var1, var2, var3, var4, var5)) {
         return false;
      } else {
         long var9 = this.a(var3, this.y1(var2));
         return var5 + var7 - var4.cZu >= var9;
      }
   }

   public boolean d(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      if (!this.a(var5, var4, var6)) {
         return false;
      } else if (this.c(var5, var4, var6)) {
         return false;
      } else if (this.l(var5, var6)) {
         return false;
      } else if (this.t(var2, var3, var4, var5, var6)) {
         return false;
      } else {
         Location var8 = var2.getLocation();
         Location var9 = var3.getLocation();
         World var10 = var2.getWorld();
         Vector var11 = var8.toVector().subtract(var9.toVector());
         var11.setY(0);
         if (var11.lengthSquared() < 0.01) {
            var11 = new Vector(1, 0, 0);
         }

         var11.normalize();
         sr var12 = sp.s(var4);
         HashMap var13 = new HashMap();

         for (double var14 = 10.0; var14 <= var12.Le(); var14 += 2.0) {
            for (double var16 = -90.0; var16 <= 90.0; var16 += var12.Lf()) {
               Vector var18 = this.d(var11.clone(), Math.toRadians(var16));
               Location var19 = var8.clone().add(var18.multiply(var14));
               Location var20 = this.a(var10, var19, var19.getY() - 1.0);
               if (var20 != null) {
                  double var21 = this.h(var20, var9);
                  if (!(var21 < 7.0)) {
                     double var23 = Math.abs(var20.getY() - var8.getY()) * 0.45;
                     double var25 = Math.abs(var14 - 15.0) * 0.12;
                     double var27 = var21 - var23 - var25;
                     sv var29 = new sv(var20.getBlockX(), var20.getBlockY(), var20.getBlockZ());
                     su var30 = (su)var13.get(var29);
                     if (var30 == null || var27 > var30.Li()) {
                        var13.put(var29, new su(var20.clone(), var27, var27));
                     }
                  }
               }
            }
         }

         if (var13.isEmpty()) {
            return false;
         } else {
            ArrayList var31 = new ArrayList(var13.values());
            var31.sort(Comparator.comparingDouble(su::Li).reversed());
            ArrayList var15 = new ArrayList();

            for (su var17 : var31) {
               if (var15.size() >= 24) {
                  break;
               }

               boolean var35 = !this.o(var3.getEyeLocation(), var17.Lh().clone().add(0.0, 1.0, 0.0));
               var15.add(var17.au(var17.Li() + (var35 ? 4.0 : 0.0)));
            }

            var15.sort(Comparator.comparingDouble(su::Dk).reversed());
            Location var33 = null;
            Vector var34 = null;
            double var36 = -Double.MAX_VALUE;
            int var37 = 0;

            for (su var22 : var15) {
               if (var37++ >= 12) {
                  break;
               }

               Vector var39 = this.p(var2.getEyeLocation(), var22.Lh());
               if (var39 != null && var22.Dk() > var36) {
                  var36 = var22.Dk();
                  var33 = var22.Lh();
                  var34 = var39;
               }
            }

            return var33 != null && var34 != null ? this.a(var1, var2, var3, var4, var5, var33, var34) : false;
         }
      }
   }

   public boolean e(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      if (!this.g(var4)) {
         return false;
      } else if (!this.k(var4) || var5 == null || !var5.dbS && !var5.dbT && var5.dci <= var6 && (var5.dbK <= 0L || var6 - var5.dbK > 900L)) {
         if (!this.a(var5, var4, var6)) {
            return false;
         } else if (!this.F(var3)) {
            return false;
         } else if (this.c(var5, var4, var6)) {
            return false;
         } else if (var5.dbw) {
            return false;
         } else if (var5.daC) {
            return false;
         } else if (var6 - var5.cZL < 1000L) {
            return false;
         } else if (!this.k(var2, Material.ENDER_PEARL)) {
            return false;
         } else if (!this.k(var2, Material.MACE)) {
            return false;
         } else if (var3.isOnGround()) {
            return false;
         } else {
            double var8 = this.v1(var3);
            double var10 = var3.getLocation().getY();
            double var12 = var2.getLocation().getY();
            double var14 = var10 - var12;
            boolean var16 = var14 >= 2.0;
            boolean var17 = var8 >= 3.0;
            if (!var16 && !var17) {
               return false;
            } else {
               Location var18 = var3.getLocation();
               Location var19 = var2.getLocation();
               double var20 = var19.distance(var18);
               double var22 = this.h(var19, var18);
               if (var20 < 2.0 || var20 > 40.0) {
                  return false;
               } else if (!this.a(var2, var3, var5, var6, "air-mace", var20)) {
                  return false;
               } else if (this.q(var2, var3, var4, var5, var6)) {
                  return false;
               } else if (this.t(var2, var3, var4, var5, var6)) {
                  return false;
               } else {
                  double var24 = var3.getVelocity().getY();
                  boolean var26 = var24 > 0.1;
                  boolean var27 = var24 < -0.1;
                  boolean var28 = var14 >= 2.0;
                  if (!var26 && !var27 && !var28 && var8 < 4.0) {
                     return false;
                  } else {
                     se var29 = this.d(var2.getEyeLocation(), var3);
                     if (var29 == null) {
                        return false;
                     } else if (var29.cVg) {
                        return false;
                     } else if (!var29.cVd && var29.cVc > 1.5) {
                        return false;
                     } else {
                        Vector var30 = this.a(var29.cVb, sp.s(var4));
                        if (var30 != null && this.p(var30)) {
                           long var31 = var5.cZL;
                           if (!this.a(var1, var2, var3, var4, var5, var3.getLocation().add(0.0, 1.0, 0.0), var30)) {
                              return false;
                           } else if (var5.cZL <= var31) {
                              return true;
                           } else {
                              var5.daC = true;
                              var5.daD = var6;
                              var5.daE = var3.getUniqueId();
                              var5.daF = 5;
                              var5.daG = true;
                              var5.cZN = 0L;
                              var5.ddS = 0L;
                              var5.ddT = true;
                              return true;
                           }
                        } else {
                           return false;
                        }
                     }
                  }
               }
            }
         }
      } else {
         return false;
      }
   }

   public double n(qQ var1) {
      return sp.s(var1).KY();
   }

   public int o(qQ var1) {
      return sp.s(var1).Lg();
   }

   private Vector a(Vector var1, sr var2) {
      if (var1 != null && var2 != null) {
         double var3 = var2.La() * 2.2;
         if (var3 <= 0.0) {
            return var1.clone();
         } else {
            double var5 = (this.cXa.Ib().nextDouble() * 2.0 - 1.0) * Math.toRadians(var3);
            return this.d(var1.clone(), var5);
         }
      } else {
         return var1;
      }
   }

   public boolean g(Player var1, sR var2) {
      return this.cXa.g(var1, var2);
   }

   public boolean a(sR var1, qQ var2, long var3) {
      return this.cXa.a(var1, var2, var3);
   }

   public boolean c(sR var1, qQ var2, long var3) {
      return this.cXa.c(var1, var2, var3);
   }

   public boolean l(sR var1, long var2) {
      return this.cXa.l(var1, var2);
   }

   public boolean d(Player var1, Player var2, sR var3) {
      return this.cXa.d(var1, var2, var3);
   }

   public boolean t(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.cXa.t(var1, var2, var3, var4, var5);
   }

   public double v1(Player var1) {
      return this.cXa.v1(var1);
   }

   public boolean g(qQ var1) {
      return this.cXa.g(var1);
   }

   public se d(Location var1, Player var2) {
      return this.cXa.d(var1, var2);
   }

   public int a(Player var1, qQ var2, long var3, int var5) {
      return this.cXa.a(var1, var2, var3, var5);
   }

   public boolean a(ud var1, Player var2, Player var3, qQ var4, sR var5, Location var6, Vector var7) {
      return this.cXa.a(var1, var2, var3, var4, var5, var6, var7);
   }

   public boolean q(sR var1, long var2) {
      return this.cXa.q(var1, var2);
   }

   public double a(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.cXa.a(var1, var2, var3, var4, var5);
   }

   public boolean k(qQ var1) {
      return this.cXa.k(var1);
   }

   public sb b(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.cXa.b(var1, var2, var3, var4, var5);
   }

   public boolean a(sb var1, double var2, Player var4, Player var5, qQ var6, sR var7, long var8) {
      return this.cXa.a(var1, var2, var4, var5, var6, var7, var8);
   }

   public boolean d(sR var1, qQ var2, long var3) {
      return this.cXa.d(var1, var2, var3);
   }

   public double a(Player var1, Player var2, qQ var3) {
      return this.cXa.a(var1, var2, var3);
   }

   public boolean y1(Player var1) {
      return this.cXa.y1(var1);
   }

   public long a(qQ var1, boolean var2) {
      return this.cXa.a(var1, var2);
   }

   public boolean g(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.cXa.g(var1, var2, var3, var4, var5);
   }

   public boolean h(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.cXa.h(var1, var2, var3, var4, var5);
   }

   public boolean i(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.cXa.i(var1, var2, var3, var4, var5);
   }

   public long b(qQ var1, boolean var2) {
      return this.cXa.b(var1, var2);
   }

   public boolean k(Player var1, Material var2) {
      return this.cXa.k(var1, var2);
   }

   public Vector d(Vector var1, double var2) {
      return this.cXa.d(var1, var2);
   }

   public Location a(World var1, Location var2, double var3) {
      return this.cXa.a(var1, var2, var3);
   }

   public boolean o(Location var1, Location var2) {
      return this.cXa.o(var1, var2);
   }

   public Vector p(Location var1, Location var2) {
      return this.cXa.p(var1, var2);
   }

   public EnderCrystal a(Player var1, qQ var2) {
      return this.cXa.a(var1, var2);
   }

   public boolean a(Player var1, Material... var2) {
      return this.cXa.a(var1, var2);
   }

   public void a(ud var1, Player var2, Location var3, sR var4) {
      this.cXa.a(var1, var2, var3, var4);
   }

   public void a(sR var1, qQ var2, long var3, EnderPearl var5) {
      this.cXa.a(var1, var2, var3, var5);
   }

   public boolean p(Vector var1) {
      return this.cXa.p(var1);
   }

   public Vector q(Location var1, Location var2) {
      return this.cXa.q(var1, var2);
   }

   public boolean F(Player var1) {
      return this.cXa.F(var1);
   }

   public boolean q(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.cXa.q(var1, var2, var3, var4, var5);
   }

   public double h(Location var1, Location var2) {
      return this.cXa.h(var1, var2);
   }
}
