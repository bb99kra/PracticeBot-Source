package com.sheldera.practicebot.x;

import java.util.HashSet;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.util.BoundingBox;
import org.bukkit.util.Vector;

final class sh {
   private static final double cVr = 0.42;
   private static final double cVs = 0.72;
   private static final double cVt = 0.91;
   private static final double cVu = 0.08;
   private final so cVv;

   sh(so var1) {
      this.cVv = var1;
   }

   private boolean ak(Block var1) {
      if (var1 == null) {
         return true;
      } else {
         Material var2 = var1.getType();
         return this.cVv.HZ().r(var2) || var2 == Material.CRYING_OBSIDIAN || sl.aa(var2);
      }
   }

   Block a(Player var1, Vector var2, World var3, double var4) {
      if (var1 != null && var3 != null && var2 != null && !(var2.lengthSquared() < 0.01)) {
         Location var6 = var1.getLocation();
         Vector var7 = var2.clone().setY(0);
         if (var7.lengthSquared() < 0.01) {
            return null;
         } else {
            var7.normalize();
            Location var8 = var6.clone().add(var7.multiply(var4));
            int var9 = var8.getBlockX();
            int var10 = var8.getBlockZ();
            return var9 == var6.getBlockX() && var10 == var6.getBlockZ() ? null : this.cVv.HZ().c(var3, var9, var6.getBlockY(), var10);
         }
      } else {
         return null;
      }
   }

