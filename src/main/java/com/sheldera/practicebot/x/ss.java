package com.sheldera.practicebot.x;

import java.util.Objects;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.EnderCrystal;
import org.bukkit.entity.EnderPearl;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.util.BoundingBox;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.Vector;

public final class ss {
   private static final double cWR = 4.5;
   private static final long cWS = 8000L;
   private static final long cWT = 100L;
   private static final long cWU = 90L;
   private final rl cWV;

   public ss(rl var1) {
      this.cWV = var1;
   }

   public boolean a(sR var1, qQ var2, long var3) {
      if (var1 != null && var2 != null && this.cWV.Ik().f(var2)) {
         this.k(var1, var3);
         return !var1.ddu && !var1.ddR && var3 >= var1.ddy;
      } else {
         return false;
      }
   }

   public void a(sR var1, long var2, long var4) {
      if (var1 != null) {
         long var6 = var2 + Math.max(0L, var4);
         var1.ddP = Math.max(var1.ddP, var6);
      }
   }

   public void j(sR var1, long var2) {
      if (var1 != null) {
         this.cWV.p(var1);
         var1.ddJ = true;
         var1.ddK = var2;
         this.a(var1, var2, 100L);
      }
   }

   public void j(sR var1) {
      if (var1 != null) {
         var1.ddJ = false;
         var1.ddK = 0L;
      }
   }

   public void b(sR var1, qQ var2, long var3) {
      this.cWV.p(var1);
      var1.ddy = var3 + sp.r(var2);
      var1.ddu = true;
      var1.ddv = var3;
      var1.cZL = var3;
      this.j(var1);
      var1.ddQ = var3 + 90L;
      this.a(var1, var3, 90L);
      var1.ddR = true;
      var1.ddU = null;
   }

   public void a(sR var1, qQ var2, long var3, EnderPearl var5) {
      this.b(var1, var2, var3);
      var1.ddU = var5 != null ? var5.getUniqueId() : null;
      if ((var5 == null ? null : var5.getShooter()) instanceof Player var7) {
         var7.setCooldown(Material.ENDER_PEARL, Math.max(var7.getCooldown(Material.ENDER_PEARL), 20));
      }
   }

   public void k(sR var1) {
      if (var1 != null) {
         var1.ddu = false;
         var1.ddR = false;
         var1.ddU = null;
         var1.ddv = 0L;
      }
   }

   public void k(sR var1, long var2) {
      if (var1.ddu || var1.ddR) {
         if (var1.ddU != null) {
            Entity var4 = Bukkit.getEntity(var1.ddU);
            if (var4 == null) {
               this.k(var1);
               return;
            }

            if (Bukkit.isOwnedByCurrentRegion(var4) && (var4.isDead() || !var4.isValid())) {
               this.k(var1);
               return;
            }
         } else if (var1.ddv <= 0L || var2 - var1.ddv > 250L) {
            this.k(var1);
            return;
         }

         if (var2 - var1.ddv > 8000L) {
            this.k(var1);
         }
      }
   }

   public boolean l(sR var1, long var2) {
      if (var1 == null) {
         return false;
      } else {
         this.k(var1, var2);
         if (var1.ddJ) {
            if (var1.ddK > 0L && var2 - var1.ddK <= 100L) {
               return true;
            }

            this.j(var1);
         }

         return var2 < var1.ddP || var2 < var1.ddQ;
      }
   }

   public boolean a(sR var1, qQ var2, long var3, boolean var5) {
      return !this.cWV.Ik().f(var2) ? true : !this.a(var1, var2, var3);
   }

   public boolean c(sR var1, qQ var2, long var3) {
      return this.a(var1, var2, var3, false);
   }

   public boolean m(sR var1, long var2) {
      if (var1 == null) {
         return false;
      } else {
         this.k(var1, var2);
         return var1.ddu || var1.ddR;
      }
   }

   public boolean n(sR var1, long var2) {
      return this.l(var1, var2);
   }

   public EnderCrystal U(Player var1) {
      return this.a(var1, null);
   }

