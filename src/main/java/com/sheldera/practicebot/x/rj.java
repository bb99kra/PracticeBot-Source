package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import java.util.Random;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.block.Block;
import org.bukkit.entity.EnderCrystal;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

public final class rj {
   private static final int cNH = 2;
   private static final int cNI = 3;
   private static final double cNJ = 4.0;
   private static final double cNK = 8.0;
   private static final long cNL = 1400L;
   private static final double cNM = 5.0;
   private static final double cNN = 3.0;
   private static final double cNO = 4.0;
   private static final double cNP = 0.65;
   private static final double cNQ = 0.9;
   private static final double cNR = 2.25;
   private static final double cNS = 100.0;
   private static final long cNT = 100L;
   private static final long cNU = 180L;
   private static final long cNV = 400L;
   private static final double cNW = 2.25;
   private static final int cNX = 10;
   private static final double cNY = 0.215;
   private static final double cNZ = 0.91;
   private static final double cOa = 0.08;
   private final rl cOb;
   private final PracticeBotPlugin cOc;
   private final Random cOd;

   private static boolean h(sR var0) {
      if (var0 != null && var0.dcR != null) {
         return switch (var0.dcR) {
            case NATIVE_PATH, MANUAL_CHASE, STEP, BYPASS, OVERHEAD, RETREAT, SWIM -> true;
            case IDLE, COMBAT_POSITIONING -> false;
         };
      } else {
         return false;
      }
   }

   public rj(rl var1) {
      this.cOb = var1;
      this.cOc = var1.Ia();
      this.cOd = var1.Ib();
   }

   public Location p1(Player var1) {
      return this.cOb.p1(var1);
   }

   private void i(ud var1, Player var2) {
      if (var1 != null) {
         var1.NX().cancelNavigation();
         ub var3 = var1.ah(ub.class);
         if (var3 != null && var3.getFollowing() != null) {
            var3.follow(null);
         }

         var1.NZ();
      }

      if (var2 != null) {
         var2.setSprinting(false);
         Vector var4 = var2.getVelocity();
         var4.setX(var4.getX() * 0.35);
         var4.setZ(var4.getZ() * 0.35);
         var2.setVelocity(var4);
      }
   }

   private boolean a(ud var1, Player var2, Player var3, sR var4, long var5, qQ var7) {
      boolean var8 = this.cOd.nextInt(100) < 60;
      if (var8) {
         return this.cOb.b(var1, var2, var3, var4, var5, var7) ? true : this.cOb.c(var1, var2, var3, var4, var5, var7);
      } else {
         return this.cOb.c(var1, var2, var3, var4, var5, var7) ? true : this.cOb.b(var1, var2, var3, var4, var5, var7);
      }
   }

   private long i(sR var1) {
      if (var1 == null) {
         return 0L;
      } else {
         long var2 = Math.max(var1.cZu, var1.cZv);
         var2 = Math.max(var2, var1.cZy);
         var2 = Math.max(var2, var1.dbK);
         var2 = Math.max(var2, var1.cZB);
         var2 = Math.max(var2, var1.dbW);
         var2 = Math.max(var2, var1.ddx);
         return Math.max(var2, var1.dbc);
      }
   }

   private boolean h(sR var1, long var2) {
      return var1 != null
         && (var1.daB || var1.daJ || var1.dbC || var1.dbS || var1.dbT || var1.dbs || var1.daC || var1.daG || var1.dao || var1.ddJ || this.cOb.r(var1, var2));
   }

   private boolean i(sR var1, long var2) {
      return var1 != null
         && (this.h(var1, var2) || var1.dbB != null || var1.dbg > var2 || var1.daK > var2 || var1.ddP > var2 || var1.ddQ > var2 || this.cOb.q(var1, var2));
   }

   private void a(Location var1, Vector var2, sR var3, long var4, boolean var6) {
      if (var6) {
         var3.cZY = var1.getY();
         var3.ced = var4;
         var3.ceb = 0;
         var3.cZZ++;
         var3.ddH = 0;
         var3.ddA = 0L;
         if (var3.cew && var3.cZZ >= 3) {
            double var9 = Math.sqrt(var2.getX() * var2.getX() + var2.getZ() * var2.getZ());
            if (var9 < 0.15 && Math.abs(var2.getY()) < 0.08) {
               var3.cew = false;
               var3.daa = 0L;
               var3.dae = true;
               var3.dad = var4;
            }
         }
      } else {
         var3.ceb++;
         var3.cZZ = 0;
         double var7 = var2.length();
         if (var7 < 0.03) {
            var3.ddH++;
         } else {
            var3.ddH = 0;
         }
      }
   }

