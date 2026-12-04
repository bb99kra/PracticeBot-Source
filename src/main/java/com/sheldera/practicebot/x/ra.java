package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.FluidCollisionMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.SoundCategory;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.data.type.RespawnAnchor;
import org.bukkit.entity.Player;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.Vector;

final class ra {
   private static final long cMH = 1200L;
   private static final long cMI = 12000L;
   private static final long cMJ = 900L;
   private static final long cMK = 650L;
   private static final long cML = 500L;
   private static final long cMM = 650L;
   private static final long cMN = 500L;
   private static final int cMO = 4096;
   private static final BlockFace[] cMP = new BlockFace[]{BlockFace.DOWN, BlockFace.NORTH, BlockFace.SOUTH, BlockFace.EAST, BlockFace.WEST};
   private static final double[][] cMQ = new double[][]{
      {0.0, 0.0, 0.0}, {0.28, 0.0, 0.0}, {-0.28, 0.0, 0.0}, {0.0, 0.0, 0.28}, {0.0, 0.0, -0.28}, {0.0, 0.28, 0.0}, {0.0, -0.28, 0.0}
   };
   private static final double[][] cMR = new double[][]{{0.0, 0.0}, {0.24, 0.0}, {-0.24, 0.0}, {0.0, 0.24}, {0.0, -0.24}};
   private final sL cMS = new sL(4096);
   private final rd cMT;

   ra(rd var1) {
      this.cMT = var1;
   }

   boolean a(ud var1, Player var2, Player var3, qQ var4, sR var5, sb var6, long var7) {
      rl var9 = this.cMT.HZ();
      PracticeBotPlugin var10 = this.cMT.Ia();
      if (!this.b(var2, var3, var6)) {
         return false;
      } else {
         boolean var11 = var6.Km().getType() == Material.RESPAWN_ANCHOR;
         this.a(var5, var6.Kj() ? var6.Kk() : var6.Kn());
         var9.b(var1, var2, var5.dbN, var5);
         if (!var11 && !var9.a(var2, var6.Kj() ? var6.Kk() : var6.Kn(), var4)) {
            return false;
         } else {
            boolean var12 = var5 != null && var7 <= var5.dci;
            this.a(var5, var6.Km(), var7, 1200L);
            var9.a(var5, var4, var3, var7);
            var5.dbS = true;
            var5.dbT = true;
            var5.daB = true;
            var5.dbK = var7;
            var5.cZu = var7;
            var5.dcf = 0;
            var5.dcg = 0L;
            var9.o(var5);
            var9.n(var5);
            this.a(var5, var6.Kj() ? var6.Kk() : var6.Kn());
            boolean var13 = var6.Km().getType() == Material.RESPAWN_ANCHOR && this.z(var6.Km());
            long var14 = this.c(var4);
            long var16 = var13 ? 0L : this.d(var4);
            long var18 = var13 ? this.g(var5, var7) : this.e(var4);
            Runnable var20 = () -> {
               if (var5.dbS && var9.F(var3)) {
                  this.a(var5, var6.Kn());
                  var9.b(var1, var2, var5.dbN, var5);
                  boolean var14x = var6.Km().getType() != Material.RESPAWN_ANCHOR;
                  if (var14x && !var9.a(var2, var6.Kn(), var4)) {
                     this.e(var2, var5);
                  } else if (!this.a(var2, var3, var6, true)) {
                     this.e(var2, var5);
                  } else {
                     if (var6.Km().getType() != Material.RESPAWN_ANCHOR) {
                        var9.a(var2, Material.RESPAWN_ANCHOR);
                        var6.Km().setType(Material.RESPAWN_ANCHOR, false);
                        this.cMT.Ic();
                        long var15 = System.currentTimeMillis();
                        this.a(var5, var6.Km(), var15, 1200L);
                        this.b(var5, var6.Km(), var15, 12000L);
                        var5.dci = Math.max(var5.dci, var15 + 900L);
                        var2.swingMainHand();
                     }

                     var10.BD().b(var2, () -> {
                        if (!var5.dbS || !var9.F(var3)) {
                           this.e(var2, var5);
                        } else if (!this.a(var2, var3, var6, false)) {
                           if (this.a(var1, var2, var3, var6, var4, var5, var12)) {
                              var5.cZv = System.currentTimeMillis();
                           }

                           this.e(var2, var5);
                        } else {
                           this.a(var5, var6.Kn());
                           var9.b(var1, var2, var5.dbN, var5);
                           if (!this.z(var6.Km())) {
                              var9.a(var2, Material.GLOWSTONE);
                              this.x(var6.Km());
                              var2.swingMainHand();
                           }

                           long var12xx = System.currentTimeMillis();
                           this.a(var5, var6.Km(), var12xx, 1200L);
                           if (this.a(var5, var6.Km(), var12xx) || this.b(var5, var6.Km(), var12xx)) {
                              this.b(var5, var6.Km(), var12xx, 12000L);
                           }

                           var5.dcj = Math.max(var5.dcj, var12xx + this.ab(var18));
                           var5.dci = Math.max(var5.dci, var12xx + 650L);
                           var10.BD().b(var2, () -> {
                              if (var5.dbS && var9.F(var3)) {
                                 boolean var10xx = this.a(var2, var3, var6, false);
                                 if (!var10xx) {
                                    var9.q(var5);
                                 }

                                 this.a(var5, var6.Kn());
                                 var9.b(var1, var2, var5.dbN, var5);
                                 boolean var11xx = this.a(var1, var2, var3, var6, var4, var5, var12);
                                 if (var11xx && var12 && var5 != null) {
                                    var5.dci = 0L;
                                 }

                                 if (var11xx && var6.Jr() >= 2.75) {
                                    var5.dbM = System.currentTimeMillis() + 900L;
                                 }

                                 if (var11xx) {
                                    var5.cZv = System.currentTimeMillis();
                                    if (var6.Ks() && this.cMT.a(var2, var3, var6)) {
                                       var10.BD().b(var2, () -> this.a(var1, var2, var3, var4, var5, var6), 2L);
                                    }
                                 }

                                 this.e(var2, var5);
                              } else {
                                 this.e(var2, var5);
                              }
                           }, var18);
                        }
                     }, var16);
                  }
               } else {
                  this.e(var2, var5);
               }
            };
            if (var6.Kj()) {
               this.a(var5, var6.Kk());
               if (!var9.a(var2, var5.dbN, var4)) {
                  this.e(var2, var5);
                  return false;
               }

               var9.b(var1, var2, var5.dbN, var5);
               var9.a(var2, Material.GLOWSTONE);
               var6.Kl().setType(Material.GLOWSTONE, false);
               var2.swingMainHand();
               var10.BD().b(var2, var20, var14);
            } else {
               var20.run();
            }

            return true;
         }
      }
   }

