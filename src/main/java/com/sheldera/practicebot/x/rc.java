package com.sheldera.practicebot.x;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.attribute.Attribute;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;

final class rc {
   private static final int[] cMV = new int[]{0, 1, -1, 2, 3};
   private final rd cMW;

   rc(rd var1) {
      this.cMW = var1;
   }

   private boolean b(sR var1, Block var2, long var3) {
      if (var1 != null && var2 != null && var1.dbO != null) {
         return var3 <= var1.dbP && var1.dbO.getWorld() != null && var2.getWorld() != null && var1.dbO.getWorld().equals(var2.getWorld())
            ? var1.dbO.getBlockX() == var2.getX() && var1.dbO.getBlockY() == var2.getY() && var1.dbO.getBlockZ() == var2.getZ()
            : false;
      } else {
         return false;
      }
   }

   private boolean a(sR var1, Block var2, long var3) {
      if (var1 != null && var2 != null && var1.dbQ != null) {
         return var3 <= var1.dbR && var1.dbQ.getWorld() != null && var2.getWorld() != null && var1.dbQ.getWorld().equals(var2.getWorld())
            ? var1.dbQ.getBlockX() == var2.getX() && var1.dbQ.getBlockY() == var2.getY() && var1.dbQ.getBlockZ() == var2.getZ()
            : false;
      } else {
         return false;
      }
   }

   private boolean a(Player var1, Player var2, sR var3, Block var4, long var5) {
      return (this.b(var3, var4, var5) || this.a(var3, var4, var5)) && this.cMW.c(var1, var2, var4);
   }

   boolean a(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      rl var8 = this.cMW.HZ();
      if (!var8.k(var4)) {
         return false;
      } else if (!var5.dbS && !var5.dbT) {
         if (!this.cMW.i(var2.getWorld())) {
            return false;
         } else {
            boolean var9 = this.e(var2, var3, var5, var6);
            boolean var10 = var5 != null && (var5.dcf >= 3 || var6 <= var5.dci || var9);
            if (!var10) {
               if (var8.r(var5, var6)) {
                  return false;
               }

               if (var8.s(var2, var3, var4, var5, var6)) {
                  return false;
               }

               if (var8.n(var5, var6)) {
                  return false;
               }
            } else {
               var8.q(var5);
               var8.o(var5);
               var8.n(var5);
               var5.daB = false;
               var5.dbC = false;
            }

            var8.E(var2);
            boolean var11 = var8.l(var2, Material.RESPAWN_ANCHOR) >= 1 && var8.l(var2, Material.GLOWSTONE) >= 1;
            if (!var11 && !this.f(var2, var3, var5, var6)) {
               return false;
            } else {
               long var12 = var9 ? 35L : Math.max(110L, var8.a(var4, var8.y1(var3)));
               if (var6 - var5.dbK < var12) {
                  return false;
               } else if (!var10 && !var8.b(var2, "anchor-plan", false)) {
                  return false;
               } else {
                  sb var14 = this.cMW.b(var2, var3, var4, var5, var6);
                  if (var14 == null) {
                     return false;
                  } else {
                     double var15 = this.cMW.a(var2, var3, var4, var5, var6);
                     return !var10 && !this.cMW.a(var14, var15, var2, var3, var4, var5, var6) ? false : this.cMW.a(var1, var2, var3, var4, var5, var14, var6);
                  }
               }
            }
         }
      } else {
         return false;
      }
   }