   public EnderCrystal a(Player var1, qQ var2) {
      EnderCrystal var3 = null;
      double var4 = Double.MAX_VALUE;
      if (!Bukkit.isOwnedByCurrentRegion(var1.getLocation(), 1)) {
         return null;
      } else {
         for (Entity var7 : var1.getNearbyEntities(6.0, 6.0, 6.0)) {
            if (var7 instanceof EnderCrystal var8 && Bukkit.isOwnedByCurrentRegion(var7) && !var8.isDead()) {
               Location var9 = var8.getLocation();
               double var10 = var1.getEyeLocation().distance(var9);
               if (var10 <= 4.5
                  && var10 < var4
                  && (var2 == null || this.cWV.Im().a(var1, var9, var2))
                  && this.j(var1, var9)
                  && this.cWV.Im().n(var1.getEyeLocation(), var9)) {
                  var4 = var10;
                  var3 = var8;
               }
            }
         }

         return var3;
      }
   }

   private boolean j(Player var1, Location var2) {
      if (var1 != null && var2 != null) {
         double var3 = this.cWV.h(var1.getLocation(), var2);
         double var5 = var2.getY() - var1.getLocation().getY();
         if (var3 < 1.25 && var5 > -0.75 && var5 < 2.05) {
            return false;
         } else {
            double var7 = this.c(var1, var2, this.cWV.In().c(var2, var1));
            return this.cWV.a(var1, var7, 0.0).Jh();
         }
      } else {
         return false;
      }
   }

   private double c(Player var1, Location var2, double var3) {
      Location var5 = var1.getLocation();
      double var6 = Math.max(0.0, var3) * 1.35 + (var3 > 0.0 ? 0.5 : 0.0);
      double var8 = this.cWV.h(var5, var2);
      double var10 = var2.getY() - var5.getY();
      if (var10 > -0.75 && var10 < 2.5) {
         if (var8 < 1.75) {
            var6 = Math.max(var6, 12.0);
         } else if (var8 < 2.5) {
            var6 = Math.max(var6, 8.0);
         } else if (var8 < 3.25) {
            var6 = Math.max(var6, 5.0);
         }
      }

      return var6;
   }

   public int V(Player var1) {
      int var2 = 0;
      if (!Bukkit.isOwnedByCurrentRegion(var1.getLocation(), 1)) {
         return var2;
      } else {
         for (Entity var4 : var1.getNearbyEntities(6.0, 6.0, 6.0)) {
            if (var4 instanceof EnderCrystal var5 && Bukkit.isOwnedByCurrentRegion(var4) && !var5.isDead()) {
               Location var6 = var5.getLocation();
               double var7 = var1.getEyeLocation().distance(var6);
               if (var7 <= 4.5 && this.cWV.Im().n(var1.getEyeLocation(), var6)) {
                  var2++;
               }
            }
         }

         return var2;
      }
   }

   public int a(Player var1, long var2, int var4) {
      return this.a(var1, null, var2, var4);
   }

   public int a(Player var1, qQ var2, long var3, int var5) {
      if (var1 != null && var5 > 0) {
         int var6 = 0;
         EnderCrystal var7 = null;

         for (int var8 = 0; var8 < var5; var8++) {
            EnderCrystal var9 = this.a(var1, var2);
            if (var9 == null
               || !var9.isValid()
               || var9.isDead()
               || var7 != null && var7.getUniqueId().equals(var9.getUniqueId()) && var6 > 0
               || !this.cWV.Ip().a(var1, Material.END_CRYSTAL)) {
               break;
            }

            sR var10 = this.cWV.Ii().ar(var1.getUniqueId());
            this.cWV.a(null, var1, var9, var10);
            var1.attack(var9);
            var1.swingMainHand();
            var7 = var9;
            var6++;
         }

         return var6;
      } else {
         return 0;
      }
   }