   boolean l(Player var1, Block var2) {
      if (var1 != null && var2 != null) {
         BoundingBox var3 = this.al(var2);
         if (var3 == null) {
            return false;
         } else {
            double var4 = var3.getMaxY();
            double var6 = var4 - var1.getLocation().getY();
            if (!(var6 < 0.3) && !(var6 > 1.0)) {
               Location var8 = this.a(var2, var3);
               return var8 != null && this.i(var1, var8);
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   boolean a(Player var1, Vector var2, World var3) {
      rl var4 = this.cVv.HZ();
      if (!var4.C(var1)) {
         return false;
      } else {
         Block var5 = this.a(var1, var2, var3, 0.35);
         return var5 != null && var4.r(var5.getType()) && this.l(var1, var5);
      }
   }

   boolean ad(Player var1, Player var2) {
      if (var1 == null || var2 == null) {
         return false;
      } else if (!var2.isOnGround()) {
         return false;
      } else {
         double var3 = var2.getLocation().getY() - var1.getLocation().getY();
         return var3 >= 0.55 && var3 <= 1.35;
      }
   }

   boolean am(Player var1, Player var2) {
      if (var1 == null || var2 == null) {
         return false;
      } else if (!var2.isOnGround()) {
         return false;
      } else {
         double var3 = var2.getLocation().getY() - var1.getLocation().getY();
         return var3 > 1.35;
      }
   }

   boolean b(Player var1, Vector var2, World var3) {
      rl var4 = this.cVv.HZ();
      if (var2 == null || var2.lengthSquared() < 0.01) {
         return false;
      } else if (var3 != null && var4.C(var1)) {
         Vector var5 = var2.clone().setY(0);
         if (var5.lengthSquared() < 0.01) {
            return false;
         } else {
            var5.normalize();
            Block var6 = this.a(var1, var5, var3, 0.5);
            if (var6 == null) {
               return false;
            } else {
               return this.ak(var6) ? false : this.l(var1, var6);
            }
         }
      } else {
         return false;
      }
   }

   Location ae(Block var1) {
      if (var1 == null) {
         return null;
      } else {
         BoundingBox var2 = this.al(var1);
         return var2 == null ? null : this.a(var1, var2);
      }
   }

   Location b(Player var1, Block var2, Vector var3) {
      Location var4 = this.ae(var2);
      BoundingBox var5 = this.al(var2);
      if (var4 != null && var5 != null && var3 != null) {
         Vector var6 = var3.clone().setY(0.0);
         if (var6.lengthSquared() < 0.01) {
            return var4;
         } else {
            var6.normalize();
            double var7 = var5.getMaxX() - var5.getMinX();
            double var9 = var5.getMaxZ() - var5.getMinZ();
            if (var7 >= 0.9 && var9 >= 0.9) {
               var4.subtract(var6.multiply(0.12));
               double var11 = 0.31;
               var4.setX(Math.max(var5.getMinX() + var11, Math.min(var5.getMaxX() - var11, var4.getX())));
               var4.setZ(Math.max(var5.getMinZ() + var11, Math.min(var5.getMaxZ() - var11, var4.getZ())));
            }

            return var4;
         }
      } else {
         return var4;
      }
   }

   private BoundingBox al(Block var1) {
      if (var1 != null && !var1.isPassable()) {
         BoundingBox var2 = null;
         double var3 = -Double.MAX_VALUE;
         double var5 = -1.0;

         for (BoundingBox var8 : var1.getCollisionShape().getBoundingBoxes()) {
            BoundingBox var9 = var8.clone().shift(var1.getX(), var1.getY(), var1.getZ());
            double var10 = (var9.getMaxX() - var9.getMinX()) * (var9.getMaxZ() - var9.getMinZ());
            if (var9.getMaxY() > var3 + 1.0E-6 || Math.abs(var9.getMaxY() - var3) <= 1.0E-6 && var10 > var5) {
               var2 = var9;
               var3 = var9.getMaxY();
               var5 = var10;
            }
         }

         return var2;
      } else {
         return null;
      }
   }

   private Location a(Block var1, BoundingBox var2) {
      return var1 != null && var2 != null
         ? new Location(var1.getWorld(), (var2.getMinX() + var2.getMaxX()) * 0.5, var2.getMaxY(), (var2.getMinZ() + var2.getMaxZ()) * 0.5)
         : null;
   }

   private boolean i(Player var1, Location var2) {
      if (var1 != null && var2 != null && var2.getWorld() != null) {
         BoundingBox var3 = var1.getBoundingBox();
         double var4 = Math.max(0.25, (var3.getMaxX() - var3.getMinX()) * 0.5);
         double var6 = Math.max(0.25, (var3.getMaxZ() - var3.getMinZ()) * 0.5);
         double var8 = Math.max(1.75, var3.getMaxY() - var3.getMinY());
         BoundingBox var10 = new BoundingBox(
            var2.getX() - var4 + 0.01, var2.getY() + 0.001, var2.getZ() - var6 + 0.01, var2.getX() + var4 - 0.01, var2.getY() + var8, var2.getZ() + var6 - 0.01
         );
         World var11 = var2.getWorld();

         for (int var12 = (int)Math.floor(var10.getMinX()); var12 <= (int)Math.floor(var10.getMaxX()); var12++) {
            for (int var13 = (int)Math.floor(var10.getMinY()); var13 <= (int)Math.floor(var10.getMaxY()); var13++) {
               for (int var14 = (int)Math.floor(var10.getMinZ()); var14 <= (int)Math.floor(var10.getMaxZ()); var14++) {
                  Block var15 = this.cVv.HZ().c(var11, var12, var13, var14);
                  if (!var15.isPassable()) {
                     for (BoundingBox var17 : var15.getCollisionShape().getBoundingBoxes()) {
                        if (var17.clone().shift(var12, var13, var14).overlaps(var10)) {
                           return false;
                        }
                     }
                  }
               }
            }
         }

         return true;
      } else {
         return false;
      }
   }

   Block a(Player var1, Player var2, Vector var3, World var4) {
      rl var5 = this.cVv.HZ();
      if (var1 == null || var2 == null || var4 == null || var3 == null || var3.lengthSquared() < 0.01) {
         return null;
      } else if (!var5.C(var1)) {
         return null;
      } else {
         double var6 = var2.getLocation().getY() - var1.getLocation().getY();
         if (!this.cVv.d(var1, var3) && !var5.d(var1, var3, var4)) {
            Location var8 = var1.getLocation();
            Location var9 = var2.getLocation();
            Vector var10 = var9.toVector().subtract(var8.toVector()).setY(0);
            if (var10.lengthSquared() < 0.04) {
               return null;
            } else {
               boolean var11 = var2.isOnGround() && var6 >= 0.55 && var6 <= 1.35;
               Vector var12 = var10.clone().normalize();
               Vector var13 = new Vector(-var12.getZ(), 0.0, var12.getX());
               double var14 = var10.lengthSquared();
               Block var16 = null;
               double var17 = Double.MAX_VALUE;
               HashSet var19 = new HashSet();
               double var20 = var1.getVelocity().clone().setY(0.0).length();
               double[] var22 = var20 > 0.2 ? new double[]{0.35, 0.5, 0.65, 0.8, 0.95} : new double[]{0.35, 0.5, 0.65, 0.8};
               double[] var23 = new double[]{0.0, 18.0, -18.0, 32.0, -32.0};

               for (double var27 : var23) {
                  Vector var29 = var5.d(var3.clone(), Math.toRadians(var27));

                  for (double var33 : var22) {
                     Block var35 = this.a(var1, var29, var4, var33);
                     if (var35 != null) {
                        String var36 = var35.getX() + ":" + var35.getY() + ":" + var35.getZ();
                        if (var19.add(var36) && !this.ak(var35) && this.l(var1, var35)) {
                           Location var37 = this.ae(var35);
                           if (var37 != null) {
                              Vector var38 = var37.toVector().subtract(var8.toVector()).setY(0);
                              if (!(var38.lengthSquared() < 0.04)) {
                                 Vector var39 = var38.clone().normalize();
                                 double var40 = var39.dot(var12);
                                 double var42 = Math.abs(var38.dot(var13));
                                 boolean var44 = var40 > 0.86 && var38.lengthSquared() <= var14 + 0.15;
                                 if (!(var40 < 0.78) && !(var42 > 0.85) && (var11 || var44)) {
                                    double var45 = Math.sqrt(var38.lengthSquared());
                                    double var47 = var42 * 3.0 + Math.abs(var45 - 0.85) + (1.0 - var40) * 2.5 + Math.abs(var27) * 0.004;
                                    if (!var44) {
                                       var47 += 0.4;
                                    }

                                    if (var16 == null || var47 < var17) {
                                       var16 = var35;
                                       var17 = var47;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               return var16;
            }
         } else {
            return null;
         }
      }
   }

   Vector a(Player var1, Block var2, Vector var3) {
      if (var1 != null && var2 != null) {
         Location var4 = this.ae(var2);
         if (var4 == null) {
            return var3 == null ? new Vector(1, 0, 0) : var3.clone().setY(0).normalize();
         } else {
            Vector var5 = var4.toVector().subtract(var1.getLocation().toVector()).setY(0);
            if (var5.lengthSquared() < 0.01) {
               return var3 == null ? new Vector(1, 0, 0) : var3.clone().setY(0).normalize();
            } else {
               return var5.normalize();
            }
         }
      } else {
         return var3 == null ? new Vector(1, 0, 0) : var3.clone().setY(0).normalize();
      }
   }

   Vector a(Player var1, Vector var2) {
      Vector var3 = var2 == null ? new Vector(1, 0, 0) : var2.clone().setY(0);
      if (var3.lengthSquared() < 0.01) {
         var3 = var1.getLocation().getDirection().setY(0);
      }

      if (var3.lengthSquared() < 0.01) {
         var3 = new Vector(1, 0, 0);
      }

      var3.normalize();
      return b(var1.getVelocity(), var3);
   }

   boolean a(Block var1, sR var2, long var3) {
      rl var5 = this.cVv.HZ();
      if (var1 != null && var2 != null && var3 < var2.det && var2.des != null) {
         Location var6 = this.ae(var1);
         if (var6 != null && var6.getWorld() != null && var2.des.getWorld() != null) {
            return !var6.getWorld().equals(var2.des.getWorld()) ? false : Math.abs(var6.getY() - var2.des.getY()) < 0.6 && var5.h(var6, var2.des) < 0.35;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   boolean c(Player var1, Block var2, Vector var3) {
      if (var1 == null || var2 == null || var3 == null || var3.lengthSquared() < 0.01) {
         return false;
      } else if (!this.cVv.HZ().C(var1)) {
         return false;
      } else {
         Location var4 = this.ae(var2);
         if (var4 == null) {
            return false;
         } else {
            Vector var5 = var3.clone().setY(0).normalize();
            Vector var6 = var4.toVector().subtract(var1.getLocation().toVector()).setY(0);
            double var7 = var6.dot(var5);
            Vector var9 = new Vector(-var5.getZ(), 0.0, var5.getX());
            double var10 = Math.abs(var6.dot(var9));
            return var7 < 0.45 || var7 > 1.15 ? false : !(var10 > 0.34);
         }
      }
   }

   void ac(sR var1) {
      if (var1 != null) {
         var1.del = false;
         var1.dem = null;
         var1.den = null;
         var1.deo = 0L;
         var1.dep = 0;
         var1.deq = Integer.MIN_VALUE;
         var1.der = 0.0;
         if (var1.dcR == sS.STEP) {
            var1.dcR = sS.IDLE;
            var1.dcS = 0L;
         }
      }
   }

   void s(sR var1, long var2) {
      if (var1 != null) {
         if (var1.den != null) {
            var1.des = var1.den.clone();
            var1.det = var2 + 650L;
         }

         this.ac(var1);
      }
   }

   void f(Player var1, sR var2, long var3) {
      rl var5 = this.cVv.HZ();
      if (var1 != null && var2 != null) {
         boolean var6 = var1.getLocation().getY() >= var2.der + 0.45;
         if (!var6 && var2.den != null && var2.den.getWorld() != null && var2.den.getWorld().equals(var1.getWorld())) {
            var6 = var5.h(var1.getLocation(), var2.den) < 0.85 && var1.getLocation().getY() >= var2.den.getY() - 0.35;
         }

         if (!var6) {
            this.s(var2, var3);
         } else {
            var2.des = null;
            var2.det = 0L;
            var2.ddG = var3;
            var2.ddF = var1.getLocation().clone();
            var1.setJumping(false);
            this.ac(var2);
         }
      }
   }

   boolean e(Player var1, sR var2, long var3) {
      if (var1 != null && var2 != null && var2.del) {
         int var5 = Bukkit.getCurrentTick();
         if (var2.deq != var5) {
            var2.deq = var5;
            var2.dep++;
         }

         this.j(var1, var2);
         boolean var6 = var2.dep > 20 || var2.deo > 0L && var3 - var2.deo > 1200L;
         boolean var7 = var1.getLocation().getY() < var2.der - 0.75;
         if (!var6 && !var7) {
            return true;
         } else {
            var1.setJumping(false);
            this.s(var2, var3);
            return false;
         }
      } else {
         return false;
      }
   }

   void j(Player var1, sR var2) {
      if (var1 != null && var2 != null && var2.dem != null && !(var2.dem.lengthSquared() < 0.01) && !var2.cew && !var2.dae && !var2.ddC) {
         Vector var3 = var2.dem.clone().setY(0);
         if (!(var3.lengthSquared() < 0.01)) {
            var3.normalize();
            Vector var4 = var3.clone();
            if (var2.den != null && var2.den.getWorld() != null && var2.den.getWorld().equals(var1.getWorld())) {
               Vector var5 = var2.den.toVector().subtract(var1.getLocation().toVector()).setY(0.0);
               if (var5.lengthSquared() > 0.04 && var5.dot(var3) > 0.02) {
                  var4 = var5;
               }
            }

            if (var4.lengthSquared() < 0.01) {
               var4 = var3.clone();
            }

            var4.normalize();
            var1.setVelocity(c(var1.getVelocity(), var4));
         }
      }
   }

   boolean a(ud var1, Player var2, Block var3, Vector var4, sR var5, long var6) {
      rl var8 = this.cVv.HZ();
      if (var2 != null && var3 != null) {
         Location var9 = this.b(var2, var3, var4);
         if (var9 == null) {
            return false;
         } else {
            Vector var10 = this.a(var2, var3, var4);
            if (var10.lengthSquared() < 0.01) {
               return false;
            } else {
               this.cVv.a(var1, var5, sS.STEP, var6);
               var2.setSprinting(true);
               Vector var11 = new Vector(-var10.getZ(), 0.0, var10.getX());
               Vector var12 = var2.getVelocity();
               Vector var13 = var12.clone().setY(0);
               double var14 = var13.dot(var10);
               double var16 = var13.dot(var11);
               double var18 = var8.h(var2.getLocation(), var9);
               double var20 = var18 > 0.9 ? 0.215 : 0.15;
               double var22 = var14 * 0.28 + var20 * 0.72;
               var22 = Math.max(0.0, Math.min(0.215, var22));
               double var24 = var16 * 0.28;
               Vector var26 = var10.clone().multiply(var22).add(var11.multiply(var24));
               var12.setX(var26.getX());
               var12.setZ(var26.getZ());
               var2.setVelocity(var12);
               var5.cZA = var6;
               var5.ddG = var6;
               var5.deu = null;
               var5.dev = 0L;
               return true;
            }
         }
      } else {
         return false;
      }
   }

   private static void c(Vector var0, Vector var1, double var2) {
      double var4 = 1.0 - var2;
      var0.setX(var0.getX() * var4 + var1.getX() * var2);
      var0.setZ(var0.getZ() * var4 + var1.getZ() * var2);
   }

   private static double q(Vector var0) {
      return Math.sqrt(var0.getX() * var0.getX() + var0.getZ() * var0.getZ());
   }

   private static void c(Vector var0, double var1) {
      double var3 = q(var0);
      if (!(var3 <= var1) && !(var3 < 1.0E-6)) {
         double var5 = var1 / var3;
         var0.setX(var0.getX() * var5);
         var0.setZ(var0.getZ() * var5);
      }
   }

   static Vector b(Vector var0, Vector var1) {
      Vector var2 = var0.clone();
      Vector var3 = var1.clone().setY(0.0).normalize().multiply(0.215);
      c(var2, var3, 0.72);
      c(var2, 0.215);
      var2.setY(0.42);
      return var2;
   }

   static Vector c(Vector var0, Vector var1) {
      Vector var2 = var0.clone();
      double var3 = q(var2);
      Vector var5 = var1.clone().setY(0.0).normalize().multiply(0.215);
      var2.setX(var2.getX() * 0.91 + var5.getX() * 0.08);
      var2.setZ(var2.getZ() * 0.91 + var5.getZ() * 0.08);
      double var6 = var3 * 0.91 + 0.02;
      c(var2, Math.max(0.215, var6));
      return var2;
   }

   boolean b(Player var1, Vector var2) {
      rl var3 = this.cVv.HZ();
      if (var2 == null || var2.lengthSquared() < 0.01) {
         return false;
      } else if (!var3.C(var1)) {
         return false;
      } else {
         Location var4 = var1.getLocation();
         World var5 = var4.getWorld();
         if (var5 == null) {
            return false;
         } else {
            Vector var6 = var2.clone().setY(0);
            if (var6.lengthSquared() < 0.01) {
               return false;
            } else {
               var6.normalize();
               Vector var7 = var1.getVelocity();
               double var8 = Math.sqrt(var7.getX() * var7.getX() + var7.getZ() * var7.getZ());
               if (var8 > 0.42) {
                  return false;
               } else {
                  Block var10 = this.a(var1, var6, var5, 0.35);
                  if (var10 == null) {
                     return false;
                  } else {
                     return this.ak(var10) ? false : this.l(var1, var10);
                  }
               }
            }
         }
      }
   }

   Block c(Player var1, Vector var2, World var3) {
      rl var4 = this.cVv.HZ();
      if (!var4.C(var1)) {
         return null;
      } else {
         Vector var5 = var2.clone().setY(0);
         if (var5.lengthSquared() < 0.01) {
            return null;
         } else {
            var5.normalize();
            double var6 = var1.getVelocity().clone().setY(0.0).length();
            double[] var8 = var6 > 0.2 ? new double[]{0.35, 0.5, 0.65, 0.8, 0.95} : new double[]{0.35, 0.5, 0.65, 0.8};

            for (double var12 : var8) {
               Block var14 = this.a(var1, var5, var3, var12);
               if (var14 != null && var14.getType().isSolid() && !this.ak(var14) && this.l(var1, var14)) {
                  return var14;
               }
            }

            return null;
         }
      }
   }
}