   private boolean t1(Player var1) {
      int var2 = this.cOb.Cu();
      int var3 = var2 >= 150 ? 5 : (var2 >= 100 ? 4 : 3);
      return Math.floorMod(Bukkit.getCurrentTick() + var1.getEntityId(), var3) == 0;
   }

   private boolean a(Player var1, Player var2, qQ var3, Vector var4, Location var5) {
      if (this.cOb.g(var3) && this.cOb.k(var1, Material.MACE)) {
         if (var4.getY() >= -0.08) {
            return false;
         } else {
            Location var6 = var2.getLocation();
            double var7 = var5.getX() - var6.getX();
            double var9 = var5.getY() - var6.getY();
            double var11 = var5.getZ() - var6.getZ();
            double var13 = 5.5;
            double var15 = 6.5;
            double var17 = var7 * var7 + var11 * var11;
            return var17 < var13 * var13 && var17 + var9 * var9 < var15 * var15;
         }
      } else {
         return false;
      }
   }

   private boolean a(Player var1, Player var2, qQ var3, sR var4, Vector var5, Location var6, boolean var7, boolean var8, long var9) {
      if (var7 || var8 || !this.cOb.IG()) {
         return false;
      } else if (var4.cew || var4.dae || var4.ddC || var4.daf <= 10) {
         return false;
      } else if (var4.ceb <= 1 || var4.del || this.i(var4, var9)) {
         return false;
      } else {
         return this.t1(var1) ? false : !this.a(var1, var2, var3, var5, var6);
      }
   }

   private void a(ud var1, Player var2, Player var3, sR var4, Vector var5, long var6) {
      this.cOb.a(var1, var2, this.p1(var3), var4, true);
      var4.dab = var5.clone();
      var4.ddB = var5.length();
   }

   private void j(Player var1, Player var2, sR var3, long var4) {
      if (var1 != null && var2 != null && var3 != null && !var3.del && !this.i(var3, var4)) {
         this.c(var1, var2, var3);
      }
   }

   private void c(Player var1, Player var2, sR var3) {
      int var4 = Bukkit.getCurrentTick();
      if (var3.ddI != var4) {
         var3.ddI = var4;
         Vector var5 = var2.getLocation().toVector().subtract(var1.getLocation().toVector()).setY(0.0);
         if (!(var5.lengthSquared() < 0.01)) {
            var5.normalize();
            Vector var6 = var1.getVelocity();
            double var7 = Math.sqrt(var6.getX() * var6.getX() + var6.getZ() * var6.getZ());
            Vector var9 = var5.multiply(0.215);
            var6.setX(var6.getX() * 0.91 + var9.getX() * 0.08);
            var6.setZ(var6.getZ() * 0.91 + var9.getZ() * 0.08);
            double var10 = Math.sqrt(var6.getX() * var6.getX() + var6.getZ() * var6.getZ());
            double var12 = Math.max(0.215, var7 * 0.91 + 0.02);
            if (var10 > var12 && var10 > 1.0E-6) {
               double var14 = var12 / var10;
               var6.setX(var6.getX() * var14);
               var6.setZ(var6.getZ() * var14);
            }

            var1.setVelocity(var6);
         }
      }
   }

   private void a(ud var1, Player var2, Player var3, qQ var4, sR var5) {
      if (var2 != null && var5 != null && nM.al(var3) && var2.getWorld().equals(var3.getWorld()) && !this.cOb.z0(var2) && !this.cOb.d(var2, false)) {
         if (var5.cew || var5.dae || var5.ddC || var5.daf <= 10) {
            this.cOb.a(var1, var2, var3, var4);
            if (!var5.del && !var5.ddJ && !var5.daC && !var5.daG) {
               this.c(var2, var3, var5);
            }
         }
      }
   }

