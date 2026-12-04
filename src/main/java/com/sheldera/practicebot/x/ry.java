package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import java.util.UUID;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.EnderCrystal;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

final class ry {
   private final rE cQp;

   ry(rE var1) {
      this.cQp = var1;
   }

   boolean a(ud var1, Player var2, qQ var3, sR var4, long var5) {
      rl var7 = this.cQp.HZ();
      PracticeBotPlugin var8 = this.cQp.Ia();
      if (var7.l(var4)) {
         return false;
      } else if (var7.r(var4, var5)) {
         return false;
      } else if (var7.d(var2, var4)) {
         return true;
      } else {
         EnderCrystal var9 = this.cQp.b(var2, var3);
         if (var9 == null) {
            return false;
         } else {
            Location var10 = var9.getLocation();
            if (!var7.a(var2, var10, var3)) {
               return false;
            } else if (!var7.o(var2.getEyeLocation(), var10.clone().add(0.0, 0.5, 0.0))) {
               return false;
            } else {
               long var11 = this.cQp.f(var3, var4);
               if (var5 - var4.cZv >= var11 && !var7.a(var3, var4, var5, "BREAK", false)) {
                  double var13 = var7.c(var10, var2);
                  Block var15 = var7.a(var10, 0, -1, 0);
                  double var16 = var7.h(var2.getLocation(), var10);
                  double var18 = var10.getY() - var2.getLocation().getY();
                  if (var16 < 1.25 && var18 > -0.75 && var18 < 2.05) {
                     return false;
                  } else if (!var7.b(var2, var10, var15)) {
                     return false;
                  } else {
                     sH var20 = var7.a(var2, var13, 0.0);
                     if (!var20.Jh()) {
                        return false;
                     } else if (!var7.a(var4, var9, var5)) {
                        return false;
                     } else {
                        var7.a(var4, var3, null, var5);
                        if (!var7.a(var2, Material.END_CRYSTAL)) {
                           var4.daB = false;
                           return false;
                        } else {
                           var7.a(var1, var2, var9, var4);
                           var2.attack(var9);
                           var2.swingMainHand();
                           var4.cZv = var5;
                           var7.d(var3, var4);
                           UUID var21 = var9.getUniqueId();
                           var8.BD().b(var2, () -> {
                              UUID var4x = var4.dbB;
                              if (var4x == null || var21.equals(var4x)) {
                                 var7.v0(var2);
                                 var4.daB = false;
                                 var4.dbC = false;
                                 var7.o(var4);
                              }
                           }, 1L);
                           return true;
                        }
                     }
                  }
               } else {
                  return false;
               }
            }
         }
      }
   }

   boolean a(ud var1, Player var2, Player var3, EnderCrystal var4, qQ var5, sR var6, long var7) {
      rl var9 = this.cQp.HZ();
      PracticeBotPlugin var10 = this.cQp.Ia();
      if (var9.l(var6)) {
         return false;
      } else if (var9.r(var6, var7)) {
         return false;
      } else {
         Location var11 = var2.getLocation();
         Location var12 = var4.getLocation();
         Vector var13 = var12.toVector().subtract(var11.toVector());
         var13.setY(0);
         if (var13.lengthSquared() < 0.01) {
            return false;
         } else {
            var13.normalize();
            Block var14 = null;

            for (double var15 = 0.5; var15 <= 1.5; var15 += 0.5) {
               Location var17 = var11.clone().add(var13.clone().multiply(var15));
               Block var18 = var9.ak(var17);
               if (var18.getType().isAir() && this.cQp.k(var2, var18)) {
                  Block var19 = this.cQp.HZ().a(var18, BlockFace.DOWN);
                  if (var19.getType() != Material.OBSIDIAN && var9.a(var18, var2, var3, var5, false)) {
                     var14 = var18;
                     break;
                  }
               }
            }

            if (var14 != null && var9.k(var2, Material.OBSIDIAN) && var9.d(var6, var5, var7)) {
               double var20 = var2.getEyeLocation().distance(var14.getLocation().add(0.5, 0.5, 0.5));
               if (var20 <= 4.5) {
                  var9.a(var6, var5, var3, var7);
                  var9.o(var6, var7);
                  var9.a(var2, Material.OBSIDIAN);
                  if (var14.getType().isAir() && this.cQp.k(var2, var14) && var9.a(var14, var2, var3, var5, false)) {
                     var9.c(var1, var2, var14.getLocation().add(0.5, 0.5, 0.5), var6);
                     var14.setType(Material.OBSIDIAN);
                     var9.IH();
                     var2.swingMainHand();
                     var9.m(var2, Material.OBSIDIAN);
                  }

                  var10.BD().b(var2, () -> {
                     var9.v0(var2);
                     var6.daB = false;
                  }, 1L);
                  return true;
               }
            }

            return false;
         }
      }
   }

