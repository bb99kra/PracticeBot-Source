package com.sheldera.practicebot.x;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.EnderCrystal;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public final class rM {
   private static final double cRY = -1.15;
   private static final double cRZ = 0.75;
   private static final double cSa = 13.0;
   private static final long cSb = 420L;
   private static final long cSc = 980L;
   private static final double cSd = 0.45;
   private static final double cSe = 0.34;
   private static final double cSf = 1.08;
   private static final long cSg = 200L;
   private static final long cSh = 150L;
   private static final long cSi = 800L;
   private final rl cSj;

   public rM(rl var1) {
      this.cSj = var1;
   }

   public boolean e(double var1, double var3) {
      double var5 = var3 - var1;
      double var7 = var3 - (var1 - 1.0);
      return var5 >= -1.15 && var7 >= 0.75 && var7 <= 13.0 && var5 <= 13.0;
   }

   public double k(Player var1, Player var2, Block var3) {
      return var2 == null ? 0.0 : var2.getLocation().getY();
   }

   public boolean f(Player var1, Player var2, Block var3) {
      if (var3 == null) {
         return false;
      } else {
         double var4 = this.k(var1, var2, var3);
         double var6 = var3.getY() + 1.0;
         if (this.e(var6, var4)) {
            return true;
         } else if (var1 != null && var2 != null && this.cSj.aa(var1, var2)) {
            double var8 = var4 - var6;
            double var10 = var4 - var3.getY();
            double var12 = var3.getY() - Math.floor(var1.getLocation().getY());
            return var8 >= -1.15 && var10 >= 0.75 && var12 >= -2.0 && var12 <= 4.0;
         } else {
            return false;
         }
      }
   }

   public double g(Player var1, Player var2, Block var3) {
      return var3 == null ? 999.0 : this.k(var1, var2, var3) - (var3.getY() + 1.0);
   }

   public boolean e(sR var1, Block var2, long var3) {
      if (var1 == null || var2 == null || var1.dcb == null) {
         return false;
      } else if (var3 > var1.dcc) {
         this.x(var1);
         return false;
      } else {
         Location var5 = var1.dcb;
         return var5.getWorld() != null
            && var5.getWorld().equals(var2.getWorld())
            && var5.getBlockX() == var2.getX()
            && var5.getBlockY() == var2.getY()
            && var5.getBlockZ() == var2.getZ();
      }
   }

   public void x(sR var1) {
      if (var1 != null) {
         var1.dcb = null;
         var1.dcc = 0L;
      }
   }

   public void y(sR var1) {
      if (var1 != null) {
         var1.dbU = null;
         var1.dbV = 0L;
         var1.dbW = 0L;
         var1.dbX = Double.NaN;
         var1.dbY = null;
         var1.dbZ = null;
         var1.dca = null;
         this.x(var1);
      }
   }

   public double q(Player var1, sR var2) {
      return var1 != null && var2 != null && !Double.isNaN(var2.dbX) ? Math.max(0.0, var1.getLocation().getY() - var2.dbX) : 0.0;
   }

   public boolean h(Player var1, sR var2) {
      return var1 != null && var2 != null && var2.dbU != null && var2.dbU.equals(var1.getUniqueId());
   }

   public boolean j(Player var1, sR var2, long var3) {
      if (!this.h(var1, var2)) {
         return false;
      } else if (var2.dbW <= 0L || var3 < var2.dbW) {
         return false;
      } else if (var3 > var2.dbV) {
         return false;
      } else {
         return var3 - var2.dbW > 420L ? false : this.q(var1, var2) <= 0.45 || var3 - var2.dbW <= 85L;
      }
   }

   public boolean b(Player var1, sR var2, Block var3, long var4) {
      if (!this.e(var2, var3, var4)) {
         return false;
      } else if (!this.h(var1, var2)) {
         return false;
      } else if (var2.dbW > 0L && var4 >= var2.dbW) {
         if (var4 - var2.dbW > 980L) {
            return false;
         } else {
            double var6 = this.q(var1, var2);
            if (var6 >= 0.34 && var6 <= 1.08) {
               return true;
            } else {
               if (var4 - var2.dbW <= 160L) {
                  for (int var8 = 1; var8 <= 3; var8++) {
                     Location var9 = this.cSj.Io().a(var1, var2, var8);
                     if (var9 != null) {
                        double var10 = Math.max(0.0, var9.getY() - var2.dbX);
                        if (var10 >= 0.34 && var10 <= 1.08) {
                           return true;
                        }
                     }
                  }
               }

               return false;
            }
         }
      } else {
         return false;
      }
   }

   public boolean c(Player var1, sR var2, Block var3, long var4) {
      if (!this.e(var2, var3, var4)) {
         return false;
      } else if (!this.h(var1, var2)) {
         return false;
      } else if (var2.dbW > 0L && var4 >= var2.dbW) {
         if (var4 - var2.dbW > 980L) {
            return false;
         } else {
            return this.b(var1, var2, var3, var4) ? false : this.q(var1, var2) < 0.34;
         }
      } else {
         return false;
      }
   }

   public double b(Player var1, Player var2, Block var3, sR var4, long var5) {
      double var7 = var2 == null ? 0.0 : var2.getLocation().getY();
      return this.b(var2, var4, var3, var5) ? Math.max(var7, var3.getY() + 1.0) : var7;
   }

   public boolean a(Player var1, Player var2, Block var3, sR var4, long var5) {
      if (var3 == null) {
         return false;
      } else {
         double var7 = this.b(var1, var2, var3, var4, var5);
         double var9 = var3.getY() + 1.0;
         if (this.e(var9, var7)) {
            return true;
         } else if (var1 != null && var2 != null && this.cSj.aa(var1, var2)) {
            double var11 = var7 - var9;
            double var13 = var7 - var3.getY();
            double var15 = var3.getY() - Math.floor(var1.getLocation().getY());
            return var11 >= -1.15 && var13 >= 0.75 && var15 >= -2.0 && var15 <= 4.0;
         } else {
            return false;
         }
      }
   }

   public boolean d(sR var1, qQ var2, long var3) {
      if (!this.cSj.Ik().i(var2)) {
         return false;
      } else {
         return var1.daH ? false : var3 >= var1.dbG;
      }
   }

   public void o(sR var1, long var2) {
      var1.daH = true;
      var1.cZy = var2;
      var1.dbG = var2 + 200L;
   }

   public boolean l(sR var1) {
      return var1 != null && (var1.dbS || var1.dbT);
   }

   public void p(sR var1, long var2) {
      var1.dbC = true;
      var1.dbD = var2;
   }

   public void m(sR var1) {
      var1.dbC = false;
      var1.dbD = 0L;
   }

   public void a(sR var1, Player var2, long var3) {
      if (var1 != null && var2 != null) {
         var1.daL = var2.getUniqueId();
         var1.daK = Math.max(var1.daK, var3);
      }
   }

   public boolean b(sR var1, Player var2, long var3) {
      if (var1 != null && var2 != null) {
         if (var1.daL == null || !var1.daL.equals(var2.getUniqueId())) {
            this.r(var1);
            return false;
         } else if (var3 > var1.daK) {
            this.r(var1);
            return false;
         } else {
            return true;
         }
      } else {
         return false;
      }
   }

   public void r(sR var1) {
      if (var1 != null) {
         var1.daK = 0L;
         var1.daL = null;
      }
   }

   public boolean c(sR var1, Block var2, long var3) {
      if (!this.d(var1, var2, var3)) {
         return false;
      } else {
         var1.ddw = var2.getLocation().clone();
         var1.ddx = var3;
         return true;
      }
   }

   public boolean d(sR var1, Block var2, long var3) {
      if (var1 != null && var2 != null && var2.getWorld() != null) {
         Location var5 = var2.getLocation();
         if (this.r(var1.ddw, var5)) {
            return true;
         } else {
            Entity var6 = var1.dbB == null ? null : Bukkit.getEntity(var1.dbB);
            if (var6 instanceof EnderCrystal var7 && Bukkit.isOwnedByCurrentRegion(var6) && var7.isValid() && !var7.isDead()) {
               Block var8 = this.cSj.a(var7.getLocation(), 0, -1, 0);
               return this.r(var8.getLocation(), var5);
            } else if (var1.ddw == null) {
               return true;
            } else {
               boolean var9 = var1.daB || var1.daJ || var1.dbC || var3 - var1.ddx <= 800L;
               if (var9) {
                  return false;
               } else {
                  this.n(var1);
                  return true;
               }
            }
         }
      } else {
         return false;
      }
   }

   public boolean a(sR var1, EnderCrystal var2, long var3) {
      if (var1 != null && var2 != null && var2.isValid() && !var2.isDead()) {
         if (var1.dbB != null && !var1.dbB.equals(var2.getUniqueId())) {
            Entity var5 = Bukkit.getEntity(var1.dbB);
            if (var5 instanceof EnderCrystal var6 && (!Bukkit.isOwnedByCurrentRegion(var5) || var6.isValid() && !var6.isDead())) {
               return false;
            }
         }

         Block var7 = this.cSj.a(var2.getLocation(), 0, -1, 0);
         if (!this.c(var1, var7, var3)) {
            return false;
         } else {
            var1.dbB = var2.getUniqueId();
            var1.dbE = var3;
            var1.dbF = 0L;
            return true;
         }
      } else {
         return false;
      }
   }

   public void n(sR var1) {
      if (var1 != null) {
         Location var2 = var1.ddw;
         var1.ddw = null;
         var1.ddx = 0L;
         if (var2 != null && var1.dbB == null && !var1.dbC && !var1.daJ && this.r(var1.dbf, var2)) {
            var1.dbf = null;
            var1.dbg = 0L;
            var1.deh = 0L;
            var1.daB = false;
         }
      }
   }

   public boolean q(sR var1, long var2) {
      if (var1.ddw == null) {
         return false;
      } else if (var2 - var1.ddx > 800L) {
         this.n(var1);
         return false;
      } else {
         Block var4 = this.cSj.ak(var1.ddw);
         if (var4.getType() != Material.OBSIDIAN) {
            this.n(var1);
            return false;
         } else {
            return true;
         }
      }
   }

   public void d(Player var1, sR var2, long var3) {
      if (var2.dbB != null) {
         Entity var5 = Bukkit.getEntity(var2.dbB);
         if (var5 instanceof EnderCrystal var6 && Bukkit.isOwnedByCurrentRegion(var5) && !var5.isDead()) {
            double var7 = var1.getEyeLocation().distance(var6.getLocation());
            if (var7 > 5.5) {
               this.o(var2);
            } else {
               if (!this.cSj.Im().n(var1.getEyeLocation(), var6.getLocation())) {
                  if (var2.dbF == 0L) {
                     var2.dbF = var3;
                  } else if (var3 - var2.dbF > 150L) {
                     this.o(var2);
                  }
               } else {
                  var2.dbF = 0L;
               }
            }
         } else {
            this.o(var2);
         }
      }
   }

   public void o(sR var1) {
      if (var1 != null) {
         var1.dbB = null;
         var1.dbE = 0L;
         var1.dbF = 0L;
         var1.dbC = false;
         var1.dbf = null;
         var1.dbg = 0L;
         var1.dbh = null;
         var1.dbi = 0L;
         var1.dbj = -1L;
         var1.daB = false;
         var1.daJ = false;
      }
   }

   private boolean r(Location var1, Location var2) {
      return var1 != null
         && var2 != null
         && var1.getWorld() != null
         && var2.getWorld() != null
         && var1.getWorld().equals(var2.getWorld())
         && var1.getBlockX() == var2.getBlockX()
         && (var1.getBlockY() == var2.getBlockY() || var1.getBlockY() == var2.getBlockY() + 1)
         && var1.getBlockZ() == var2.getBlockZ();
   }
}
