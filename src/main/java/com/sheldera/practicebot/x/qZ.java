package com.sheldera.practicebot.x;

import org.bukkit.FluidCollisionMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.Vector;

final class qZ {
   private static final BlockFace[] cME = new BlockFace[]{BlockFace.NORTH, BlockFace.SOUTH, BlockFace.EAST, BlockFace.WEST};
   private final rd cMF;
   private final rl cMG;

   qZ(rd var1) {
      this.cMF = var1;
      this.cMG = var1.HZ();
   }

   boolean a(double var1, double var3, double var5, boolean var7, boolean var8, boolean var9, boolean var10) {
      if (!var8) {
         return false;
      } else if (!var7) {
         return true;
      } else {
         double var11 = var1 - var3;
         if (var11 < 1.25) {
            return false;
         } else if (var9 && var1 >= 3.25) {
            return true;
         } else {
            return var10 && var1 >= 4.25 && var5 >= 1.5 ? true : var1 >= 5.25 && var5 >= 2.0;
         }
      }
   }

   boolean a(sb var1, double var2, Player var4, Player var5, qQ var6, sR var7, long var8) {
      rl var10 = this.cMF.HZ();
      if (var1 == null) {
         return false;
      } else if (var1.Jr() >= var5.getHealth()) {
         return true;
      } else {
         boolean var11 = this.t(var4, var5);
         boolean var12 = var1.Kq() || this.q1(var5) || this.r0(var5);
         boolean var13 = var10.h(var5, var7) && var7.dbW > 0L && var8 - var7.dbW <= 980L;
         if (var13 && var2 > 1.5 && !var12 && !var11) {
            return false;
         } else if (!var12 && !var11 && var2 > 1.5 && !this.a(var1, var7, var8)) {
            return false;
         } else {
            double var14 = var1.Dk();
            if (var1.Ks()) {
               var14 += 9.5;
            }

            if (var1.Kq()) {
               var14 += 7.5;
            }

            if (var11) {
               var14 += 6.0;
            }

            if (var1.Kp()) {
               var14 += 4.0;
            }

            if (var1.Ko()) {
               var14 += 3.0;
            }

            if (var1.Kj()) {
               var14 += 0.75;
            }

            if (!var1.Kj()) {
               var14++;
            }

            if (var10.h(var4.getLocation(), var5.getLocation()) <= 3.25) {
               var14++;
            }

            if (var2 <= 0.0) {
               return true;
            } else if (var1.Kp() && !var12 && !var11 && var2 >= var14 + 2.0) {
               return false;
            } else {
               double var16 = var1.Ks() ? -2.5 : (!var1.Kq() && !var11 ? (var1.Kp() ? -0.5 : (var1.Ko() ? 0.0 : 4.0)) : -1.5);
               return var14 + var16 >= var2;
            }
         }
      }
   }

   boolean a(sb var1, sR var2, long var3) {
      if (var1 == null || var2 == null) {
         return false;
      } else if (!var1.Ko() && !var1.Ks() && !var1.Kp() && var3 >= var2.dbM) {
         long var5 = Math.floorDiv(var3, 750L);
         long var7 = var1.Km().getX() * 31L + var1.Km().getY() * 17L + var1.Km().getZ() * 13L;
         return Math.floorMod(var5 + var7, 2L) == 0L;
      } else {
         return true;
      }
   }

   double a(Player var1, Player var2, qQ var3, sR var4, long var5) {
      rl var7 = this.cMF.HZ();
      double var8 = this.b(var1, var2, var3);
      if (var7.q(var4, var5)) {
         Block var10 = var7.ak(var4.ddw);
         var8 = Math.max(var8, this.a(var1, var2, var3, var10) + 1.5);
      }

      if (var5 < var4.dbH && var4.dbI != null) {
         Block var11 = var7.ak(var4.dbI);
         var8 = Math.max(var8, this.a(var1, var2, var3, var11) + 2.0);
      }

      if (var7.i(var3) && var7.d(var4, var3, var5) && var7.k(var1, Material.OBSIDIAN) && !var4.daH && !var7.a(var1, var2, var4, var3, var5)) {
         var8 = Math.max(var8, this.a(var1, var2, var3));
      }

      if (var7.h(var1, var2, var3, var4, var5)) {
         var8 = Math.max(var8, 18.0);
      }

      return var8;
   }