   boolean l(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      rl var8 = this.cQp.HZ();
      if (this.cQp.HZ().r(var5, var6)) {
         if (!this.cQp.HZ().aa(var2, var3) && !this.cQp.HZ().d(var2, var3, var5) && !this.cQp.HZ().q(var5, var6)) {
            return false;
         }

         this.cQp.HZ().q(var5);
      }

      if (this.cQp.HZ().l(var5)) {
         return false;
      } else if (var5.dbC) {
         return false;
      } else if (this.cQp.HZ().d(var2, var5)) {
         return true;
      } else if (this.cQp.HZ().n(var5, var6)) {
         return false;
      } else {
         long var9 = this.cQp.f(var4, var5);
         if (var6 - var5.cZv < var9) {
            return false;
         } else {
            boolean var11 = var8.aa(var2, var3) || var8.d(var2, var3, var5) || var5.def;
            if (!var8.b(var2, var3, var11)) {
               return false;
            } else {
               EnderCrystal var12 = this.cQp.ak(var2, var3, var4, var5, var6);
               if (var12 == null) {
                  return false;
               } else {
                  boolean var13 = var8.aa(var2, var3) || var8.d(var2, var3, var5) || var5.def || var8.c(var12.getLocation(), var2) >= 5.0;
                  return var8.a(var4, var5, var6, "BREAK", var13) ? false : this.a(var1, var2, var12, var3, var4, var5, var6, var11 || var13);
               }
            }
         }
      }
   }

   boolean m(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      rl var8 = this.cQp.HZ();
      if (var8.r(var5, var6)) {
         return false;
      } else if (!var8.u(var2, var3)) {
         return false;
      } else if (var8.n(var5, var6)) {
         return false;
      } else if (this.l(var1, var2, var3, var4, var5, var6)) {
         return true;
      } else if (!this.cQp.a(var2, var3, var5, var4, var6) && var8.j(var1, var2, var3, var4, var5, var6)) {
         return true;
      } else {
         return var8.k(var4) && var8.a(var1, var2, var3, var4, var5, var6) ? true : this.v(var1, var2, var3, var4, var5, var6);
      }
   }

   boolean v(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      rl var8 = this.cQp.HZ();
      if (!var4.HB()) {
         return false;
      } else if (var6 - var5.dbL < 300L) {
         return false;
      } else {
         Block var9 = var8.v(var2, var3);
         if (var9 == null) {
            return false;
         } else {
            Location var10 = var9.getLocation().add(0.5, 0.5, 0.5);
            if (!var8.a(var2, var10, var4)) {
               return false;
            } else if (var2.getEyeLocation().distance(var10) > 5.25) {
               return false;
            } else if (!var8.a(var2.getEyeLocation(), var9, 5.25)) {
               return false;
            } else {
               var8.an(var1);
               var8.c(var2, var10);
               if (!var8.a(var2, Material.NETHERITE_PICKAXE, Material.DIAMOND_PICKAXE, Material.IRON_PICKAXE)) {
                  return false;
               } else if (var2.breakBlock(var9)) {
                  var2.swingMainHand();
                  var5.dbL = var6;
                  var5.cZv = var6;
                  var5.dai = 0L;
                  var8.x1(var2);
                  return true;
               } else {
                  var8.x1(var2);
                  return false;
               }
            }
         }
      }
   }