   long c(qQ var1) {
      return switch (var1.Hs()) {
         case PRO -> this.af(2L, 3L);
         case HARD -> this.af(3L, 4L);
         case MEDIUM -> this.af(4L, 5L);
         default -> this.af(5L, 7L);
      };
   }

   long d(qQ var1) {
      return switch (var1.Hs()) {
         case PRO -> this.af(2L, 3L);
         case HARD -> this.af(3L, 4L);
         case MEDIUM -> this.af(4L, 6L);
         default -> this.af(6L, 8L);
      };
   }

   long e(qQ var1) {
      return switch (var1.Hs()) {
         case PRO -> this.af(2L, 4L);
         case HARD -> this.af(3L, 5L);
         case MEDIUM -> this.af(5L, 7L);
         default -> this.af(7L, 10L);
      };
   }

   private long g(sR var1, long var2) {
      if (var1 != null && var1.dcj > var2) {
         long var4 = var1.dcj - var2;
         return Math.max(1L, (var4 + 49L) / 50L);
      } else {
         return 0L;
      }
   }

   private long ab(long var1) {
      return Math.max(0L, var1) * 50L;
   }

   long af(long var1, long var3) {
      return var3 <= var1 ? var1 : var1 + this.cMT.Ib().nextInt((int)(var3 - var1 + 1L));
   }

   boolean b(Player var1, Player var2, Block var3) {
      return this.a(var1, var2, var3, true);
   }

