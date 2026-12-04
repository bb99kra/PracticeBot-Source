package com.sheldera.practicebot.x;

import java.util.HashSet;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.EnderCrystal;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

final class rD {
   private final rE cQA;
   private final rl cQB;

   rD(rE var1) {
      this.cQA = var1;
      this.cQB = var1.HZ();
   }

   int c(Location var1, int var2, int var3) {
      if (var1 != null && var1.getWorld() != null) {
         int var4 = 0;
         int var5 = var1.getBlockX();
         int var6 = var1.getBlockZ();
         World var7 = var1.getWorld();

         for (int var8 = -var2; var8 <= var2; var8++) {
            for (int var9 = -var2; var9 <= var2; var9++) {
               Block var10 = this.cQB.c(var7, var5 + var8, var3, var6 + var9);
               if (var10.getType() == Material.OBSIDIAN) {
                  var4++;
               }

               Block var11 = this.cQB.c(var7, var5 + var8, var3 - 1, var6 + var9);
               if (var11.getType() == Material.OBSIDIAN) {
                  var4++;
               }
            }
         }

         return var4;
      } else {
         return 0;
      }
   }

   int b(Location var1, int var2, int var3, int var4) {
      if (var1 != null && var1.getWorld() != null) {
         int var5 = 0;
         int var6 = var1.getBlockX();
         int var7 = var1.getBlockZ();
         World var8 = var1.getWorld();

         for (int var9 = var3; var9 <= var4; var9++) {
            for (int var10 = -var2; var10 <= var2; var10++) {
               for (int var11 = -var2; var11 <= var2; var11++) {
                  Block var12 = this.cQB.c(var8, var6 + var10, var9, var7 + var11);
                  if (var12.getType() == Material.OBSIDIAN) {
                     var5++;
                  }
               }
            }
         }

         return var5;
      } else {
         return 0;
      }
   }

   int e(Location var1, double var2) {
      return this.a(var1, var2, null, null, 0L);
   }

   int a(Location var1, double var2, sR var4, qQ var5, long var6) {
      if (var1 != null && var1.getWorld() != null) {
         int var8 = 0;

         for (EnderCrystal var10 : this.cQA.HZ().c(var1, var2)) {
            if (!this.a(var10, var4, var5, var6)) {
               var8++;
            }
         }

         return var8;
      } else {
         return 0;
      }
   }

   int b(Player var1, double var2) {
      return var1 == null ? 0 : this.e(var1.getLocation(), var2);
   }

   EnderCrystal b(Player var1, qQ var2) {
      rl var3 = this.cQA.HZ();
      if (var1 == null) {
         return null;
      } else {
         Location var4 = var1.getLocation();
         double var5 = var4.getY();

         for (EnderCrystal var8 : var3.a(var1, 6.0)) {
            if (!(Math.abs(var8.getLocation().getX() - var4.getX()) > 4.0) && !(Math.abs(var8.getLocation().getZ() - var4.getZ()) > 4.0)) {
               Location var9 = var8.getLocation();
               double var10 = var9.getY();
               if (var10 > var5 + 0.5) {
                  double var12 = var3.h(var4, var9);
                  if (var12 < 3.0) {
                     double var14 = var1.getEyeLocation().distance(var9);
                     if (var14 <= 4.5 && (var2 == null || var3.a(var1, var9, var2))) {
                        return var8;
                     }
                  }
               }
            }
         }

         return null;
      }
   }

   boolean a(Entity var1, sR var2, qQ var3, long var4) {
      if (var1 != null && var2 != null && var3 != null) {
         if (var3.Hs() != qT.PRO) {
            return false;
         } else {
            return var2.dan != null && var2.dan.equals(var1.getUniqueId()) ? var4 >= var2.cZv && var4 - var2.cZv <= 125L : false;
         }
      } else {
         return false;
      }
   }

   boolean b(Player var1, Player var2, qQ var3, sR var4, EnderCrystal var5, long var6) {
      rl var8 = this.cQA.HZ();
      if (var1 == null || var2 == null || var3 == null || var4 == null || var5 == null) {
         return false;
      } else if (!var5.isValid() || var5.isDead()) {
         return false;
      } else if (this.a(var5, var4, var3, var6)) {
         return false;
      } else if (!var1.getWorld().equals(var5.getWorld()) || !var2.getWorld().equals(var5.getWorld())) {
         return false;
      } else if (this.cQA.a(var1, var2, var3, var5, var4, var6)) {
         return true;
      } else {
         Location var9 = var5.getLocation();
         double var10 = var1.getEyeLocation().distance(var9);
         if (var10 > 5.15) {
            return false;
         } else if (!var8.a(var1, var9, var3)) {
            return false;
         } else if (!var8.n(var1.getEyeLocation(), var9)) {
            return false;
         } else {
            double var12 = var8.c(var9, var2);
            double var14 = var8.c(var9, var1);
            Block var16 = var8.a(var9, 0, -1, 0);
            double var17 = var8.aa(var1, var2) && var8.a(var1, var2, var16, var4, var6) ? 0.05 : 0.75;
            return var12 >= var17 && var8.j(var14, var1.getHealth() + Math.max(0.0, var1.getAbsorptionAmount()), var12);
         }
      }
   }

