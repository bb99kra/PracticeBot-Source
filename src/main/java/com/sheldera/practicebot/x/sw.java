package com.sheldera.practicebot.x;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Optional;
import org.bukkit.Bukkit;
import org.bukkit.FluidCollisionMode;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.Vector;

public final class sw {
   private static final int cXh = 3;
   private static final double cXi = 0.31;
   private static final double cXj = 0.08;
   private static final double cXk = 0.98;
   private static final double cXl = 0.91;
   private static final double cXm = 0.03;
   private static final double cXn = 0.99;
   private static final double cXo = 1.5;
   private static final double cXp = 0.65;
   private static final int cXq = 120;
   private static final int cXr = 6;
   private static final int cXs = Integer.MIN_VALUE;
   final rl cXt;
   private final ThreadLocal<sA> cXu = ThreadLocal.withInitial(sA::new);

   public sw(rl var1) {
      this.cXt = var1;
   }

   private sA Lj() {
      sA var1 = this.cXu.get();
      int var2 = Bukkit.getServer() == null ? 0 : Bukkit.getCurrentTick();
      if (var1.tick != var2) {
         var1.tick = var2;
         var1.cXU.clear();
         var1.cXV.clear();
         var1.cXW.clear();
         var1.cXX.clear();
         var1.cXY.clear();
      }

      return var1;
   }

   public Location a(Player var1, sR var2, int var3) {
      if (var1 == null) {
         return null;
      } else {
         Location var4 = var1.getLocation().clone();
         Vector var5 = var1.getVelocity() != null ? var1.getVelocity().clone() : new Vector();
         Vector var6 = var2 != null && var2.dca != null ? var2.dca.clone() : null;
         if (var6 != null && var6.lengthSquared() > 0.001) {
            var6.setY(0.0).normalize();
            double var7 = Math.sqrt(var5.getX() * var5.getX() + var5.getZ() * var5.getZ());
            if (var7 < 0.12) {
               var5.setX(var5.getX() + var6.getX() * 0.32);
               var5.setZ(var5.getZ() + var6.getZ() * 0.32);
            }
         }

         if (var2 != null && var2.dbW > 0L && var5.getY() < 0.24) {
            var5.setY(0.36);
         }

         int var9 = Math.max(0, Math.min(3, var3));

         for (int var8 = 0; var8 < var9; var8++) {
            var4.add(var5);
            var5.setX(var5.getX() * 0.91);
            var5.setZ(var5.getZ() * 0.91);
            var5.setY((var5.getY() - 0.08) * 0.98);
         }

         return var4;
      }
   }

   public int y(Player var1, Player var2) {
      if (var2 != null && var2.getWorld() != null) {
         Location var3 = var2.getLocation();
         int var4 = (int)Math.floor(var3.getY());
         Integer var5 = this.o(var2, 5);
         if (var5 == null && var1 != null && var1.getWorld().equals(var2.getWorld())) {
            int var6 = (int)Math.floor(var1.getLocation().getY());
            if (Math.abs(var6 - var4) <= 1 && this.cXt.Im().h(var1.getLocation(), var2.getLocation()) <= 3.6) {
               var5 = var6;
            }
         }

         return var5 != null && var5 <= var4 ? var5 : var4;
      } else {
         return Integer.MIN_VALUE;
      }
   }