   boolean a(Player var1, Player var2, Block var3, boolean var4) {
      rl var5 = this.cMT.HZ();
      if (var3 != null && this.w(var3)) {
         if (!var5.ab(var3) && (!var5.ac(var3) || this.v(var3))) {
            if (!this.u(var3)) {
               return false;
            } else if (!this.a(var1, var3, 4.15)) {
               return false;
            } else if (!var5.aa(var3)) {
               return false;
            } else {
               return !this.a(var3, var1) && !this.a(var3, var2) ? !var4 || this.cMT.a(var3, 1, 1) < 2 : false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   boolean c(Player var1, Player var2, Block var3) {
      if (var1 == null || var2 == null || var3 == null || var3.getType() != Material.RESPAWN_ANCHOR) {
         return false;
      } else if (!this.w(var1, var2)) {
         return false;
      } else {
         return !this.a(var3, var1) && !this.a(var3, var2) ? this.h(var1, var3) || this.i(var1, var3) : false;
      }
   }

   boolean d(Player var1, Player var2, Block var3) {
      rl var4 = this.cMT.HZ();
      if (var3 != null && this.w(var3)) {
         if (!var4.ab(var3) && (!var4.ac(var3) || this.v(var3))) {
            if (!this.u(var3)) {
               return false;
            } else if (!var4.aa(var3)) {
               return false;
            } else {
               return !this.a(var3, var1) && !this.a(var3, var2) ? this.a(var1, var3, 3.15) : false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   boolean a(Player var1, Block var2, double var3) {
      rl var5 = this.cMT.HZ();
      if (var1 != null && var2 != null && var2.getWorld() != null && var1.getWorld().equals(var2.getWorld())) {
         Location var6 = var2.getLocation().add(0.5, 0.5, 0.5);
         double var7 = var1.getEyeLocation().distance(var6);
         if (var7 > var3 || var7 < 0.95) {
            return false;
         } else {
            return var5.h(var1.getLocation(), var6) > var3 ? false : this.b(var1, var2, var3);
         }
      } else {
         return false;
      }
   }

   boolean h(Player var1, Block var2) {
      rl var3 = this.cMT.HZ();
      if (var1 == null || var2 == null || var2.getType() != Material.RESPAWN_ANCHOR) {
         return false;
      } else if (var2.getWorld() != null && var1.getWorld().equals(var2.getWorld())) {
         Location var4 = var2.getLocation().add(0.5, 0.5, 0.5);
         double var5 = var1.getEyeLocation().distance(var4);
         if (var5 > 4.15 || var5 < 0.95) {
            return false;
         } else {
            return var3.h(var1.getLocation(), var4) > 4.15 ? false : this.a(var1.getEyeLocation(), var2, 4.15);
         }
      } else {
         return false;
      }
   }

   boolean i(Player var1, Block var2) {
      if (var1 != null && var2 != null && var2.getWorld() != null && var1.getWorld().equals(var2.getWorld())) {
         Location var3 = var2.getLocation().add(0.5, 0.5, 0.5);
         double var4 = 5.050000000000001;
         return var1.getEyeLocation().distance(var3) <= var4 && this.cMT.HZ().h(var1.getLocation(), var3) <= var4 && this.a(var1.getEyeLocation(), var2, var4);
      } else {
         return false;
      }
   }

   boolean a(Player var1, sb var2) {
      return this.h(var1, var2.Km()) ? true : var2.Kj() && this.a(var1, var2.Km(), var2.Kl());
   }

   boolean a(Player var1, Block var2, Block var3) {
      rl var4 = this.cMT.HZ();
      if (var1 != null && var2 != null && var3 != null) {
         if (var2.getWorld() == null || !var1.getWorld().equals(var2.getWorld())) {
            return false;
         } else if (var3.getWorld() != null && var1.getWorld().equals(var3.getWorld())) {
            Location var5 = var2.getLocation().add(0.5, 0.5, 0.5);
            Location var6 = var3.getLocation().add(0.5, 0.5, 0.5);
            if (var1.getEyeLocation().distance(var5) > 4.15 || var4.h(var1.getLocation(), var5) > 4.15) {
               return false;
            } else if (var1.getEyeLocation().distance(var6) > 3.9) {
               return false;
            } else {
               return !this.b(var1, var3, var2) ? false : this.a(var1.getEyeLocation(), var3, 3.9);
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   boolean b(Player var1, Block var2, double var3) {
      rl var5 = this.cMT.HZ();
      if (var1 != null && var2 != null && var2.getWorld() != null && var1.getWorld().equals(var2.getWorld())) {
         Location var6 = var1.getEyeLocation();
         double var7 = var3 * var3;

         for (BlockFace var12 : cMP) {
            Block var13 = var5.a(var2, var12);
            if (var13.getType().isSolid() && !var5.ab(var13)) {
               BlockFace var14 = var12.getOppositeFace();
               double var15 = var13.getX() + 0.5 + var14.getModX() * 0.5;
               double var17 = var13.getY() + 0.5 + var14.getModY() * 0.5;
               double var19 = var13.getZ() + 0.5 + var14.getModZ() * 0.5;

               for (double[] var24 : cMR) {
                  double var25 = var15;
                  double var27 = var17;
                  double var29 = var19;
                  if (var14 == BlockFace.UP || var14 == BlockFace.DOWN) {
                     var25 = var15 + var24[0];
                     var29 = var19 + var24[1];
                  } else if (var14 != BlockFace.NORTH && var14 != BlockFace.SOUTH) {
                     var29 = var19 + var24[0];
                     var27 = var17 + var24[1];
                  } else {
                     var25 = var15 + var24[0];
                     var27 = var17 + var24[1];
                  }

                  if (a(var6, var25, var27, var29) <= var7 && this.a(var6, var25, var27, var29, var13, var14)) {
                     return true;
                  }
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   boolean a(Location var1, Block var2, double var3) {
      double var5 = var2.getX() + 0.5;
      double var7 = var2.getY() + 0.5;
      double var9 = var2.getZ() + 0.5;
      double var11 = var3 * var3;

      for (double[] var16 : cMQ) {
         double var17 = var5 + var16[0];
         double var19 = var7 + var16[1];
         double var21 = var9 + var16[2];
         if (a(var1, var17, var19, var21) <= var11 && this.a(var1, var17, var19, var21, var2, null, false)) {
            return true;
         }
      }

      return false;
   }

   boolean b(Location var1, Location var2, Block var3) {
      return var1 != null && var2 != null && var3 != null && var1.getWorld() != null && var1.getWorld() == var2.getWorld()
         ? this.a(var1, var2.getX(), var2.getY(), var2.getZ(), var3, null, false)
         : false;
   }

   private boolean a(Location var1, double var2, double var4, double var6, Block var8, BlockFace var9, boolean var10) {
      if (var1 != null && var8 != null && var1.getWorld() != null && var1.getWorld() == var8.getWorld()) {
         double var11 = var2 - var1.getX();
         double var13 = var4 - var1.getY();
         double var15 = var6 - var1.getZ();
         double var17 = Math.sqrt(var11 * var11 + var13 * var13 + var15 * var15);
         if (var17 < 0.1) {
            return true;
         } else {
            int var19 = Bukkit.getCurrentTick();
            UUID var20 = var1.getWorld().getUID();
            int var21 = sL.an(var1.getX());
            int var22 = sL.an(var1.getY());
            int var23 = sL.an(var1.getZ());
            int var24 = sL.an(var2);
            int var25 = sL.an(var4);
            int var26 = sL.an(var6);
            double var27 = var17 + (var9 == null ? 0.02 : 0.03);
            int var29 = sL.an(var27);
            int var30 = var9 == null ? Integer.MIN_VALUE : var9.ordinal();
            int var31 = var10 ? 1 : 0;
            int var32 = this.cMS.a(var19, var20, var21, var22, var23, var24, var25, var26, var29, var8.getX(), var8.getY(), var8.getZ(), var30, var31);
            if (var32 != -1) {
               return var32 == 1;
            } else {
               RayTraceResult var33 = var1.getWorld()
                  .rayTraceBlocks(var1, new Vector(var11 / var17, var13 / var17, var15 / var17), var27, FluidCollisionMode.NEVER, true);
               boolean var34 = var33 == null && var10;
               if (var33 != null) {
                  Block var35 = var33.getHitBlock();
                  var34 = var35 != null
                     && var35.getWorld().equals(var8.getWorld())
                     && var35.getX() == var8.getX()
                     && var35.getY() == var8.getY()
                     && var35.getZ() == var8.getZ()
                     && (var9 == null || var33.getHitBlockFace() == var9);
               }

               this.cMS.a(var19, var20, var21, var22, var23, var24, var25, var26, var29, var8.getX(), var8.getY(), var8.getZ(), var30, var31, var34);
               return var34;
            }
         }
      } else {
         return false;
      }
   }

   private boolean b(Location var1, Location var2, Block var3, BlockFace var4) {
      return var1 != null && var2 != null && var3 != null && var4 != null && var1.getWorld() != null && var1.getWorld() == var2.getWorld()
         ? this.a(var1, var2.getX(), var2.getY(), var2.getZ(), var3, var4, false)
         : false;
   }

   private boolean a(Location var1, double var2, double var4, double var6, Block var8, BlockFace var9) {
      return this.a(var1, var2, var4, var6, var8, var9, false);
   }

   private static double a(Location var0, double var1, double var3, double var5) {
      double var7 = var1 - var0.getX();
      double var9 = var3 - var0.getY();
      double var11 = var5 - var0.getZ();
      return var7 * var7 + var9 * var9 + var11 * var11;
   }

   int a(Block var1, int var2, int var3) {
      if (var1 != null && var1.getWorld() != null) {
         int var4 = 0;
         World var5 = var1.getWorld();
         int var6 = Math.max(var5.getMinHeight(), var1.getY() - Math.max(0, var3));
         int var7 = Math.min(var5.getMaxHeight() - 1, var1.getY() + Math.max(0, var3));
         int var8 = Math.max(0, var2);

         for (int var9 = -var8; var9 <= var8; var9++) {
            for (int var10 = var6; var10 <= var7; var10++) {
               for (int var11 = -var8; var11 <= var8; var11++) {
                  if (this.cMT.HZ().c(var5, var1.getX() + var9, var10, var1.getZ() + var11).getType() == Material.RESPAWN_ANCHOR) {
                     var4++;
                  }
               }
            }
         }

         return var4;
      } else {
         return 0;
      }
   }

   Block e(Player var1, Player var2, Block var3) {
      Location var4 = var3.getLocation().add(0.5, 0.5, 0.5);
      BlockFace var5 = this.m(var4, var1.getLocation());
      if (var5 == null) {
         return null;
      } else {
         Block var6 = this.cMT.HZ().a(var3, var5);
         if (!this.d(var1, var2, var6)) {
            return null;
         } else if (!this.b(var1, var6, var3)) {
            return null;
         } else {
            Vector var7 = var6.getLocation().add(0.5, 0.5, 0.5).toVector().subtract(var4.toVector());
            Vector var8 = var2.getLocation().toVector().subtract(var4.toVector());
            var7.setY(0.0);
            var8.setY(0.0);
            return var7.lengthSquared() > 0.0 && var8.lengthSquared() > 0.0 && var7.normalize().dot(var8.normalize()) > 0.25 ? null : var6;
         }
      }
   }

   boolean b(Player var1, Block var2, Block var3) {
      rl var4 = this.cMT.HZ();
      Location var5 = var1.getLocation();
      Location var6 = var2.getLocation().add(0.5, 0.5, 0.5);
      Location var7 = var3.getLocation().add(0.5, 0.5, 0.5);
      double var8 = var4.h(var5, var6);
      if (!(var8 < 0.55) && !(var8 > 1.85)) {
         Vector var10 = var6.toVector().subtract(var5.toVector());
         Vector var11 = var7.toVector().subtract(var6.toVector());
         var10.setY(0.0);
         var11.setY(0.0);
         return !(var10.lengthSquared() < 0.01) && !(var11.lengthSquared() < 0.01) ? var10.normalize().dot(var11.normalize()) >= 0.88 : false;
      } else {
         return false;
      }
   }

   BlockFace m(Location var1, Location var2) {
      if (var1 != null && var2 != null && var1.getWorld() == var2.getWorld()) {
         double var3 = var2.getX() - var1.getX();
         double var5 = var2.getZ() - var1.getZ();
         if (Math.abs(var3) < 0.001 && Math.abs(var5) < 0.001) {
            return null;
         } else if (Math.abs(var3) >= Math.abs(var5)) {
            return var3 >= 0.0 ? BlockFace.EAST : BlockFace.WEST;
         } else {
            return var5 >= 0.0 ? BlockFace.SOUTH : BlockFace.NORTH;
         }
      } else {
         return null;
      }
   }

   boolean u(Block var1) {
      rl var2 = this.cMT.HZ();

      for (BlockFace var6 : cMP) {
         Block var7 = var2.a(var1, var6);
         if (var7.getType().isSolid() && !var2.ab(var7)) {
            return true;
         }
      }

      return false;
   }

   private boolean v(Block var1) {
      Material var2 = var1.getType();
      return var2 == Material.FIRE || var2 == Material.SOUL_FIRE;
   }

   boolean w(Block var1) {
      Material var2 = var1.getType();
      return var2.isAir()
         || var2 == Material.FIRE
         || var2 == Material.SOUL_FIRE
         || var2 == Material.SHORT_GRASS
         || var2 == Material.TALL_GRASS
         || var2 == Material.SNOW;
   }

   boolean a(Block var1, Player var2) {
      if (var1 != null && var2 != null) {
         Location var3 = var2.getLocation();
         double var4 = var1.getX() + 0.5;
         double var6 = var1.getZ() + 0.5;
         double var8 = Math.sqrt(Math.pow(var4 - var3.getX(), 2.0) + Math.pow(var6 - var3.getZ(), 2.0));
         if (var8 > 0.82) {
            return false;
         } else {
            int var10 = var1.getY();
            int var11 = (int)Math.floor(var3.getY());
            return var10 >= var11 && var10 <= var11 + 1;
         }
      } else {
         return false;
      }
   }

   private void a(sR var1, Block var2, long var3, long var5) {
      if (var1 != null && var2 != null && var2.getWorld() != null) {
         var1.dbO = var2.getLocation().clone();
         var1.dbP = Math.max(var1.dbP, var3 + Math.max(500L, var5));
      }
   }

   private void b(sR var1, Block var2, long var3, long var5) {
      if (var1 != null && var2 != null && var2.getWorld() != null) {
         var1.dbQ = var2.getLocation().clone();
         var1.dbR = Math.max(var1.dbR, var3 + Math.max(1000L, var5));
      }
   }

   private boolean a(sR var1, Block var2, long var3) {
      if (var1 != null && var2 != null && var1.dbQ != null) {
         return var3 <= var1.dbR && var1.dbQ.getWorld() != null && var2.getWorld() != null && var1.dbQ.getWorld().equals(var2.getWorld())
            ? var1.dbQ.getBlockX() == var2.getX() && var1.dbQ.getBlockY() == var2.getY() && var1.dbQ.getBlockZ() == var2.getZ()
            : false;
      } else {
         return false;
      }
   }

   private boolean b(sR var1, Block var2, long var3) {
      if (var1 != null && var2 != null && var1.dbO != null) {
         return var3 <= var1.dbP && var1.dbO.getWorld() != null && var2.getWorld() != null && var1.dbO.getWorld().equals(var2.getWorld())
            ? var1.dbO.getBlockX() == var2.getX() && var1.dbO.getBlockY() == var2.getY() && var1.dbO.getBlockZ() == var2.getZ()
            : false;
      } else {
         return false;
      }
   }

   private void a(sR var1, Block var2) {
      if (var1 != null && var2 != null && this.b(var1, var2, System.currentTimeMillis())) {
         if (var2.getType() != Material.RESPAWN_ANCHOR) {
            var1.dbO = null;
            var1.dbP = 0L;
            if (var1.dbQ != null
               && var1.dbQ.getWorld() != null
               && var1.dbQ.getWorld().equals(var2.getWorld())
               && var1.dbQ.getBlockX() == var2.getX()
               && var1.dbQ.getBlockY() == var2.getY()
               && var1.dbQ.getBlockZ() == var2.getZ()) {
               var1.dbQ = null;
               var1.dbR = 0L;
            }
         }
      }
   }

   boolean b(Player var1, Player var2, sb var3) {
      rl var4 = this.cMT.HZ();
      var4.E(var1);
      boolean var5 = var3.Km().getType() == Material.RESPAWN_ANCHOR;
      boolean var6 = var5 && this.z(var3.Km());
      boolean var7 = var6 || var4.l(var1, Material.GLOWSTONE) >= 1;
      return this.w(var1, var2)
         && var7
         && (var5 ? this.c(var1, var2, var3.Km()) : var4.l(var1, Material.RESPAWN_ANCHOR) >= 1 && this.b(var1, var2, var3.Km()))
         && (!var3.Kj() || this.d(var1, var2, var3.Kl()));
   }

   boolean a(Player var1, Player var2, sb var3, boolean var4) {
      rl var5 = this.cMT.HZ();
      if (!this.w(var1, var2)) {
         return false;
      } else {
         var5.E(var1);
         if (var4) {
            return (!var3.Kj() || var3.Kl().getType() == Material.GLOWSTONE)
               && (var3.Km().getType() == Material.RESPAWN_ANCHOR ? this.c(var1, var2, var3.Km()) : this.b(var1, var2, var3.Km()));
         } else {
            boolean var6 = var3.Km().getType() == Material.RESPAWN_ANCHOR && this.z(var3.Km());
            return (!var3.Kj() || var3.Kl().getType() == Material.GLOWSTONE)
               && var3.Km().getType() == Material.RESPAWN_ANCHOR
               && this.a(var1, var3)
               && (var6 || var5.l(var1, Material.GLOWSTONE) >= 1);
         }
      }
   }

   boolean w(Player var1, Player var2) {
      return var1 != null
         && var2 != null
         && Bukkit.isOwnedByCurrentRegion(var2)
         && var1.isValid()
         && var2.isValid()
         && !var1.isDead()
         && !var2.isDead()
         && var1.getWorld().equals(var2.getWorld())
         && this.cMT.i(var1.getWorld());
   }

   boolean a(Player var1, Player var2, sb var3, qQ var4) {
      rl var5 = this.cMT.HZ();
      if (var1 == null || var2 == null || var3 == null) {
         return false;
      } else if (!this.w(var1, var2)) {
         return false;
      } else if (var3.Km().getType() == Material.RESPAWN_ANCHOR && this.z(var3.Km())) {
         if (var3.Kn().distance(var2.getLocation().add(0.0, 1.0, 0.0)) > 8.0) {
            return var3.Kj() ? this.a(var1, var3.Km(), var3.Kl()) : this.h(var1, var3.Km());
         } else {
            double var6 = this.cMT.b(var3.Kn(), var2);
            double var8 = this.cMT.b(var3.Kn(), var1);
            double var10 = var3.Kj() ? var8 * 0.48 : var8;
            double var12 = var1.getHealth() + Math.max(0.0, var1.getAbsorptionAmount());
            double var14 = Math.max(var6, var3.Jr());
            boolean var16 = this.s0(var1) && var14 >= 0.05;
            if (!var16 && var10 >= var12 - (var3.Ko() ? 2.0 : 1.0)) {
               return false;
            } else {
               return !var16 && !this.cMT.a(var10, var12, var14, var3.Ko()) && var10 > Math.max(1.5, var6 * 1.35) ? false : var14 >= 0.05 || var10 <= 0.75;
            }
         }
      } else {
         return false;
      }
   }

   private boolean s0(Player var1) {
      return var1 == null
         ? false
         : var1.getInventory().getItemInMainHand().getType() == Material.TOTEM_OF_UNDYING
            || var1.getInventory().getItemInOffHand().getType() == Material.TOTEM_OF_UNDYING;
   }

   private boolean a(ud var1, Player var2, Player var3, sb var4, qQ var5, sR var6, boolean var7) {
      rl var8 = this.cMT.HZ();
      if (var2 != null && var4 != null && var4.Km() != null) {
         if (var4.Km().getType() != Material.RESPAWN_ANCHOR) {
            return false;
         } else if (!this.cMT.i(var4.Km().getWorld())) {
            return false;
         } else {
            boolean var9 = this.b(var2, var4);
            boolean var10 = this.a(var2, var4) || var9;
            if (!var10) {
               if (var6 != null) {
                  long var19 = System.currentTimeMillis();
                  this.a(var6, var4.Km(), var19, 1200L);
                  if (this.z(var4.Km())) {
                     var6.dci = Math.max(var6.dci, var19 + 500L);
                  }
               }

               return false;
            } else {
               boolean var11 = var6 != null && (this.a(var6, var4.Km(), System.currentTimeMillis()) || this.b(var6, var4.Km(), System.currentTimeMillis()));
               boolean var12 = false;
               if (!this.z(var4.Km())) {
                  if (var8.l(var2, Material.GLOWSTONE) < 1) {
                     return false;
                  }

                  var8.b(var1, var2, var4.Kn(), var6);
                  var8.a(var2, Material.GLOWSTONE);
                  this.x(var4.Km());
                  var2.swingMainHand();
                  if (var11) {
                     this.b(var6, var4.Km(), System.currentTimeMillis(), 12000L);
                  }

                  var12 = true;
               }

               if (var6 != null) {
                  long var13 = System.currentTimeMillis();
                  this.a(var6, var4.Km(), var13, 1200L);
                  if (var12) {
                     long var15 = this.ab(this.e(var5));
                     var6.dcj = Math.max(var6.dcj, var13 + var15);
                  }

                  var6.dci = Math.max(var6.dci, var13 + 650L);
               }

               if (!this.z(var4.Km())) {
                  return false;
               } else {
                  long var20 = System.currentTimeMillis();
                  if (var6 != null && var6.dcj > var20) {
                     var6.dci = Math.max(var6.dci, var6.dcj + 500L);
                     return false;
                  } else {
                     boolean var21 = this.c(var2, var3, var4);
                     boolean var16 = var6 != null && (this.b(var6, var4.Km(), var20) || this.a(var6, var4.Km(), var20));
                     boolean var17 = this.a(var2, var3, var4, var5) || this.d(var2, var3, var4) || var16 && var21 || var7 && var21;
                     if (!var17) {
                        if (var6 != null && var21) {
                           var6.dci = Math.max(var6.dci, System.currentTimeMillis() + 650L);
                        }

                        return false;
                     } else {
                        var8.b(var1, var2, var4.Kn(), var6);
                        var8.a(var2, Material.RESPAWN_ANCHOR, Material.GLOWSTONE, Material.END_CRYSTAL);
                        var2.swingMainHand();
                        boolean var18 = this.c(var2, var4);
                        if (var18) {
                           if (var6 != null) {
                              var6.dcj = 0L;
                           }

                           this.a(var6, var4.Km());
                        }

                        if (!var18 && var6 != null && var4.Km().getType() == Material.RESPAWN_ANCHOR) {
                           var6.dci = Math.max(var6.dci, System.currentTimeMillis() + 500L);
                        }

                        return var18;
                     }
                  }
               }
            }
         }
      } else {
         return false;
      }
   }

   private boolean b(Player var1, sb var2) {
      if (var1 != null && var2 != null && var2.Km() != null && var2.Km().getWorld() != null) {
         if (!var1.getWorld().equals(var2.Km().getWorld())) {
            return false;
         } else {
            Location var3 = var2.Kn();
            if (var3 == null) {
               var3 = var2.Km().getLocation().add(0.5, 0.5, 0.5);
            }

            double var4 = 5.050000000000001;
            return var1.getEyeLocation().distance(var3) <= var4
               && this.cMT.HZ().h(var1.getLocation(), var3) <= var4
               && this.a(var1.getEyeLocation(), var2.Km(), var4);
         }
      } else {
         return false;
      }
   }

   private boolean c(Player var1, Player var2, sb var3) {
      if (var1 != null && var3 != null && var3.Km() != null && var3.Km().getType() == Material.RESPAWN_ANCHOR) {
         Location var4 = var3.Kn();
         if (var4 == null) {
            var4 = var3.Km().getLocation().add(0.5, 0.5, 0.5);
         }

         double var5 = var2 != null && var2.isValid() && !var2.isDead() && var1.getWorld().equals(var2.getWorld()) ? this.cMT.b(var4, var2) : 0.0;
         double var7 = this.cMT.b(var4, var1);
         double var9 = var3.Kj() ? var7 * 0.48 : var7;
         double var11 = var1.getHealth() + Math.max(0.0, var1.getAbsorptionAmount());
         return var9 >= var11 - (var3.Ko() ? 2.0 : 1.0)
            ? false
            : this.cMT.a(var9, var11, Math.max(var5, var3.Jr()), var3.Ko()) || var9 <= Math.max(1.5, Math.max(var5, var3.Jr()) * 1.35);
      } else {
         return false;
      }
   }

   private boolean d(Player var1, Player var2, sb var3) {
      if (var1 != null && var3 != null && var3.Km() != null && var3.Km().getType() == Material.RESPAWN_ANCHOR) {
         Location var4 = var3.Kn();
         if (var4 == null) {
            var4 = var3.Km().getLocation().add(0.5, 0.5, 0.5);
         }

         double var5 = var2 != null && var2.isValid() && !var2.isDead() && var1.getWorld().equals(var2.getWorld()) ? this.cMT.b(var4, var2) : 0.0;
         double var7 = this.cMT.b(var4, var1);
         double var9 = var3.Kj() ? var7 * 0.48 : var7;
         double var11 = var1.getHealth() + Math.max(0.0, var1.getAbsorptionAmount());
         if (var9 >= var11 - (var3.Ko() ? 2.0 : 1.0)) {
            return false;
         } else {
            return !this.cMT.a(var9, var11, Math.max(var5, var3.Jr()), var3.Ko()) && var9 > Math.max(1.5, Math.max(var5, var3.Jr()) * 1.35)
               ? false
               : var3.Jr() >= 0.05 || var5 >= 0.05 || var9 <= 0.75 || var3.Ks() || var3.Kq() || var3.Kp();
         }
      } else {
         return false;
      }
   }

   boolean c(Player var1, sb var2) {
      World var3 = var2.Kn().getWorld();
      if (var3 != null && this.cMT.i(var3)) {
         if (var2.Km().getType() == Material.RESPAWN_ANCHOR && this.z(var2.Km())) {
            BlockData var4 = var2.Km().getBlockData();
            var2.Km().setType(Material.AIR, false);
            this.cMT.Ic();
            this.cMT.HZ().ai(var2.Kn());
            boolean var5 = var3.createExplosion(var2.Kn(), 5.0F, true, true);
            if (!var5 && var2.Km().getType().isAir()) {
               var2.Km().setBlockData(var4, false);
               this.cMT.Ic();
            }

            return var5;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   void x(Block var1) {
      if (var1.getType() == Material.RESPAWN_ANCHOR) {
         if (var1.getBlockData() instanceof RespawnAnchor var2) {
            boolean var4 = var2.getCharges() > 0;
            var2.setCharges(Math.max(1, var2.getCharges()));
            var1.setBlockData(var2, false);
            if (!var4) {
               this.y(var1);
            }
         }
      }
   }

   private void y(Block var1) {
      if (var1 != null && var1.getWorld() != null) {
         var1.getWorld().playSound(var1.getLocation().add(0.5, 0.5, 0.5), Sound.BLOCK_RESPAWN_ANCHOR_CHARGE, SoundCategory.BLOCKS, 1.0F, 1.0F);
      }
   }

   boolean z(Block var1) {
      return var1.getType() == Material.RESPAWN_ANCHOR && var1.getBlockData() instanceof RespawnAnchor var2 && var2.getCharges() > 0;
   }

   void a(sR var1, Location var2) {
      var1.dbN = var2 != null ? var2.clone() : null;
   }

   void e(Player var1, sR var2) {
      rl var3 = this.cMT.HZ();
      if (var1 != null && var1.isValid() && !var1.isDead() && !var3.u1(var1)) {
         var3.E(var1);
         var3.a(var1, Material.END_CRYSTAL, Material.RESPAWN_ANCHOR);
      }

      var2.dbS = false;
      var2.dbT = false;
      var2.dbN = null;
      var2.daB = false;
      var2.dbC = false;
      var3.f(var2);
   }

   Location b(Player var1, Player var2, Location var3) {
      rl var4 = this.cMT.HZ();
      if (var3 != null && var3.getWorld() != null) {
         World var5 = var3.getWorld();
         Location var6 = null;
         double var7 = -999.0;

         for (int var9 = -2; var9 <= 2; var9++) {
            for (int var10 = -2; var10 <= 2; var10++) {
               Location var11 = var3.clone().add(var9, -1.0, var10);
               Location var12 = var4.a(var5, var11, var3.getY() - 3.0);
               if (var12 != null && !(var12.distance(var1.getLocation()) > 12.0) && var4.o(var1.getEyeLocation(), var12.clone().add(0.0, 1.0, 0.0))) {
                  double var13 = var4.h(var12, var2.getLocation());
                  double var15 = var4.h(var12, var3);
                  double var17 = 8.0 - var13 - var15 * 0.5;
                  if (this.cMT.q1(var2) && var13 <= 2.2) {
                     var17 += 3.0;
                  }

                  if (var17 > var7) {
                     var7 = var17;
                     var6 = var12;
                  }
               }
            }
         }

         return var6;
      } else {
         return null;
      }
   }

   void a(ud var1, Player var2, Player var3, qQ var4, sR var5, sb var6) {
      rl var7 = this.cMT.HZ();
      long var8 = System.currentTimeMillis();
      if (this.w(var2, var3)) {
         if (var7.a(var5, var4, var8) && !var7.c(var5, var4, var8)) {
            if (!var7.l(var5, var8)) {
               if (var7.k(var2, Material.ENDER_PEARL)) {
                  Location var10 = this.b(var2, var3, var6.Kn());
                  if (var10 != null) {
                     Vector var11 = var7.p(var2.getEyeLocation(), var10);
                     if (var11 == null && var7.o(var2.getEyeLocation(), var10.clone().add(0.0, 1.0, 0.0))) {
                        var11 = var7.q(var2.getEyeLocation(), var10);
                     }

                     if (var11 != null && var7.p(var11)) {
                        var7.a(var1, var2, var3, var4, var5, var10, var11);
                     }
                  }
               }
            }
         }
      }
   }
}