   int a(Location var1, double var2, Player var4, Player var5, sR var6, qQ var7, long var8) {
      if (var1 != null && var1.getWorld() != null) {
         int var10 = 0;

         for (EnderCrystal var12 : this.cQA.HZ().c(var1, var2)) {
            if (this.b(var4, var5, var7, var6, var12, var8)) {
               var10++;
            }
         }

         return var10;
      } else {
         return 0;
      }
   }

   boolean a(Player var1, Player var2, sR var3, qQ var4, long var5) {
      HashSet var7 = new HashSet();

      for (EnderCrystal var9 : this.cQA.HZ().a(var1, 3.0)) {
         if (this.b(var1, var2, var4, var3, var9, var5)) {
            var7.add(var9.getUniqueId());
         }
      }

      for (EnderCrystal var11 : this.cQA.HZ().a(var2, 3.0)) {
         if (this.b(var1, var2, var4, var3, var11, var5)) {
            var7.add(var11.getUniqueId());
         }
      }

      return var7.size() >= 3;
   }

   boolean j(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.cQA.y(var1, var2, var3, var4, var5) || this.cQA.h(var1, var2, var3, var4, var5);
   }

   EnderCrystal y0(Player var1) {
      rl var2 = this.cQA.HZ();
      Location var3 = var1.getLocation();
      double var4 = var3.getY();

      for (EnderCrystal var7 : var2.a(var1, 5.0)) {
         Location var8 = var7.getLocation();
         double var9 = var8.getY();
         double var11 = var2.h(var3, var8);
         double var13 = var9 - var4;
         if (var11 < 3.0 && var13 >= -0.5 && var13 <= 1.5) {
            double var15 = var2.c(var8, var1);
            if (var15 > var1.getHealth() * 0.4 || var15 > 8.0) {
               return var7;
            }
         }
      }

      return null;
   }

   EnderCrystal ak(Player var1, Player var2, qQ var3, sR var4, long var5) {
      rl var7 = this.cQA.HZ();
      double var8 = var2.getLocation().getY();
      sc var10 = var4.daM;
      if (var4.daN == var5 && var2.getUniqueId().equals(var4.daO) && var10 != null && var10.KB() == sd.BREAK_SAFE) {
         EnderCrystal var11 = var10.KM();
         if (var11 != null && var11.isValid() && !var11.isDead() && var1.getWorld().equals(var11.getWorld())) {
            return var11;
         }
      }

      if (var4.dbB != null) {
         Entity var28 = Bukkit.getEntity(var4.dbB);
         if (var28 instanceof EnderCrystal var12 && Bukkit.isOwnedByCurrentRegion(var28) && var28.isValid() && !var28.isDead()) {
            Location var13 = var12.getLocation();
            double var14 = var1.getEyeLocation().distance(var13);
            if (!(var14 > 4.5) && var7.a(var1, var13, var3) && var7.n(var1.getEyeLocation(), var13)) {
               Block var16 = var7.a(var13, 0, -1, 0);
               if (!var7.d(var4, var16, var5)) {
                  var7.o(var4);
                  return null;
               }

               double var17 = var16.getY() + 1.0;
               if (!var7.a(var1, var2, var16, var4, var5) && !var7.e(var17, var8)) {
                  var7.o(var4);
               } else {
                  double var19 = var7.c(var13, var2);
                  double var21 = var7.c(var13, var1);
                  if (var7.j(var21, var1.getHealth() + Math.max(0.0, var1.getAbsorptionAmount()), var19) && this.cQA.b(var1, var13, var16)) {
                     return var12;
                  }

                  var7.o(var4);
               }
            } else {
               var7.o(var4);
            }
         } else {
            var7.o(var4);
         }
      }

      EnderCrystal var29 = null;
      double var30 = -999.0;

      for (EnderCrystal var15 : var7.a(var1, 6.0)) {
         Location var32 = var15.getLocation();
         double var33 = var1.getEyeLocation().distance(var32);
         if (!(var33 > 4.5) && var7.a(var1, var32, var3) && var7.n(var1.getEyeLocation(), var32)) {
            Block var34 = var7.a(var32, 0, -1, 0);
            if (var7.d(var4, var34, var5)) {
               double var20 = var34.getY() + 1.0;
               if ((var7.a(var1, var2, var34, var4, var5) || var7.e(var20, var8)) && this.cQA.b(var1, var32, var34)) {
                  double var22 = var7.c(var32, var2);
                  double var24 = var7.c(var32, var1);
                  if (var7.j(var24, var1.getHealth() + Math.max(0.0, var1.getAbsorptionAmount()), var22) && !(var22 < 1.0)) {
                     double var26 = var22 * 2.0 - var24 * var3.Hw() * 1.5;
                     if (var22 >= var2.getHealth()) {
                        var26 += 200.0;
                     }

                     if (var26 > var30) {
                        var30 = var26;
                        var29 = var15;
                     }
                  }
               }
            }
         }
      }

      if (var29 == null || !(var30 > 1.5)) {
         return null;
      } else {
         return !var7.a(var4, var29, var5) ? null : var29;
      }
   }
}