   public Integer o(Player var1, int var2) {
      if (var1 != null && var1.getWorld() != null) {
         Location var3 = var1.getLocation();
         World var4 = var3.getWorld();
         int var5 = (int)Math.floor(var3.getY());
         sA var6 = this.Lj();
         sC var7 = new sC(var4.getUID(), var1.getUniqueId(), this.av(var3.getX()), var5, this.av(var3.getZ()), Math.max(1, var2));
         Integer var8 = var6.cXX.get(var7);
         if (var8 != null) {
            return var8 == Integer.MIN_VALUE ? null : var8;
         } else {
            int var9 = Math.max(var4.getMinHeight() + 1, var5 - Math.max(1, var2));
            int var10 = (int)Math.floor(var3.getX() - 0.31);
            int var11 = (int)Math.floor(var3.getX() + 0.31);
            int var12 = (int)Math.floor(var3.getZ() - 0.31);
            int var13 = (int)Math.floor(var3.getZ() + 0.31);

            for (int var14 = var5; var14 >= var9; var14--) {
               for (int var15 = var10; var15 <= var11; var15++) {
                  for (int var16 = var12; var16 <= var13; var16++) {
                     Block var17 = this.cXt.c(var4, var15, var14, var16);
                     Block var18 = this.cXt.c(var4, var15, var14 - 1, var16);
                     if (!var17.getType().isSolid() && !this.cXt.Il().ab(var17) && var18.getType().isSolid() && !this.cXt.Il().ab(var18)) {
                        this.a(var6, var7, var14);
                        return var14;
                     }
                  }
               }
            }

            this.a(var6, var7, Integer.MIN_VALUE);
            return null;
         }
      } else {
         return null;
      }
   }

   private void a(sA var1, sC var2, int var3) {
      if (var2 != null && var1.cXX.size() < 512) {
         var1.cXX.put(var2, var3);
      }
   }

   public Location p(Player var1, int var2) {
      sD var3 = this.s(var1, var2);
      sA var4 = this.Lj();
      if (var3 != null) {
         Location var5 = var4.cXV.get(var3);
         if (var5 != null) {
            return var5.clone();
         }
      }

      Location var10 = var1.getLocation().clone().add(0.0, 1.0, 0.0);
      Vector var6 = var1.getVelocity().clone();
      boolean var7 = var1.isOnGround();

      for (int var8 = 0; var8 < var2; var8++) {
         var10.add(var6);
         if (!var7) {
            var6.setY(var6.getY() - 0.08);
            var6.setY(var6.getY() * 0.98);
         } else {
            var6.setY(0);
         }

         var6.setX(var6.getX() * 0.91);
         var6.setZ(var6.getZ() * 0.91);
         if (var10.getWorld() != null) {
            Block var9 = this.cXt.c(var10.getWorld(), var10.getBlockX(), (int)Math.floor(var10.getY() - 1.5), var10.getBlockZ());
            if (var9.getType().isSolid() && var6.getY() < 0.0) {
               var7 = true;
               var6.setY(0);
               var10.setY(var9.getY() + 1.0 + 1.0);
            }
         }
      }

      if (var3 != null && var4.cXV.size() < 4096) {
         var4.cXV.put(var3, var10.clone());
      }

      return var10;
   }

   public Location q(Player var1, int var2) {
      if (var1 == null) {
         return null;
      } else {
         World var3 = var1.getWorld();
         if (var3 == null) {
            return null;
         } else {
            Location var4 = var1.getLocation().clone();
            if (var4 == null) {
               return null;
            } else {
               Vector var5 = var1.getVelocity().clone();
               if (var1.isOnGround()) {
                  return null;
               } else {
                  sy var6 = this.a(var1, var2, var4, var5);
                  sA var7 = this.Lj();
                  if (var6 != null) {
                     Optional var8 = var7.cXW.get(var6);
                     if (var8 != null) {
                        return var8.map(Location::clone).orElse(null);
                     }
                  }

                  for (int var16 = 0; var16 < var2; var16++) {
                     Location var9 = var4.clone();
                     var4.add(var5);
                     var5.setY(var5.getY() - 0.08);
                     var5.setX(var5.getX() * 0.91);
                     var5.setZ(var5.getZ() * 0.91);
                     var5.setY(var5.getY() * 0.98);
                     Block var10 = this.cXt.c(var3, var4.getBlockX(), var4.getBlockY(), var4.getBlockZ());
                     if (var10.getType().isSolid()) {
                        var4.setX(var9.getX());
                        var4.setZ(var9.getZ());
                        var5.setX(0);
                        var5.setZ(0);
                     }

                     Block var11 = this.cXt.c(var3, var4.getBlockX(), (int)Math.floor(var4.getY() - 0.1), var4.getBlockZ());
                     if (var11.getType().isSolid() && var5.getY() <= 0.0) {
                        Location var17 = new Location(var3, var4.getX(), var11.getY() + 1.0, var4.getZ());
                        Block var13 = this.cXt.c(var3, var17.getBlockX(), var17.getBlockY(), var17.getBlockZ());
                        Block var14 = this.cXt.c(var3, var17.getBlockX(), var17.getBlockY() + 1, var17.getBlockZ());
                        if (!var13.getType().isSolid() && !var14.getType().isSolid()) {
                           return this.a(var6, var17);
                        }

                        Location var15 = this.a(var3, var17, var17.getY());
                        if (var15 != null) {
                           return this.a(var6, var15);
                        }

                        return this.a(var6, var17);
                     }

                     Block var12 = this.cXt.c(var3, var4.getBlockX(), (int)Math.floor(var4.getY() + 1.8), var4.getBlockZ());
                     if (var12.getType().isSolid() && var5.getY() > 0.0) {
                        var5.setY(0);
                     }

                     if (var4.getY() < var3.getMinHeight()) {
                        return this.a(var6, null);
                     }
                  }

                  return this.a(var6, null);
               }
            }
         }
      }
   }

