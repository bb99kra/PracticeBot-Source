package com.sheldera.practicebot.x;

import java.util.Locale;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.EnderCrystal;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Pose;
import org.bukkit.util.BoundingBox;
import org.bukkit.util.Vector;

public final class qX {
   private static final double cMd = 12.0;
   private static final double cMe = 0.9;
   private static final double cMf = 4.1;
   private static final double cMg = 4.65;
   private static final double cMh = 3.15;
   private static final double cMi = 3.7;
   private static final double cMj = 1.05;
   private static final double cMk = 4.75;
   private static final double cMl = 3.7;
   private static final double cMm = 4.35;
   private static final double cMn = 1.15;
   private static final double cMo = 4.75;
   private static final float cMp = 55.0F;
   private static final float cMq = 75.0F;
   private static final int cMr = 10;
   private static final long cMs = 420L;
   private static final long cMt = 650L;
   private static final long cMu = 1400L;
   private static final long cMv = 260L;
   private static final long cMw = 0L;
   private static final int cMx = 0;
   private static final long cMy = 340L;
   private static final long cMz = 340L;
   private final rl cMA;
   private final sT cMB;
   private final sQ cMC;

   public qX(rl var1, sT var2, sQ var3) {
      this.cMA = var1;
      this.cMB = var2;
      this.cMC = var3;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public Location p1(Player var1) {
      if (var1 == null) {
         return null;
      } else if (qd.f1(var1)) {
         return qd.f0(var1);
      } else {
         Location var2 = var1.getLocation();
         if (var2 == null) {
            return null;
         } else {
            Pose var5 = var1.getPose();

            return var2.clone().add(0.0, switch (qY.cMD[var5.ordinal()]) {
               case 1 -> 1.27;
               case 2 -> 0.2;
               default -> 1.62;
            }, 0.0);
         }
      }
   }

   public void a(ud var1, Player var2, Player var3, qQ var4) {
      if (var1 != null && var2 != null) {
         sR var5 = this.cMB.ar(var2.getUniqueId());
         long var6 = System.currentTimeMillis();
         if (!this.c(var2, var5)) {
            if (f(var5, var6)) {
               this.g(var5);
            } else if (!this.b(var2, var5, var6)) {
               Player var8 = this.a(var5, var3);
               if (var5 != null && var8 != null && this.cMA.m(var2, var8, var4, var5, var6)) {
                  if (var5.dbS && var5.dbN != null) {
                     this.b(var1, var2, var5.dbN, var5);
                     return;
                  }

                  UUID var9 = var5.dbB;
                  if (var9 != null) {
                     Entity var10 = Bukkit.getEntity(var9);
                     if (var10 instanceof EnderCrystal var11 && Bukkit.isOwnedByCurrentRegion(var10) && var11.isValid() && !var11.isDead()) {
                        if (!this.a(var2, var8, var11, var5, var6)) {
                           this.d(var1, var2, this.a(var11), var5);
                           return;
                        }

                        this.cMA.o(var5);
                     } else {
                        this.cMA.o(var5);
                     }
                  }

                  Location var13 = this.c(var5, var6) ? this.d(var2, var8, var5, var6) : null;
                  if (var13 != null) {
                     this.d(var1, var2, var13, var5);
                     return;
                  }

                  this.e(var5);
               }

               if (var5 != null && var8 != null && this.s(var2, var8) && this.b(var2, var8, var5)) {
                  this.an(var1);
                  this.a(var1, var2, this.p1(var8), var5, true);
               } else if (!this.s(var2, var8)) {
                  float[] var12 = this.cMC.ao(var2.getUniqueId());
                  if (var12 != null) {
                     var12[0] = var2.getLocation().getYaw();
                     var12[1] = var2.getLocation().getPitch();
                  }
               } else {
                  this.an(var1);
                  if (var5 == null) {
                     this.c(var2, this.p1(var8));
                  } else {
                     this.a(var1, var2, this.p1(var8), var5, true);
                  }
               }
            }
         }
      }
   }

   public void b(ud var1, Player var2, Player var3, qQ var4) {
      if (var1 != null && var2 != null) {
         sR var5 = this.cMB.ar(var2.getUniqueId());
         long var6 = System.currentTimeMillis();
         if (!this.c(var2, var5)) {
            if (f(var5, var6)) {
               this.g(var5);
            } else if (!this.b(var2, var5, var6)) {
               Player var8 = this.a(var5, var3);
               if (var5 == null || !this.cMA.IG() || var6 - var5.cZO >= 140L) {
                  if (var5 != null) {
                     var5.cZO = var6;
                     if (var5.dbS && var5.dbN != null) {
                        this.b(var1, var2, var5.dbN, var5);
                        return;
                     }

                     UUID var9 = var5.dbB;
                     if (var9 != null) {
                        Entity var10 = Bukkit.getEntity(var9);
                        if (var10 instanceof EnderCrystal var11 && Bukkit.isOwnedByCurrentRegion(var10) && var11.isValid() && !var11.isDead()) {
                           this.d(var1, var2, this.a(var11), var5);
                           return;
                        }

                        this.cMA.o(var5);
                     }

                     if (this.b(var5, var6)) {
                        this.d(var1, var2, var5.dbf, var5);
                        return;
                     }
                  }

                  if (this.s(var2, var8)) {
                     this.an(var1);
                     if (var5 == null) {
                        this.c(var2, this.p1(var8));
                     } else {
                        this.a(var1, var2, this.p1(var8), var5, true);
                     }
                  }
               }
            }
         }
      }
   }

   public void a(ud var1, Player var2, Player var3, sR var4, long var5) {
      if (var2 != null && var4 != null) {
         if (!this.c(var2, var4) && !this.b(var2, var4, var5)) {
            if (!var4.dbS && !var4.dbT && !var4.daJ && !var4.dbC && var4.dbB == null && !var4.ddJ && !var4.dbs && !var4.daC && !var4.daG) {
               this.e(var4);
               if (var1 != null && (!this.cMA.IG() || var5 - var4.dcP > 250L)) {
                  this.an(var1);
                  var4.dcP = var5;
               }

               this.a(var2, var4, var5, 0.16F);
            }
         }
      }
   }

   public void b(ud var1, Player var2, Player var3, sR var4, long var5) {
      if (var2 != null && var4 != null) {
         if (!this.c(var2, var4) && !this.b(var2, var4, var5)) {
            boolean var7 = this.a(var2, var3, var4);
            if (!var4.dbS && !var4.dbT && !var4.daJ && !var4.dbC && !var4.ddJ && !var4.dbs && !var7) {
               this.e(var4);
               if (var1 != null) {
                  this.an(var1);
               }

               this.a(var2, var4, var5, 0.08F);
            }
         }
      }
   }

   public void a(Player var1, Player var2, sR var3, long var4) {
      if (var1 != null && var3 != null) {
         UUID var6 = this.s(var1, var2) ? var2.getUniqueId() : null;
         boolean var7 = var3.dak != null && !var3.dak.equals(var6);
         if (var7) {
            this.a(var1, var3);
         }

         var3.dak = var6;
         if (a(var3, var4)) {
            if (var6 == null) {
               this.g(var3);
            } else if (!var6.equals(var3.cZQ)) {
               var3.cZQ = var6;
               var3.cZR = Integer.MIN_VALUE;
            }
         }

         if (var3.dbB != null && this.c(var3) == null) {
            this.cMA.o(var3);
         }

         boolean var8 = this.a(var1, var3, var4);
         if (var3.ddw != null && !var8) {
            this.cMA.n(var3);
         }

         if (var3.dbb != null && (!this.b(var3.dbd, var6) || !this.s(this.cMA.ak(var3.dbb)))) {
            this.a(var3);
         }

         if (var3.dbN != null && (!var3.dbS && !var3.dbT || !this.l(var3.dbN, var1.getLocation()))) {
            var3.dbN = null;
         }

         Location var9 = this.e(var3, var4);
         Location var10 = this.c(var3);
         boolean var11 = var3.dbN != null && (var3.dbS || var3.dbT) && this.k(var3.dbN, var3.dbf);
         boolean var12 = var8 && (var3.daB || var3.daJ || var3.dbC || this.d(var3, var4)) && this.j(var3.dbf, var3.ddw);
         boolean var13 = var3.daB && var4 <= var3.dbg && this.aj(var3.dbf);
         if (var3.dbf != null && var9 == null && var10 == null && !var11 && !var12 && !var13) {
            var3.dbf = null;
            var3.dbg = 0L;
            if (!var3.dbS && !var3.dbC) {
               var3.daB = false;
            }
         }
      }
   }

   private void a(Player var1, sR var2) {
      this.cMA.o(var2);
      this.cMA.n(var2);
      this.cMA.r(var2);
      this.cMA.m(var2);
      this.cMA.j(var2);
      if (var2.dbS || var2.dbT) {
         this.cMA.e(var1, var2);
      }

      var2.dbN = null;
      var2.dbS = false;
      var2.dbT = false;
      this.a(var2);
      this.e(var2);
      this.g(var2);
      var2.cZU = null;
      var2.cZV = 0L;
      var2.cZX = 0L;
      this.cMC.ap(var1.getUniqueId());
   }

   private boolean a(Player var1, sR var2, long var3) {
      return var1 != null && var2 != null && var2.ddw != null && var3 - var2.ddx <= 1540L && this.l(var1.getLocation(), var2.ddw)
         ? this.s(this.cMA.ak(var2.ddw))
         : false;
   }

   private boolean s(Block var1) {
      if (var1 == null) {
         return false;
      } else {
         Material var2 = var1.getType();
         return var2 == Material.OBSIDIAN || var2 == Material.BEDROCK;
      }
   }

   private boolean aj(Location var1) {
      if (var1 != null && var1.getWorld() != null) {
         Block var2 = this.cMA.ak(var1);
         Block var3 = this.cMA.a(var2, BlockFace.DOWN);
         Material var4 = var2.getType();
         Material var5 = var3.getType();
         return var4 == Material.OBSIDIAN
            || var4 == Material.BEDROCK
            || var4 == Material.RESPAWN_ANCHOR
            || var5 == Material.OBSIDIAN
            || var5 == Material.BEDROCK
            || var5 == Material.RESPAWN_ANCHOR;
      } else {
         return false;
      }
   }

   private boolean j(Location var1, Location var2) {
      return !this.l(var1, var2)
         ? false
         : var1.getBlockX() == var2.getBlockX() && var1.getBlockZ() == var2.getBlockZ() && Math.abs(var1.getY() - var2.getY()) <= 2.25;
   }

   private boolean k(Location var1, Location var2) {
      return this.l(var1, var2) && var1.distanceSquared(var2) <= 1.25;
   }

   private boolean b(UUID var1, UUID var2) {
      return var1 != null && var1.equals(var2);
   }

   private void a(sR var1) {
      var1.dbb = null;
      var1.dbc = 0L;
      var1.dbd = null;
      var1.dbe = null;
   }

   private boolean a(Player var1, Player var2, sR var3) {
      if (var3 != null && (var3.daC || var3.daG)) {
         if (!this.s(var1, var2)) {
            return false;
         } else {
            double var4 = 22.5625;
            if (var1.getLocation().distanceSquared(var2.getLocation()) <= var4) {
               return true;
            } else {
               boolean var6 = !this.cMA.C(var1) && var1.getVelocity().getY() < -0.1;
               return var6 && this.h(var1.getLocation(), var2.getLocation()) <= 4.75;
            }
         }
      } else {
         return false;
      }
   }

   public void a(ud var1, Player var2, Location var3, sR var4) {
      this.a(var1, var2, var3, var4, false);
   }

   public void a(ud var1, Player var2, Location var3, sR var4, boolean var5) {
      if (var3 != null && var2 != null && var1 != null) {
         long var6 = System.currentTimeMillis();
         if (!this.c(var2, var4)) {
            Player var8 = var4 == null ? null : this.a(var4, null);
            if (var8 != null && this.d(var8, var3) && f(var4, var6)) {
               this.g(var4);
               this.c(var2, var4);
            } else if (!this.b(var2, var4, var6)) {
               float var9 = var2.getLocation().getYaw();
               float var10 = var2.getLocation().getPitch();
               Location var11 = var2.getEyeLocation();
               double var12 = var3.getX() - var11.getX();
               double var14 = var3.getY() - var11.getY();
               double var16 = var3.getZ() - var11.getZ();
               double var18 = Math.sqrt(var12 * var12 + var16 * var16);
               if (var18 < 0.001) {
                  var18 = 0.001;
               }

               float var20 = (float)Math.toDegrees(Math.atan2(-var12, var16));
               float var21 = (float)(-Math.toDegrees(Math.atan2(var14, var18)));
               var21 = Math.max(-75.0F, Math.min(75.0F, var21));
               if (!var5 && var4 != null && !var4.daB && var8 != null && this.s(var2, var8) && this.b(var2, var8, var4)) {
                  var21 = Math.max(var21, -8.0F);
               }

               float[] var22 = this.cMC.a(var2.getUniqueId(), var1x -> new float[]{var2.getLocation().getYaw(), var2.getLocation().getPitch()});
               if (var5 || !var4.daB) {
                  var22[0] = var2.getLocation().getYaw();
                  var22[1] = var2.getLocation().getPitch();
               }

               float var23 = var4.daB && !var5 ? 0.5F : 0.62F;
               float var24 = var20 - var22[0];

               while (var24 > 180.0F) {
                  var24 -= 360.0F;
               }

               while (var24 < -180.0F) {
                  var24 += 360.0F;
               }

               float var25 = var22[0] + var24 * var23;
               float var26 = var22[1] + (var21 - var22[1]) * var23;
               var26 = Math.max(-75.0F, Math.min(75.0F, var26));
               var22[0] = var25;
               var22[1] = var26;
               this.a(var2, var25, var26);
               this.a(var2, var4, var25, var6);
               Player var27 = this.a(var4, null);
            }
         }
      }
   }

   public void b(ud var1, Player var2, Location var3, sR var4) {
      if (var2 != null && var3 != null && var3.getWorld() != null && var2.getWorld().equals(var3.getWorld())) {
         if (var1 != null) {
            this.an(var1);
         }

         long var5 = System.currentTimeMillis();
         Location var7 = var3.clone();
         if (var4 != null) {
            var4.dbf = var7.clone();
            var4.dbg = Math.max(var4.dbg, var5 + 260L);
            var4.cZU = null;
            var4.cZV = 0L;
            this.g(var4);
         }

         this.a(var2, var7, 75.0F, var4, var5);
      }
   }

   public boolean b(Player var1, Player var2, sR var3) {
      if (var1 == null || var2 == null) {
         return false;
      } else if (var3 != null && var3.daB) {
         return false;
      } else {
         Location var4 = this.cMA.e(var1, var2, var3);
         if (var4 != null) {
            return true;
         } else {
            double var5 = var2.getLocation().getY() - var1.getLocation().getY();
            double var7 = this.cMA.h(var1.getLocation(), var2.getLocation());
            return var5 > 0.9 && var7 <= 12.0;
         }
      }
   }

   public boolean b(Player var1, Player var2, sR var3, long var4) {
      return this.a(var1, var2, var3, var4, false);
   }

   public void n0(Player var1) {
      this.r(var1, null);
   }

   public void r(Player var1, Player var2) {
      if (var1 != null) {
         long var3 = System.currentTimeMillis();
         sR var5 = this.cMB.aq(var1.getUniqueId());
         var5.daf = 0;
         Player var6 = this.a(var5, var2);
         this.a(var1, var6, var5, var3);
         if (f(var5, var3)) {
            this.g(var5);
         } else if (!this.s(var1, var6)) {
            this.g(var5);
         } else {
            var5.cZQ = var6.getUniqueId();
            var5.cZP = var3 + 650L;
            var5.cZR = Integer.MIN_VALUE;
            this.c(var1, var6, var5, var3);
         }
      }
   }

   public float[] n1(Player var1) {
      if (var1 == null) {
         return null;
      } else {
         sR var2 = this.cMB.ar(var1.getUniqueId());
         long var3 = System.currentTimeMillis();
         if (a(var2, var3)) {
            return new float[]{var1.getLocation().getYaw(), var1.getLocation().getPitch()};
         } else {
            float[] var5 = this.cMC.ao(var1.getUniqueId());
            return var5 != null ? new float[]{var5[0], var5[1]} : new float[]{var1.getLocation().getYaw(), var1.getLocation().getPitch()};
         }
      }
   }

   static boolean a(sR var0, long var1) {
      return var0 != null && var1 <= var0.cZP;
   }

   public boolean b(Player var1, sR var2, long var3) {
      if (var1 != null && a(var2, var3)) {
         Player var5 = this.b(var1, var2);
         if (var5 == null) {
            this.g(var2);
            return false;
         } else {
            this.c(var1, var5, var2, var3);
            return true;
         }
      } else {
         return false;
      }
   }

   private Player b(Player var1, sR var2) {
      if (var1 != null && var2 != null && var2.cZQ != null) {
         return Bukkit.getEntity(var2.cZQ) instanceof Player var4 && Bukkit.isOwnedByCurrentRegion(var4) && this.s(var1, var4) ? var4 : null;
      } else {
         return null;
      }
   }

   private void c(Player var1, Player var2, sR var3, long var4) {
      int var6 = Bukkit.getCurrentTick();
      if (var3.cZR != var6) {
         var3.cZR = var6;
         float[] var7 = this.b(var1, this.p1(var2), 55.0F);
         float var8 = var1.getLocation().getYaw();
         float var9 = var1.getLocation().getPitch();
         float var10 = var8 + clamp(e(var8, var7[0]), -72.0F, 72.0F);
         float var11 = var9 + clamp(var7[1] - var9, -42.0F, 42.0F);
         this.a(var1, var10, var11);
         this.a(var1, var3, var10, var4);
         this.b(var1, var10, var11);
      }
   }

   private boolean a(Player var1, Player var2, sR var3, long var4, boolean var6) {
      if (var1 != null && var2 != null && this.s(var1, var2)) {
         Location var7 = var1.getLocation();
         Location var8 = var2.getLocation();
         double var9 = var8.getY() - var7.getY();
         boolean var11 = var9 > 1.05;
         double var12 = var11 ? 3.15 : 4.1;
         double var14 = var11 ? 3.7 : 4.65;
         if (var6 || this.b(var3)) {
            var12 = Math.min(var12, 3.7);
            var14 = Math.min(var14, 4.35);
         }

         boolean var16 = var3 != null && var2.getUniqueId().equals(var3.cZU) && var4 <= var3.cZV;
         double var17 = var16 ? var14 : var12;
         boolean var19 = this.h(var7, var8) <= var17 && Math.abs(var9) <= 4.75;
         if (var19) {
            if (var3 != null) {
               var3.cZU = var2.getUniqueId();
               var3.cZV = var4 + 420L;
            }

            return true;
         } else {
            if (var3 != null && var2.getUniqueId().equals(var3.cZU)) {
               var3.cZU = null;
               var3.cZV = 0L;
            }

            return false;
         }
      } else {
         return false;
      }
   }

   public void c(ud var1, Player var2, Location var3, sR var4) {
      if (var2 != null && var3 != null && var3.getWorld() != null && var2.getWorld().equals(var3.getWorld())) {
         if (var1 != null) {
            this.an(var1);
         }

         long var5 = System.currentTimeMillis();
         Location var7 = var3.clone();
         if (var4 != null) {
            var4.daB = true;
            var4.daJ = true;
            var4.dbf = var7.clone();
            var4.dbg = Math.max(var4.dbg, var5 + 260L);
            var4.cZU = null;
            var4.cZV = 0L;
            this.g(var4);
         }

         this.a(var2, var7, 75.0F, var4, var5);
      }
   }

   public void a(ud var1, Player var2, Block var3, sR var4) {
      Location var5 = this.t(var3);
      if (var5 != null) {
         this.c(var1, var2, var5, var4);
         if (var4 != null) {
            long var6 = System.currentTimeMillis();
            var4.dbh = var5.clone();
            var4.dbi = var6 + 0L;
            var4.dbj = Bukkit.getCurrentTick() + 0L;
         }
      }
   }

   public void a(ud var1, Player var2, EnderCrystal var3, sR var4) {
      Location var5 = this.a(var3);
      if (var5 != null) {
         this.d(var4);
         this.c(var1, var2, var5, var4);
      }
   }

   public Location t(Block var1) {
      if (var1 != null && var1.getWorld() != null) {
         Vector var2 = n(var1.getLocation().toVector());
         return new Location(var1.getWorld(), var2.getX(), var2.getY(), var2.getZ());
      } else {
         return null;
      }
   }

   static Vector n(Vector var0) {
      return var0.clone().add(new Vector(0.5, 0.995, 0.5));
   }

   public Location a(EnderCrystal var1) {
      if (var1 != null && var1.getWorld() != null) {
         Vector var2 = c(var1.getBoundingBox());
         return new Location(var1.getWorld(), var2.getX(), var2.getY(), var2.getZ());
      } else {
         return null;
      }
   }

   static Vector c(BoundingBox var0) {
      return new Vector((var0.getMinX() + var0.getMaxX()) * 0.5, (var0.getMinY() + var0.getMaxY()) * 0.5, (var0.getMinZ() + var0.getMaxZ()) * 0.5);
   }

   public void a(ud var1, Player var2, Player var3, sR var4, double var5) {
      if (var2 != null && var3 != null && this.s(var2, var3)) {
         long var7 = System.currentTimeMillis();
         if (var4 != null && this.cMA.r(var4, var7)) {
            this.e(var4);
         } else if (this.c(var2, var4)) {
            return;
         }

         if (!this.b(var2, var4, var7)) {
            if (!(var5 > 0.0) || !(var2.getLocation().distanceSquared(var3.getLocation()) > var5 * var5)) {
               if (var1 != null) {
                  this.an(var1);
               }

               float[] var9 = this.b(var2, this.q0(var3), 55.0F);
               this.a(var2, var9[0], var9[1]);
               this.a(var2, var4, var9[0], var7);
               this.b(var2, var9[0], var9[1]);
               if (var4 != null) {
                  var4.cZU = var3.getUniqueId();
                  var4.cZV = var7 + 420L;
               }
            }
         }
      }
   }

   public void b(ud var1, Player var2, Player var3, sR var4, double var5) {
      if (var2 != null && var3 != null && this.s(var2, var3)) {
         if (!(var5 > 0.0) || !(var2.getLocation().distanceSquared(var3.getLocation()) > var5 * var5)) {
            if (var1 != null) {
               this.an(var1);
            }

            long var7 = System.currentTimeMillis();
            if (var4 != null) {
               this.cMA.o(var4);
               this.e(var4);
               this.g(var4);
               var4.cZU = var3.getUniqueId();
               var4.cZV = var7 + 420L;
            }

            this.a(var2, this.q0(var3), 55.0F, var4, var7);
         }
      }
   }

   public void a(ud var1, Player var2, Vector var3, sR var4) {
      if (var2 != null
         && var3 != null
         && Double.isFinite(var3.getX())
         && Double.isFinite(var3.getY())
         && Double.isFinite(var3.getZ())
         && !(var3.lengthSquared() < 1.0E-8)) {
         if (var1 != null) {
            this.an(var1);
         }

         long var5 = System.currentTimeMillis();
         if (var4 != null) {
            this.cMA.o(var4);
            this.cMA.n(var4);
            this.e(var4);
            this.g(var4);
            var4.cZU = null;
            var4.cZV = 0L;
         }

         float[] var7 = o(var3);
         this.a(var2, var7[0], var7[1]);
         this.a(var2, var4, var7[0], var5);
         this.b(var2, var7[0], var7[1]);
      }
   }

   public boolean a(ud var1, Player var2, Vector var3, sR var4, float var5, float var6, float var7) {
      if (var2 != null
         && var3 != null
         && Double.isFinite(var3.getX())
         && Double.isFinite(var3.getY())
         && Double.isFinite(var3.getZ())
         && !(var3.lengthSquared() < 1.0E-8)) {
         if (var1 != null) {
            this.an(var1);
         }

         long var8 = System.currentTimeMillis();
         if (var4 != null) {
            this.cMA.o(var4);
            this.cMA.n(var4);
            this.e(var4);
            this.g(var4);
            var4.cZU = null;
            var4.cZV = 0L;
         }

         float[] var10 = o(var3);
         float var11 = var2.getLocation().getYaw();
         float var12 = var2.getLocation().getPitch();
         float var13 = e(var11, var10[0]);
         float var14 = var10[1] - var12;
         float var15 = Math.max(1.0F, var5);
         float var16 = Math.max(1.0F, var6);
         float var17 = Math.max(0.25F, var7);
         float var18 = var11 + clamp(var13, -var15, var15);
         float var19 = var12 + clamp(var14, -var16, var16);
         boolean var20 = Math.abs(var13) <= var15 && Math.abs(var14) <= var16;
         if (var20) {
            var18 = var10[0];
            var19 = var10[1];
         }

         this.a(var2, var18, var19);
         this.a(var2, var4, var18, var8);
         this.b(var2, var18, var19);
         return var20 && Math.abs(e(var18, var10[0])) <= var17 && Math.abs(var19 - var10[1]) <= var17;
      } else {
         return false;
      }
   }

   static float[] o(Vector var0) {
      double var1 = Math.sqrt(var0.getX() * var0.getX() + var0.getZ() * var0.getZ());
      if (var1 < 1.0E-8) {
         var1 = 1.0E-8;
      }

      float var3 = (float)Math.toDegrees(Math.atan2(-var0.getX(), var0.getZ()));
      float var4 = (float)(-Math.toDegrees(Math.atan2(var0.getY(), var1)));
      return new float[]{var3, clamp(var4, -89.9F, 89.9F)};
   }

   static float e(float var0, float var1) {
      float var2 = var1 - var0;

      while (var2 > 180.0F) {
         var2 -= 360.0F;
      }

      while (var2 < -180.0F) {
         var2 += 360.0F;
      }

      return var2;
   }

   private boolean b(sR var1, long var2) {
      return var1 != null && var1.dbf != null && var2 <= var1.dbg && (var1.daJ || var1.dbC || var1.dbB != null || this.d(var1, var2));
   }

   private boolean c(sR var1, long var2) {
      return var1 != null && (var1.daJ || var1.dbC || var1.dbB != null || var1.dbf != null && var2 <= var1.dbg && this.d(var1, var2));
   }

   private boolean d(sR var1, long var2) {
      if (var1 == null) {
         return false;
      } else {
         long var4 = Math.max(Math.max(var1.cZu, var1.cZv), Math.max(var1.cZy, var1.ddx));
         return var4 > 0L && var2 - var4 <= 340L;
      }
   }

   private Location q0(Player var1) {
      Location var2 = var1.getLocation();

      double var3 = switch (var1.getPose()) {
         case SNEAKING -> 0.95;
         case SLEEPING -> 0.2;
         case SWIMMING, FALL_FLYING, SPIN_ATTACK -> 0.35;
         default -> 1.15;
      };
      return var2.clone().add(0.0, var3, 0.0);
   }

   private float[] b(Player var1, Location var2, float var3) {
      Location var4 = var1.getEyeLocation();
      double var5 = var2.getX() - var4.getX();
      double var7 = var2.getY() - var4.getY();
      double var9 = var2.getZ() - var4.getZ();
      double var11 = Math.sqrt(var5 * var5 + var9 * var9);
      if (var11 < 0.001) {
         var11 = 0.001;
      }

      float var13 = (float)Math.toDegrees(Math.atan2(-var5, var9));
      float var14 = (float)(-Math.toDegrees(Math.atan2(var7, var11)));
      var14 = Math.max(-var3, Math.min(var3, var14));
      return new float[]{var13, var14};
   }

   private boolean b(sR var1) {
      return var1 != null && (var1.cew || var1.dae || var1.ddC || var1.daf <= 10);
   }

   public void an(ud var1) {
      if (var1 != null) {
         uf var2 = var1.NX();
         ub var3 = var1.ah(ub.class);
         boolean var4 = var3 != null && var3.getFollowing() != null;
         boolean var5 = var2.isNavigating();
         var2.getDefaultParameters().clearLookAt();
         var2.getLocalParameters().clearLookAt();
         if (var4) {
            var3.follow(null);
         }

         if (var4 || var5) {
            var1.NZ();
         }
      }
   }

   public void c(Player var1, Location var2) {
      if (var1 != null && var2 != null) {
         sR var3 = this.cMB.ar(var1.getUniqueId());
         long var4 = System.currentTimeMillis();
         if (!this.c(var1, var3) && !this.b(var1, var3, var4)) {
            float var6 = var1.getLocation().getYaw();
            float var7 = var1.getLocation().getPitch();
            Location var8 = var1.getEyeLocation();
            double var9 = var2.getX() - var8.getX();
            double var11 = var2.getY() - var8.getY();
            double var13 = var2.getZ() - var8.getZ();
            double var15 = Math.sqrt(var9 * var9 + var13 * var13);
            if (var15 < 0.001) {
               var15 = 0.001;
            }

            float var17 = (float)Math.toDegrees(Math.atan2(-var9, var13));
            float var18 = (float)(-Math.toDegrees(Math.atan2(var11, var15)));
            float var19 = Math.max(-75.0F, Math.min(75.0F, var18));
            this.a(var1, var17, var19);
         }
      }
   }

   public void d(ud var1, Player var2, Location var3, sR var4) {
      if (var3 != null && var2 != null && var1 != null && var4 != null) {
         long var5 = System.currentTimeMillis();
         float var7 = var2.getLocation().getYaw();
         float var8 = var2.getLocation().getPitch();
         var4.daB = true;
         if (!this.b(var2, var4, var5)) {
            this.an(var1);
            Location var9 = this.a(var2, var3, var4, var5);
            Location var10 = var2.getEyeLocation();
            double var11 = var9.getX() - var10.getX();
            double var13 = var9.getY() - var10.getY();
            double var15 = var9.getZ() - var10.getZ();
            double var17 = Math.sqrt(var11 * var11 + var15 * var15);
            if (var17 < 0.001) {
               var17 = 0.001;
            }

            float var19 = (float)Math.toDegrees(Math.atan2(-var11, var15));
            float var20 = (float)(-Math.toDegrees(Math.atan2(var13, var17)));
            var20 = Math.max(-75.0F, Math.min(75.0F, var20));
            float[] var21 = this.cMC.a(var2.getUniqueId(), var1x -> new float[]{var2.getLocation().getYaw(), var2.getLocation().getPitch()});
            float var22 = var19 - var21[0];

            while (var22 > 180.0F) {
               var22 -= 360.0F;
            }

            while (var22 < -180.0F) {
               var22 += 360.0F;
            }

            float var23 = 0.34F;
            float var24 = var21[0] + clamp(var22 * var23, -70.0F, 70.0F);
            float var25 = var21[1] + clamp((var20 - var21[1]) * var23, -42.0F, 42.0F);
            var25 = Math.max(-75.0F, Math.min(75.0F, var25));
            var21[0] = var24;
            var21[1] = var25;
            this.a(var2, var24, var25);
         }
      }
   }

   private Location a(Player var1, Location var2, sR var3, long var4) {
      Location var6 = this.e(var3, var4);
      if (var6 != null) {
         var3.dbf = var6.clone();
         var3.dbg = Math.max(var3.dbg, var3.dbi);
         return var6;
      } else {
         Location var7 = this.c(var3);
         if (var7 != null) {
            var3.dbf = var7.clone();
            var3.dbg = var4 + 450L;
            return var7;
         } else {
            if (var3.ddw != null && var4 - var3.ddx <= 340L) {
               Location var8 = this.cMA.ak(var3.ddw).getLocation().add(0.5, 1.0, 0.5);
               boolean var9 = var3.daJ || var3.dbC || var3.dbB != null || this.d(var3, var4);
               if (var9 || this.l(var8, var2) && this.e(var8, var2) <= 1.44) {
                  var3.dbf = var8.clone();
                  var3.dbg = var4 + (var9 ? 260L : 180L);
                  return var8;
               }

               this.e(var3);
            }

            if (var3.dbf != null && var4 <= var3.dbg && this.l(var3.dbf, var2) && this.e(var3.dbf, var2) <= 1.44) {
               return var3.dbf.clone();
            } else {
               Location var10 = var2.clone();
               var3.dbf = var10.clone();
               var3.dbg = var4 + 260L;
               return var10;
            }
         }
      }
   }

   private Location c(sR var1) {
      if (var1 != null && var1.dbB != null) {
         Entity var2 = Bukkit.getEntity(var1.dbB);
         if (var2 instanceof EnderCrystal var3 && Bukkit.isOwnedByCurrentRegion(var2) && var3.isValid() && !var3.isDead()) {
            return this.a(var3);
         } else {
            this.cMA.o(var1);
            return null;
         }
      } else {
         return null;
      }
   }

   private Location e(sR var1, long var2) {
      if (var1 != null && var1.dbh != null) {
         if (!a(Bukkit.getCurrentTick(), var1.dbj, var2, var1.dbi)) {
            this.d(var1);
            return null;
         } else {
            return var1.dbh.clone();
         }
      } else {
         return null;
      }
   }

   static boolean a(long var0, long var2, long var4, long var6) {
      return var0 <= var2 || var4 <= var6;
   }

   private void d(sR var1) {
      if (var1 != null) {
         if (this.l(var1.dbf, var1.dbh) && var1.dbf.distanceSquared(var1.dbh) <= 1.0E-6) {
            var1.dbf = null;
            var1.dbg = 0L;
         }

         var1.dbh = null;
         var1.dbi = 0L;
         var1.dbj = -1L;
      }
   }

   public boolean c(Player var1, sR var2) {
      if (var1 != null && var2 != null) {
         long var3 = System.currentTimeMillis();
         Location var5 = this.e(var2, var3);
         Location var6 = var5;
         if (var5 == null && var2.dbB != null) {
            var6 = this.c(var2);
            if (var6 != null) {
               var2.dbf = var6.clone();
               var2.dbg = var3 + 260L;
            }
         }

         if (var6 == null && this.b(var2, var3)) {
            var6 = var2.dbf;
         }

         if (var6 != null && var6.getWorld() != null && var1.getWorld().equals(var6.getWorld())) {
            this.a(var1, var6, 75.0F, var2, var3);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public boolean d(Player var1, sR var2) {
      if (var1 != null && var2 != null) {
         long var3 = System.currentTimeMillis();
         Location var5 = this.e(var2, var3);
         if (var5 != null && var5.getWorld() != null && var1.getWorld().equals(var5.getWorld())) {
            this.a(var1, var5, 75.0F, var2, var3);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private Location d(Player var1, Player var2, sR var3, long var4) {
      if (var1 != null && var2 != null && var3 != null && var1.getWorld().equals(var2.getWorld())) {
         Location var6 = this.a(var1, var2, var3.ddw, var3.ddx, var4, 340L);
         if (var6 != null) {
            return var6;
         } else {
            return var3.dbd != null && var3.dbd.equals(var2.getUniqueId()) ? this.a(var1, var2, var3.dbb, var3.dbc, var4, 340L) : null;
         }
      } else {
         return null;
      }
   }

   private Location a(Player var1, Player var2, Location var3, long var4, long var6, long var8) {
      if (var3 != null && var4 > 0L && var6 - var4 <= var8 && var1.getWorld().equals(var3.getWorld())) {
         Block var10 = this.cMA.ak(var3);
         Material var11 = var10.getType();
         if (var11 != Material.OBSIDIAN && var11 != Material.BEDROCK) {
            return null;
         } else {
            Location var12 = var10.getLocation().add(0.5, 1.0, 0.5);
            if (!var2.getWorld().equals(var12.getWorld())) {
               return null;
            } else if (var1.getEyeLocation().distance(var12) > 5.35) {
               return null;
            } else {
               return this.h(var1.getLocation(), var2.getLocation()) > 14.0 && this.h(var12, var2.getLocation()) > 5.2 ? null : var12;
            }
         }
      } else {
         return null;
      }
   }

   private double h(Location var1, Location var2) {
      double var3 = var1.getX() - var2.getX();
      double var5 = var1.getZ() - var2.getZ();
      return Math.sqrt(var3 * var3 + var5 * var5);
   }

   private boolean l(Location var1, Location var2) {
      return var1 != null && var2 != null && var1.getWorld() != null && var2.getWorld() != null && var1.getWorld().equals(var2.getWorld());
   }

   private double e(Location var1, Location var2) {
      double var3 = var1.getX() - var2.getX();
      double var5 = var1.getZ() - var2.getZ();
      return var3 * var3 + var5 * var5;
   }

   private boolean a(Player var1, Player var2, EnderCrystal var3, sR var4, long var5) {
      if (var1 != null && var2 != null && var3 != null && var4 != null) {
         if (!var1.getWorld().equals(var2.getWorld()) || !var1.getWorld().equals(var3.getWorld())) {
            return false;
         } else if (!var4.dbC && var5 - Math.max(var4.cZu, var4.cZv) >= 180L) {
            Location var7 = var1.getLocation();
            Location var8 = var2.getLocation();
            Location var9 = var3.getLocation();
            double var10 = var8.getX() - var7.getX();
            double var12 = var8.getZ() - var7.getZ();
            double var14 = var9.getX() - var7.getX();
            double var16 = var9.getZ() - var7.getZ();
            double var18 = var10 * var10 + var12 * var12;
            double var20 = var14 * var14 + var16 * var16;
            if (!(var18 < 1.0E-4) && !(var20 < 1.0E-4)) {
               double var22 = Math.sqrt(var18);
               if (var22 <= 3.35) {
                  return false;
               } else {
                  double var24 = this.h(var9, var8);
                  if (var24 <= 4.25) {
                     return false;
                  } else {
                     double var26 = (var10 * var14 + var12 * var16) / Math.sqrt(var18 * var20);
                     if (var26 < -0.18) {
                        double var28 = this.cMA.c(var9, var1);
                        return var28 < 5.0;
                     } else {
                        return var24 > var22 + 1.25 && this.h(var7, var9) <= 5.25;
                     }
                  }
               }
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

   private void a(ud var1, Player var2, Player var3, sR var4, String var5) {
      if (var2 != null) {
         float var6 = var2.getLocation().getYaw();
         float var7 = var2.getLocation().getPitch();
         float var8 = var6;
         if (var3 != null
            && var3.isValid()
            && !var3.isDead()
            && var2.getWorld().equals(var3.getWorld())
            && this.a(var2, var3, var4, System.currentTimeMillis(), false)) {
            Location var9 = var2.getEyeLocation();
            Location var10 = var3.getLocation();
            double var11 = var10.getX() - var9.getX();
            double var13 = var10.getZ() - var9.getZ();
            if (var11 * var11 + var13 * var13 > 1.0E-4) {
               var8 = (float)Math.toDegrees(Math.atan2(-var11, var13));
            }
         }

         float var15 = var8 - var6;

         while (var15 > 180.0F) {
            var15 -= 360.0F;
         }

         while (var15 < -180.0F) {
            var15 += 360.0F;
         }

         float var16 = var6 + var15 * 0.55F;
         float var17 = var7 * 0.45F;
         if (Math.abs(var17) < 0.35F) {
            var17 = 0.0F;
         }

         this.a(var2, var16, var17);
         this.a(var2, var4, var16, System.currentTimeMillis());
         float var18 = var17;
         float[] var14 = this.cMC.a(var2.getUniqueId(), var2x -> new float[]{var16, var18});
         var14[0] = var16;
         var14[1] = var17;
      }
   }

   private void a(Player var1, sR var2, long var3, float var5) {
      if (var1 != null) {
         if (!this.b(var1, var2, var3)) {
            float var6 = var1.getLocation().getYaw();
            float var7 = var1.getLocation().getPitch() * var5;
            if (Math.abs(var7) < 0.35F) {
               var7 = 0.0F;
            }

            this.a(var1, var6, var7);
            this.a(var1, var2, var6, var3);
            this.b(var1, var6, var7);
         }
      }
   }

   private boolean d(Player var1, Location var2) {
      Location var3 = this.p1(var1);
      return this.l(var3, var2) && var3.distanceSquared(var2) <= 0.25;
   }

   private void a(Player var1, sR var2, float var3, long var4) {
      if (var1 != null && var2 != null) {
         var2.cZW = var3;
         var2.cZX = var4 + 1400L;
      }
   }

   private void a(Player var1, float var2, float var3) {
      uk.applyPlayerRotation(var1, var2, var3);
   }

   private void b(Player var1, float var2, float var3) {
      if (var1 != null) {
         float[] var4 = this.cMC.a(var1.getUniqueId(), var2x -> new float[]{var2, var3});
         var4[0] = var2;
         var4[1] = var3;
      }
   }

   private void a(Player var1, Location var2, float var3, sR var4, long var5) {
      float[] var7 = this.b(var1, var2, var3);
      this.a(var1, var7[0], var7[1]);
      this.a(var1, var4, var7[0], var5);
      this.b(var1, var7[0], var7[1]);
   }

   private static float clamp(float var0, float var1, float var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   private void e(sR var1) {
      if (var1 != null) {
         var1.dbf = null;
         var1.dbg = 0L;
         this.d(var1);
         var1.daB = false;
         var1.daJ = false;
      }
   }

   public void f(sR var1) {
      if (var1 != null) {
         this.e(var1);
         this.g(var1);
      }
   }

   private void g(sR var1) {
      if (var1 != null) {
         var1.cZP = 0L;
         var1.cZQ = null;
         var1.cZR = Integer.MIN_VALUE;
      }
   }

   static boolean f(sR var0, long var1) {
      return var0 != null
         && (
            var0.dbS
               || var0.dbT
               || var0.daB
               || var0.daJ
               || var0.dbC
               || var0.dbB != null
               || var0.dbh != null
               || var1 <= var0.dbg
               || var1 <= var0.daI
               || var1 <= var0.deh
               || var1 <= var0.daK
               || var0.ddJ
         );
   }

   private Player a(sR var1, Player var2) {
      if (var1 != null && var1.dak != null && Bukkit.getEntity(var1.dak) instanceof Player var4 && Bukkit.isOwnedByCurrentRegion(var4) && nM.al(var4)) {
         return var4;
      } else {
         return var2 != null && Bukkit.isOwnedByCurrentRegion(var2) ? var2 : null;
      }
   }

   private boolean s(Player var1, Player var2) {
      return nM.al(var2) && var1.getWorld().equals(var2.getWorld());
   }

   private String a(String var1, boolean var2, boolean var3) {
      if (var3) {
         return "anchor";
      } else if (var2) {
         return "crystal";
      } else {
         String var4 = var1 == null ? "" : var1.toLowerCase(Locale.ROOT);
         if (var4.contains("anchor")) {
            return "anchor";
         } else if (var4.contains("pearl")) {
            return "pearl";
         } else if (var4.contains("overhead")) {
            return "overhead";
         } else if (var4.contains("movement") || var4.contains("traversal") || var4.contains("jump")) {
            return "movement";
         } else if (var4.contains("melee") || var4.contains("dtap") || var4.contains("sword") || var4.contains("mace")) {
            return "melee";
         } else {
            return !var4.contains("crystal") && !var4.contains("obsidian") ? "target" : "crystal";
         }
      }
   }
}
