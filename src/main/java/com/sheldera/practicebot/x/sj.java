package com.sheldera.practicebot.x;

import java.util.Random;
import java.util.function.Supplier;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.attribute.Attribute;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

public final class sj {
   private static final double cVA = 3.0;
   private static final double cVB = 4.0;
   private static final double cVC = 4.0;
   private static final double cVD = 2.25;
   private static final double cVE = 0.9;
   private static final double cVF = 0.22;
   private static final double cVG = 0.105;
   private static final double cVH = 1.35;
   private static final double cVI = 1.8;
   private static final long cVJ = 400L;
   private static final double[][] cVK = new double[][]{
      {0.0, 0.0}, {0.85, 0.0}, {-0.85, 0.0}, {0.0, 0.85}, {0.0, -0.85}, {0.65, 0.65}, {-0.65, 0.65}, {0.65, -0.65}, {-0.65, -0.65}
   };
   private final rl cVL;
   private final Random cVM;

   public sj(rl var1) {
      this.cVL = var1;
      this.cVM = var1.Ib();
   }

   private boolean a(Player var1, Player var2, sR var3, long var4, float var6, boolean var7) {
      if (var1 != null && var2 != null && var3 != null) {
         long var8 = this.cVL.b(var1, var2, var3, var7);
         Location var10 = var2.getLocation();
         boolean var11 = var3.dcM != null && var3.dcM.equals(var2.getUniqueId());
         boolean var12 = var3.dcN == null
            || var3.dcN.getWorld() == null
            || !var3.dcN.getWorld().equals(var10.getWorld())
            || this.cVL.h(var3.dcN, var10) > 0.85
            || Math.abs(var3.dcN.getY() - var10.getY()) > 0.75;
         boolean var13 = Math.abs(var3.dcQ - var6) > 0.05F;
         return !var11 || var12 || var13 || var4 - var3.dcO >= var8;
      } else {
         return true;
      }
   }

   private void b(Player var1, sR var2, long var3, float var5) {
      if (var1 != null && var2 != null) {
         var2.dcM = var1.getUniqueId();
         var2.dcN = var1.getLocation().clone();
         var2.dcO = var3;
         var2.dcQ = var5;
         var2.cfr = var3;
      }
   }

   private void ad(sR var1) {
      if (var1 != null) {
         var1.dcM = null;
         var1.dcN = null;
      }
   }

   private void a(ud var1, sR var2, long var3, sS var5) {
      this.cVL.Iz().a(var1, var2, var5, var3);
   }

   private void a(Player var1, Vector var2, double var3, double var5, float var7) {
      if (var1 != null && var2 != null && !(var2.lengthSquared() < 1.0E-4)) {
         double var8 = Math.max(0.75, Math.min(1.35, (double)var7));
         Vector var10 = var1.getVelocity();
         var10.setX(var10.getX() * var3 + var2.getX() * var5 * var8);
         var10.setZ(var10.getZ() * var3 + var2.getZ() * var5 * var8);
         var1.setVelocity(var10);
      }
   }

   private boolean a(Player var1, Player var2, sR var3, double var4, double var6, boolean var8) {
      if (var8) {
         return false;
      } else if (!this.cVL.a(var1, var2, var3, var4, false)) {
         return false;
      } else {
         return !this.cVL.o(var1.getEyeLocation(), var2.getEyeLocation()) ? false : Math.abs(var6) <= 1.4 || var4 <= 5.0 && var6 <= 2.2 || var4 <= 12.0;
      }
   }

   private boolean y(sR var1, long var2) {
      return var1 != null
         && (var1.daB || var1.daJ || var1.dbC || var1.dbS || var1.dbT || var1.dbs || var1.daC || var1.daG || var1.ddJ || this.cVL.r(var1, var2));
   }

   private void d(ud var1, Player var2, Player var3, sR var4, long var5) {
      if (var1 != null
         && var2 != null
         && var3 != null
         && var4 != null
         && nM.al(var3)
         && var2.getWorld().equals(var3.getWorld())
         && !this.cVL.f(var2, var4)
         && !this.cVL.c(var2, var4)
         && !this.y(var4, var5)) {
         this.cVL.a(var1, var2, this.cVL.p1(var3), var4, true);
      }
   }

   private void c(ud var1, Player var2, Player var3) {
      if (var1 != null && var2 != null && var3 != null) {
         Supplier var4 = () -> {
            if (nM.al(var3) && var2.getWorld().equals(var3.getWorld())) {
               Location var3x = this.cVL.p1(var3);
               if (var3x != null) {
                  return var3x;
               }
            }

            return var2.getEyeLocation().add(var2.getEyeLocation().getDirection());
         };
         var1.NX().getDefaultParameters().lookAt(var4);
         var1.NX().getLocalParameters().lookAt(var4);
      }
   }