   public sf a(Location var1, Vector var2, Player var3, int var4) {
      sf var5 = new sf();
      if (var1 != null && var2 != null) {
         World var6 = var1.getWorld();
         if (var6 == null) {
            return var5;
         } else {
            double var7 = var1.getX();
            double var9 = var1.getY();
            double var11 = var1.getZ();
            double var13 = var2.getX();
            double var15 = var2.getY();
            double var17 = var2.getZ();
            Location var19 = var1.clone();
            Vector var20 = new Vector();
            double var21 = var7;
            double var23 = var9;
            double var25 = var11;

            for (int var27 = 0; var27 < var4; var27++) {
               var19.set(var7, var9, var11);
               double var28 = var13;
               double var30 = var15;
               double var32 = var17;
               var7 += var13;
               var9 += var15;
               var11 += var17;
               var15 = (var15 - 0.03) * 0.99;
               var13 *= 0.99;
               var17 *= 0.99;
               double var34 = var28 * var28 + var30 * var30 + var32 * var32;
               if (var34 > 1.0E-4) {
                  double var36 = Math.sqrt(var34);
                  var20.setX(var28 / var36);
                  var20.setY(var30 / var36);
                  var20.setZ(var32 / var36);
                  RayTraceResult var38 = var6.rayTraceBlocks(var19, var20, var36 + 0.1, FluidCollisionMode.NEVER, true);
                  if (var38 != null && var38.getHitBlock() != null) {
                     var5.cVi = true;
                     var5.cVm = var27;
                     var5.cVn = var38.getHitPosition().toLocation(var6);
                     var5.cVo = var5.cVn;
                     break;
                  }
               }

               if (var3 != null) {
                  Location var45 = this.p(var3, var27);
                  double var37 = var7 - var45.getX();
                  double var39 = var9 - var45.getY();
                  double var41 = var11 - var45.getZ();
                  double var43 = Math.sqrt(var37 * var37 + var39 * var39 + var41 * var41);
                  if (var43 < var5.cVk) {
                     var5.cVk = var43;
                     var5.cVl = var27;
                  }

                  if (var43 <= 0.65) {
                     var5.cVh = true;
                     var5.cVo = new Location(var6, var7, var9, var11);
                     break;
                  }
               }

               double var46 = var7 - var1.getX();
               double var47 = var9 - var1.getY();
               double var40 = var11 - var1.getZ();
               if (var9 < var6.getMinHeight() || var46 * var46 + var47 * var47 + var40 * var40 > 6400.0) {
                  var5.cVo = new Location(var6, var7, var9, var11);
                  break;
               }

               var21 = var7;
               var23 = var9;
               var25 = var11;
            }

            if (var5.cVo == null) {
               var5.cVo = new Location(var6, var21, var23, var25);
            }

            return var5;
         }
      } else {
         return var5;
      }
   }

   public Vector c(Location var1, Location var2, double var3) {
      double var5 = var2.getX() - var1.getX();
      double var7 = var2.getZ() - var1.getZ();
      double var9 = Math.atan2(-var5, var7);
      double var11 = Math.toRadians(var3);
      Vector var13 = new Vector(-Math.sin(var9) * Math.cos(var11), Math.sin(var11), Math.cos(var9) * Math.cos(var11));
      return var13.normalize().multiply(1.5);
   }