   boolean a(ud var1, Player var2, EnderCrystal var3, Player var4, qQ var5, sR var6, long var7) {
      return this.a(var1, var2, var3, var4, var5, var6, var7, false);
   }

   private boolean a(ud var1, Player var2, EnderCrystal var3, Player var4, qQ var5, sR var6, long var7, boolean var9) {
      rl var10 = this.cQp.HZ();
      PracticeBotPlugin var11 = this.cQp.Ia();
      if (var10.r(var6, var7)) {
         if (!var10.aa(var2, var4) && !var10.d(var2, var4, var6) && !var10.q(var6, var7)) {
            return false;
         }

         var10.q(var6);
      }

      if (!var3.isValid() || var3.isDead()) {
         var10.o(var6);
         return false;
      } else if (var4.isValid() && !var4.isDead()) {
         Location var12 = var3.getLocation();
         Block var13 = var10.a(var12, 0, -1, 0);
         double var14 = var13.getY() + 1.0;
         double var16 = var4.getLocation().getY();
         if (!var10.a(var2, var12, var5) && !var10.aa(var2, var4)) {
            var10.o(var6);
            return false;
         } else if (!var10.e(var14, var16)) {
            var10.o(var6);
            return false;
         } else {
            long var18 = this.cQp.f(var5, var6);
            if (var7 - var6.cZv < var18) {
               return false;
            } else if (!var10.a(var2, var4, var5, var3, var6, var7)) {
               rF var21 = var10.h(var2, var4, var13);
               var10.o(var6);
               return false;
            } else if (!var10.a(var2, var4, var3, var9)) {
               return false;
            } else if (!var10.a(var6, var3, var7)) {
               return false;
            } else {
               var10.a(var6, var5, var4, var7);
               if (!var10.a(var2, Material.END_CRYSTAL)) {
                  var6.daB = false;
                  return false;
               } else {
                  var10.a(var1, var2, var3, var6);
                  var10.b(var3);
                  var2.attack(var3);
                  var2.swingMainHand();
                  var6.cZv = var7;
                  var10.d(var5, var6);
                  UUID var20 = var3.getUniqueId();
                  var11.BD().b(var2, () -> {
                     UUID var6x = var6.dbB;
                     if (var6x == null || var20.equals(var6x)) {
                        var10.v0(var2);
                        var6.daB = false;
                        var6.dbC = false;
                        var10.o(var6);
                        var10.a(var1, var2, var4, var6, System.currentTimeMillis());
                     }
                  }, 1L);
                  return true;
               }
            }
         }
      } else {
         var10.o(var6);
         return false;
      }
   }

   boolean o(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      rl var8 = this.cQp.HZ();
      if (!var8.F(var3)) {
         return false;
      } else {
         this.cQp.f(var2, var3, var4, var5, var6);
         if (!var5.daJ && !var5.dbC) {
            double var9 = var2.getLocation().distance(var3.getLocation());
            if (var9 > 3.35) {
               return false;
            } else if (!var8.o(var2.getEyeLocation(), var3.getEyeLocation())) {
               return false;
            } else {
               var8.r(var5);
               var8.p(var5);
               boolean var11 = this.cQp.Ib().nextInt(100) < 55;
               if (var11) {
                  return var8.b(var1, var2, var3, var5, var6, var4) ? true : var8.c(var1, var2, var3, var5, var6, var4);
               } else {
                  return var8.c(var1, var2, var3, var5, var6, var4) ? true : var8.b(var1, var2, var3, var5, var6, var4);
               }
            }
         } else {
            return false;
         }
      }
   }
}