   double a(Player var1, Player var2, qQ var3, Block var4) {
      rl var5 = this.cMF.HZ();
      if (var4 == null) {
         return -999.0;
      } else if (var4.getType() != Material.OBSIDIAN && var4.getType() != Material.BEDROCK) {
         return -999.0;
      } else if (var5.a(var4, var2, null, 0L) && !var5.j(var1, var4) && !var5.c(var4, var2)) {
         Location var6 = var4.getLocation().add(0.5, 1.0, 0.5);
         if (!(var1.getEyeLocation().distance(var6) > 4.5) && !(var1.getEyeLocation().distance(var6) < 0.8) && var5.n(var1.getEyeLocation(), var6)) {
            rF var7 = var5.h(var1, var2, var4);
            if (!var7.Jh()) {
               return -999.0;
            } else {
               double var8 = var7.Jr();
               double var10 = var7.Js();
               double var12 = var5.g(var1, var2, var4);
               if (var8 < var5.am(var12)) {
                  return -999.0;
               } else {
                  double var14 = var8 * var3.Hv() * 2.0 - var10 * var3.Hw() * 2.0;
                  if (var12 <= 1.0) {
                     var14 += 5.0;
                  }

                  if (var8 >= var2.getHealth()) {
                     var14 += 150.0;
                  }

                  return var14;
               }
            }
         } else {
            return -999.0;
         }
      } else {
         return -999.0;
      }
   }