   private boolean a(ud var1, Player var2, Player var3, qQ var4, sR var5, Vector var6, long var7) {
      if (var1 != null && var2 != null && var3 != null && var4 != null && var5 != null) {
         if (var6.getY() >= -0.1 || var5.del || var5.daC || var5.daG || var5.dbs) {
            return false;
         } else if (var5.cew && var5.ceb <= 3) {
            return false;
         } else {
            double var9 = this.cOb.v1(var2);
            if (var5.ceb >= 3 && !(var9 < 2.25)) {
               if (var7 >= var5.ddA
                  && var7 - var5.ddz >= 180L
                  && this.cOb.a(var5, var4, var7)
                  && this.cOb.k(var2, Material.ENDER_PEARL)
                  && !this.cOb.c(var5, var4, var7)
                  && !this.cOb.l(var5, var7)) {
                  double var11 = var2.getLocation().distance(var3.getLocation());
                  boolean var13 = this.cOb.g(var2, var5);
                  AttributeInstance var14 = var2.getAttribute(Attribute.MAX_HEALTH);
                  double var15 = var14 == null ? 20.0 : var14.getValue();
                  boolean var17 = var15 > 0.0 && var2.getHealth() / var15 < this.cOb.m(var4);
                  boolean var18 = var9 >= 4.5;
                  boolean var19 = var11 >= this.cOb.n(var4) || var5.dai > 1400L;
                  if (!var13 && !var18 && !var19) {
                     return false;
                  } else if (!var13 && this.a(var4, var5, var7, "FALLING_RECOVERY")) {
                     return false;
                  } else {
                     var5.ddz = var7;
                     if ((var17 && var13 || var18) && this.cOb.d(var1, var2, var3, var4, var5, var7)) {
                        var5.ddA = 0L;
                        return true;
                     } else if (var19 && this.cOb.c(var1, var2, var3, var4, var5, var7)) {
                        var5.ddA = 0L;
                        return true;
                     } else {
                        var5.ddA = var7 + 400L;
                        return false;
                     }
                  }
               } else {
                  return false;
               }
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   private boolean a(qQ var1, sR var2, long var3, String var5) {
      if (var1 != null && var2 != null && var5 != null) {
         int var6 = var1.HU();
         if (var6 <= 0) {
            var2.dbo = 0L;
            var2.dbp = 0L;
            var2.dbq = 0L;
            var2.dbr = "";
            return false;
         } else if (var5.equals(var2.dbr) && var3 < var2.dbo) {
            return true;
         } else if (var5.equals(var2.dbr) && var3 < var2.dbp) {
            return false;
         } else if (var3 < var2.dbq) {
            return false;
         } else {
            var2.dbq = var3 + 180L;
            if (this.cOd.nextInt(100) >= var6) {
               return false;
            } else {
               long var7 = Math.max(90L, var1.c(this.cOd));
               if (var7 <= 0L) {
                  var7 = 120L + this.cOd.nextInt(121);
               }

               var2.dbr = var5;
               var2.dbo = var3 + var7;
               var2.dbp = var2.dbo + 420L;
               return true;
            }
         }
      } else {
         return false;
      }
   }

   private boolean a(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6, double var8) {
      if (var5 == null || var8 > 3.45) {
         return false;
      } else if (this.h(var5, var6)) {
         return false;
      } else if (var6 - var5.dch < 950L) {
         return false;
      } else {
         long var10 = this.i(var5);
         if (var10 > 0L && var6 - var10 < 1000L) {
            return false;
         } else {
            var5.dch = var6;
            this.cOb.o(var5);
            this.cOb.n(var5);
            var5.daB = false;
            return this.cOb.k(var4) && this.cOb.a(var1, var2, var3, var4, var5, var6) ? true : this.cOb.i(var1, var2, var3, var4, var5, var6);
         }
      }
   }

   private void a(ud var1, Player var2, Player var3, nM var4, qQ var5, sR var6, long var7) {
      try {
         this.cOb.o(var6);
         this.cOb.n(var6);
         this.cOb.r(var6);
         this.cOb.m(var6);
         this.cOb.j(var6);
         this.cOb.p(var6);
         var6.daB = false;
         var6.daC = false;
         var6.dbs = false;
         var6.daG = false;
         var6.daJ = false;
         var6.daH = false;
         if (var6.dao && var2.getHealth() >= 10.0) {
            this.cOb.m(var2, var6);
         }

         if (!var6.dao && var2.getHealth() < 10.0 && this.cOb.h(var5)) {
            this.cOb.g(var2, var6, var7);
         }

         if (!var6.dao && !this.cOb.a(var2, Material.NETHERITE_SWORD)) {
            this.cOb.a(var2, Material.DIAMOND_SWORD);
         }

         if (var6.dao) {
            double var9 = var2.getLocation().distance(var3.getLocation());
            if (var2.getHealth() >= 10.0 && this.cOb.b(var2, var3, var6, var7, var9)) {
               this.cOb.m(var2, var6);
            } else if (this.cOb.h(var2, var6, var7)) {
               return;
            }
         }

         if (this.cOb.b(var1, var2, var3, var5, var6, var7)) {
            return;
         }

         if (!this.cOb.k(var5) || !this.cOb.a(var1, var2, var3, var5, var6, var7)) {
            this.cOb.i(var1, var2, var3, var5, var6, var7);
            return;
         }
      } finally {
         this.cOb.u(var1, var2, var3, var5, var6, var7);
      }
   }

   public void b(ud var1, Player var2, Player var3, nM var4) {
      if (var4.wP()) {
         if (var2 != null && !var2.isDead()) {
            sR var5 = this.cOb.Ii().b(var2.getUniqueId(), var0 -> new sR());
            long var6 = System.currentTimeMillis();
            qU var8 = this.cOc.Bw();
            if (var8 != null && var8.cy(var1.mY())) {
               var1.NX().cancelNavigation();
            } else {
               if (!nM.al(var3)) {
                  var3 = this.t(var2, var4);
               }

               if (var3 != null) {
                  if (this.cOb.F(var3)) {
                     if (var2.getWorld().equals(var3.getWorld())) {
                        qQ var9 = var4.wQ();
                        this.cOb.x(var2, var3);

                        try {
                           var5.daJ = false;
                           var5.daH = false;
                           var5.dbJ = false;
                           var5.dbT = false;
                           if (var5.dbS && var6 - var5.dbK > 1500L) {
                              this.cOb.e(var2, var5);
                           }

                           this.cOb.u(var2, var3, var9, var5, var6);
                           this.cOb.a(var2, var3, var5, var6);
                           if (this.cOb.q(var5, var6) && !var5.dbC && !this.cOb.g(var2, var3, var9, var5, var6) && var6 - var5.ddx > 180L) {
                              this.cOb.n(var5);
                              var5.daB = false;
                           }

                           if (var5.ddJ && (var5.ddK <= 0L || var6 - var5.ddK > 100L)) {
                              this.cOb.j(var5);
                           }

                           if (var5.ddJ) {
                              var1.NX().cancelNavigation();
                              var2.setSprinting(false);
                              return;
                           }

                           boolean var10 = qi.g1(var2);
                           var4.cfc = qi.h0(var2);
                           if (var10) {
                              this.a(var1, var2, var3, var4, var9, var5, var6);
                              return;
                           }

                           if (var5.dao) {
                              double var11 = var2.getLocation().distance(var3.getLocation());
                              if (this.cOb.b(var2, var3, var5, var6, var11)) {
                                 this.cOb.m(var2, var5);
                              } else {
                                 this.i(var1, var2);
                                 if (this.cOb.h(var2, var5, var6)) {
                                    return;
                                 }
                              }
                           }

                           this.cOb.d(var2, var5, var6);
                           this.cOb.c(var2, var5, var6);
                           this.cOb.i(var2, var5, var6);
                           var2.setGravity(true);
                           Vector var44 = var2.getVelocity();
                           Location var12 = var2.getLocation();
                           if (var5.dag == null) {
                              var5.dag = var12.clone();
                              var5.dah = var6;
                           }

                           boolean var13 = this.cOb.z0(var2);
                           boolean var14 = this.cOb.d(var2, var13);
                           this.a(var12, var44, var5, var6, var14);
                           this.cOb.k(var2, var5);
                           this.cOb.a(var2, var5, var44, var6, var14);
                           if (!var14 && !var13 && this.a(var1, var2, var3, var9, var5, var44, var6)) {
                              var5.dab = var44.clone();
                              var5.ddB = var44.length();
                              return;
                           }

                           if (this.a(var2, var3, var9, var5, var44, var12, var14, var13, var6)) {
                              this.a(var1, var2, var3, var5, var44, var6);
                              return;
                           }

                           if (this.cOb.a(var1, var2, var3, var9, var5, var4, var6)) {
                              return;
                           }

                           if (this.cOb.b(var1, var2, var3, var9, var5, var6)) {
                              return;
                           }

                           if (this.cOb.k(var9) && (this.cOb.Iy().q1(var2) || this.cOb.Iy().r0(var2)) && this.cOb.a(var1, var2, var3, var9, var5, var6)) {
                              return;
                           }

                           sc var15 = this.cOb.k(var2, var3, var9, var5, var6);
                           boolean var16 = var15.KB() == sd.NONE && "HIGH_LOAD_THROTTLED".equals(var15.hk());
                           if (var15.Kv()) {
                              var2.setGravity(true);
                              this.cOb.p(var5);
                              if (var15.Kw()) {
                                 boolean var48 = this.cOb.t(var1, var2, var3, var9, var5, var6);
                                 if (var48 || !this.cOb.o(var1, var2, var3, var9, var5, var6)) {
                                    if (!var48) {
                                       this.cOb.a(var1, var2, var3, var5, var6);
                                    }

                                    return;
                                 }

                                 return;
                              }

                              boolean var47 = var15.KB() == sd.BREAK_SAFE
                                 ? this.cOb.l(var1, var2, var3, var9, var5, var6)
                                 : this.cOb.j(var1, var2, var3, var9, var5, var6);
                              if (var47) {
                                 return;
                              }

                              if (!this.cOb.o(var1, var2, var3, var9, var5, var6)) {
                                 Location var18 = var15.Kz();
                                 if (var18 != null && (var5.daJ || var5.dbC)) {
                                    this.cOb.d(var1, var2, var18, var5);
                                 }

                                 this.cOb.v0(var2);
                                 this.cOb.a(var1, var2, var3, var5, var6);
                                 return;
                              }

                              return;
                           }

                           if (!var14 && !var13) {
                              if (var5.cew) {
                                 this.cOb.a(var1, var2, var3, var9);
                              }

                              if (!var5.del || !this.cOb.e(var2, var5, var6)) {
                                 double var46 = var44.getY();
                                 if (var46 < -0.08 && this.cOb.g(var9) && this.cOb.k(var2, Material.MACE)) {
                                    Location var49 = var3.getLocation();
                                    double var52 = var12.getX() - var49.getX();
                                    double var54 = var12.getY() - var49.getY();
                                    double var56 = var12.getZ() - var49.getZ();
                                    double var57 = 5.5;
                                    double var58 = 6.5;
                                    double var63 = var52 * var52 + var56 * var56;
                                    double var67 = var63 + var54 * var54;
                                    if (var63 < var57 * var57 && var67 < var58 * var58 && this.cOb.v1(var2) >= 2.0 && !this.cOb.q(var2, var3, var9, var5, var6)
                                       )
                                     {
                                       this.cOb.g(var1, var2, var3, var9, var5, var6);
                                    }
                                 }

                                 if (!var5.daC && !var5.daG && !this.cOb.m(var2, var3, var9, var5, var6)) {
                                    this.cOb.a(var1, var2, this.p1(var3), var5, true);
                                 }

                                 if (var5.daC) {
                                    this.cOb.h(var1, var2, var3, var9, var5, var6);
                                 }

                                 this.j(var2, var3, var5, var6);
                                 if (var5.ceb > 20 && var5.ddH > 10 && var5.dag != null) {
                                    double var50 = var5.dag.distance(var12);
                                    if (var50 < 0.01) {
                                       Vector var21 = var2.getVelocity();
                                       var21.setY(-0.15);
                                       var2.setVelocity(var21);
                                       var5.ddH = 0;
                                    }
                                 }

                                 if (var5.ceb > 10) {
                                    double var51 = var44.length();
                                    if (var51 < 0.03) {
                                       Location var53 = var12.clone().add(0.0, -0.5, 0.0);
                                       Block var55 = this.cOb.ak(var53);
                                       if (var55.getType().isSolid()) {
                                          var5.ceb = 0;
                                          var5.ddH = 0;
                                          var5.cZZ = 1;
                                          if (var5.cew) {
                                             var5.cew = false;
                                             var5.dae = false;
                                             var5.ddC = false;
                                          }
                                       }
                                    }
                                 }

                                 var5.dab = var44.clone();
                                 var5.ddB = var44.length();
                                 return;
                              }

                              if (!this.cOb.m(var2, var3, var9, var5, var6)) {
                                 this.cOb.a(var1, var2, this.p1(var3), var5, true);
                              }

                              var5.dab = var2.getVelocity().clone();
                              var5.ddB = var5.dab.length();
                              return;
                           }

                           if (var13) {
                              if (var5.dao && var2.getHealth() >= 10.0) {
                                 this.cOb.m(var2, var5);
                              }

                              if (!var5.dao && var2.getHealth() < 10.0 && this.cOb.h(var9)) {
                                 this.cOb.g(var2, var5, var6);
                              }

                              if (!var5.dao || !this.cOb.h(var2, var5, var6)) {
                                 if (!this.cOb.n(var5, var6)) {
                                    EnderCrystal var45 = this.cOb.y0(var2);
                                    if (var45 != null) {
                                       this.cOb.a(var1, var2, var3, var45, var9, var5, var6);
                                    }

                                    this.cOb.l(var1, var2, var3, var9, var5, var6);
                                 }

                                 this.cOb.u(var1, var2, var3, var9, var5, var6);
                                 return;
                              }

                              this.cOb.u(var1, var2, var3, var9, var5, var6);
                              return;
                           }

                           if (this.cOb.p(var1, var2, var3, var9, var5, var6)) {
                              return;
                           }

                           double var17 = var5.dag.distance(var12);
                           if (var6 - var5.dah > 500L) {
                              if (h(var5) && var17 < 0.5) {
                                 var5.dai = var5.dai + (var6 - var5.dah);
                              } else {
                                 var5.dai = 0L;
                              }

                              var5.dag = var12.clone();
                              var5.dah = var6;
                           }

                           Location var19 = var3.getLocation();
                           double var20 = var12.distance(var19);
                           double var22 = var2.getAttribute(Attribute.MAX_HEALTH).getValue();
                           double var24 = var2.getHealth();
                           double var26 = var24 / var22;
                           boolean var28 = var26 < this.cOb.m(var9);
                           boolean var29 = this.cOb.y1(var3);
                           if (var5.dbs && this.cOb.f(var1, var2, var3, var9, var5, var6)) {
                              return;
                           }

                           if (var5.daC) {
                              this.cOb.h(var1, var2, var3, var9, var5, var6);
                              if (var5.daC || var5.daE != null || var5.daF > 0 || var5.daG) {
                                 return;
                              }
                           }

                           if (var5.dao) {
                              if (this.cOb.b(var2, var3, var5, var6, var20)) {
                                 this.cOb.m(var2, var5);
                              } else {
                                 this.i(var1, var2);
                                 if (this.cOb.h(var2, var5, var6)) {
                                    return;
                                 }
                              }
                           }

                           if (this.cOb.r(var5, var6)) {
                              boolean var30 = this.cOb.o(var2, var3, var9, var5, var6) || this.cOb.m(var2, var3, var9, var5, var6);
                              boolean var31 = this.cOb.k(var9) && (var5.dbS || var5.dbT || var5.dci > var6 || var5.dbK > 0L && var6 - var5.dbK <= 900L);
                              if (!var30 && !var31) {
                                 if (!this.cOb.b(var2, var3, var5)) {
                                    this.cOb.a(var1, var2, var3, var5, 0.0);
                                 }

                                 var5.dab = var44.clone();
                                 var5.ddB = var44.length();
                                 return;
                              }

                              this.cOb.p(var5);
                              this.cOb.v0(var2);
                           }

                           if (this.cOb.g(var9) && this.cOb.e(var1, var2, var3, var9, var5, var6)) {
                              return;
                           }

                           if (!var28) {
                              if (var5.day) {
                                 var5.day = false;
                                 var5.daz = false;
                                 var5.daA = false;
                              }

                              if (var5.dav > 0 || var5.daw > 0) {
                                 var5.dav = 0;
                                 var5.daw = 0;
                              }
                           }

                           if (var5.dbS) {
                              if (var5.dai <= 900L && var6 - var5.dbK <= 1500L) {
                                 Location var62 = var5.dbN != null ? var5.dbN : this.p1(var3);
                                 this.cOb.b(var1, var2, var62, var5);
                                 return;
                              }

                              this.cOb.e(var2, var5);
                           }

                           if (!this.cOb.n(var5, var6) && !this.cOb.r(var5, var6)) {
                              if (!var5.dbC && this.cOb.a(var1, var2, var9, var5, var6)) {
                                 return;
                              }

                              EnderCrystal var59 = this.cOb.y0(var2);
                              if (var59 != null) {
                                 this.cOb.a(var1, var2, var3, var59, var9, var5, var6);
                              }

                              if (this.cOb.q(var5, var6)) {
                                 Block var64 = this.cOb.ak(var5.ddw);
                                 if (var64.getType() == Material.OBSIDIAN && this.cOb.a(var64, var3, var5, var6)) {
                                    if (this.cOb.a(var1, var2, var3, var64, var9, var5, var6)) {
                                       this.cOb.n(var5);
                                       return;
                                    }
                                 } else {
                                    this.cOb.n(var5);
                                 }
                              }

                              if (var6 < var5.dbH && var5.dbI != null && !var5.daH) {
                                 Block var65 = this.cOb.ak(var5.dbI);
                                 if (var65.getType() == Material.OBSIDIAN && this.cOb.a(var65, var3, var5, var6)) {
                                    if (this.cOb.a(var1, var2, var3, var65, var9, var5, var6)) {
                                       return;
                                    }
                                 } else {
                                    var5.dbH = 0L;
                                    var5.dbI = null;
                                 }
                              }

                              if (this.cOb.m(var1, var2, var3, var9, var5, var6)) {
                                 return;
                              }

                              if (this.cOb.a(var1, var2, var3, var9, var5, var6)) {
                                 return;
                              }

                              if (this.cOb.j(var2, var3, var9, var5, var6) && this.cOb.l(var1, var2, var3, var9, var5, var6)) {
                                 return;
                              }

                              if (!var16 && !this.cOb.a(var2, var3, var5, var9, var6) && this.cOb.j(var1, var2, var3, var9, var5, var6)) {
                                 return;
                              }

                              if (this.cOb.l(var1, var2, var3, var9, var5, var6)) {
                                 return;
                              }
                           }

                           if (var28
                              && this.cOb.h(var9)
                              && !var5.daA
                              && !this.h(var5, var6)
                              && !var5.daJ
                              && !var5.dbT
                              && !this.cOb.m(var2, var3, var9, var5, var6)
                              && (var20 <= 6.5 || this.cOb.g(var2, var5))) {
                              if (!var5.day) {
                                 var5.day = true;
                                 var5.daz = this.cOd.nextInt(100) < this.cOb.o(var9);
                              }

                              if (var5.daz && this.cOb.a(var5, var9, var6) && this.cOb.k(var2, Material.ENDER_PEARL)) {
                                 long var60 = var5.cZL;
                                 if (this.cOb.d(var1, var2, var3, var9, var5, var6)) {
                                    if (var5.cZL > var60) {
                                       var5.daA = true;
                                    }

                                    return;
                                 }

                                 var5.daA = true;
                              }
                           }

                           if (!var28
                              || !this.cOb.h(var9)
                              || !(var20 > 4.0)
                              || var5.dao
                              || var5.dbw
                              || var5.daJ
                              || var5.daB
                              || var5.dbC
                              || var5.dbS
                              || var5.dbT
                              || this.cOb.m(var2, var3, var9, var5, var6)
                              || var5.dav >= Math.max(1, var5.daw <= 0 ? 2 : var5.daw)
                              || !this.cOb.g(var2, var5, var6)) {
                              if (this.cOb.t(var1, var2, var3, var9, var5, var6)) {
                                 return;
                              }

                              boolean var61 = this.cOb.k(var9) && (this.cOb.Iy().q1(var2) || this.cOb.Iy().r0(var2));
                              boolean var66 = !var61
                                 && this.cOb.ab(var2, var3)
                                 && !this.cOb.q(var5, var6)
                                 && !this.cOb.n(var5, var6)
                                 && this.cOb.d(var5, var9, var6)
                                 && this.cOb.k(var2, Material.OBSIDIAN)
                                 && this.cOb.k(var2, Material.END_CRYSTAL);
                              if (var66 && this.cOb.k(var1, var2, var3, var9, var5, var6)) {
                                 return;
                              }

                              if (this.cOb.q(var5, var6) && !this.cOb.g(var2, var3, var9, var5, var6)) {
                                 this.cOb.n(var5);
                                 var5.daB = false;
                              }

                              if (this.cOb.k(var9) && var5.dcf >= 3 && !var5.dbS && !var5.dbT) {
                                 var5.dci = var6 + 2200L;
                                 this.cOb.q(var5);
                                 this.cOb.o(var5);
                                 this.cOb.n(var5);
                                 var5.daB = false;
                                 var5.dbC = false;
                                 if (this.cOb.a(var1, var2, var3, var9, var5, var6)) {
                                    return;
                                 }
                              }

                              if (this.cOb.k(var9)
                                 && !var5.dbS
                                 && !var5.dbT
                                 && !this.cOb.g(var2, var3, var9, var5, var6)
                                 && this.cOb.a(var1, var2, var3, var9, var5, var6)) {
                                 return;
                              }

                              if (this.a(var1, var2, var3, var9, var5, var6, var20)) {
                                 return;
                              }

                              if (!this.cOb.n(var5, var6)
                                 && !this.cOb.r(var5, var6)
                                 && !var16
                                 && this.cOb.d(var5, var9, var6)
                                 && this.cOb.k(var2, Material.OBSIDIAN)
                                 && this.cOb.k(var2, Material.END_CRYSTAL)
                                 && this.cOb.k(var1, var2, var3, var9, var5, var6)) {
                                 return;
                              }

                              if (this.cOb.o(var1, var2, var3, var9, var5, var6)) {
                                 return;
                              }

                              if (var14) {
                                 var2.setSprinting(true);
                              }

                              boolean var32 = var5.dai > 1400L && var20 > 4.0;
                              boolean var33 = !var28 && var3.isOnGround() && this.cOb.a(var2, var3, var5, var20);
                              boolean var34 = !var28 && !var3.isOnGround() && this.cOb.v1(var3) > 1.5 && this.cOb.g(var9);
                              boolean var35 = !var28 && var3.isOnGround() && var20 >= this.cOb.n(var9) && !this.a(var9, var5, var6, "GROUND_CHASE");
                              if (var14
                                 && this.cOb.a(var5, var9, var6)
                                 && this.cOb.k(var2, Material.ENDER_PEARL)
                                 && !this.cOb.c(var5, var9, var6)
                                 && !this.cOb.l(var5, var6)
                                 && (var32 || var33 || var34 || var35)
                                 && this.cOb.c(var1, var2, var3, var9, var5, var6)) {
                                 if (var5.cZL > 0L) {
                                    var5.dai = 0L;
                                 }

                                 return;
                              }

                              if (!var14) {
                                 var5.dab = var44.clone();
                                 var5.ddB = var44.length();
                                 return;
                              }

                              if (var20 > 4.0) {
                                 this.cOb.s(var1, var2, var3, var9, var5, var6);
                                 boolean var68 = this.cOb.A(var3);
                                 boolean var69 = this.cOb.q(var2, var3, var9, var5, var6);
                                 boolean var70 = var69 && !var5.daJ && !var5.dbC && !var5.dbT && !var5.dbS && var20 <= 3.5;
                                 if (var20 <= 3.5 && (!var69 || var70)) {
                                    boolean var72 = this.a(var1, var2, var3, var5, var6, var9);
                                    if (!var72) {
                                       var72 = this.cOb.i(var1, var2, var3, var9, var5, var6);
                                    }

                                    if (var72) {
                                       var5.dab = var44.clone();
                                       var5.ddB = var44.length();
                                       return;
                                    }
                                 }

                                 if (!this.cOb.n(var5, var6) && !this.cOb.q(var5, var6) && !this.cOb.r(var5, var6)) {
                                    boolean var73 = this.cOb.ab(var2, var3);
                                    boolean var74 = var73 || !var16 && var6 - var5.cZy >= 250 + this.cOd.nextInt(40);
                                    if (var74
                                       && this.cOb.d(var5, var9, var6)
                                       && !this.cOb.q(var1, var2, var3, var9, var5, var6)
                                       && !this.cOb.r(var1, var2, var3, var9, var5, var6)) {
                                       this.cOb.k(var1, var2, var3, var9, var5, var6);
                                       return;
                                    }
                                 }

                                 return;
                              }

                              this.cOb.an(var1);
                              if (this.cOb.g(var9)
                                 && this.cOb.d(var2, var5, var9, var6)
                                 && var20 <= 4.2
                                 && !this.cOb.c(var5, var9, var6)
                                 && !var5.daB
                                 && !var5.dbs
                                 && this.cOb.k(var2, Material.MACE)
                                 && this.cOb.o(var2.getEyeLocation(), var3.getEyeLocation())
                                 && var6 - var5.dbv > 2000L
                                 && !var5.dbw
                                 && !this.cOb.q(var2, var3, var9, var5, var6)) {
                                 this.cOb.p(var5);
                                 var5.dbs = true;
                                 var5.dbt = var6 + 450L;
                                 var5.dbu = 0;
                              }

                              boolean var36 = this.cOb.A(var3);
                              boolean var37 = this.cOb.q(var2, var3, var9, var5, var6);
                              boolean var38 = var37 && !var5.daJ && !var5.dbC && !var5.dbT && !var5.dbS && var20 <= 3.35;
                              if (!var5.dbs && (!var37 || var38) && var20 <= 3.0 && this.cOb.o(var2.getEyeLocation(), var3.getEyeLocation())) {
                                 boolean var39 = this.a(var1, var2, var3, var5, var6, var9);
                                 if (!var39) {
                                    var39 = this.cOb.i(var1, var2, var3, var9, var5, var6);
                                 }

                                 if (var39) {
                                    var5.dab = var44.clone();
                                    var5.ddB = var44.length();
                                    return;
                                 }
                              }

                              if (!this.cOb.n(var5, var6) && !this.cOb.q(var5, var6) && !this.cOb.r(var5, var6)) {
                                 boolean var71 = this.cOb.ab(var2, var3);
                                 boolean var40 = var71 || !var16 && var6 - var5.cZy >= 300 + this.cOd.nextInt(60);
                                 if (var40
                                    && this.cOb.d(var5, var9, var6)
                                    && !this.cOb.q(var1, var2, var3, var9, var5, var6)
                                    && !this.cOb.r(var1, var2, var3, var9, var5, var6)) {
                                    this.cOb.k(var1, var2, var3, var9, var5, var6);
                                 }
                              }

                              if (this.a(var1, var2, var3, var9, var5, var6, var20)) {
                                 return;
                              }

                              this.cOb.a(var1, var2, var3, var9, var5, var6, var28);
                              var5.dab = var44.clone();
                              var5.ddB = var44.length();
                              return;
                           }

                           this.i(var1, var2);
                        } finally {
                           this.a(var1, var2, var3, var9, var5);
                           this.cOb.IE();
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public Player t(Player var1, nM var2) {
      Player var3 = var2.tK();
      if (!nM.al(var3)) {
         return null;
      } else if (!var1.getWorld().equals(var3.getWorld())) {
         return null;
      } else {
         double var4 = var1.getLocation().distance(var3.getLocation());
         if (var4 > 100.0) {
            return null;
         } else {
            qU var6 = this.cOc.Bw();
            return var6 != null && var6.cy(this.cOb.G(var1)) ? null : var3;
         }
      }
   }
}
