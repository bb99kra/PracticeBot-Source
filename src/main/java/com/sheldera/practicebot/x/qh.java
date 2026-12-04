package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.util.BoundingBox;
import org.bukkit.util.Vector;

public class qh {
   private static final double cHq = 0.4;
   private static final double cHr = 0.215;
   private static final double cHs = 0.19;
   private static final double cHt = 0.2;
   private static final double cHu = 0.12;
   private static final double cHv = 0.42;
   private static final double cHw = -0.0784;
   private static final double cHx = 0.91;
   private static final double cHy = 0.08;
   private final PracticeBotPlugin cHz;
   private final nO cHA;

   public qh(PracticeBotPlugin var1) {
      this.cHz = var1;
      this.cHA = var1.Bs();
   }

   public static boolean am(Entity var0) {
      if (var0.isOnGround()) {
         return true;
      } else {
         double var1 = var0.getVelocity().getY();
         if (Math.abs(var1) < 0.08) {
            Location var3 = var0.getLocation();
            Block var4 = var3.clone().add(0.0, -0.3, 0.0).getBlock();
            if (var4.getType().isSolid()) {
               return true;
            }
         }

         return false;
      }
   }

   private static boolean an(Entity var0) {
      BoundingBox var1 = var0.getBoundingBox();
      BoundingBox var2 = new BoundingBox(
         var1.getMinX() + 0.01, var1.getMinY() - 0.08, var1.getMinZ() + 0.01, var1.getMaxX() - 0.01, var1.getMinY() + 0.01, var1.getMaxZ() - 0.01
      );
      Location var3 = var0.getLocation();
      int var4 = (int)Math.floor(var2.getMinX());
      int var5 = (int)Math.floor(var2.getMaxX());
      int var6 = (int)Math.floor(var2.getMinY());
      int var7 = (int)Math.floor(var2.getMaxY());
      int var8 = (int)Math.floor(var2.getMinZ());
      int var9 = (int)Math.floor(var2.getMaxZ());

      for (int var10 = var4; var10 <= var5; var10++) {
         for (int var11 = var6; var11 <= var7; var11++) {
            for (int var12 = var8; var12 <= var9; var12++) {
               Block var13 = var3.getWorld().getBlockAt(var10, var11, var12);
               if (!var13.isPassable()) {
                  for (BoundingBox var15 : var13.getCollisionShape().getBoundingBoxes()) {
                     BoundingBox var16 = var15.clone().shift(var10, var11, var12);
                     if (var16.overlaps(var2)) {
                        return true;
                     }
                  }
               }
            }
         }
      }

      return false;
   }

   public boolean b(ud var1, Player var2, nM var3, long var4) {
      if (var1 != null && var2 != null) {
         boolean var6 = an(var2);
         boolean var7 = qi.g1(var2) || var2.isFlying() || var2.isGliding() || var2.isRiptiding() || var2.isClimbing() || !var2.hasGravity();
         if (!var6 && !var7) {
            if (var3 != null && var1.NX().isNavigating() && var2.getVelocity().getY() > 0.08) {
               var3.cfo = var4;
            }

            boolean var8 = var3 != null && var3.cfq;
            if (!var8 && !a(var2.getVelocity().getY(), var4, var3 != null ? var3.cfo : 0L, var3 != null && var3.ceg)) {
               return false;
            } else {
               if (var3 != null) {
                  var3.cfq = true;
               }

               Vector var9 = var2.getVelocity().clone();
               ub var10 = var1.ah(ub.class);
               if (var10 != null && var10.getFollowing() != null) {
                  var10.follow(null);
               }

               if (var1.NX().isNavigating()) {
                  var1.NX().cancelNavigation();
               }

               var9.setY(ad(var9.getY()));
               var2.setGravity(true);
               var2.setVelocity(var9);
               return true;
            }
         } else {
            if (var3 != null) {
               var3.cfq = false;
            }

            return false;
         }
      } else {
         return false;
      }
   }

   static boolean a(double var0, long var2, long var4, boolean var6) {
      return !(Math.abs(var0) >= 0.02) && !var6 ? var4 <= 0L || var2 - var4 >= 900L : false;
   }