   public se d(Location var1, Player var2) {
      if (var1 != null && var2 != null) {
         World var3 = var1.getWorld();
         if (var3 == null) {
            return null;
         } else {
            Location var4 = var2.getLocation();
            double var5 = var1.distance(var4);
            if (!(var5 < 2.0) && !(var5 > 50.0)) {
               sA var7 = this.Lj();
               Vector var8 = var2.getVelocity();
               sx var9 = new sx(
                  var3.getUID(),
                  this.av(var1.getX()),
                  this.av(var1.getY()),
                  this.av(var1.getZ()),
                  var2.getUniqueId(),
                  this.av(var4.getX()),
                  this.av(var4.getY()),
                  this.av(var4.getZ()),
                  this.aw(var8.getX()),
                  this.aw(var8.getY()),
                  this.aw(var8.getZ()),
                  var2.isOnGround()
               );
               se var10 = var7.cXU.get(var9);
               if (var10 != null) {
                  return this.a(var10);
               } else {
                  se var11 = null;
                  double var12 = -Double.MAX_VALUE;
                  int var14 = (int)Math.ceil(var5 / 1.5) + 5;
                  var14 = Math.min(var14, 60);

                  for (byte var15 = 3; var15 <= var14 + 15; var15 += 2) {
                     Location var16 = this.r(var2, var15);
                     if (var16 != null) {
                        Vector var17 = this.b(var1, var16, var15);
                        if (var17 != null && this.p(var17)) {
                           sf var18 = this.b(var1, var17, var2, var15 + 20);
                           if (!var18.cVj || var18.cVm >= var15 - 2) {
                              double var19;
                              if (var18.cVh) {
                                 var19 = 1000 - var18.cVl;
                              } else {
                                 var19 = -var18.cVk * 100.0;
                              }

                              if (var18.cVi && var18.cVm < var18.cVl) {
                                 var19 -= 500.0;
                              }

                              if (var19 > var12) {
                                 var12 = var19;
                                 var11 = new se(var17, var18.cVk, var18.cVh, var18.cVl, var18.cVm);
                              }
                           }
                        }
                     }
                  }

                  if (var11 == null || !var11.cVd && var11.cVc > 1.5) {
                     se var22 = this.e(var1, var2);
                     if (var22 != null && (var11 == null || var22.cVc < var11.cVc)) {
                        var11 = var22;
                     }
                  }

                  if (var11 != null && var7.cXU.size() < 2048) {
                     var7.cXU.put(var9, this.a(var11));
                  }

                  return var11;
               }
            } else {
               return null;
            }
         }
      } else {
         return null;
      }
   }

   private int av(double var1) {
      return (int)Math.round(var1 * 16.0);
   }

   private int aw(double var1) {
      return (int)Math.round(var1 * 100.0);
   }

   private sD s(Player var1, int var2) {
      if (var1 != null && var1.getWorld() != null) {
         Location var3 = var1.getLocation();
         Vector var4 = var1.getVelocity();
         return new sD(
            var1.getWorld().getUID(),
            var1.getUniqueId(),
            this.av(var3.getX()),
            this.av(var3.getY()),
            this.av(var3.getZ()),
            this.aw(var4.getX()),
            this.aw(var4.getY()),
            this.aw(var4.getZ()),
            var1.isOnGround(),
            var2
         );
      } else {
         return null;
      }
   }

   private sy a(Player var1, int var2, Location var3, Vector var4) {
      return var1 != null && var1.getWorld() != null && var3 != null && var4 != null
         ? new sy(
            var1.getWorld().getUID(),
            var1.getUniqueId(),
            this.av(var3.getX()),
            this.av(var3.getY()),
            this.av(var3.getZ()),
            this.aw(var4.getX()),
            this.aw(var4.getY()),
            this.aw(var4.getZ()),
            var1.isOnGround(),
            var2
         )
         : null;
   }

   private Location a(sy var1, Location var2) {
      sA var3 = this.Lj();
      if (var1 != null && var3.cXW.size() < 1024) {
         var3.cXW.put(var1, Optional.ofNullable(var2).map(Location::clone));
      }

      return var2;
   }