   public boolean a(ud var1, Player var2, Player var3, qQ var4, sR var5, Location var6, Vector var7) {
      long var8 = System.currentTimeMillis();
      if (var2 != null && var5 != null && var4 != null && var6 != null && var2.isValid() && !var2.isDead() && this.a(var5, var4, var8)) {
         if (var3 == null || var3.isValid() && !var3.isDead() && var2.getWorld().equals(var3.getWorld())) {
            if (this.cWV.t(var2, var3, var4, var5, var8)) {
               this.ae(var5);
               return false;
            } else {
               sc var10 = var5 != null && var5.daM != null && var3 != null && var3.getUniqueId().equals(var5.daO)
                  ? var5.daM
                  : this.cWV.k(var2, var3, var4, var5, var8);
               if (var10.Kv()) {
                  this.ae(var5);
                  return false;
               } else if (var7 != null && this.cWV.Io().p(var7)) {
                  UUID var11 = var3 == null ? null : var3.getUniqueId();
                  if (this.a(var5, var6, var11, var8)) {
                     var6 = var5.ddL.clone();
                     var7 = var5.ddM.clone();
                  } else {
                     var5.ddL = var6.clone();
                     var5.ddM = var7.clone();
                     var5.ddN = var11;
                     var5.ddO = var8 + 850L;
                  }

                  boolean var12 = var3 != null && !var3.isOnGround() && this.cWV.v1(var3) > 1.5;
                  boolean var13 = var12 ? this.cWV.a(var2.getEyeLocation(), var7, var3) : this.cWV.b(var2.getEyeLocation(), var7, var6);
                  if (!var13) {
                     this.ae(var5);
                     return false;
                  } else {
                     EnderCrystal var14 = this.a(var2, var7, var4);
                     if (var14 != null) {
                        this.j(var5, var8);
                        this.cWV.a(var1, var2, var14, var5);
                        long var19 = this.cWV.b(var4, var3 != null && this.cWV.y1(var3));
                        if (var8 - var5.cZv >= var19 && this.cWV.Ip().a(var2, Material.NETHERITE_SWORD, Material.DIAMOND_SWORD, Material.END_CRYSTAL)) {
                           var2.attack(var14);
                           var2.swingMainHand();
                           var5.cZv = var8;
                           this.cWV.d(var4, var5);
                        }

                        return true;
                     } else if (!this.cWV.Ip().a(var2, Material.ENDER_PEARL)) {
                        this.ae(var5);
                        return false;
                     } else {
                        sr var15 = sp.s(var4);
                        boolean var16 = this.cWV.a(var1, var2, var7, var5, var15.Lb(), var15.Lc(), var15.Ld());
                        if (!var16) {
                           this.j(var5, var8);
                           return true;
                        } else {
                           this.j(var5);
                           float[] var17 = this.cWV.Ij().ao(var2.getUniqueId());
                           if (var17 != null) {
                              var17[0] = var2.getLocation().getYaw();
                              var17[1] = var2.getLocation().getPitch();
                           }

                           EnderPearl var18 = var2.launchProjectile(EnderPearl.class, var7);
                           if (var18 != null && var18.isValid()) {
                              var2.swingMainHand();
                              this.a(var5, var4, var8, var18);
                              this.af(var5);
                              this.cWV.a(var1, var2, var3, var5);
                              return true;
                           } else {
                              this.ae(var5);
                              return false;
                           }
                        }
                     }
                  }
               } else {
                  this.ae(var5);
                  return false;
               }
            }
         } else {
            this.ae(var5);
            return false;
         }
      } else {
         this.ae(var5);
         return false;
      }
   }

   private boolean a(sR var1, Location var2, UUID var3, long var4) {
      return var1.ddL != null
         && var1.ddM != null
         && var4 <= var1.ddO
         && Objects.equals(var1.ddN, var3)
         && var1.ddL.getWorld() != null
         && var2.getWorld() != null
         && var1.ddL.getWorld().equals(var2.getWorld())
         && var1.ddL.distanceSquared(var2) <= 36.0;
   }

   private void ae(sR var1) {
      this.j(var1);
      this.af(var1);
   }

   private void af(sR var1) {
      if (var1 != null) {
         var1.ddL = null;
         var1.ddM = null;
         var1.ddN = null;
         var1.ddO = 0L;
      }
   }

   private EnderCrystal a(Player var1, Vector var2, qQ var3) {
      if (var1 != null && var2 != null && !(var2.lengthSquared() < 1.0E-8) && Bukkit.isOwnedByCurrentRegion(var1.getLocation(), 1)) {
         Location var4 = var1.getEyeLocation();
         Vector var5 = var2.clone().normalize();
         EnderCrystal var6 = null;
         double var7 = Double.MAX_VALUE;

         for (Entity var10 : var1.getNearbyEntities(5.0, 5.0, 5.0)) {
            if (var10 instanceof EnderCrystal var11 && !var11.isDead() && var11.isValid() && Bukkit.isOwnedByCurrentRegion(var11)) {
               Location var12 = var11.getLocation();
               if ((var3 == null || this.cWV.Im().a(var1, var12, var3)) && this.cWV.Im().n(var4, var12) && this.j(var1, var12)) {
                  BoundingBox var13 = var11.getBoundingBox().clone().expand(0.18);
                  RayTraceResult var14 = var13.rayTrace(var4.toVector(), var5, 4.5);
                  if (var14 != null && var14.getHitPosition() != null) {
                     double var15 = Math.sqrt(var4.toVector().distanceSquared(var14.getHitPosition()));
                     if (var15 < var7) {
                        var7 = var15;
                        var6 = var11;
                     }
                  }
               }
            }
         }

         return var6;
      } else {
         return null;
      }
   }