   static double ad(double var0) {
      return Math.abs(var0) < 0.02 ? -0.0784 : var0;
   }

   public void a(Player var1, Player var2, nM var3, ud var4) {
      Location var5 = null;
      boolean var6 = false;
      if (nM.am(var2) && var1.getWorld().equals(var2.getWorld()) && (var3.tO() || var3.tX())) {
         var5 = var2.getLocation();
         var6 = true;
      }

      Location var7 = var6 ? var5 : var1.getLocation();
      if (!var6) {
         var4.NX().cancelNavigation();
         ub var27 = var4.ah(ub.class);
         if (var27 != null && var27.getFollowing() != null) {
            var27.follow(null);
         }

         qi.m(var1, var3);
         var1.setSprinting(false);
         var1.setJumping(false);
      } else {
         double var8 = var7.getX() - var1.getLocation().getX();
         double var10 = var7.getZ() - var1.getLocation().getZ();
         double var12 = Math.sqrt(var8 * var8 + var10 * var10);
         qk var14 = var6 ? qk.APPROACH : qk.HOLD;
         if (var6) {
            Location var15 = var1.getEyeLocation();
            Location var16 = qd.f0(var2);
            double var17 = var16.getX() - var15.getX();
            double var19 = var16.getY() - var15.getY();
            double var21 = var16.getZ() - var15.getZ();
            double var23 = Math.sqrt(var17 * var17 + var21 * var21);
            if (var23 < 0.001) {
               var23 = 0.001;
            }

            float var25 = (float)Math.toDegrees(Math.atan2(-var17, var21));
            float var26 = (float)(-Math.toDegrees(Math.atan2(var19, var23)));
            var26 = Math.max(-90.0F, Math.min(90.0F, var26));
            uk.applyPlayerRotation(var1, var25, var26);
         }

         qi.a(var4, var1, var7, var3, qi.a(var14, var12), var3.cdP ? 1 : -1, 1.0, var3.cdG, System.currentTimeMillis());
      }
   }

   public void c(Player var1, Player var2, nM var3, long var4) {
      if (am(var1)) {
         if (var4 - var3.cfo >= 350L) {
            Location var6 = var1.getLocation();
            double var7 = var6.getX() - var3.cfl;
            double var9 = var6.getZ() - var3.cfm;
            double var11 = var7 * var7 + var9 * var9;
            var3.cfl = var6.getX();
            var3.cfm = var6.getZ();
            Vector var13 = this.p(var1, var2);
            if (var13 != null && this.c(var6, var13)) {
               Vector var14 = var1.getVelocity();
               Vector var15 = var13.clone().multiply(0.2);
               this.a(var14, var15, 0.72);
               this.b(var14, 0.215);
               var14.setY(0.42);
               var1.setGravity(true);
               var1.setVelocity(var14);
               var3.cfo = var4;
               var3.cfn = 0;
            } else if (var11 > 0.01) {
               var3.cfn = 0;
            } else {
               var3.cfn++;
               if (var3.cfn >= 5) {
                  ;
               }
            }
         }
      }
   }

   public void d(Player var1, Player var2, nM var3, long var4) {
      if (am(var1)) {
         if (var4 >= var3.cdX) {
            if (!var3.cdV) {
               Vector var6 = var1.getLocation().toVector().subtract(var2.getLocation().toVector());
               var6.setY(0);
               if (var6.lengthSquared() < 0.01) {
                  var6 = var1.getLocation().getDirection().multiply(-1);
                  var6.setY(0);
               }

               var6.normalize();
               var3.cdV = true;
               var3.cdW = var4 + 150L;
               var3.cdY = var6.clone();
               var3.cdX = var4 + 350L;
               var1.setSprinting(false);
               Vector var7 = var1.getVelocity();
               double var8 = var7.getY();
               Vector var10 = var6.multiply(0.12);
               this.a(var7, var10, 0.45);
               this.b(var7, 0.215);
               var7.setY(var8);
               var1.setVelocity(var7);
            }
         }
      }
   }