   private se a(se var1) {
      return var1 == null ? null : new se(var1.cVb == null ? null : var1.cVb.clone(), var1.cVc, var1.cVd, var1.cVe, var1.cVf);
   }

   public Location r(Player var1, int var2) {
      if (var1 == null) {
         return null;
      } else {
         World var3 = var1.getWorld();
         if (var3 == null) {
            return null;
         } else {
            Location var4 = var1.getLocation().clone();
            Vector var5 = var1.getVelocity().clone();
            boolean var6 = var1.isOnGround();

            for (int var7 = 0; var7 < var2; var7++) {
               var4.add(var5);
               if (!var6) {
                  var5.setY(var5.getY() - 0.08);
                  var5.setY(var5.getY() * 0.98);
               }

               var5.setX(var5.getX() * 0.91);
               var5.setZ(var5.getZ() * 0.91);
               Block var8 = this.cXt.c(var3, var4.getBlockX(), (int)Math.floor(var4.getY() - 0.1), var4.getBlockZ());
               if (var8.getType().isSolid() && var5.getY() < 0.0) {
                  var6 = true;
                  var5.setY(0);
                  var4.setY(var8.getY() + 1.0);
               } else if (!var8.getType().isSolid()) {
                  var6 = false;
               }

               Block var9 = this.cXt.c(var3, var4.getBlockX(), (int)Math.floor(var4.getY() + 1.8), var4.getBlockZ());
               if (var9.getType().isSolid() && var5.getY() > 0.0) {
                  var5.setY(0);
               }

               if (var4.getY() < var3.getMinHeight() || var4.getY() > var3.getMaxHeight()) {
                  return null;
               }
            }

            return var4.add(0.0, 1.0, 0.0);
         }
      }
   }

   public Vector b(Location var1, Location var2, int var3) {
      if (var1 != null && var2 != null && var3 > 0) {
         double var4 = var2.getX() - var1.getX();
         double var6 = var2.getY() - var1.getY();
         double var8 = var2.getZ() - var1.getZ();
         double var10 = Math.sqrt(var4 * var4 + var8 * var8);
         if (var10 < 0.1) {
            return null;
         } else {
            double var12 = Math.pow(0.99, var3);
            double var14 = (1.0 - var12) / 0.010000000000000009;
            if (var14 < 0.1) {
               return null;
            } else {
               double var16 = var10 / var14;
               double var18 = this.b(var6, var3);
               double var20 = var16;
               double var22 = Math.sqrt(var16 * var16 + var18 * var18);
               if (var22 > 2.25) {
                  double var24 = 1.7999999999999998 / var22;
                  var20 = var16 * var24;
                  var18 *= var24;
               }

               double var29 = Math.atan2(-var4, var8);
               Vector var26 = new Vector(-Math.sin(var29) * var20, var18, Math.cos(var29) * var20);
               double var27 = var26.length();
               if (var27 > 0.01) {
                  var26.normalize().multiply(1.5);
               }

               return var26;
            }
         }
      } else {
         return null;
      }
   }

   public double b(double var1, int var3) {
      double var4 = -1.0;
      double var6 = 1.5;

      for (int var8 = 0; var8 < 20; var8++) {
         double var9 = (var4 + var6) / 2.0;
         double var11 = this.c(var9, var3);
         if (var11 < var1) {
            var4 = var9;
         } else {
            var6 = var9;
         }
      }

      return (var4 + var6) / 2.0;
   }

   public double c(double var1, int var3) {
      double var4 = 0.0;
      double var6 = var1;

      for (int var8 = 0; var8 < var3; var8++) {
         var4 += var6;
         var6 -= 0.03;
         var6 *= 0.99;
      }

      return var4;
   }