   boolean b(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      rl var8 = this.cMW.HZ();
      if (!var8.k(var4)) {
         return false;
      } else if (var5 != null && !var5.dbS && !var5.dbT) {
         if (!this.cMW.i(var2.getWorld())) {
            return false;
         } else {
            boolean var9 = this.e(var2, var3, var5, var6);
            boolean var10 = var9 || var6 <= var5.dci;
            if (!var10 && var6 - var5.dbK < 35L) {
               return false;
            } else if (!var10 && !var8.b(var2, "charged-anchor", false)) {
               return false;
            } else {
               sb var11 = this.c(var2, var3, var4, var5, var6);
               if (var11 == null) {
                  return false;
               } else {
                  var8.q(var5);
                  var8.o(var5);
                  var8.n(var5);
                  var5.daB = false;
                  var5.dbC = false;
                  return this.cMW.a(var1, var2, var3, var4, var5, var11, var6);
               }
            }
         }
      } else {
         return false;
      }
   }

   sb b(Player var1, Player var2, qQ var3, sR var4, long var5) {
      rl var7 = this.cMW.HZ();
      boolean var8 = var4 != null && (var4.dcf >= 3 || var5 <= var4.dci);
      if (!var8 && !this.h(var1, var2, var4, var5)) {
         return null;
      } else {
         Location var9 = var2.getLocation();
         int var10 = var9.getBlockX();
         int var11 = (int)Math.floor(var9.getY());
         int var12 = var9.getBlockZ();
         boolean var13 = this.cMW.q1(var2) || this.cMW.r0(var2);
         boolean var14 = this.cMW.t(var1, var2);
         boolean var15 = var7.g(var1, var4) || var1.getHealth() <= var1.getAttribute(Attribute.MAX_HEALTH).getValue() * 0.38;
         boolean var16 = var5 < var4.dbM;
         sb var17 = null;
         double var18 = -999.0;
         sb var20 = this.a(var1, var2, var3, var4, var5, var13, var14, var15, var16);
         if (var20 == null || !var8 && !(var20.Dk() > -25.0)) {
            boolean var21 = var8 || var13 || var14 || var15 || var16 || var7.h(var1.getLocation(), var9) <= 3.2;
            int var22 = this.d(var21, var8);
            int var23 = 0;

            for (int var24 = 0; var24 <= 3; var24++) {
               for (int var25 = -var24; var25 <= var24; var25++) {
                  for (int var26 = -var24; var26 <= var24; var26++) {
                     if (Math.max(Math.abs(var25), Math.abs(var26)) == var24) {
                        for (int var30 : cMV) {
                           Block var31 = var7.c(var2.getWorld(), var10 + var25, var11 + var30, var12 + var26);
                           Location var32 = var31.getLocation().add(0.5, 0.5, 0.5);
                           double var33 = var1.getEyeLocation().distance(var32);
                           if (!(var33 > 4.15) && !(var33 < 0.95) && var7.a(var1, var32, var3)) {
                              if (++var23 <= var22) {
                                 boolean var35 = var31.getType() == Material.RESPAWN_ANCHOR;
                                 int var36 = 0;
                                 if (var35) {
                                    if (!this.a(var1, var2, var4, var31, var5)) {
                                       continue;
                                    }

                                    var36 = this.cMW.a(var2, var31, 1, 1);
                                 } else if (!this.cMW.a(var1, var2, var31, false) || this.cMW.a(var2, var31, 3, 2) >= 1) {
                                    continue;
                                 }

                                 double var37 = this.cMW.b(var32, var2);
                                 double var39 = this.cMW.b(var32, var1);
                                 Block var41 = this.cMW.e(var1, var2, var31);
                                 boolean var42 = this.cMW.a(var39, var1.getHealth(), var37, var15);
                                 double var43 = var39 * 0.48;
                                 boolean var45 = var41 != null && this.cMW.a(var43, var1.getHealth(), var37, var15);
                                 boolean var46 = this.cMW.a(var1, var2, var3, var4, var5, var31, var37);
                                 boolean var47 = !var8 && this.cMW.a(var39, var43, var37, var42, var45, var15, var46);
                                 if ((var8 || var42 || var45)
                                    && (!var47 || var41 != null)
                                    && (!var47 || var7.a(var1, var41.getLocation().add(0.5, 0.5, 0.5), var3))) {
                                    double var48 = !var46 && !var13 && !(var7.h(var1.getLocation(), var9) <= 3.1) ? 1.9 : 1.25;
                                    if (var8 || !(var37 < var48)) {
                                       double var50 = var47 ? var43 : var39;
                                       double var52 = var7.h(var32, var9);
                                       double var54 = var37 * var3.Hv() * 2.4 - var50 * var3.Hw() * 2.1 - var52 * 0.45;
                                       if (var13) {
                                          var54 += 6.5;
                                       }

                                       if (var14) {
                                          var54 += 5.5;
                                       }

                                       if (var7.h(var1.getLocation(), var9) <= 3.1) {
                                          var54 += 3.0;
                                       }

                                       if (var16) {
                                          var54 += 2.75;
                                       }

                                       if (var15 && var47 && var50 <= 3.5) {
                                          var54 += 3.0;
                                       }

                                       if (var15 && !var47 && var50 <= 4.5) {
                                          var54++;
                                       }

                                       if (var46) {
                                          var54 += 6.0;
                                       }

                                       if (!var47) {
                                          var54++;
                                       }

                                       if (var35) {
                                          var54 += this.cMW.z(var31) ? 24.0 : 14.0;
                                       }

                                       if (var35 && var36 >= 2) {
                                          var54 += 4.0;
                                       }

                                       if (var31.getY() >= var11 && var31.getY() <= var11 + 1) {
                                          var54++;
                                       }

                                       if (var37 >= var2.getHealth()) {
                                          var54 += 180.0;
                                       }

                                       if (var54 > var18) {
                                          var18 = var54;
                                          var17 = new sb(var41, var31, var32, var37, var50, var54, var15, var16, var13, var47, var46);
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }

            if (var17 == null) {
               return null;
            } else {
               double var56 = var17.Ks() ? 0.75 : (!var14 && !var17.Kq() && !var17.Ko() && !var17.Kp() ? 2.0 : 1.0);
               return !var8 && !(var17.Dk() > var56) ? null : var17;
            }
         } else {
            return var20;
         }
      }
   }

   private boolean e(Player var1, Player var2, sR var3, long var4) {
      if (var1 != null && var2 != null && var3 != null && var3.dbO != null) {
         if (var4 <= var3.dbP && var3.dbO.getWorld() != null && var1.getWorld().equals(var3.dbO.getWorld())) {
            Block var6 = this.cMW.HZ().ak(var3.dbO);
            return var6.getType() == Material.RESPAWN_ANCHOR && this.a(var1, var2, var3, var6, var4);
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean f(Player var1, Player var2, sR var3, long var4) {
      if (var1 != null && var2 != null && var2.getWorld() != null && var1.getWorld().equals(var2.getWorld())) {
         for (Block var7 : this.cMW.s1(var2)) {
            if (var7.getType() == Material.RESPAWN_ANCHOR && this.a(var1, var2, var3, var7, var4)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private boolean g(Player var1, Player var2, sR var3, long var4) {
      if (var1 != null && var2 != null && var2.getWorld() != null && var1.getWorld().equals(var2.getWorld())) {
         for (Block var7 : this.cMW.s1(var2)) {
            if (var7.getType() == Material.RESPAWN_ANCHOR && this.cMW.z(var7) && this.a(var1, var2, var3, var7, var4)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private sb c(Player var1, Player var2, qQ var3, sR var4, long var5) {
      boolean var7 = this.cMW.q1(var2) || this.cMW.r0(var2);
      boolean var8 = this.cMW.t(var1, var2);
      boolean var9 = this.cMW.HZ().g(var1, var4) || var1.getHealth() <= var1.getAttribute(Attribute.MAX_HEALTH).getValue() * 0.38;
      return this.a(var1, var2, var3, var4, var5, var7, var8, var9, true);
   }

   private sb a(Player var1, Player var2, qQ var3, sR var4, long var5, boolean var7, boolean var8, boolean var9, boolean var10) {
      boolean var11 = var4 != null && (var4.dcf >= 3 || var5 <= var4.dci);
      Location var12 = var2.getLocation();
      sb var13 = null;
      double var14 = -999.0;

      for (Block var17 : this.cMW.s1(var2)) {
         if (var17.getType() == Material.RESPAWN_ANCHOR && this.a(var1, var2, var4, var17, var5)) {
            Location var18 = var17.getLocation().add(0.5, 0.5, 0.5);
            boolean var19 = this.b(var4, var17, var5);
            double var20 = this.cMW.b(var18, var2);
            double var22 = this.cMW.b(var18, var1);
            boolean var24 = this.cMW.z(var17);
            boolean var25 = this.cMW.a(var22, var1.getHealth(), var20, var9);
            Block var26 = var24 ? null : this.cMW.e(var1, var2, var17);
            double var27 = var22 * 0.48;
            boolean var29 = !var24 && var26 != null && this.cMW.a(var27, var1.getHealth(), var20, var9);
            if (var11 || var25 || var29) {
               boolean var30 = this.cMW.a(var1, var2, var3, var4, var5, var17, var20);
               boolean var31 = !var11 && !var24 && this.cMW.a(var22, var27, var20, var25, var29, var9, var30);
               if (!var31 || var26 != null) {
                  double var32 = !var30 && !var7 && !(this.cMW.HZ().h(var1.getLocation(), var12) <= 3.1) ? 1.25 : 0.9375;
                  if (var11 || var19 || !(var20 < var32) || var24) {
                     double var34 = var31 ? var27 : var22;
                     double var36 = this.cMW.HZ().h(var18, var12);
                     double var38 = var20 * var3.Hv() * 2.4 - var34 * var3.Hw() * 2.1 - var36 * 0.45 + (var24 ? 96.0 : 20.0) + (var19 ? 140.0 : 0.0);
                     if (var7) {
                        var38 += 6.5;
                     }

                     if (var8) {
                        var38 += 5.5;
                     }

                     if (var10) {
                        var38 += 4.0;
                     }

                     if (var9 && var34 <= 4.5) {
                        var38 += 2.5;
                     }

                     if (var30) {
                        var38 += 6.0;
                     }

                     if (var20 >= var2.getHealth()) {
                        var38 += 180.0;
                     }

                     if (var38 > var14) {
                        var14 = var38;
                        var13 = new sb(var26, var17, var18, var20, var34, var38, var9, var10, var7, var31, var30);
                     }
                  }
               }
            }
         }
      }

      return var13;
   }

   private int d(boolean var1, boolean var2) {
      int var3 = this.cMW.HZ().Cu();
      if (var2) {
         if (var3 >= 150) {
            return 96;
         } else if (var3 >= 100) {
            return 128;
         } else {
            return var3 >= 35 ? 180 : 245;
         }
      } else if (var3 < 10) {
         return 245;
      } else if (var1) {
         if (var3 >= 150) {
            return 42;
         } else if (var3 >= 100) {
            return 54;
         } else if (var3 >= 35) {
            return 80;
         } else {
            return var3 >= 20 ? 120 : 245;
         }
      } else if (var3 >= 150) {
         return 18;
      } else if (var3 >= 100) {
         return 24;
      } else if (var3 >= 35) {
         return 36;
      } else {
         return var3 >= 20 ? 56 : 112;
      }
   }

   boolean h(Player var1, Player var2, sR var3, long var4) {
      rl var6 = this.cMW.HZ();
      double var7 = var6.h(var1.getLocation(), var2.getLocation());
      return var7 <= 4.6
         || this.cMW.q1(var2)
         || this.cMW.r0(var2)
         || this.cMW.t(var1, var2)
         || var6.g(var1, var3)
         || var4 < var3.dbM
         || var2.getHealth() <= 10.0;
   }
}