   public void a(Player var1, nM var2, uf var3) {
      if (!am(var1)) {
         var2.cdV = false;
         var2.cdY = null;
      } else if (var2.cdY != null) {
         var3.cancelNavigation();
         var1.setSprinting(false);
         Vector var4 = var1.getVelocity();
         double var5 = var4.getY();
         Vector var7 = var2.cdY.clone().multiply(0.12);
         this.a(var4, var7, 0.45);
         this.b(var4, 0.215);
         var4.setY(var5);
         var1.setVelocity(var4);
      }
   }

   public void c(Player var1, Player var2, nM var3, long var4, double var6, double var8) {
      if (am(var1)) {
         if (!var3.cdV) {
            long var10 = switch (var3.wM()) {
               case 0 -> this.cHA.yo();
               case 2 -> this.cHA.yq();
               default -> this.cHA.yp();
            };
            if (var4 - var3.cdQ > var10) {
               var3.cdP = !var3.cdP;
               var3.cdQ = var4;
            }

            Vector var12 = var2.getLocation().toVector().subtract(var1.getLocation().toVector());
            var12.setY(0);
            if (!(var12.lengthSquared() < 0.01)) {
               var12.normalize();
               Vector var13 = var3.cdP ? new Vector(-var12.getZ(), 0.0, var12.getX()) : new Vector(var12.getZ(), 0.0, -var12.getX());

               double var14 = switch (var3.wM()) {
                  case 0 -> this.cHA.yl();
                  case 2 -> this.cHA.yn();
                  default -> this.cHA.ym();
               };
               double var16 = var13.getX() * var14;
               double var18 = var13.getZ() * var14;
               double var20 = var6 - var8;

               double var22 = switch (var3.wM()) {
                  case 0 -> 0.08;
                  case 2 -> 0.14;
                  default -> 0.11;
               };
               if (var20 > 0.4) {
                  var16 += var12.getX() * var22;
                  var18 += var12.getZ() * var22;
               } else if (var20 < -0.2) {
                  var16 -= var12.getX() * (var22 * 0.6);
                  var18 -= var12.getZ() * (var22 * 0.6);
               }

               if (Math.random() < 0.15) {
                  double var24 = (Math.random() - 0.5) * 0.06;
                  var16 += var24;
                  var18 += var24;
               }

               Vector var26 = var1.getVelocity();
               var26.setX(var16);
               var26.setZ(var18);
               this.b(var26, 0.215);
               var1.setVelocity(var26);
            }
         }
      }
   }

   public void e(Player var1, Player var2, nM var3, long var4) {
      if (am(var1)) {
         long var6 = switch (var3.wM()) {
            case 0 -> this.cHA.yu();
            case 2 -> this.cHA.yw();
            default -> this.cHA.yv();
         };
         if (var4 - var3.cdQ > var6) {
            var3.cdP = !var3.cdP;
            var3.cdQ = var4;
         }

         Vector var8 = var2.getLocation().toVector().subtract(var1.getLocation().toVector());
         var8.setY(0);
         if (!(var8.lengthSquared() < 0.01)) {
            var8.normalize();
            Vector var9 = var3.cdP ? new Vector(-var8.getZ(), 0.0, var8.getX()) : new Vector(var8.getZ(), 0.0, -var8.getX());

            double var10 = switch (var3.wM()) {
               case 0 -> this.cHA.yr();
               case 2 -> this.cHA.yt();
               default -> this.cHA.ys();
            };

            double var12 = switch (var3.wM()) {
               case 0 -> this.cHA.yx();
               case 2 -> this.cHA.yz();
               default -> this.cHA.yy();
            };
            double var14 = var8.getX() * var12 + var9.getX() * var10;
            double var16 = var8.getZ() * var12 + var9.getZ() * var10;
            Vector var18 = var1.getVelocity();
            var18.setX(var14);
            var18.setZ(var16);
            this.b(var18, 0.215);
            var1.setVelocity(var18);
         }
      }
   }