   public sf b(Location var1, Vector var2, Player var3, int var4) {
      sf var5 = new sf();
      if (var1 != null && var2 != null) {
         World var6 = var1.getWorld();
         if (var6 == null) {
            return var5;
         } else {
            Location var7 = var1.clone();
            Location var8 = var1.clone();
            Vector var9 = var2.clone();
            Vector var10 = new Vector();
            sE var11 = var3 == null ? null : new sE(this, var3);
            double var12 = var7.getX();
            double var14 = var7.getY();
            double var16 = var7.getZ();

            for (int var18 = 0; var18 < var4; var18++) {
               var8.set(var7.getX(), var7.getY(), var7.getZ());
               double var19 = var9.getX();
               double var21 = var9.getY();
               double var23 = var9.getZ();
               var7.add(var9);
               var9.setY(var9.getY() - 0.03);
               var9.multiply(0.99);
               double var25 = var19 * var19 + var21 * var21 + var23 * var23;
               if (var25 > 1.0E-4) {
                  double var27 = Math.sqrt(var25);
                  var10.setX(var19 / var27);
                  var10.setY(var21 / var27);
                  var10.setZ(var23 / var27);
                  RayTraceResult var29 = var6.rayTraceBlocks(var8, var10, var27 + 0.1, FluidCollisionMode.NEVER, true);
                  if (var29 != null && var29.getHitBlock() != null) {
                     var5.cVi = true;
                     var5.cVm = var18;
                     var5.cVn = var29.getHitPosition().toLocation(var6);
                     var5.cVj = true;
                     if (var5.cVk == Double.MAX_VALUE) {
                        var5.cVo = var5.cVn;
                     } else {
                        var5.cVo = new Location(var6, var12, var14, var16);
                     }
                     break;
                  }
               }

               if (var11 != null && var11.cmR) {
                  double var41 = var11.aiK;
                  double var43 = var11.aiL + 1.0;
                  double var31 = var11.aiN;
                  double var33 = var7.getX() - var41;
                  double var35 = var7.getY() - var43;
                  double var37 = var7.getZ() - var31;
                  double var39 = var33 * var33 + var35 * var35 + var37 * var37;
                  if (var39 < var5.cVk * var5.cVk) {
                     var5.cVk = Math.sqrt(var39);
                     var5.cVl = var18;
                  }

                  if (var33 * var33 + var37 * var37 <= 0.64 && Math.abs(var35) <= 1.2) {
                     var5.cVh = true;
                     var5.cVo = var7.clone();
                     break;
                  }

                  var11.Lx();
               }

               double var42 = var7.getX() - var1.getX();
               double var44 = var7.getY() - var1.getY();
               double var45 = var7.getZ() - var1.getZ();
               if (var7.getY() < var6.getMinHeight() || var42 * var42 + var44 * var44 + var45 * var45 > 6400.0) {
                  var5.cVo = var7.clone();
                  break;
               }

               var12 = var7.getX();
               var14 = var7.getY();
               var16 = var7.getZ();
            }

            if (var5.cVo == null) {
               var5.cVo = var7.clone();
            }

            return var5;
         }
      } else {
         return var5;
      }
   }

   public se e(Location var1, Player var2) {
      if (var1 != null && var2 != null) {
         se var3 = null;

         for (byte var4 = 5; var4 <= 30; var4 += 5) {
            Location var5 = this.r(var2, var4);
            if (var5 != null) {
               for (double var6 = -20.0; var6 <= 60.0; var6 += 2.0) {
                  Vector var8 = this.c(var1, var5, var6);
                  if (var8 != null && this.p(var8)) {
                     sf var9 = this.b(var1, var8, var2, 80);
                     if ((!var9.cVj || var9.cVm >= var4 - 3) && !(var9.cVk > 2.0)) {
                        se var10 = new se(var8, var9.cVk, var9.cVh, var9.cVl, var9.cVm);
                        if (var3 == null || var10.cVd && !var3.cVd || !var10.cVd && !var3.cVd && var10.cVc < var3.cVc) {
                           var3 = var10;
                        }

                        if (var10.cVd) {
                           break;
                        }
                     }
                  }
               }

               if (var3 != null && var3.cVd) {
                  break;
               }
            }
         }

         return var3;
      } else {
         return null;
      }
   }