   private void e(Player var1, Vector var2) {
      if (var1 != null && var2 != null) {
         Vector var3 = var2.clone().setY(0.0);
         if (!(var3.lengthSquared() <= 1.0E-4)) {
            var3.normalize().multiply(0.105);
            Vector var4 = var1.getVelocity();
            var4.setX(var4.getX() * 0.35 + var3.getX() * 0.65);
            var4.setZ(var4.getZ() * 0.35 + var3.getZ() * 0.65);
            var1.setSprinting(false);
            var1.setVelocity(var4);
         }
      }
   }

   private void a(ud var1, Player var2, Player var3, sR var4, long var5, Vector var7, Location var8) {
      if (var1 != null && var2 != null && var4 != null) {
         this.a(var1, var4, var5, sS.STEP);
         Vector var9 = this.cVL.a(var2, var7);
         var2.setSprinting(true);
         var2.setJumping(true);
         var2.setVelocity(var9);
         var4.dac = var5;
         var4.del = true;
         var4.dem = var7 == null ? null : var7.clone().setY(0.0);
         var4.den = var8 == null ? null : var8.clone();
         var4.deo = var5;
         var4.dep = 0;
         var4.deq = Integer.MIN_VALUE;
         var4.der = var2.getLocation().getY();
         var4.cZA = var5;
         var4.ddG = var5;
         var4.deu = null;
         var4.dev = 0L;
         this.d(var1, var2, var3, var4, var5);
      }
   }