   public void a(Player var1, Player var2, double var3, double var5) {
      Vector var7 = var2.getLocation().toVector().subtract(var1.getLocation().toVector());
      var7.setY(0);
      if (!(var7.lengthSquared() < 0.01)) {
         var7.normalize();
         Vector var8 = var1.getVelocity();
         double var9 = var8.getY();
         double var11 = var3 - var5;
         double var13 = ae(var11);
         if (var13 != 0.0) {
            Vector var15 = var7.multiply(var13);
            this.a(var8, var15, 0.72);
            this.b(var8, 0.215);
         } else {
            var8.setX(var8.getX() * 0.35);
            var8.setZ(var8.getZ() * 0.35);
         }

         var8.setY(var9);
         var1.setVelocity(var8);
      }
   }

   public void a(Player var1, Player var2, nM var3, double var4, double var6) {
      long var8 = System.currentTimeMillis();
      Location var10 = this.b(var1, var2, var3, var4, var8);
      if (var10 != null) {
         Vector var11 = var10.toVector().subtract(var1.getLocation().toVector());
         var11.setY(0.0);
         if (!(var11.lengthSquared() < 1.0E-6)) {
            if (this.a(var1.getLocation(), var11) && var8 >= var3.cft - 120L) {
               var3.cfs = !var3.cfs;
               var3.cft = var8 + 650L;
               var10 = this.b(var1, var2, var3, var4, var8);
               if (var10 == null) {
                  return;
               }

               var11 = var10.toVector().subtract(var1.getLocation().toVector());
               var11.setY(0.0);
               if (var11.lengthSquared() < 1.0E-6) {
                  return;
               }
            }

            Vector var12 = var11.normalize().multiply(var6);
            Vector var13 = var1.getVelocity();
            if (am(var1)) {
               this.a(var13, var12, 0.55);
               this.b(var13, 0.215);
            } else {
               this.b(var13, var12, 0.215);
            }

            var1.setVelocity(var13);
         }
      }
   }

   public void a(Player var1, Player var2, nM var3, uf var4, long var5, double var7, double var9) {
      var4.cancelNavigation();
      boolean var11 = am(var1);
      Vector var12 = var1.getLocation().toVector().subtract(var2.getLocation().toVector());
      var12.setY(0);
      if (var12.lengthSquared() < 0.01) {
         var12 = var2.getLocation().getDirection().multiply(-1);
         var12.setY(0);
      }

      var12.normalize();

      long var13 = switch (var3.wM()) {
         case 0 -> 340L;
         case 2 -> 220L;
         default -> 280L;
      };
      if (var5 - var3.cdQ > var13) {
         var3.cdP = !var3.cdP;
         var3.cdQ = var5;
      }

      Vector var15 = var3.cdP ? new Vector(-var12.getZ(), 0.0, var12.getX()) : new Vector(var12.getZ(), 0.0, -var12.getX());
      boolean var16 = var3.cdG;
      double var17 = E(var16);
      double var19 = var7 >= var9 ? 0.03 : 0.055;
      if (var16) {
         var19 *= 0.4;
      }

      Vector var21 = var12.clone().multiply(var17).add(var15.clone().multiply(var19));
      if (this.a(var1.getLocation(), var21)) {
         var3.cdP = !var3.cdP;
         var15 = var3.cdP ? new Vector(-var12.getZ(), 0.0, var12.getX()) : new Vector(var12.getZ(), 0.0, -var12.getX());
         var21 = var12.clone().multiply(var17 * 0.9).add(var15.clone().multiply(var19 * 0.5));
      }

      Vector var22 = var1.getVelocity();
      if (var11 && this.b(var1.getLocation(), var21) && var5 - var3.cfo >= 350L) {
         var22.setY(0.42);
         var1.setGravity(true);
         var3.cfo = var5;
      }

      if (var11) {
         this.a(var22, var21, 0.68);
         this.b(var22, var16 ? 0.12 : 0.215);
      } else {
         long var23 = var3.cee ? var5 - var3.cef : Long.MAX_VALUE;
         if (var23 >= 0L && var23 < 300L) {
            return;
         }

         this.b(var22, var21, var16 ? 0.12 : 0.215);
      }

      var1.setVelocity(var22);
   }