   public Location a(World var1, Location var2, double var3) {
      if (var1 != null && var2 != null) {
         int var5 = var2.getBlockX();
         int var6 = var2.getBlockZ();
         int var7 = (int)var3;

         for (int var8 = var7; var8 <= var7 + 10 && var8 < var1.getMaxHeight() - 2; var8++) {
            Location var9 = this.d(var1, var5, var8, var6);
            if (var9 != null) {
               return var9;
            }
         }

         for (int var10 = var7 - 1; var10 >= var7 - 15 && var10 > var1.getMinHeight(); var10--) {
            Location var11 = this.d(var1, var5, var10, var6);
            if (var11 != null) {
               return var11;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public Location d(World var1, int var2, int var3, int var4) {
      Block var5 = this.cXt.c(var1, var2, var3, var4);
      Block var6 = this.cXt.c(var1, var2, var3 + 1, var4);
      Block var7 = this.cXt.c(var1, var2, var3 + 2, var4);
      if (!var5.getType().isSolid()) {
         return null;
      } else if (this.cXt.Il().ab(var5) || this.cXt.Il().ac(var5)) {
         return null;
      } else if (!var6.isPassable() || !var7.isPassable()) {
         return null;
      } else if (this.cXt.Il().ab(var6) || this.cXt.Il().ab(var7)) {
         return null;
      } else {
         return !this.cXt.Il().ac(var6) && !this.cXt.Il().ac(var7) ? new Location(var1, var2 + 0.5, var3 + 1, var4 + 0.5) : null;
      }
   }

   public Vector p(Location var1, Location var2) {
      if (var1 != null && var2 != null && var1.getWorld() != null && var2.getWorld() != null && var1.getWorld().equals(var2.getWorld())) {
         double var3 = var2.getX() - var1.getX();
         double var5 = var2.getZ() - var1.getZ();
         double var7 = Math.sqrt(var3 * var3 + var5 * var5);
         if (var7 < 1.0) {
            return null;
         } else {
            sA var9 = this.Lj();
            sB var10 = this.s(var1, var2);
            Optional var11 = var9.cXY.get(var10);
            if (var11 != null) {
               return var11.map(Vector::clone).orElse(null);
            } else {
               int var12 = Math.min(120, Math.max(40, (int)Math.ceil(var7 / 0.45) + 24));
               ArrayList var13 = new ArrayList(28);
               Vector var14 = var1.toVector();
               Vector var15 = var2.toVector();

               for (double var16 = 8.0; var16 <= 62.0; var16 += 2.0) {
                  Vector var18 = this.c(var1, var2, var16);
                  if (var18 != null && this.p(var18)) {
                     double var19 = a(var14, var18, var15, var12);
                     double var21 = Math.max(0.0, var16 - 42.0) * 0.01;
                     var13.add(new sz(var18, var19 + var21, var16));
                  }
               }

               var13.sort(Comparator.comparingDouble(sz::Lt));
               Vector var32 = null;
               double var17 = Double.MAX_VALUE;
               int var33 = 0;

               for (sz var34 : var13) {
                  if (var33++ >= 6) {
                     break;
                  }

                  Vector var22 = var34.Ls();
                  sf var23 = this.a(var1, var22, null, var12);
                  if (this.a(var23, var2, 2.65)) {
                     double var24 = var23.cVn.distance(var2);
                     double var26 = Math.max(0, var23.cVm) * 0.012;
                     double var28 = Math.max(0.0, var34.Lu() - 42.0) * 0.01;
                     double var30 = var24 + var26 + var28;
                     if (var30 < var17) {
                        var17 = var30;
                        var32 = var22.clone();
                     }
                  }
               }

               if (var9.cXY.size() < 1024) {
                  var9.cXY.put(var10, Optional.ofNullable(var32).map(Vector::clone));
               }

               return var32 == null ? null : var32.clone();
            }
         }
      } else {
         return null;
      }
   }

   private sB s(Location var1, Location var2) {
      return new sB(
         var1.getWorld().getUID(),
         this.av(var1.getX()),
         this.av(var1.getY()),
         this.av(var1.getZ()),
         this.av(var2.getX()),
         this.av(var2.getY()),
         this.av(var2.getZ())
      );
   }

   static double a(Vector var0, Vector var1, Vector var2, int var3) {
      double var4 = var0.getX();
      double var6 = var0.getY();
      double var8 = var0.getZ();
      double var10 = var1.getX();
      double var12 = var1.getY();
      double var14 = var1.getZ();
      double var16 = Double.MAX_VALUE;

      for (int var18 = 0; var18 < var3; var18++) {
         var4 += var10;
         var6 += var12;
         var8 += var14;
         var12 = (var12 - 0.03) * 0.99;
         var10 *= 0.99;
         var14 *= 0.99;
         double var19 = var4 - var2.getX();
         double var21 = var6 - var2.getY();
         double var23 = var8 - var2.getZ();
         double var25 = var19 * var19 + var21 * var21 + var23 * var23;
         if (var25 < var16) {
            var16 = var25;
         }

         if (var12 < 0.0 && var6 < var2.getY() - 3.0) {
            break;
         }
      }

      return Math.sqrt(var16);
   }

   public Vector d(Vector var1, double var2) {
      double var4 = Math.cos(var2);
      double var6 = Math.sin(var2);
      double var8 = var1.getX() * var4 - var1.getZ() * var6;
      double var10 = var1.getX() * var6 + var1.getZ() * var4;
      return new Vector(var8, var1.getY(), var10);
   }

   public Vector q(Location var1, Location var2) {
      if (var1 == null || var2 == null) {
         return null;
      } else if (var1.getWorld() != null && var2.getWorld() != null) {
         if (!var1.getWorld().equals(var2.getWorld())) {
            return null;
         } else {
            double var3 = var2.getX() - var1.getX();
            double var5 = var2.getY() - var1.getY();
            double var7 = var2.getZ() - var1.getZ();
            if (Double.isFinite(var3) && Double.isFinite(var5) && Double.isFinite(var7)) {
               double var9 = Math.sqrt(var3 * var3 + var7 * var7);
               if (var9 < 0.5) {
                  return null;
               } else if (var9 > 100.0) {
                  return null;
               } else {
                  double var11 = 1.5;
                  double var13 = var9 / var11;
                  if (!(var13 <= 0.0) && Double.isFinite(var13)) {
                     double var15 = var5 / var13 + 0.03 * var13 / 2.0;
                     var15 = Math.max(-0.3, Math.min(0.8, var15));
                     Vector var17 = new Vector(var3, 0.0, var7);
                     if (var17.lengthSquared() < 0.001) {
                        return null;
                     } else {
                        var17.normalize();
                        var17.multiply(var11 * 0.9);
                        var17.setY(var15);
                        if (!this.p(var17)) {
                           return null;
                        } else {
                           sf var18 = this.a(var1.clone(), var17.clone(), null, 120);
                           return !this.a(var18, var2, 2.65) ? null : var17;
                        }
                     }
                  } else {
                     return null;
                  }
               }
            } else {
               return null;
            }
         }
      } else {
         return null;
      }
   }

   public boolean b(Location var1, Vector var2, Location var3) {
      if (var1 != null && var2 != null && var3 != null && this.p(var2)) {
         if (var1.getWorld() != null && var3.getWorld() != null && var1.getWorld().equals(var3.getWorld())) {
            sf var4 = this.a(var1.clone(), var2.clone(), null, 120);
            return this.a(var4, var3, 2.65);
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public boolean a(Location var1, Vector var2, Player var3) {
      if (var1 != null && var2 != null && var3 != null && this.p(var2) && var1.getWorld() != null && var1.getWorld().equals(var3.getWorld())) {
         sf var4 = this.b(var1.clone(), var2.clone(), var3, 80);
         return !var4.cVj && (var4.cVh || var4.cVk <= 1.5);
      } else {
         return false;
      }
   }

   private boolean a(sf var1, Location var2, double var3) {
      return var1 != null
         && var1.cVi
         && var1.cVn != null
         && var1.cVn.getWorld() != null
         && var2.getWorld() != null
         && var1.cVn.getWorld().equals(var2.getWorld())
         && var1.cVn.distanceSquared(var2) <= var3 * var3;
   }

   public boolean p(Vector var1) {
      return var1 != null && Double.isFinite(var1.getX()) && Double.isFinite(var1.getY()) && Double.isFinite(var1.getZ());
   }
}