   public void s(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      sc var8 = this.cVL.k(var2, var3, var4, var5, var6);
      if (var8.Kv()) {
         this.a(var1, var5, var6, sS.COMBAT_POSITIONING);
         if (var8.Kw()) {
            this.t(var1, var2, var3, var4, var5, var6);
         }
      } else if (var5.cew || var5.dae) {
         this.a(var1, var5, var6, sS.COMBAT_POSITIONING);
         this.cVL.a(var1, var2, var3, var4);
      } else if (var5.dbw) {
         this.a(var1, var5, var6, sS.COMBAT_POSITIONING);
         this.cVL.a(var1, var2, var3, var5, var6);
      } else if (this.cVL.z0(var2)) {
         this.u(var1, var2, var3, var4, var5, var6);
      } else {
         Location var9 = var2.getLocation();
         Location var10 = var3.getLocation();
         World var11 = var9.getWorld();
         if (var11 != null) {
            Location var12 = this.cVL.e(var2, var3, var5);
            Vector var13 = this.cVL.b(var9, var12 != null ? var12 : var10, this.cVL.f(var2, var3, var5));
            boolean var14 = this.cVL.C(var2);
            double var15 = var10.getY() - var9.getY();
            double var17 = this.cVL.h(var9, var10);
            boolean var19 = var12 == null && this.cVL.ad(var2, var3);
            boolean var20 = var15 > 1.35;
            Block var21 = var12 == null ? this.cVL.a(var2, var3, var13, var11) : null;
            boolean var22 = this.cVL.a(var21, var5, var6);
            boolean var23 = var12 == null && var21 != null;
            Block var24 = var12 == null ? (var21 != null ? var21 : this.cVL.c(var2, var13, var11)) : null;
            boolean var25 = var24 != null;
            if (var12 != null || !var14 || !this.cVL.a(var2, var13, var11) || !this.cVL.a(var1, var2, var3, var13, var5, var6)) {
               boolean var26 = var14
                  && (
                     this.d(var2, var13, var11)
                        || !var25 && var20 && this.cVL.b(var2, var13, var11)
                        || !var25 && !var23 && !var19 && this.e(var2, var13, var11)
                  );
               if (!var5.del || var14 || !this.cVL.e(var2, var5, var6)) {
                  if (var5.del && var14) {
                     this.cVL.f(var2, var5, var6);
                  }

                  if (!var14) {
                     this.a(var1, var5, var6, sS.MANUAL_CHASE);
                     Vector var42 = var2.getVelocity();
                     if (var42.getY() > -0.5) {
                        var42.setX(var42.getX() * 0.95 + var13.getX() * 0.05);
                        var42.setZ(var42.getZ() * 0.95 + var13.getZ() * 0.05);
                        var2.setVelocity(var42);
                     }
                  } else if (var12 == null || !this.cVL.a(var1, var2, var3, var5, var12, 0.19)) {
                     if (var5.ddF == null) {
                        var5.ddF = var9.clone();
                        var5.ddG = var6;
                     }

                     double var27 = this.cVL.h(var5.ddF, var9);
                     if (var27 > 0.28) {
                        var5.ddF = var9.clone();
                        var5.ddG = var6;
                        var5.ddE = 0;
                     }

                     long var29 = var6 - var5.ddG;
                     if (var29 <= 900L) {
                        var5.ddE = 0;
                     }

                     boolean var31 = var6 - var5.dac > 400L;
                     Vector var32 = var23 ? this.cVL.a(var2, var21, var13) : null;
                     boolean var33 = var23 && !var22 && this.cVL.c(var2, var21, var32);
                     if (var31 && var33 && !var5.daB && !var5.dbC && !var5.daJ && !this.d(var2, var13, var11)) {
                        Location var44 = this.cVL.b(var2, var21, var32);
                        this.a(var1, var2, var3, var5, var6, var32, var44);
                     } else {
                        if (var23 && !var5.daB && !var5.dbC && !var5.daJ) {
                           double var34 = this.cVL.h(var2.getLocation(), var21.getLocation().add(0.5, 0.0, 0.5));
                           if (var34 < 2.5 && this.cVL.a(var1, var2, var21, var13, var5, var6)) {
                              this.d(var1, var2, var3, var5, var6);
                              return;
                           }
                        }

                        var2.setSprinting(true);
                        boolean var43 = !var3.isOnGround() && var15 > 1.5 && var17 < 2.5 || var3.isOnGround() && var15 > 2.5 && var17 < 2.0;
                        if (!var43
                           && var14
                           && var31
                           && !var5.del
                           && !var5.daB
                           && !var5.dbC
                           && !var5.daJ
                           && !var23
                           && var24 != null
                           && !this.d(var2, var13, var11)) {
                           Vector var45 = this.cVL.a(var2, var24, var13);
                           Location var46 = this.cVL.b(var2, var24, var45);
                           this.a(var1, var2, var3, var5, var6, var45, var46);
                        } else {
                           float var35 = 1.0F;
                           if (var6 < var5.daj) {
                              var35 = 1.2F;
                           }

                           boolean var36 = var12 == null && !var26 && this.a(var2, var3, var5, var17, var15, var23);
                           boolean var37 = var36
                              || var12 == null && !var26 && !var23 && var17 <= 8.5 && this.cVL.o(var2.getEyeLocation(), var3.getEyeLocation());
                           if (var12 == null && var15 > 2.5 && var17 < 2.0) {
                              this.a(var1, var5, var6, sS.MANUAL_CHASE);
                              Vector var49 = var2.getVelocity();
                              var49.setX(var49.getX() * 0.6 + var13.getX() * 0.2);
                              var49.setZ(var49.getZ() * 0.6 + var13.getZ() * 0.2);
                              var2.setVelocity(var49);
                              this.d(var1, var2, var3, var5, var6);
                           } else if (this.cVL.m(var2, var3, var4, var5, var6)) {
                              this.a(var1, var5, var6, sS.COMBAT_POSITIONING);
                              Vector var38 = var2.getVelocity();
                              var38.setX(var38.getX() * 0.7 + var13.getX() * 0.15);
                              var38.setZ(var38.getZ() * 0.7 + var13.getZ() * 0.15);
                              var2.setVelocity(var38);
                           } else if (var37) {
                              this.a(var1, var5, var6, sS.MANUAL_CHASE);
                              double var47 = var36 && var29 <= 450L ? 0.2 : (var29 > 450L ? 0.22 : 0.18);
                              this.a(var2, var13, 0.62, var47, var35);
                              this.d(var1, var2, var3, var5, var6);
                              var5.cfr = var6;
                           } else {
                              ub var48 = var1.ag(ub.class);
                              this.cVL.Iz().aa(var5, var6);
                              boolean var39 = this.a(var2, var3, var5, var6, var35, false);
                              if (var48.getFollowing() != var3 || var39) {
                                 if (this.cVL.c(var2, "cpvp-follow-target", false)) {
                                    this.c(var1, var2, var3);
                                    if (var48.getFollowing() != var3) {
                                       var48.follow(var3);

                                       try {
                                          var48.getClass().getMethod("setFollowingMargin", double.class).invoke(var48, 0.5);
                                       } catch (Exception var41) {
                                       }
                                    }

                                    var1.NX().getDefaultParameters().speedModifier(var35);
                                    this.b(var3, var5, var6, var35);
                                 } else if (var48.getFollowing() != var3) {
                                    this.a(var1, var5, var6, sS.MANUAL_CHASE);
                                    this.a(var2, var13, 0.72, 0.12, var35);
                                    this.d(var1, var2, var3, var5, var6);
                                    var5.cfr = var6;
                                 }
                              }
                           }

                           if (var29 > 900L && !var23 && !var19) {
                              var5.ddE++;
                              if (var5.ddE <= 4 || var6 - var5.cZA <= 220L || !this.cVL.a(var1, var2, var3, var13, var5, var6)) {
                                 ;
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

   public boolean e(Player var1, Vector var2, World var3) {
      if (var2 == null || var2.lengthSquared() < 0.01) {
         return false;
      } else if (!this.cVL.C(var1)) {
         return false;
      } else {
         Location var4 = var1.getLocation();
         Vector var5 = var2.clone().setY(0);
         if (var5.lengthSquared() < 0.01) {
            return false;
         } else {
            var5.normalize();
            Vector var6 = var1.getVelocity();
            double var7 = Math.sqrt(var6.getX() * var6.getX() + var6.getZ() * var6.getZ());
            if (var7 > 0.1) {
               return false;
            } else {
               Block var9 = this.cVL.a(var1, var5, var3, 0.35);
               if (var9 == null) {
                  return false;
               } else {
                  return this.cVL.r(var9.getType()) ? false : this.cVL.l(var1, var9);
               }
            }
         }
      }
   }

   public boolean d(Player var1, Vector var2, World var3) {
      if (var2 != null && !(var2.lengthSquared() < 0.01)) {
         Location var4 = var1.getLocation();
         Vector var5 = var2.clone().setY(0).normalize();
         Location var6 = var4.clone().add(var5.multiply(0.5));
         int var7 = var6.getBlockX();
         int var8 = var6.getBlockZ();
         int var9 = var4.getBlockY();
         Block var10 = this.cVL.c(var3, var7, var9, var8);
         Block var11 = this.cVL.c(var3, var7, var9 + 1, var8);
         return var10.getType().isSolid() && var11.getType().isSolid();
      } else {
         return false;
      }
   }

   public boolean t(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      sc var8 = this.cVL.k(var2, var3, var4, var5, var6);
      if (!var8.Kw()) {
         return false;
      } else {
         Block var9 = var8.KE();
         if (!sc.aj(var9)) {
            return false;
         } else {
            this.cVL.p(var5);
            this.cVL.v0(var2);
            this.cVL.a(var5, var3, var6 + 320L);
            var5.dbf = null;
            var5.dbg = 0L;
            var5.daB = false;
            var5.daJ = false;
            Location var10 = var8.Kz();
            if (var10 == null) {
               var10 = var9.getLocation().add(0.5, 1.0, 0.5);
            }

            if (this.cVL.h(var4)
               && var5.dav < 3
               && !var5.dao
               && var2.getHealth() / var2.getAttribute(Attribute.MAX_HEALTH).getValue() < this.cVL.m(var4)
               && var2.getLocation().distance(var3.getLocation()) > 4.0
               && this.cVL.g(var2, var5, var6)) {
               return true;
            } else if (this.cVL.i(var4)
               && this.cVL.d(var5, var4, var6)
               && this.cVL.k(var2, Material.OBSIDIAN)
               && this.cVL.k(var2, Material.END_CRYSTAL)
               && !var5.daH
               && this.cVL.e(var2, var3, var4, var5, var6) != null
               && this.cVL.k(var1, var2, var3, var4, var5, var6)) {
               return true;
            } else {
               this.a(var1, var5, var6, sS.COMBAT_POSITIONING);
               Location var11 = var2.getLocation();
               Vector var12 = var11.toVector().subtract(var10.toVector()).setY(0.0);
               if (var12.lengthSquared() < 0.01) {
                  var12 = var11.toVector().subtract(var3.getLocation().toVector()).setY(0.0);
               }

               if (var12.lengthSquared() < 0.01) {
                  var12 = this.cVL.f(var2, var3, var5).multiply(-1.0);
               } else {
                  var12.normalize();
               }

               Vector var13 = var12.clone().multiply(this.cVL.j(var4) ? 0.1 : 0.16);
               if (this.cVL.j(var4)) {
                  Vector var14 = new Vector(-var12.getZ(), 0.0, var12.getX());
                  if (!var5.dam) {
                     var14.multiply(-1.0);
                  }

                  var13.add(var14.multiply(0.18));
               }

               if (var13.lengthSquared() > 0.01) {
                  this.e(var2, var13);
               }

               var5.cZA = var6;
               return true;
            }
         }
      }
   }

   public void a(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6, boolean var8) {
      sc var9 = this.cVL.k(var2, var3, var4, var5, var6);
      if (var9.Kv()) {
         this.a(var1, var5, var6, sS.COMBAT_POSITIONING);
         if (var9.Kw()) {
            this.t(var1, var2, var3, var4, var5, var6);
         }
      } else if (var5.cew || var5.dae) {
         this.a(var1, var5, var6, sS.COMBAT_POSITIONING);
         this.cVL.a(var1, var2, var3, var4);
      } else if (var5.dbw) {
         this.a(var1, var5, var6, sS.COMBAT_POSITIONING);
         this.cVL.a(var1, var2, var3, var5, var6);
      } else if (this.cVL.z0(var2)) {
         this.u(var1, var2, var3, var4, var5, var6);
      } else {
         Location var10 = var2.getLocation();
         Location var11 = var3.getLocation();
         World var12 = var10.getWorld();
         if (var12 != null) {
            boolean var13 = this.cVL.C(var2);
            Location var14 = this.cVL.e(var2, var3, var5);
            Vector var15 = (var14 != null ? var14.toVector() : var11.toVector()).subtract(var10.toVector());
            var15.setY(0);
            Vector var16 = var15.lengthSquared() < 0.01
               ? this.cVL.b(var10, var14 != null ? var14 : var11, this.cVL.f(var2, var3, var5))
               : var15.clone().normalize();
            double var17 = var10.distance(var11);
            boolean var19 = this.a(var4, var5, var6);
            double var20 = var19 ? this.t(var2, var3, var5, var6) : 1.8;
            double var22 = var11.getY() - var10.getY();
            double var24 = this.cVL.h(var10, var11);
            boolean var26 = var14 == null && this.cVL.ad(var2, var3);
            boolean var27 = var22 > 1.35;
            Block var28 = var14 == null ? this.cVL.a(var2, var3, var16, var12) : null;
            boolean var29 = this.cVL.a(var28, var5, var6);
            boolean var30 = var14 == null && var28 != null;
            Block var31 = var14 == null ? (var28 != null ? var28 : this.cVL.c(var2, var16, var12)) : null;
            boolean var32 = var31 != null;
            if (var14 != null || !var13 || !this.cVL.a(var2, var16, var12) || !this.cVL.a(var1, var2, var3, var16, var5, var6)) {
               if (!var5.del || var13 || !this.cVL.e(var2, var5, var6)) {
                  if (var5.del && var13) {
                     this.cVL.f(var2, var5, var6);
                  }

                  if (!var13) {
                     this.a(var1, var5, var6, sS.COMBAT_POSITIONING);
                     Vector var46 = var2.getVelocity();
                     if (var46.getY() > -0.4) {
                        var46.setX(var46.getX() * 0.92 + var16.getX() * 0.04);
                        var46.setZ(var46.getZ() * 0.92 + var16.getZ() * 0.04);
                        var2.setVelocity(var46);
                     }
                  } else if (var14 == null || !this.cVL.a(var1, var2, var3, var5, var14, 0.17)) {
                     if (this.a(var2, var3, var5, var6, var17, var16)) {
                        Vector var33 = this.u(var2, var3, var5, var6);
                        if (var33 != null && var33.lengthSquared() > 0.01) {
                           this.a(var1, var5, var6, sS.BYPASS);
                           if (var6 - var5.dez >= 85L) {
                              Vector var34 = var2.getVelocity();
                              var34.setX(var34.getX() * 0.45 + var33.getX() * 0.18);
                              var34.setZ(var34.getZ() * 0.45 + var33.getZ() * 0.18);
                              var2.setVelocity(var34);
                              var5.cZA = var6;
                              var5.dez = var6;
                           }

                           return;
                        }
                     } else if (var5.dey > 0L && var6 >= var5.dey) {
                        var5.dex = null;
                        var5.dey = 0L;
                     }

                     var2.setSprinting(true);
                     boolean var45 = var6 - var5.dac > 400L && this.cVL.C(var2);
                     Vector var47 = var30 ? this.cVL.a(var2, var28, var16) : null;
                     boolean var35 = var30 && !var29 && this.cVL.c(var2, var28, var47);
                     if (var32 || !var27 || !(var24 < 2.2) || !this.cVL.a(var1, var2, var3, var16, var5, var6)) {
                        if (!this.cVL.c(var2, var16)
                              && (var32 || !var27 || !this.cVL.b(var2, var16, var12))
                              && (var32 || var30 || var26 || !this.cVL.b(var2, var16))
                           || !this.cVL.a(var1, var2, var3, var16, var5, var6)) {
                           if (var45 && var35 && !var5.daB && !var5.daJ && !var5.dbC && !this.cVL.c(var2, var16)) {
                              Location var48 = this.cVL.b(var2, var28, var47);
                              this.a(var1, var2, var3, var5, var6, var47, var48);
                           } else if (var30 && this.cVL.a(var1, var2, var28, var16, var5, var6)) {
                              this.d(var1, var2, var3, var5, var6);
                           } else {
                              boolean var36 = !var3.isOnGround() && var22 > 1.5 || var3.isOnGround() && var22 > 2.5 && var24 < 2.0;
                              if (!var36
                                 && !var30
                                 && var13
                                 && var45
                                 && !var5.del
                                 && !var5.daB
                                 && !var5.dbC
                                 && !var5.daJ
                                 && var31 != null
                                 && !this.cVL.c(var2, var16)) {
                                 Vector var49 = this.cVL.a(var2, var31, var16);
                                 Location var50 = this.cVL.b(var2, var31, var49);
                                 this.a(var1, var2, var3, var5, var6, var49, var50);
                              } else {
                                 this.a(var1, var5, var6, sS.COMBAT_POSITIONING);
                                 if (var6 - var5.cZA > 60L) {
                                    Vector var37 = new Vector(0, 0, 0);
                                    boolean var38 = var17 < var20 - 0.5;
                                    boolean var39 = var17 > var20 + 0.3;
                                    if (var17 > var20 + 0.3) {
                                       double var40 = var19 ? 0.26 : 0.32;
                                       var37.add(var16.clone().multiply(var40));
                                    } else if (var17 < var20 - 0.5) {
                                       double var51 = var19 ? -0.13 : -0.1;
                                       var37.add(var16.clone().multiply(var51));
                                    }

                                    if (this.cVL.j(var4)) {
                                       Vector var52 = new Vector(-var16.getZ(), 0.0, var16.getX());
                                       if (this.cVM.nextInt(100) < 1) {
                                          var5.dam = !var5.dam;
                                       }

                                       if (!var5.dam) {
                                          var52.multiply(-1);
                                       }

                                       Location var41 = var10.clone().add(var52.clone().multiply(1.0));
                                       Block var42 = this.cVL.c(var41.getWorld(), var41.getBlockX(), (int)Math.floor(var41.getY() - 0.1), var41.getBlockZ());
                                       if (!this.T(var2) && (var42.getType() == Material.OBSIDIAN || var42.getType() == Material.BEDROCK)) {
                                          var52.multiply(-1);
                                          var5.dam = !var5.dam;
                                          Location var43 = var10.clone().add(var52.clone().multiply(1.0));
                                          Block var44 = this.cVL.c(var43.getWorld(), var43.getBlockX(), (int)Math.floor(var43.getY() - 0.1), var43.getBlockZ());
                                          if (var44.getType() == Material.OBSIDIAN || var44.getType() == Material.BEDROCK) {
                                             var52 = new Vector(0, 0, 0);
                                             var37.add(var16.clone().multiply(0.2));
                                          }
                                       }

                                       double var55 = var17 > var20 + 0.5 ? 0.15 : 0.3;
                                       if (var19) {
                                          var55 *= this.an(var2, var3);
                                       }

                                       var37.add(var52.multiply(var55));
                                    }

                                    if (var37.lengthSquared() <= 0.01 && this.z(var5, var6) && !this.cVL.n(var5, var6)) {
                                       if (this.cVL.j(var4)) {
                                          Vector var53 = new Vector(-var16.getZ(), 0.0, var16.getX());
                                          if (!var5.dam) {
                                             var53.multiply(-1);
                                          }

                                          var37.add(var53.multiply(0.18));
                                          if (var17 > var20 - 0.15) {
                                             var37.add(var16.clone().multiply(var19 ? 0.09 : 0.12));
                                          }
                                       } else if (var17 > var20 + 0.15) {
                                          var37.add(var16.clone().multiply(var19 ? 0.14 : 0.18));
                                       } else if (var17 < var20 - 0.35) {
                                          var37.add(var16.clone().multiply(var19 ? -0.1 : -0.12));
                                          var38 = true;
                                       }
                                    }

                                    if (var37.lengthSquared() > 0.01) {
                                       if (!this.cVL.m(var2, var3, var4, var5, var6) && !this.cVL.aa(var2, var3)) {
                                          var37 = this.a(var2, var3, var37);
                                       }

                                       if (var37.lengthSquared() > 0.01) {
                                          if (var38) {
                                             this.a(var1, var5, var6, sS.RETREAT);
                                             this.e(var2, var37);
                                          } else {
                                             var37.normalize().multiply(0.22);
                                             Vector var54 = var2.getVelocity();
                                             var54.setX(var54.getX() * 0.4 + var37.getX());
                                             var54.setZ(var54.getZ() * 0.4 + var37.getZ());
                                             var2.setVelocity(var54);
                                             if (var39) {
                                                this.d(var1, var2, var3, var5, var6);
                                             }
                                          }
                                       }
                                    }

                                    var5.cZA = var6;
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
   }

   private boolean a(qQ var1, sR var2, long var3) {
      return this.cVL.k(var1) && var2 != null && (var2.dbS || var2.dbT || var3 - var2.dbK <= 900L || var3 < var2.dbM || var2.dbO != null && var3 <= var2.dbP);
   }

   private double t(Player var1, Player var2, sR var3, long var4) {
      long var6 = 0L;
      if (var1 != null && var1.getUniqueId() != null) {
         var6 ^= var1.getUniqueId().getMostSignificantBits();
         var6 ^= Long.rotateLeft(var1.getUniqueId().getLeastSignificantBits(), 17);
      }

      if (var2 != null && var2.getUniqueId() != null) {
         var6 ^= Long.rotateLeft(var2.getUniqueId().getMostSignificantBits(), 7);
         var6 ^= Long.rotateLeft(var2.getUniqueId().getLeastSignificantBits(), 29);
      }

      double var8 = Math.floorMod(var6, 1000L) / 1000.0;
      double var10 = 1.62 + var8 * 0.58;
      double var12 = var8 * Math.PI * 2.0;
      double var14 = Math.sin(var4 / 950.0 + var12) * 0.06;
      if (var3 != null && (var3.dbS || var3.dbT || var4 - var3.dbK <= 900L)) {
         var10 += 0.08 + (var8 - 0.5) * 0.08;
      }

      return Math.max(1.55, Math.min(2.35, var10 + var14));
   }

   private double an(Player var1, Player var2) {
      long var3 = 0L;
      if (var1 != null && var1.getUniqueId() != null) {
         var3 ^= var1.getUniqueId().getLeastSignificantBits();
      }

      if (var2 != null && var2.getUniqueId() != null) {
         var3 ^= Long.rotateLeft(var2.getUniqueId().getLeastSignificantBits(), 11);
      }

      double var5 = Math.floorMod(var3, 1000L) / 1000.0;
      return 0.82 + var5 * 0.36;
   }

   private boolean z(Material var1) {
      return var1 == Material.OBSIDIAN || var1 == Material.BEDROCK || var1 == Material.RESPAWN_ANCHOR;
   }

   private Block am(Location var1) {
      return var1 != null && var1.getWorld() != null
         ? this.cVL.c(var1.getWorld(), var1.getBlockX(), (int)Math.floor(var1.getY() - 0.1), var1.getBlockZ())
         : null;
   }

   private boolean d(Location var1, Block var2) {
      return var1 != null
         && var2 != null
         && var1.getWorld() != null
         && var1.getWorld().equals(var2.getWorld())
         && var1.getBlockX() == var2.getX()
         && var1.getBlockY() == var2.getY()
         && var1.getBlockZ() == var2.getZ();
   }

   private boolean T(Player var1) {
      if (var1 == null) {
         return false;
      } else {
         Location var2 = var1.getLocation();
         Block var3 = this.am(var2);
         if (var3 != null && this.z(var3.getType())) {
            int var4 = 0;
            int var5 = 0;
            double var6 = var3.getY();

            for (double[] var11 : cVK) {
               Location var12 = var2.clone().add(var11[0], 0.0, var11[1]);
               Block var13 = this.cVL.ak(var12);
               Block var14 = this.cVL.a(var13, 0, 1, 0);
               Block var15 = this.am(var12);
               if (var15 != null && !var13.getType().isSolid() && !var14.getType().isSolid()) {
                  var5++;
                  if (var15.getY() == var6 && this.z(var15.getType())) {
                     var4++;
                  }
               }
            }

            return var4 >= 5 && var5 >= 5;
         } else {
            return false;
         }
      }
   }

   private boolean l(Player var1, sR var2, long var3) {
      if (var1 != null && var2 != null) {
         Block var5 = this.am(var1.getLocation());
         return var5 != null && this.z(var5.getType())
            ? this.d(var2.dbb, var5) && var3 - var2.dbc <= 1800L
               || this.d(var2.ddw, var5) && var3 - var2.ddx <= 1800L
               || this.d(var2.dcb, var5) && var3 <= var2.dcc
               || this.d(var2.dbI, var5) && var3 <= var2.dbH
               || this.d(var2.dbO, var5) && var3 <= var2.dbP
               || this.d(var2.dbQ, var5) && var3 <= var2.dbR
            : false;
      } else {
         return false;
      }
   }

   private boolean a(Player var1, Player var2, sR var3, long var4, double var6, Vector var8) {
      if (var1 != null && var2 != null && var3 != null && !(var6 > 5.8)) {
         Block var9 = this.am(var1.getLocation());
         if (var9 != null && this.z(var9.getType())) {
            if (var9.getType() == Material.BEDROCK && !this.l(var1, var3, var4)) {
               return false;
            } else if (this.T(var1) && !this.l(var1, var3, var4)) {
               return false;
            } else if (!var3.dbS && !var3.dbT && !var3.daB && !var3.daJ && !var3.dbC) {
               return var8 != null && !(var8.lengthSquared() < 0.01)
                  ? var9.getType() == Material.OBSIDIAN || var9.getType() == Material.RESPAWN_ANCHOR || this.l(var1, var3, var4)
                  : false;
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private Vector u(Player var1, Player var2, sR var3, long var4) {
      if (var3.dex != null && var4 < var3.dey) {
         Vector var6 = var3.dex.clone().setY(0.0);
         if (var6.lengthSquared() > 0.01) {
            return var6.normalize();
         }
      }

      Vector var7 = this.ac(var1, var2);
      if (var7 != null && !(var7.lengthSquared() < 0.01)) {
         var7 = var7.clone().setY(0.0);
         if (var7.lengthSquared() < 0.01) {
            return null;
         } else {
            var7.normalize();
            var3.dex = var7.clone();
            var3.dey = var4 + 420L;
            return var7;
         }
      } else {
         return null;
      }
   }

   private boolean f(Player var1, Vector var2) {
      if (var1 == null || var2 == null || var2.lengthSquared() <= 0.01) {
         return false;
      } else if (!this.T(var1)) {
         return false;
      } else {
         Location var3 = var1.getLocation();
         Block var4 = this.am(var3);
         Location var5 = var3.clone().add(var2.clone().setY(0.0).normalize().multiply(0.9));
         Block var6 = this.am(var5);
         if (var4 != null && var6 != null) {
            Block var7 = this.cVL.ak(var5);
            return var4.getY() == var6.getY()
               && this.z(var4.getType())
               && this.z(var6.getType())
               && !var7.getType().isSolid()
               && !this.cVL.a(var7, 0, 1, 0).getType().isSolid();
         } else {
            return false;
         }
      }
   }

   private Vector a(Player var1, Player var2, Vector var3) {
      if (var1 != null && var3 != null && !(var3.lengthSquared() <= 0.01)) {
         Vector var4 = var3.clone().setY(0.0);
         if (var4.lengthSquared() <= 0.01) {
            return var3;
         } else {
            var4.normalize();
            if (this.f(var1, var4)) {
               return var3;
            } else {
               Location var5 = var1.getLocation().clone().add(var4.clone().multiply(0.9));
               Block var6 = this.cVL.ak(var5);
               Block var7 = this.cVL.c(var5.getWorld(), var5.getBlockX(), (int)Math.floor(var5.getY() - 0.1), var5.getBlockZ());
               if (!this.cVL.r(var6.getType()) && !this.cVL.r(var7.getType())) {
                  return var3;
               } else {
                  Vector var8 = var2 == null ? null : this.ac(var1, var2);
                  return var8 != null && var8.lengthSquared() > 0.01 ? var8 : new Vector(0, 0, 0);
               }
            }
         }
      } else {
         return new Vector(0, 0, 0);
      }
   }

   public boolean z(sR var1, long var2) {
      if (var1 == null) {
         return false;
      } else if (!var1.daB && !var1.daJ && !var1.dbC && !var1.dbS && !var1.dbT) {
         long var4 = Math.max(Math.max(Math.max(var1.cZu, var1.cZv), Math.max(var1.cZB, var1.dbK)), Math.max(Math.max(var1.cZL, var1.cZy), var1.ddx));
         return var2 - var4 > 450L;
      } else {
         return false;
      }
   }

   public Vector ac(Player var1, Player var2) {
      Location var3 = var1.getLocation();
      Location var4 = var2.getLocation();
      Vector var5 = var4.toVector().subtract(var3.toVector()).setY(0);
      if (var5.lengthSquared() > 0.01) {
         var5.normalize();
      } else {
         var5 = new Vector(1, 0, 0);
      }

      Vector var6 = null;
      double var7 = -999.0;
      double[] var9 = new double[]{0.0, 45.0, -45.0, 90.0, -90.0, 135.0, -135.0, 180.0};

      for (double var13 : var9) {
         Vector var15 = this.cVL.d(var5.clone(), Math.toRadians(var13)).setY(0.0);
         if (!(var15.lengthSquared() < 0.01)) {
            var15.normalize();
            sm var16 = this.cVL.Iz().KT().a(var1, var15, 1.2, true);
            if (var16.KO()) {
               double var17 = 8.0 + var15.dot(var5) * 3.0 - Math.abs(var16.KQ()) * 1.5;
               if (var17 > var7) {
                  var7 = var17;
                  var6 = var15;
               }
            }
         }
      }

      return var6 != null ? var6 : null;
   }

   public void u(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      nM var8 = var1.ah(nM.class);
      if (var8 == null) {
         var1.NX().cancelNavigation();
      } else {
         this.a(var1, var5, var6, sS.SWIM);
         Location var9 = var2.getLocation();
         Location var10 = var3.getLocation();
         double var11 = var10.getX() - var9.getX();
         double var13 = var10.getZ() - var9.getZ();
         double var15 = Math.sqrt(var11 * var11 + var13 * var13);
         qk var17 = var15 <= 2.6 ? qk.STRAFE : qk.APPROACH;
         this.cVL.a(var1, var2, var3, var4);
         qi.a(var1, var2, var10, var8, qi.a(var17, var15), var5.dam ? 1 : -1, 1.0, var5.dao || var8.cdG, var6);
         this.ad(var5);
         var5.dai = 0L;
      }
   }
}