   public void o(Player var1, Player var2) {
      if (var1 != null && var2 != null && var1.getWorld().equals(var2.getWorld())) {
         Vector var3 = var1.getLocation().toVector().subtract(var2.getLocation().toVector()).setY(0.0);
         if (var3.lengthSquared() < 1.0E-6) {
            var3 = var1.getLocation().getDirection().multiply(-1.0).setY(0.0);
         }

         if (!(var3.lengthSquared() < 1.0E-6)) {
            double var4 = Gz();
            Vector var6 = var3.normalize().multiply(var4);
            Vector var7 = var1.getVelocity();
            double var8 = var7.getY();
            if (this.a(var1.getLocation(), var6)) {
               var7.setX(var7.getX() * 0.25);
               var7.setZ(var7.getZ() * 0.25);
            } else if (am(var1)) {
               this.a(var7, var6, 0.72);
               this.b(var7, var4);
            } else {
               this.b(var7, var6, var4);
            }

            var7.setY(var8);
            var1.setSprinting(false);
            var1.setVelocity(var7);
         }
      }
   }

   static double ae(double var0) {
      if (var0 > 0.2) {
         return 0.215;
      } else {
         return var0 < -0.2 ? -0.19 : 0.0;
      }
   }

   static double E(boolean var0) {
      return 0.215 * (var0 ? 0.4 : 1.0);
   }

   static double Gz() {
      return 0.038000000000000006;
   }

   public void g0(Player var1) {
      Vector var2 = var1.getVelocity();
      this.b(var2, 0.215);
      var2.setY(0.42);
      var1.setGravity(true);
      var1.setVelocity(var2);
   }

   public void a(Player var1, Player var2, double var3, long var5) {
      if (var1 != null && var2 != null && var5 >= 75L) {
         Vector var7 = var2.getLocation().toVector().subtract(var1.getLocation().toVector()).setY(0.0);
         if (!(var7.lengthSquared() < 1.0E-6)) {
            double var8 = Math.max(0.7, Math.min(1.35, var3));
            Vector var10 = var7.normalize().multiply(0.215 * var8);
            Vector var11 = var1.getVelocity();
            double var12 = var11.getY();
            if (am(var1)) {
               this.a(var11, var10, 0.28);
               this.b(var11, 0.215 * var8);
            } else {
               this.b(var11, var10, 0.215 * var8);
            }

            var11.setY(var12);
            var1.setVelocity(var11);
         }
      }
   }

   private Location b(Player var1, Player var2, nM var3, double var4, long var6) {
      if (var1 != null && var2 != null && var3 != null) {
         Location var8 = var1.getLocation();
         Location var9 = var2.getLocation();
         if (var6 >= var3.cft) {
            var3.cfs = var3.cdP;
            var3.cft = var6 + 650L;
         } else {
            var3.cft = Math.max(var3.cft, var6 + 220L);
         }

         Vector var10 = var8.toVector().subtract(var9.toVector()).setY(0.0);
         double var11 = Math.sqrt(var10.getX() * var10.getX() + var10.getZ() * var10.getZ());
         if (var11 < 1.0E-4) {
            var10 = this.a(var8, var9, var3);
         } else {
            var10.normalize();
         }

         Vector var13 = var3.cfs ? new Vector(-var10.getZ(), 0.0, var10.getX()) : new Vector(var10.getZ(), 0.0, -var10.getX());
         double var14 = Math.max(var4, 1.0);
         if (var11 < var14 * 0.7) {
            var14 += 0.18;
         }

         double var16 = var11 < var14 ? 0.65 : 0.45;
         return var9.clone().add(var10.clone().multiply(var14)).add(var13.multiply(var16));
      } else {
         return null;
      }
   }

   private void b(Vector var1, double var2) {
      double var4 = Math.sqrt(var1.getX() * var1.getX() + var1.getZ() * var1.getZ());
      if (!(var4 <= var2) && !(var4 < 1.0E-6)) {
         double var6 = var2 / var4;
         var1.setX(var1.getX() * var6);
         var1.setZ(var1.getZ() * var6);
      }
   }

   private void a(Vector var1, Vector var2, double var3) {
      double var5 = Math.max(0.0, Math.min(1.0, var3));
      double var7 = 1.0 - var5;
      var1.setX(var1.getX() * var7 + var2.getX() * var5);
      var1.setZ(var1.getZ() * var7 + var2.getZ() * var5);
   }