   public void c(Player var1, sR var2, long var3) {
      this.k(var2, var3);
   }

   public void v0(Player var1) {
      if (var1 != null && var1.isValid() && !var1.isDead()) {
         if (!this.cWV.u1(var1)) {
            if (qi.h0(var1)) {
               if (!this.cWV.Ip().a(var1, Material.NETHERITE_SWORD)) {
                  this.cWV.Ip().a(var1, Material.DIAMOND_SWORD);
               }
            } else {
               sR var2 = this.cWV.Ii().ar(var1.getUniqueId());
               if (!this.ab(var2, System.currentTimeMillis())) {
                  if (!this.cWV.Ip().a(var1, Material.TOTEM_OF_UNDYING)) {
                     this.cWV.Ip().a(var1, Material.END_CRYSTAL);
                  }
               }
            }
         }
      }
   }

   public void x1(Player var1) {
      this.cWV.Ia().BD().b(var1, () -> {
         if (var1 != null && var1.isValid() && !var1.isDead()) {
            this.v0(var1);
         }
      }, 1L);
   }

   public void i(Player var1, sR var2, long var3) {
      if (var1 != null && var2 != null && var1.isValid() && !var1.isDead()) {
         if (!this.ab(var2, var3)) {
            this.v0(var1);
         }
      }
   }

   private boolean ab(sR var1, long var2) {
      return var1 != null
         && (
            var1.dao
               || var1.daB
               || var1.daJ
               || var1.dbC
               || var1.dbB != null
               || var1.dbs
               || var1.daC
               || var1.daG
               || this.cWV.r(var1, var2)
               || var1.ddJ
               || this.l(var1, var2)
               || var1.dbS
               || var1.dbT
         );
   }

   public boolean a(ud var1, Player var2, Location var3, sR var4, long var5) {
      Location var7 = var2.getEyeLocation();
      Vector var8 = var3.toVector().subtract(var7.toVector());
      double var9 = var8.length();
      if (var9 < 1.0) {
         return false;
      } else {
         var8.normalize();
         if (!Bukkit.isOwnedByCurrentRegion(var2.getLocation(), 1)) {
            return false;
         } else {
            for (Entity var12 : var2.getNearbyEntities(8.0, 8.0, 8.0)) {
               if (var12 instanceof EnderCrystal var13 && Bukkit.isOwnedByCurrentRegion(var12) && !var13.isDead()) {
                  Location var14 = var13.getLocation();
                  Vector var15 = var14.toVector().subtract(var7.toVector());
                  double var16 = var15.normalize().dot(var8);
                  if (var16 > 0.7) {
                     double var18 = var7.distance(var14);
                     if (var18 < var9 + 2.0 && var18 <= 4.5 && this.cWV.Im().n(var7, var14) && this.j(var2, var14)) {
                        this.j(var4, var5);
                        this.cWV.a(var1, var2, var13, var4);
                        if (!this.cWV.Ip().a(var2, Material.END_CRYSTAL)) {
                           this.j(var4);
                           return false;
                        }

                        this.cWV.Ia().BD().b(var2, () -> {
                           if (Bukkit.isOwnedByCurrentRegion(var13) && var13.isValid() && !var13.isDead()) {
                              if (!this.j(var2, var13.getLocation()) || !this.cWV.Ip().a(var2, Material.END_CRYSTAL)) {
                                 this.j(var4);
                                 return;
                              }

                              this.cWV.a(var1, var2, var13, var4);
                              var2.attack(var13);
                              var2.swingMainHand();
                           }

                           var4.cZv = System.currentTimeMillis();
                           this.cWV.d(null, var4);
                        }, 1L);
                        return true;
                     }
                  }
               }
            }

            return false;
         }
      }
   }
}