   double a(Player var1, Player var2, qQ var3) {
      rl var4 = this.cMF.HZ();
      Location var5 = var2.getLocation();
      double var6 = var5.getY();
      double var8 = -999.0;

      for (int var10 = -3; var10 <= 3; var10++) {
         for (int var11 = -3; var11 <= 3; var11++) {
            for (int var12 = -3; var12 <= 2; var12++) {
               Block var13 = var4.c(var5.getWorld(), var5.getBlockX() + var10, var5.getBlockY() + var12, var5.getBlockZ() + var11);
               if (var13.getType().isAir()
                  && var4.k(var1, var13)
                  && var4.a(var13, var1, var2, var3, true, false)
                  && var4.a(var1, var2, var3, var13, 0.75, false, false, false)) {
                  double var14 = var1.getEyeLocation().distance(var13.getLocation().add(0.5, 0.5, 0.5));
                  if (!(var14 > 4.5) && !(var14 < 0.8)) {
                     Block var16 = var4.a(var13, BlockFace.UP);
                     Block var17 = var4.a(var16, BlockFace.UP);
                     if (var16.getType().isAir() && var17.getType().isAir()) {
                        Location var18 = var13.getLocation().add(0.5, 1.0, 0.5);
                        rF var19 = var4.h(var1, var2, var13);
                        if (var19.Jh()) {
                           double var20 = var19.Jr();
                           double var22 = var19.Js();
                           double var24 = var4.g(var1, var2, var13);
                           if (!(var20 < var4.am(var24))) {
                              double var26 = 1.75;
                              double var28 = var20 * var3.Hv() * 1.9 - var22 * var3.Hw() * 1.75 - var4.h(var13.getLocation(), var5) * 0.8 - var26;
                              if (this.q1(var2) || this.r0(var2)) {
                                 var28 += 2.0;
                              }

                              if (var4.h(var1.getLocation(), var5) <= 3.0) {
                                 var28++;
                              }

                              var8 = Math.max(var8, var28);
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      return var8;
   }

   boolean a(Player var1, Player var2, qQ var3, sR var4, long var5, Block var7, double var8) {
      rl var10 = this.cMF.HZ();
      if (var8 < 1.75) {
         return false;
      } else {
         boolean var11 = this.u(var1, var2);
         boolean var12 = this.q1(var2) || this.r0(var2) || var11 || this.a(var7, 1) >= 3;
         if (!var12) {
            return false;
         } else {
            double var13 = var10.h(var1.getLocation(), var2.getLocation());
            if (var11) {
               return var13 <= 7.0;
            } else if (!var10.a(var4, var3, var5) || var10.c(var4, var3, var5)) {
               return false;
            } else if (var10.l(var4, var5)) {
               return false;
            } else {
               return !var10.k(var1, Material.ENDER_PEARL) ? false : var13 >= 2.2 && var13 <= 7.0 && var5 >= var4.ddy;
            }
         }
      }
   }

   int a(Block var1, int var2) {
      rl var3 = this.cMF.HZ();
      if (var1 == null) {
         return 0;
      } else {
         int var4 = 0;

         for (int var5 = -var2; var5 <= var2; var5++) {
            for (int var6 = -var2; var6 <= var2; var6++) {
               for (int var7 = -var2; var7 <= var2; var7++) {
                  Block var8 = var3.a(var1, var5, var6, var7);
                  Material var9 = var8.getType();
                  if (!var9.isAir() && !var3.ab(var8) && !this.o(var9) && var9.isSolid()) {
                     var4++;
                  }
               }
            }
         }

         return var4;
      }
   }

   boolean o(Material var1) {
      return var1 == Material.OBSIDIAN
         || var1 == Material.BEDROCK
         || var1 == Material.CRYING_OBSIDIAN
         || var1 == Material.ANCIENT_DEBRIS
         || var1 == Material.RESPAWN_ANCHOR
         || var1 == Material.NETHERITE_BLOCK
         || var1 == Material.REINFORCED_DEEPSLATE;
   }

   boolean a(double var1, double var3, double var5, boolean var7) {
      rl var8 = this.cMF.HZ();
      double var9 = var7 ? 5.0 : 4.0;
      if (var1 >= var3 - var9) {
         return false;
      } else {
         return var1 > 9.0 ? false : var8.j(var1, var3, var5);
      }
   }

   double b(Location var1, Player var2) {
      return this.cMF.HZ().b(var1, var2);
   }

   double b(Player var1, Player var2, qQ var3) {
      rl var4 = this.cMF.HZ();
      Location var5 = var2.getLocation();
      int var6 = (int)Math.floor(var5.getY());
      double var7 = -999.0;
      Block var9 = var4.w1(var2);
      if (var9 != null) {
         var7 = Math.max(var7, this.a(var1, var2, var3, var9) + 2.5);
      }

      Block var10 = var4.z(var1, var2);
      if (var10 != null) {
         var7 = Math.max(var7, this.a(var1, var2, var3, var10) + 2.0);
      }

      for (int var11 = -3; var11 <= 3; var11++) {
         for (int var12 = -3; var12 <= 3; var12++) {
            for (int var13 = var6 - 5; var13 <= var6; var13++) {
               Block var14 = var4.c(var2.getWorld(), var5.getBlockX() + var11, var13, var5.getBlockZ() + var12);
               if ((var14.getType() == Material.OBSIDIAN || var14.getType() == Material.BEDROCK)
                  && var4.a(var14, var2, null, 0L)
                  && !var4.j(var1, var14)
                  && !var4.c(var14, var2)) {
                  Location var15 = var14.getLocation().add(0.5, 1.0, 0.5);
                  if (var4.f(var1, var2, var14) && !(var1.getEyeLocation().distance(var15) > 4.5) && var4.n(var1.getEyeLocation(), var15)) {
                     rF var16 = var4.h(var1, var2, var14);
                     if (var16.Jh()) {
                        double var17 = var16.Jr();
                        double var19 = var16.Js();
                        double var21 = var17 * var3.Hv() * 2.0 - var19 * var3.Hw() * 2.0;
                        if (var17 >= var2.getHealth()) {
                           var21 += 150.0;
                        }

                        var7 = Math.max(var7, var21);
                     }
                  }
               }
            }
         }
      }

      return var7;
   }

   boolean q1(Player var1) {
      Location var2 = var1.getLocation();
      Block var3 = this.cMG.ak(var2);
      Block var4 = this.cMG.a(var3, BlockFace.DOWN);
      if (!var4.getType().isSolid()) {
         return false;
      } else {
         int var5 = 0;

         for (BlockFace var9 : cME) {
            Block var10 = this.cMG.a(var3, var9);
            if (var10.getType().isSolid()) {
               var5++;
            }
         }

         return var5 >= 3;
      }
   }

   boolean r0(Player var1) {
      Location var2 = var1.getLocation();
      Block var3 = this.cMG.ak(var2);
      int var4 = 0;

      for (BlockFace var8 : cME) {
         Block var9 = this.cMG.a(var3, var8);
         Block var10 = this.cMG.a(var9, BlockFace.UP);
         if (var9.getType().isSolid() || var10.getType().isSolid()) {
            var4++;
         }
      }

      Block var11 = this.cMG.a(var3, BlockFace.UP);
      return var4 >= 2 || this.cMG.a(var11, BlockFace.UP).getType().isSolid();
   }

   boolean t(Player var1, Player var2) {
      rl var3 = this.cMF.HZ();
      if (var1 == null || var2 == null || !var1.getWorld().equals(var2.getWorld())) {
         return false;
      } else if (this.q1(var2) || this.r0(var2)) {
         return true;
      } else {
         return !var3.o(var1.getEyeLocation(), var2.getEyeLocation()) ? true : this.r1(var2) >= 3;
      }
   }

   int r1(Player var1) {
      if (var1 == null) {
         return 0;
      } else {
         Block var2 = this.cMG.ak(var1.getLocation());
         int var3 = 0;

         for (BlockFace var7 : cME) {
            Block var8 = this.cMG.a(var2, var7);
            Block var9 = this.cMG.a(var8, BlockFace.UP);
            if (this.p(var8.getType()) || this.p(var9.getType())) {
               var3++;
            }
         }

         Block var10 = this.cMG.a(var2, BlockFace.UP);
         if (this.p(this.cMG.a(var10, BlockFace.UP).getType())) {
            var3++;
         }

         return var3;
      }
   }

   boolean p(Material var1) {
      return var1.isSolid() && !var1.isAir();
   }

   boolean q(Material var1) {
      if (var1 == null || var1.isAir() || !var1.isSolid()) {
         return false;
      } else {
         return this.o(var1)
            ? false
            : var1 != Material.BARRIER
               && var1 != Material.COMMAND_BLOCK
               && var1 != Material.CHAIN_COMMAND_BLOCK
               && var1 != Material.REPEATING_COMMAND_BLOCK
               && var1 != Material.STRUCTURE_BLOCK
               && var1 != Material.JIGSAW
               && var1 != Material.END_PORTAL_FRAME;
      }
   }

   boolean u(Player var1, Player var2) {
      return this.v(var1, var2) != null;
   }

   boolean g(Player var1, Block var2) {
      if (var1 != null && var2 != null && this.q(var2.getType())) {
         Location var3 = var1.getLocation();
         return var3.getBlockX() == var2.getX() && (var3.getBlockY() == var2.getY() || var3.getBlockY() + 1 == var2.getY()) && var3.getBlockZ() == var2.getZ();
      } else {
         return false;
      }
   }

   boolean a(Player var1, Player var2, Block var3) {
      rl var4 = this.cMF.HZ();
      if (var1 != null && var2 != null && var3 != null) {
         Location var5 = var1.getEyeLocation();
         Location var6 = var2.getEyeLocation();
         Location var7 = var3.getLocation().add(0.5, 0.5, 0.5);
         double var8 = var5.distance(var6);
         double var10 = var5.distance(var7);
         if (var10 > Math.min(var8 + 0.35, 6.0)) {
            return false;
         } else if (!this.cMF.b(var5, var7, var3)) {
            return false;
         } else {
            Vector var12 = var6.toVector().subtract(var5.toVector());
            Vector var13 = var7.toVector().subtract(var5.toVector());
            if (!(var12.lengthSquared() < 0.01) && !(var13.lengthSquared() < 0.01)) {
               double var14 = var12.normalize().dot(var13.normalize());
               if (var14 < 0.72) {
                  return false;
               } else {
                  Vector var16 = var5.toVector().subtract(var2.getLocation().toVector()).setY(0.0);
                  Vector var17 = var7.toVector().subtract(var2.getLocation().toVector()).setY(0.0);
                  if (var16.lengthSquared() > 0.01 && var17.lengthSquared() > 0.01) {
                     double var18 = var16.normalize().dot(var17.normalize());
                     if (var18 < 0.35) {
                        return false;
                     }
                  }

                  return true;
               }
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   Block v(Player var1, Player var2) {
      rl var3 = this.cMF.HZ();
      if (var1 != null && var2 != null && var1.getWorld().equals(var2.getWorld())) {
         Location var4 = var2.getLocation();
         Block var5 = var3.ak(var4);
         Block var6 = var3.a(var5, BlockFace.UP);
         if (this.g(var2, var5)) {
            return var5;
         } else if (this.g(var2, var6)) {
            return var6;
         } else {
            Location var7 = var1.getEyeLocation();
            Location var8 = var2.getEyeLocation();
            Vector var9 = var8.toVector().subtract(var7.toVector());
            double var10 = var9.length();
            if (var10 > 0.1) {
               RayTraceResult var12 = var1.getWorld().rayTraceBlocks(var7, var9.normalize(), Math.min(var10, 6.5), FluidCollisionMode.NEVER, true);
               if (var12 != null && var12.getHitBlock() != null && this.q(var12.getHitBlock().getType()) && this.a(var1, var2, var12.getHitBlock())) {
                  return var12.getHitBlock();
               }
            }

            Block var33 = null;
            double var13 = -999.0;

            for (BlockFace var18 : new BlockFace[]{BlockFace.NORTH, BlockFace.SOUTH, BlockFace.EAST, BlockFace.WEST}) {
               for (int var19 = 0; var19 <= 1; var19++) {
                  Block var20 = var3.a(var5, var18);
                  Block var21 = var3.a(var20, 0, var19, 0);
                  if (this.q(var21.getType()) && this.a(var1, var2, var21)) {
                     Location var22 = var21.getLocation().add(0.5, 0.5, 0.5);
                     double var23 = var1.getEyeLocation().distance(var22);
                     double var25 = var3.h(var22, var4);
                     Vector var27 = var1.getLocation().toVector().subtract(var4.toVector()).setY(0.0);
                     Vector var28 = var22.toVector().subtract(var4.toVector()).setY(0.0);
                     double var29 = 0.0;
                     if (var27.lengthSquared() > 0.01 && var28.lengthSquared() > 0.01) {
                        var29 = var27.normalize().dot(var28.normalize());
                     }

                     double var31 = 7.0 - var23 - var25 * 1.35 + var29 * 2.5;
                     if (var31 > var13) {
                        var13 = var31;
                        var33 = var21;
                     }
                  }
               }
            }

            return var13 > -4.0 ? var33 : null;
         }
      } else {
         return null;
      }
   }

   boolean a(Player var1, Player var2, sb var3) {
      if (var3 == null) {
         return false;
      } else {
         return this.u(var1, var2) && !var3.Kq() ? false : var3.Kq() || this.q1(var2) || this.r0(var2);
      }
   }
}