   private void b(Vector var1, Vector var2, double var3) {
      double var5 = Math.sqrt(var1.getX() * var1.getX() + var1.getZ() * var1.getZ());
      var1.setX(var1.getX() * 0.91 + var2.getX() * 0.08);
      var1.setZ(var1.getZ() * 0.91 + var2.getZ() * 0.08);
      double var7 = var5 * 0.91 + 0.02;
      this.b(var1, Math.max(var3, var7));
   }

   private boolean a(Location var1, Vector var2) {
      Vector var3 = var2.clone().setY(0.0);
      if (var3.lengthSquared() < 1.0E-6) {
         return false;
      } else {
         var3.normalize().multiply(0.55);
         Location var4 = var1.clone().add(var3);
         Block var5 = var4.getBlock();
         Block var6 = var4.clone().add(0.0, 1.0, 0.0).getBlock();
         return var5.getType().isSolid() || var6.getType().isSolid();
      }
   }

   private boolean b(Location var1, Vector var2) {
      Vector var3 = var2.clone().setY(0.0);
      if (var3.lengthSquared() < 1.0E-6) {
         return false;
      } else {
         var3.normalize().multiply(0.6);
         Location var4 = var1.clone().add(var3);
         Block var5 = var4.getBlock();
         Block var6 = var4.clone().add(0.0, 1.0, 0.0).getBlock();
         Block var7 = var4.clone().add(0.0, 2.0, 0.0).getBlock();
         return var5.getType().isSolid() && !var6.getType().isSolid() && !var7.getType().isSolid();
      }
   }

   private Vector p(Player var1, Player var2) {
      Vector var3 = var1.getVelocity().clone().setY(0.0);
      if (var3.lengthSquared() > 0.0036) {
         return var3.normalize();
      } else {
         if (nM.al(var2) && var1.getWorld().equals(var2.getWorld())) {
            Location var4 = var1.getLocation();
            Location var5 = var2.getLocation();
            double var6 = this.h(var4, var5);
            double var8 = var5.getY() - var4.getY();
            if (!(var6 > 0.35) || var8 > 0.9 && var6 < 1.2) {
               return null;
            }

            Vector var10 = var5.toVector().subtract(var4.toVector()).setY(0.0);
            if (var10.lengthSquared() > 0.01) {
               return var10.normalize();
            }
         }

         Vector var11 = var1.getLocation().getDirection().setY(0.0);
         return var11.lengthSquared() > 0.01 ? var11.normalize() : null;
      }
   }

   private boolean c(Location var1, Vector var2) {
      if (var1 != null && var2 != null && !(var2.lengthSquared() < 1.0E-6)) {
         Vector var3 = var2.clone().setY(0.0).normalize().multiply(0.55);
         Location var4 = var1.clone().add(var3);
         Block var5 = var4.getBlock();
         Block var6 = var4.clone().add(0.0, 1.0, 0.0).getBlock();
         Block var7 = var4.clone().add(0.0, 2.0, 0.0).getBlock();
         if (var5.getType().isSolid() && !var6.getType().isSolid() && !var7.getType().isSolid()) {
            Block var8 = var4.clone().add(0.0, 0.9, 0.0).getBlock();
            return var8.getType().isSolid();
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private Vector a(Location var1, Location var2, nM var3) {
      Vector var4 = var2.getDirection().clone().setY(0.0);
      if (var4.lengthSquared() < 1.0E-4) {
         var4 = var1.getDirection().clone().setY(0.0);
      }

      if (var4.lengthSquared() < 1.0E-4) {
         var4 = new Vector(1.0, 0.0, 0.0);
      }

      var4.normalize();
      return var3.cfs ? new Vector(-var4.getZ(), 0.0, var4.getX()) : new Vector(var4.getZ(), 0.0, -var4.getX());
   }

   private double h(Location var1, Location var2) {
      double var3 = var1.getX() - var2.getX();
      double var5 = var1.getZ() - var2.getZ();
      return Math.sqrt(var3 * var3 + var5 * var5);
   }
}
