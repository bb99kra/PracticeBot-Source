package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import java.util.Random;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.EnderCrystal;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

public final class rN {
   private static final double cSk = 4.5;
   private static final double cSl = 4.5;
   private static final long cSm = 260L;
   private static final double cSn = 0.45;
   private static final double cSo = 12.0;
   private static final double cSp = 13.0;
   private static final double cSq = 26.0;
   private static final double cSr = 2.85;
   private static final long cSs = 50L;
   private static final long cSt = 30L;
   private static final long cSu = 420L;
   private static final long cSv = 980L;
   private static final int cSw = 3;
   private static final long cSx = 600L;
   private static final int cSy = 2;
   private static final int cSz = 2;
   private static final long cSA = 50L;
   private static final double cSB = 3.25;
   private static final double cSC = 6.0;
   private static final double cSD = -0.18;
   private static final double cSE = 2.25;
   private static final double cSF = 0.09;
   private static final double cSG = 3.0;
   private static final double cSH = 15.0;
   private static final double cSI = 2.35;
   private static final double cSJ = 18.0;
   private static final double cSK = 4.75;
   private static final long cSL = 2500L;
   private static final long cSM = 200L;
   private static final long cSN = 700L;
   private static final int cSO = 3;
   private static final double cSP = 3.0;
   private static final int cSQ = 1;
   private static final double cSR = 3.0;
   private static final int cSS = 4;
   private static final int cST = 3;
   private final rl cSU;
   private final PracticeBotPlugin cSV;
   private final Random cSW;
   private final rM cSX;
   private final rY cSY;
   private final sw cSZ;
   private final ThreadLocal<rO> cTa = ThreadLocal.withInitial(rO::new);
   private final ThreadLocal<rQ> cTb = ThreadLocal.withInitial(rQ::new);

   public rN(rl var1) {
      this.cSU = var1;
      this.cSV = var1.Ia();
      this.cSW = var1.Ib();
      this.cSX = var1.Iq();
      this.cSY = var1.Ir();
      this.cSZ = var1.Io();
   }

   private int V(boolean var1) {
      if (!this.cSU.IG()) {
         return 4;
      } else {
         int var2 = this.cSU.Cu();
         if (var2 >= 150) {
            return var1 ? 3 : 2;
         } else if (var2 >= 100) {
            return 3;
         } else {
            return var1 ? 4 : 3;
         }
      }
   }

   private int W(boolean var1) {
      if (!this.cSU.IG()) {
         return Integer.MAX_VALUE;
      } else {
         int var2 = this.cSU.Cu();
         if (var2 >= 150) {
            return var1 ? 28 : 14;
         } else if (var2 >= 100) {
            return var1 ? 36 : 18;
         } else {
            return var1 ? 48 : 24;
         }
      }
   }

   private boolean ah(Block var1) {
      return var1 != null && this.u(var1.getType());
   }

   private boolean u(Material var1) {
      return var1 == null
         ? false
         : var1.isAir()
            || var1 == Material.FIRE
            || var1 == Material.SOUL_FIRE
            || var1 == Material.SHORT_GRASS
            || var1 == Material.TALL_GRASS
            || var1 == Material.SNOW;
   }

   public boolean d(Player var1, Player var2, sR var3) {
      if (var1 == null || var2 == null || var3 == null) {
         return false;
      } else {
         return var2.isOnGround() ? false : var3.def || var3.dbw || this.cSU.aa(var1, var2);
      }
   }

   public boolean a(Block var1, Player var2, Player var3) {
      if (var1 != null && var2 != null && var3 != null) {
         Location var4 = var2.getLocation();
         Location var5 = var3.getLocation();
         int var6 = (int)Math.floor(var5.getY());
         int var7 = (int)Math.floor(var4.getY());
         int var8 = var1.getY();
         if (var8 == var6 || var8 == var6 - 1) {
            int var9 = this.cSU.c(var5, 1, var6);
            if (var9 >= 3) {
               return false;
            }
         }

         Location var10 = var1.getLocation().add(0.5, 0.5, 0.5);
         return !this.cSU.b(var10, var4, 1.0) || this.cSU.c(var4, 1, var7) < 2;
      } else {
         return false;
      }
   }

   private boolean p(Player var1, Block var2) {
      if (var1 != null && var2 != null && var2.getWorld() != null) {
         Location var3 = var1.getLocation();
         if (!var2.getWorld().equals(var3.getWorld())) {
            return true;
         } else {
            double var4 = var2.getX() + 0.5 - var3.getX();
            double var6 = var2.getZ() + 0.5 - var3.getZ();
            int var8 = var2.getY();
            int var9 = (int)Math.floor(var3.getY());
            if (var4 * var4 + var6 * var6 <= 0.81 && var8 >= var9 - 1 && var8 <= var9 + 1) {
               return true;
            } else {
               Location var10 = var2.getLocation().add(0.5, 1.0, 0.5);
               double var11 = this.cSU.h(var3, var10);
               double var13 = var10.getY() - var3.getY();
               return var11 < 1.25 && var13 > -0.75 && var13 < 2.05;
            }
         }
      } else {
         return true;
      }
   }

   public int p(qQ var1) {
      return var1 != null && this.cSU.k(var1) ? 2 : 3;
   }

   public boolean a(Block var1, qQ var2) {
      if (var1 == null) {
         return false;
      } else if (this.cSU.b(var1, 1, 1) >= this.p(var2)) {
         return false;
      } else {
         int var3 = var2 != null && this.cSU.k(var2) ? 5 : 6;
         return this.cSU.b(var1, 2, 1) < var3;
      }
   }

   private boolean ai(Player var1, Player var2) {
      if (var1 != null && var2 != null && var2.isOnGround()) {
         int var3 = (int)Math.floor(var1.getLocation().getY());
         int var4 = (int)Math.floor(var2.getLocation().getY());
         return Math.abs(var3 - var4) <= 1;
      } else {
         return false;
      }
   }

   private boolean a(Player var1, Player var2, Block var3, Location var4) {
      if (var1 != null && var2 != null && var3 != null && var4 != null && var3.getWorld() != null) {
         if (!var3.getWorld().equals(var2.getWorld()) || !var3.getWorld().equals(var4.getWorld())) {
            return false;
         } else if (var3.getType() != Material.OBSIDIAN && var3.getType() != Material.BEDROCK) {
            return false;
         } else {
            int var5 = (int)Math.floor(var1.getLocation().getY());
            int var6 = (int)Math.floor(var2.getLocation().getY());
            int var7 = Math.min(var5, var6);
            int var8 = Math.max(var5, var6) + 1;
            if (var3.getY() >= var7 && var3.getY() <= var8) {
               Location var9 = var3.getLocation().add(0.5, 1.0, 0.5);
               double var10 = this.cSU.h(var9, var2.getLocation());
               if (var10 < 0.65) {
                  return false;
               } else if (this.cSU.h(var9, var4) > 2.85 && var10 > 2.85) {
                  return false;
               } else if (!this.cSU.e(var3.getY() + 1.0, var2.getLocation().getY())) {
                  return false;
               } else {
                  Block var12 = this.cSU.a(var3, BlockFace.UP);
                  Block var13 = this.cSU.a(var12, BlockFace.UP);
                  return var12.getType().isAir() && var13.getType().isAir();
               }
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   private int a(Player var1, Player var2, Location var3, int var4) {
      if (this.ai(var1, var2) && var3 != null && var3.getWorld() != null) {
         if (var1.getWorld().equals(var2.getWorld()) && var1.getWorld().equals(var3.getWorld())) {
            World var5 = var3.getWorld();
            Location var6 = var2.getLocation();
            int var7 = (int)Math.floor(var1.getLocation().getY());
            int var8 = (int)Math.floor(var6.getY());
            int var9 = Math.max(var5.getMinHeight(), Math.min(var7, var8));
            int var10 = Math.min(var5.getMaxHeight() - 1, Math.max(var7, var8) + 1);
            int var11 = Math.min(var6.getBlockX(), var3.getBlockX()) - 3;
            int var12 = Math.max(var6.getBlockX(), var3.getBlockX()) + 3;
            int var13 = Math.min(var6.getBlockZ(), var3.getBlockZ()) - 3;
            int var14 = Math.max(var6.getBlockZ(), var3.getBlockZ()) + 3;
            int var15 = 0;

            for (int var16 = var11; var16 <= var12; var16++) {
               for (int var17 = var13; var17 <= var14; var17++) {
                  for (int var18 = var9; var18 <= var10; var18++) {
                     if (this.a(var1, var2, this.cSU.c(var5, var16, var18, var17), var3)) {
                        if (++var15 >= var4) {
                           return var15;
                        }
                     }
                  }
               }
            }

            return var15;
         } else {
            return 0;
         }
      } else {
         return 0;
      }
   }

   public boolean c(Player var1, Player var2, Location var3) {
      return this.a(var1, var2, var3, 1) >= 1;
   }

   private boolean m(Player var1, Player var2, sR var3, long var4) {
      return this.ai(var1, var2) && !this.cSU.Iq().j(var2, var3, var4);
   }

   private void c(sR var1, Player var2, Block var3, long var4) {
      if (var1 != null && var3 != null && var3.getWorld() != null) {
         this.cSU.c(var1, var3, var4);
         var1.dbb = var3.getLocation().clone();
         var1.dbc = var4;
         var1.dbd = var2 == null ? null : var2.getUniqueId();
         var1.dbe = var2 == null ? null : var2.getLocation().clone();
         Location var6 = var3.getLocation().add(0.5, 1.0, 0.5);
         var1.dbf = var6.clone();
         var1.dbg = Math.max(var1.dbg, var4 + 260L);
         if (var2 != null && this.cSU.h(var2, var1) && var4 >= var1.dbW && var4 <= var1.dbV + 120L) {
            var1.dcb = var3.getLocation().clone();
            var1.dcc = Math.max(var1.dcc, var1.dbW + 980L);
         }
      }
   }

   public boolean b(Player var1, Player var2, Block var3, boolean var4) {
      if (var3 != null && var2 != null) {
         int var5 = this.cSU.y(var1, var2);
         if (var5 == Integer.MIN_VALUE) {
            return true;
         } else {
            return var3.getY() <= var5 ? true : var4 && this.m(var1, var2, var3);
         }
      } else {
         return false;
      }
   }

   public boolean a(Block var1, Player var2, Player var3, qQ var4, boolean var5) {
      return this.a(var1, var2, var3, var4, var5, true);
   }

   public boolean a(Block var1, Player var2, Player var3, qQ var4, boolean var5, boolean var6) {
      if (!this.a(var1, var2, var3)) {
         return false;
      } else if (!this.b(var2, var3, var1, var5)) {
         return false;
      } else {
         return !this.a(var1, var4) ? false : !var6 || this.cSU.a(var2, var1, var4);
      }
   }

   public boolean a(Player var1, Player var2, qQ var3, sR var4, long var5, Location var7) {
      if (var1 != null && var2 != null && var3 != null && var7 != null && var7.getWorld() != null) {
         if (!var1.getWorld().equals(var2.getWorld()) || !var1.getWorld().equals(var7.getWorld())) {
            return false;
         } else if (this.c(var1, var2, var7)) {
            return true;
         } else {
            boolean var8 = var4 != null && !var2.isOnGround() && (var4.def || var2.getVelocity().getY() < -0.06 || this.cSU.v1(var2) <= 3.25);
            Location var9 = var4 != null && var4.ddW != null ? var4.ddW : var7;
            Block var10 = this.cSU.Iw().ao(var1, var2, var3, var4, var5);
            if (var10 != null && var10.getWorld() != null && var10.getWorld().equals(var7.getWorld())) {
               double var11 = this.cSU.h(var10.getLocation().add(0.5, 1.0, 0.5), var7);
               double var13 = this.cSU.aa(var1, var2) ? 2.85 : 12.0;
               if (var11 <= var13 && (!var8 || this.a(var10, var2, var9))) {
                  return true;
               }
            }

            World var29 = var7.getWorld();
            int var12 = var7.getBlockX();
            int var30 = var7.getBlockY();
            int var14 = var7.getBlockZ();
            boolean var15 = this.cSU.aa(var1, var2);
            int var16 = var15 ? var30 - 13 : var30 - 2;
            int var17 = var15 ? var30 : var30 + 2;
            double var18 = -999.0;

            for (int var20 = -4; var20 <= 4; var20++) {
               for (int var21 = var16; var21 <= var17; var21++) {
                  if (var21 >= var29.getMinHeight() && var21 < var29.getMaxHeight()) {
                     for (int var22 = -4; var22 <= 4; var22++) {
                        Block var23 = this.cSU.c(var29, var12 + var20, var21, var14 + var22);
                        if ((var23.getType() == Material.OBSIDIAN || var23.getType() == Material.BEDROCK)
                           && (!var8 || this.a(var23, var2, var9))
                           && this.cSU.a(var1, var2, var23, var4, var5)
                           && this.cSU.a(var23, var2, var4, var5)) {
                           double var24 = this.cSU.h(var23.getLocation().add(0.5, 1.0, 0.5), var2.getLocation());
                           if (!var15 || !(var24 > 2.85)) {
                              rF var26 = this.cSU.h(var1, var2, var23);
                              if (var26.Jh()) {
                                 double var27 = this.cSU.a(var1, var2, var3, var23);
                                 if (var15) {
                                    var27 += 2.0;
                                 }

                                 var18 = Math.max(var18, var27);
                              }
                           }
                        }
                     }
                  }
               }
            }

            if (this.q(var4, var5)) {
               Block var31 = this.cSU.ak(var4.ddw);
               if (!var8 || this.a(var31, var2, var9)) {
                  var18 = Math.max(var18, this.cSU.a(var1, var2, var3, var31) + 2.0);
               }
            }

            if (var5 < var4.dbH && var4.dbI != null) {
               Block var32 = this.cSU.ak(var4.dbI);
               if (!var8 || this.a(var32, var2, var9)) {
                  var18 = Math.max(var18, this.cSU.a(var1, var2, var3, var32) + 2.0);
               }
            }

            return var15 ? var18 > -900.0 : var18 > 1.0;
         }
      } else {
         return false;
      }
   }

   public boolean b(Block var1, Player var2, Player var3) {
      if (var1 == null || var2 == null || var3 == null) {
         return false;
      } else if (!this.m(var2, var3, var1)) {
         return false;
      } else {
         Location var4 = var2.getLocation();
         Location var5 = var3.getLocation();
         Location var6 = var1.getLocation().add(0.5, 0.5, 0.5);
         int var7 = this.cSU.b(var1, 1, 1);
         if (var7 >= 2) {
            return false;
         } else if (this.cSU.b(var6, var5, 1.2) && var7 >= 2) {
            return false;
         } else {
            return this.cSU.b(var6, var4, 1.2) && var7 >= 2 ? false : var1.getY() < Math.floor(var5.getY());
         }
      }
   }

   public boolean a(Block var1, Player var2, Player var3, qQ var4) {
      return this.b(var1, var2, var3) && this.a(var1, var4) && this.cSU.a(var2, var1, var4);
   }

   public boolean l(Player var1, Player var2, Block var3) {
      if (var1 == null || var2 == null || var3 == null) {
         return false;
      } else if (!this.ah(var3) || this.cSU.ab(var3)) {
         return false;
      } else if (!this.m(var1, var2, var3)) {
         return false;
      } else {
         Block var4 = this.cSU.a(var3, BlockFace.DOWN);
         if (var4.getType() == Material.OBSIDIAN) {
            return false;
         } else {
            if (!var4.getType().isSolid() || this.cSU.ab(var4)) {
               boolean var5 = false;

               for (BlockFace var9 : new BlockFace[]{BlockFace.NORTH, BlockFace.SOUTH, BlockFace.EAST, BlockFace.WEST, BlockFace.DOWN}) {
                  Block var10 = this.cSU.a(var3, var9);
                  if (var10.getType().isSolid() && !this.cSU.ab(var10) && var10.getType() != Material.OBSIDIAN) {
                     var5 = true;
                     break;
                  }
               }

               if (!var5) {
                  return false;
               }
            }

            Location var11 = var3.getLocation().add(0.5, 0.5, 0.5);
            double var12 = var1.getEyeLocation().distance(var11);
            if (var12 > 4.5 || var12 < 0.5) {
               return false;
            } else {
               return !this.cSU.b(var1, var3, 4.5) ? false : this.e(var3, var2);
            }
         }
      }
   }

   public boolean e(Block var1, Player var2) {
      Location var3 = var1.getLocation().add(0.5, 0.5, 0.5);
      if (!Bukkit.isOwnedByCurrentRegion(var3, 1)) {
         return false;
      } else {
         for (Entity var5 : var1.getWorld().getNearbyEntities(var3, 0.5, 0.5, 0.5)) {
            if (Bukkit.isOwnedByCurrentRegion(var5)) {
               if (var5 instanceof EnderCrystal) {
                  return false;
               }

               if (var5 instanceof Player var6
                  && (var2 == null || !var6.getUniqueId().equals(var2.getUniqueId()) || !(var2.getLocation().getY() >= var1.getY() + 1.04))) {
                  return false;
               }
            }
         }

         return true;
      }
   }

   public boolean a(Player var1, Player var2, qQ var3, Block var4, double var5) {
      return this.a(var1, var2, var3, var4, var5, false, false, true);
   }

   public boolean a(Player var1, Player var2, qQ var3, Block var4, double var5, boolean var7) {
      return this.a(var1, var2, var3, var4, var5, var7, false, true);
   }

   public boolean a(Player var1, Player var2, qQ var3, Block var4, double var5, boolean var7, boolean var8) {
      return this.a(var1, var2, var3, var4, var5, var7, var8, true);
   }

   public boolean a(Player var1, Player var2, qQ var3, Block var4, double var5, boolean var7, boolean var8, boolean var9) {
      rR var10 = this.a(0, var1, var2, var3, var4, var5, var7, var8, var9);
      Boolean var11 = this.a(var10);
      if (var11 != null) {
         return var11;
      } else {
         boolean var12 = this.b(var1, var2, var3, var4, var5, var7, var8, var9);
         this.a(var10, var12);
         return var12;
      }
   }

   private boolean b(Player var1, Player var2, qQ var3, Block var4, double var5, boolean var7, boolean var8, boolean var9) {
      if (var1 != null && var2 != null && var3 != null && var4 != null) {
         boolean var10 = var4.getType() == Material.OBSIDIAN || var4.getType() == Material.BEDROCK;
         if (!var10 && !this.ah(var4)) {
            return false;
         } else if (!var10 && !this.a(var4, var3)) {
            return false;
         } else if (!this.b(var1, var2, var4, var8)) {
            return false;
         } else {
            Block var11 = this.cSU.a(var4, BlockFace.UP);
            Block var12 = this.cSU.a(var11, BlockFace.UP);
            if (var11.getType().isAir() && var12.getType().isAir()) {
               int var13 = this.cSU.y(var1, var2);
               if (var13 == Integer.MIN_VALUE || var4.getY() <= var13 || var8 && this.m(var1, var2, var4)) {
                  Location var14 = var4.getLocation().add(0.5, 1.0, 0.5);
                  double var15 = var4.getY() + 1.0;
                  double var17 = var2.getLocation().getY();
                  if (var7 && this.n(var1, var2, var4)) {
                     var17 = Math.max(var17, var15);
                  }

                  if (!this.cSU.f(var1, var2, var4) && !this.cSU.e(var15, var17)) {
                     return false;
                  } else if (var1.getEyeLocation().distance(var14) > 4.5) {
                     return false;
                  } else if (var1.getEyeLocation().distance(var14) < 0.8) {
                     return false;
                  } else if (var9 && !this.cSU.a(var1, var14, var3)) {
                     return false;
                  } else if (!this.cSU.n(var1.getEyeLocation(), var14)) {
                     return false;
                  } else {
                     double var19 = this.cSU.c(var14, var2);
                     double var21 = var17 - var15;
                     double var23 = var8 ? Math.min(Math.max(0.01, var5), this.cSU.am(var21)) : Math.max(var5, this.cSU.am(var21));
                     if (var19 < var23) {
                        return false;
                     } else {
                        return this.cSU.e(var2, var14) ? false : this.cSU.h(var1, var2, var4).Jh();
                     }
                  }
               } else {
                  return false;
               }
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   private boolean b(Player var1, Player var2, qQ var3, Block var4, double var5, boolean var7, boolean var8) {
      rR var9 = this.a(1, var1, var2, var3, var4, var5, false, var7, var8);
      Boolean var10 = this.a(var9);
      if (var10 != null) {
         return var10;
      } else {
         boolean var11 = this.c(var1, var2, var3, var4, var5, var7, var8);
         this.a(var9, var11);
         return var11;
      }
   }

   private boolean c(Player var1, Player var2, qQ var3, Block var4, double var5, boolean var7, boolean var8) {
      if (var1 != null && var2 != null && var3 != null && var4 != null) {
         boolean var9 = var4.getType() == Material.OBSIDIAN || var4.getType() == Material.BEDROCK;
         if (!var9 && !this.ah(var4)) {
            return false;
         } else if (!var9 && !this.a(var4, var3)) {
            return false;
         } else if (!this.b(var1, var2, var4, var7)) {
            return false;
         } else {
            Block var10 = this.cSU.a(var4, BlockFace.UP);
            Block var11 = this.cSU.a(var10, BlockFace.UP);
            if (var10.getType().isAir() && var11.getType().isAir()) {
               Location var12 = var4.getLocation().add(0.5, 1.0, 0.5);
               double var13 = var4.getY() + 1.0;
               double var15 = var2.getLocation().getY();
               if (!this.cSU.f(var1, var2, var4) && !this.cSU.e(var13, var15)) {
                  return false;
               } else if (var1.getEyeLocation().distance(var12) > 4.5) {
                  return false;
               } else if (var1.getEyeLocation().distance(var12) < 0.8) {
                  return false;
               } else if (var8 && !this.cSU.a(var1, var12, var3)) {
                  return false;
               } else if (!this.cSU.n(var1.getEyeLocation(), var12)) {
                  return false;
               } else {
                  double var17 = this.cSU.c(var12, var2);
                  double var19 = var15 - var13;
                  double var21 = var7 ? Math.min(Math.max(0.01, var5), this.cSU.am(var19)) : Math.max(var5, this.cSU.am(var19));
                  return var17 < var21 ? false : !this.cSU.e(var2, var12);
               }
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   private rR a(int var1, Player var2, Player var3, qQ var4, Block var5, double var6, boolean var8, boolean var9, boolean var10) {
      if (var2 != null && var3 != null && var4 != null && var5 != null && var5.getWorld() != null) {
         Location var11 = var2.getLocation();
         Location var12 = var3.getLocation();
         Block var13 = this.cSU.a(var5, BlockFace.UP);
         Block var14 = this.cSU.a(var13, BlockFace.UP);
         return new rR(
            var1,
            var5.getWorld().getUID(),
            var5.getX(),
            var5.getY(),
            var5.getZ(),
            var5.getType(),
            var13.getType(),
            var14.getType(),
            var2.getUniqueId(),
            Double.doubleToLongBits(var11.getX()),
            Double.doubleToLongBits(var11.getY()),
            Double.doubleToLongBits(var11.getZ()),
            Float.floatToIntBits(var11.getYaw()),
            Float.floatToIntBits(var11.getPitch()),
            var3.getUniqueId(),
            Double.doubleToLongBits(var12.getX()),
            Double.doubleToLongBits(var12.getY()),
            Double.doubleToLongBits(var12.getZ()),
            var4,
            Double.doubleToLongBits(var6),
            var8,
            var9,
            var10
         );
      } else {
         return null;
      }
   }

   private Boolean a(rR var1) {
      if (var1 == null) {
         return null;
      } else {
         rQ var2 = this.JK();
         return var2.cTp.get(var1);
      }
   }

   private void a(rR var1, boolean var2) {
      if (var1 != null) {
         rQ var3 = this.JK();
         if (var3.cTp.size() >= 4096) {
            var3.cTp.clear();
         }

         var3.cTp.put(var1, var2);
      }
   }

   private rQ JK() {
      rQ var1 = this.cTb.get();
      int var2 = Bukkit.getCurrentTick();
      long var3 = this.cSU.II();
      if (var1.tick != var2 || var1.cNr != var3) {
         var1.tick = var2;
         var1.cNr = var3;
         var1.cTp.clear();
      }

      return var1;
   }

   public boolean m(Player var1, Player var2, Block var3) {
      if (var1 == null || var2 == null || var3 == null || !var1.getWorld().equals(var2.getWorld())) {
         return false;
      } else if (!var2.isOnGround() && !(this.cSU.v1(var2) < 0.45)) {
         Location var4 = var2.getLocation();
         if (var3.getY() >= Math.floor(var4.getY())) {
            return false;
         } else {
            Location var5 = var3.getLocation().add(0.5, 1.0, 0.5);
            double var6 = var4.getY() - var3.getY();
            return this.cSU.h(var5, var4) <= 2.75 && var4.getY() >= var3.getY() + 0.85 && var6 <= 13.0;
         }
      } else {
         return false;
      }
   }

   public boolean n(Player var1, Player var2, Block var3) {
      if (var1 != null && var2 != null && var3 != null && var1.getWorld().equals(var2.getWorld())) {
         int var4 = this.cSU.y(var1, var2);
         if (var4 != Integer.MIN_VALUE && var3.getY() <= var4) {
            Location var5 = var3.getLocation().add(0.5, 0.5, 0.5);
            return this.cSU.h(var5, var2.getLocation()) <= 1.75;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public void f(sR var1, Block var2, long var3) {
      this.cSX.c(var1, var2, var3);
   }

   public void n(sR var1) {
      this.cSX.n(var1);
   }

   public boolean q(sR var1, long var2) {
      return this.cSX.q(var1, var2);
   }

   public boolean d(Player var1, sR var2, qQ var3, long var4) {
      return this.cSY.d(var1, var2, var3, var4);
   }

   public Location p(Player var1, int var2) {
      return this.cSZ.p(var1, var2);
   }

   public Location q(Player var1, int var2) {
      return this.cSZ.q(var1, var2);
   }

   private boolean ap(Player var1, Player var2, qQ var3, sR var4, long var5) {
      if (var1 == null || var2 == null || var3 == null || var4 == null) {
         return false;
      } else if (!this.cSU.aa(var1, var2)) {
         return false;
      } else if (this.q(var4, var5) && var4.ddw != null && this.c(var1, var2, var4, var5, this.cSU.ak(var4.ddw))) {
         return true;
      } else {
         return var4.dbb != null && var4.dbd != null && var4.dbd.equals(var2.getUniqueId()) && var5 - var4.dbc <= 1200L
            ? this.c(var1, var2, var4, var5, this.cSU.ak(var4.dbb))
            : false;
      }
   }

   private boolean c(Player var1, Player var2, sR var3, long var4, Block var6) {
      if (var1 != null && var2 != null && var6 != null && var6.getWorld() != null) {
         if (!var1.getWorld().equals(var2.getWorld()) || !var1.getWorld().equals(var6.getWorld())) {
            return false;
         } else if (var6.getType() != Material.OBSIDIAN && var6.getType() != Material.BEDROCK) {
            return false;
         } else if (!this.cSU.a(var6, var2, var3, var4)) {
            return false;
         } else if (!this.cSU.a(var1, var2, var6, var3, var4) && !this.cSU.e(var6.getY() + 1.0, var2.getLocation().getY())) {
            return false;
         } else {
            Location var7 = var6.getLocation().add(0.5, 1.0, 0.5);
            double var8 = var1.getEyeLocation().distance(var7);
            if (!(var8 > 4.5) && !(var8 < 0.8)) {
               if (!this.cSU.n(var1.getEyeLocation(), var7)) {
                  return false;
               } else {
                  rF var10 = this.cSU.h(var1, var2, var6);
                  return var10.Jh() && !this.cSU.e(var2, var7);
               }
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   public boolean w(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      boolean var8 = this.cSU.aa(var2, var3);
      boolean var9 = !var8 && this.cSU.ab(var2, var3);
      if (!var8 && !var9) {
         return false;
      } else {
         if (this.cSU.r(var5, var6)) {
            this.cSU.q(var5);
         }

         if (var8 && !this.cSU.n(var5, var6)) {
            if (this.cSU.l(var1, var2, var3, var4, var5, var6)) {
               return true;
            }

            if (this.c(var1, var2, var3, var3.getLocation(), var4, var5, var6)) {
               return true;
            }

            if (this.ap(var2, var3, var4, var5, var6)) {
               return true;
            }
         }

         if (this.cSU.d(var5, var4, var6) && this.cSU.k(var2, Material.OBSIDIAN)) {
            if (this.cSU.k(var1, var2, var3, var4, var5, var6)) {
               return true;
            }

            if (var8 && this.cSU.q(var1, var2, var3, var4, var5, var6)) {
               return true;
            }

            if (var8 && this.cSU.r(var1, var2, var3, var4, var5, var6)) {
               return true;
            }
         }

         return false;
      }
   }

   public boolean p(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      if (this.cSU.r(var5, var6)) {
         if (!this.cSU.aa(var2, var3) && !this.d(var2, var3, var5)) {
            return false;
         }

         this.cSU.q(var5);
      }

      double var8 = var3.isOnGround() ? 0.0 : this.cSU.v1(var3);
      if (!var3.isOnGround() && var8 > 0.45) {
         Location var10 = var3.getLocation();
         Vector var11 = var3.getVelocity();
         boolean var12 = var5.def || var8 <= 3.25 || var11.getY() <= -0.18 && var8 <= 6.0;
         long var13 = a(this.cSU.Cu(), this.cSU.IG(), var12);
         boolean var15 = this.cSU.c(var2, var12);
         if (this.a(var3, var5, var6, var13, var10, var11) && var15) {
            var5.ddW = this.q(var3, 80);
            var5.ddV = var6;
            this.a(var3, var5, var10, var11);
         }

         if (var5.ddW != null) {
            Location var16 = var5.ddW;
            double var17 = var2.getLocation().distance(var16);
            double var19 = var2.getLocation().distance(var3.getLocation());
            boolean var21 = this.b(var2, var3, var16, var5, var6);
            if (var21 && var17 <= 4.75) {
               var5.def = true;
               var5.deg = var6;
               if (var15 && this.a(var1, var2, var3, var16, var4, var5, var6)) {
                  return true;
               }

               if (!this.cSU.n(var5, var6)) {
                  if (this.cSU.l(var1, var2, var3, var4, var5, var6)) {
                     return true;
                  }

                  if (this.c(var1, var2, var3, var16, var4, var5, var6)) {
                     return true;
                  }
               }
            }

            double var22 = var21 ? 2.35 : 3.0;
            double var24 = var21 ? 18.0 : 15.0;
            boolean var26 = this.cSU.t(var2, var3, var4, var5, var6);
            if (var17 > var22
               && var17 < var24
               && this.cSU.C(var2)
               && this.cSU.a(var5, var4, var6)
               && !this.cSU.c(var5, var4, var6)
               && this.cSU.k(var2, Material.ENDER_PEARL)
               && this.cSU.f(var4)
               && !this.cSU.l(var5, var6)
               && (!var26 || var21)) {
               Vector var27 = this.cSU.p(var2.getEyeLocation(), var16);
               if (var27 == null && this.cSU.o(var2.getEyeLocation(), var16.clone().add(0.0, 1.0, 0.0))) {
                  var27 = this.cSU.q(var2.getEyeLocation(), var16);
               }

               if (var27 != null && this.cSU.p(var27)) {
                  long var28 = var5.cZL;
                  if (this.cSU.a(var1, var2, var3, var4, var5, var16, var27)) {
                     if (var5.cZL > var28) {
                        var5.def = true;
                        var5.deg = var5.cZL;
                     }

                     return true;
                  }
               }
            }

            if (this.w(var1, var2, var3, var4, var5, var6)) {
               return true;
            }

            if (var17 <= 4.5) {
               var5.def = true;
               var5.deg = var6;
               this.cSU.a(var1, var2, var3, var5, var6);
               if (var21 && var15 && this.a(var1, var2, var3, var16, var4, var5, var6)) {
                  return true;
               }

               if (!this.cSU.n(var5, var6)) {
                  if (this.cSU.l(var1, var2, var3, var4, var5, var6)) {
                     return true;
                  }

                  if (this.c(var1, var2, var3, var16, var4, var5, var6)) {
                     return true;
                  }

                  if (var15 && this.cSU.d(var5, var4, var6) && this.cSU.k(var2, Material.OBSIDIAN)) {
                     boolean var37 = this.a(var2, var3, var16, var5, var6);
                     if (!var37 && this.b(var1, var2, var3, var16, var4, var5, var6)) {
                        return true;
                     }
                  }
               }
            }
         }
      } else {
         var5.def = false;
         var5.ddW = null;
         this.z(var5);
      }

      if (!var5.dbw) {
         if (this.cSU.c(var2, false) && this.aq(var2, var3, var4, var5, var6)) {
            var5.dbw = true;
            var5.dbx = var6 + 2500L;
            var5.dby = this.q(var3, 60);
            var5.dbz = var6;
         }

         return false;
      } else if (var6 <= var5.dbx && !var3.isOnGround() && var5.dby != null) {
         if (var6 - var5.dbz > 200L && this.cSU.c(var2, false)) {
            var5.dby = this.q(var3, 60);
            var5.dbz = var6;
            if (var5.dby == null) {
               var5.dbw = false;
               return false;
            }
         }

         Location var30 = var5.dby;
         double var31 = var2.getLocation().distance(var30);
         if (var31 > 4.5
            && this.cSU.C(var2)
            && var6 - var5.dbA > 700L
            && this.cSU.a(var5, var4, var6)
            && this.cSU.k(var2, Material.ENDER_PEARL)
            && !this.cSU.t(var2, var3, var4, var5, var6)) {
            Vector var32 = this.cSU.p(var2.getEyeLocation(), var30);
            if (var32 == null && this.cSU.o(var2.getEyeLocation(), var30.clone().add(0.0, 1.0, 0.0))) {
               var32 = this.cSU.q(var2.getEyeLocation(), var30);
            }

            if (var32 != null && this.cSU.p(var32)) {
               long var14 = var5.cZL;
               if (this.cSU.a(var1, var2, var3, var4, var5, var30, var32)) {
                  if (var5.cZL > var14) {
                     var5.dbA = var5.cZL;
                  }

                  return true;
               }
            }
         }

         if (var31 <= 4.5) {
            this.cSU.a(var1, var2, var3, var5, var6);
            if (!this.cSU.n(var5, var6)) {
               if (this.cSU.l(var1, var2, var3, var4, var5, var6)) {
                  return true;
               }

               if (this.q(var5, var6)) {
                  Block var33 = this.cSU.ak(var5.ddw);
                  if (var33.getType() == Material.OBSIDIAN && this.cSU.a(var33, var3, var5, var6)) {
                     double var35 = var33.getY() + 1.0;
                     double var36 = var3.getLocation().getY();
                     if (this.cSU.f(var2, var3, var33) && this.c(var1, var2, var3, var30, var4, var5, var6)) {
                        return true;
                     }
                  }
               }

               if (this.c(var1, var2, var3, var30, var4, var5, var6)) {
                  return true;
               }

               if (this.cSU.d(var5, var4, var6) && !this.q(var5, var6)) {
                  if (!this.cSU.c(var2, false)) {
                     return false;
                  }

                  boolean var34 = this.a(var2, var3, var30, var5, var6);
                  if (!var34 && this.b(var1, var2, var3, var30, var4, var5, var6)) {
                     return true;
                  }
               }
            }
         }

         return false;
      } else {
         var5.dbw = false;
         var5.dby = null;
         return false;
      }
   }

   static long a(int var0, boolean var1, boolean var2) {
      if (!var1 || var2) {
         return 50L;
      } else if (var0 >= 300) {
         return 250L;
      } else if (var0 >= 200) {
         return 200L;
      } else if (var0 >= 100) {
         return 150L;
      } else {
         return var0 >= 20 ? 100L : 50L;
      }
   }

   private boolean a(Player var1, sR var2, long var3, long var5, Location var7, Vector var8) {
      if (var2.ddW != null && var3 - var2.ddV <= var5) {
         UUID var9 = var7.getWorld() == null ? null : var7.getWorld().getUID();
         if (var1.getUniqueId().equals(var2.ddX) && var9 != null && var9.equals(var2.ddY)) {
            double var10 = var7.getX() - var2.ddZ;
            double var12 = var7.getY() - var2.dea;
            double var14 = var7.getZ() - var2.deb;
            if (var10 * var10 + var12 * var12 + var14 * var14 > 2.25) {
               return true;
            } else {
               double var16 = var8.getX() - var2.dec;
               double var18 = var8.getY() - var2.ded;
               double var20 = var8.getZ() - var2.dee;
               return var16 * var16 + var18 * var18 + var20 * var20 > 0.09;
            }
         } else {
            return true;
         }
      } else {
         return true;
      }
   }

   private void a(Player var1, sR var2, Location var3, Vector var4) {
      var2.ddX = var1.getUniqueId();
      var2.ddY = var3.getWorld() == null ? null : var3.getWorld().getUID();
      var2.ddZ = var3.getX();
      var2.dea = var3.getY();
      var2.deb = var3.getZ();
      var2.dec = var4.getX();
      var2.ded = var4.getY();
      var2.dee = var4.getZ();
   }

   private void z(sR var1) {
      var1.ddX = null;
      var1.ddY = null;
      var1.ddZ = Double.NaN;
      var1.dea = Double.NaN;
      var1.deb = Double.NaN;
      var1.dec = Double.NaN;
      var1.ded = Double.NaN;
      var1.dee = Double.NaN;
   }

   private boolean a(Player var1, Player var2, Location var3, sR var4, long var5) {
      if (var1 != null && var2 != null && var3 != null && var3.getWorld() != null) {
         int var7 = Bukkit.getCurrentTick();
         long var8 = this.cSU.II();
         rO var10 = this.cTa.get();
         if (var10.tick != var7 || var10.cNr != var8) {
            var10.tick = var7;
            var10.cNr = var8;
            var10.cTc.clear();
         }

         Location var11 = var1.getLocation();
         Location var12 = var2.getLocation();
         rP var13 = new rP(
            var3.getWorld().getUID(),
            var3.getBlockX(),
            var3.getBlockY(),
            var3.getBlockZ(),
            var1.getUniqueId(),
            var11.getBlockX(),
            var11.getBlockY(),
            var11.getBlockZ(),
            var2.getUniqueId(),
            var12.getBlockX(),
            var12.getBlockY(),
            var12.getBlockZ()
         );
         Boolean var14 = var10.cTc.get(var13);
         if (var14 != null) {
            return var14;
         } else {
            World var15 = var3.getWorld();
            boolean var16 = false;

            for (int var17 = -2; var17 <= 2 && !var16; var17++) {
               for (int var18 = -2; var18 <= 2 && !var16; var18++) {
                  for (int var19 = -2; var19 <= 0 && !var16; var19++) {
                     int var20 = var13.JL() + var17;
                     int var21 = var13.JM() + var19;
                     int var22 = var13.JN() + var18;
                     Material var23 = var15.getType(var20, var21, var22);
                     if (var23 == Material.OBSIDIAN || var23 == Material.BEDROCK) {
                        Block var24 = this.cSU.c(var15, var20, var21, var22);
                        if (this.cSU.a(var24, var2, var4, var5) && this.cSU.f(var1, var2, var24) && this.cSU.h(var1, var2, var24).Jh()) {
                           var16 = true;
                        }
                     }
                  }
               }
            }

            var10.cTc.put(var13, var16);
            return var16;
         }
      } else {
         return false;
      }
   }

   public boolean b(ud var1, Player var2, Player var3, sR var4, long var5, qQ var7) {
      return this.cSY.b(var1, var2, var3, var4, var5, var7);
   }

   public boolean aq(Player var1, Player var2, qQ var3, sR var4, long var5) {
      if (!this.cSU.f(var3)) {
         return false;
      } else if (!this.cSU.g(var3)) {
         return false;
      } else if (var2.isOnGround()) {
         return false;
      } else {
         double var7 = this.cSU.v1(var2);
         if (!(var7 < 1.5) && !(var7 > 20.0)) {
            double var9 = var2.getVelocity().getY();
            boolean var11 = var9 >= 0.15 || var9 < 0.0 && var7 > 2.0;
            if (!var11) {
               return false;
            } else if (!this.cSU.k(var1, Material.ENDER_PEARL)) {
               return false;
            } else {
               return !this.cSU.k(var1, Material.OBSIDIAN) ? false : this.cSU.k(var1, Material.END_CRYSTAL);
            }
         } else {
            return false;
         }
      }
   }

   private boolean b(Player var1, Player var2, Location var3, sR var4, long var5) {
      if (var1 != null && var2 != null && var3 != null && var4 != null) {
         if (!var1.getWorld().equals(var2.getWorld()) || !var1.getWorld().equals(var3.getWorld())) {
            return false;
         } else if (var2.isOnGround()) {
            return false;
         } else {
            double var7 = this.cSU.v1(var2);
            double var9 = var2.getLocation().getY() - var1.getLocation().getY();
            double var11 = var2.getVelocity().getY();
            boolean var13 = var11 < -0.06 || var7 <= 3.25;
            boolean var14 = var9 >= 0.45 && var9 <= 14.0;
            return var13 && var14;
         }
      } else {
         return false;
      }
   }

   private boolean a(Block var1, Player var2, Location var3) {
      if (var1 != null && var2 != null && var3 != null && var1.getWorld() != null && var3.getWorld() != null) {
         if (!var1.getWorld().equals(var2.getWorld()) || !var1.getWorld().equals(var3.getWorld())) {
            return false;
         } else if (var1.getType() != Material.OBSIDIAN && var1.getType() != Material.BEDROCK) {
            return false;
         } else {
            Location var4 = var1.getLocation().add(0.5, 1.0, 0.5);
            Location var5 = var2.getLocation();
            double var6 = this.cSU.h(var4, var5);
            double var8 = this.cSU.h(var4, var3);
            double var10 = Math.min(var5.getY(), var3.getY() + 1.0);
            double var12 = Math.abs(var4.getY() - var10);
            boolean var14 = var1.getX() == var5.getBlockX() && var1.getZ() == var5.getBlockZ();
            boolean var15 = var1.getX() == var3.getBlockX() && var1.getZ() == var3.getBlockZ();
            boolean var16 = var6 <= 0.95 || var8 <= 0.95;
            return (var14 || var15 || var16) && var6 <= 1.55 && var8 <= 1.75 && var12 <= 2.35;
         }
      } else {
         return false;
      }
   }

   public boolean b(Player var1, Player var2, qQ var3, sR var4, long var5, Location var7) {
      return this.a(var1, var2, var3, var4, var5, var7, 1) >= 1;
   }

   public boolean aj(Player var1, Player var2) {
      if (var1 != null && var2 != null && var1.getWorld() != null && var1.getWorld().equals(var2.getWorld())) {
         if (!var2.isOnGround() && this.cSU.aa(var1, var2)) {
            World var3 = var1.getWorld();
            Location var4 = var1.getLocation();
            int var5 = var4.getBlockX();
            int var6 = (int)Math.floor(var4.getY());
            int var7 = var4.getBlockZ();
            byte var8 = 3;
            int var9 = Math.max(var3.getMinHeight(), var6 - var8);
            int var10 = Math.min(var3.getMaxHeight() - 1, var6 + var8);
            int var11 = 0;

            for (int var12 = var5 - var8; var12 <= var5 + var8; var12++) {
               for (int var13 = var9; var13 <= var10; var13++) {
                  for (int var14 = var7 - var8; var14 <= var7 + var8; var14++) {
                     if (var3.getType(var12, var13, var14) == Material.OBSIDIAN) {
                        if (++var11 >= 4) {
                           return true;
                        }
                     }
                  }
               }
            }

            return false;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private int a(Player var1, Player var2, qQ var3, sR var4, long var5, Location var7, int var8) {
      if (var1 != null && var2 != null && var3 != null && var7 != null && var7.getWorld() != null) {
         if (var1.getWorld().equals(var2.getWorld()) && var1.getWorld().equals(var7.getWorld())) {
            if (!var2.isOnGround() && this.cSU.aa(var1, var2)) {
               World var9 = var2.getWorld();
               Location var10 = var2.getLocation();
               int var11 = (int)Math.floor(var1.getLocation().getY());
               int var12 = (int)Math.floor(var10.getY());
               int var13 = Math.max(var9.getMinHeight(), Math.max(var11 - 2, (int)Math.ceil(var10.getY() - 13.0)));
               int var14 = Math.min(var9.getMaxHeight() - 1, Math.min(var11 + 4, var12 - 1));
               if (var13 > var14) {
                  return 0;
               } else {
                  int var15 = Math.min(var10.getBlockX(), var7.getBlockX()) - 3;
                  int var16 = Math.max(var10.getBlockX(), var7.getBlockX()) + 3;
                  int var17 = Math.min(var10.getBlockZ(), var7.getBlockZ()) - 3;
                  int var18 = Math.max(var10.getBlockZ(), var7.getBlockZ()) + 3;
                  int var19 = 0;

                  for (int var20 = var15; var20 <= var16; var20++) {
                     for (int var21 = var17; var21 <= var18; var21++) {
                        for (int var22 = var13; var22 <= var14; var22++) {
                           Material var23 = var9.getType(var20, var22, var21);
                           if (var23 == Material.OBSIDIAN || var23 == Material.BEDROCK) {
                              Block var24 = this.cSU.c(var9, var20, var22, var21);
                              Location var25 = var24.getLocation().add(0.5, 1.0, 0.5);
                              double var26 = this.cSU.h(var25, var10);
                              double var28 = this.cSU.h(var25, var7);
                              if ((!(var26 > 3.0) || !(var28 > 3.0))
                                 && (this.cSU.a(var1, var2, var24, var4, var5) || this.cSU.e(var24.getY() + 1.0, var10.getY()))
                                 && this.b(var1, var2, var3, var24, 0.01, true, true)) {
                                 if (++var19 >= var8) {
                                    return var19;
                                 }
                              }
                           }
                        }
                     }
                  }

                  return var19;
               }
            } else {
               return 0;
            }
         } else {
            return 0;
         }
      } else {
         return 0;
      }
   }

   private void b(ud var1, Player var2, Block var3, sR var4) {
      if (var2 != null && var3 != null) {
         this.cSU.c(var1, var2, var3.getLocation().add(0.5, 0.5, 0.5), var4);
      }
   }

   private boolean a(ud var1, Player var2, Player var3, Location var4, qQ var5, sR var6, long var7) {
      if (this.cSU.l(var6)) {
         return false;
      } else if (!this.cSU.k(var2, Material.OBSIDIAN)) {
         return false;
      } else if (!this.cSU.k(var2, Material.END_CRYSTAL)) {
         return false;
      } else if (!this.cSU.d(var6, var5, var7)) {
         return false;
      } else if (var6.daH) {
         return false;
      } else if (!this.cSU.c(var2, true)) {
         return false;
      } else if (!this.aj(var2, var3) && !this.b(var2, var3, var5, var6, var7, var4)) {
         if (var7 < var6.dbH && var6.dbI != null) {
            Block var9 = this.cSU.ak(var6.dbI);
            if (this.a(var9, var3, var4)
               && var9.getType() == Material.OBSIDIAN
               && this.cSU.a(var9, var3, var6, var7)
               && this.cSU.a(var2, var3, var9, var6, var7)
               && this.cSU.h(var2, var3, var9).Jh()) {
               return false;
            }
         }

         if (this.cSU.q(var6, var7)) {
            Block var10 = this.cSU.ak(var6.ddw);
            if (this.a(var10, var3, var4)
               && var10.getType() == Material.OBSIDIAN
               && this.cSU.a(var10, var3, var6, var7)
               && this.cSU.a(var2, var3, var10, var6, var7)
               && this.cSU.h(var2, var3, var10).Jh()) {
               return false;
            }

            this.n(var6);
         }

         Block var11 = this.a(var2, var3, var4, var5, var6, var7);
         if (var11 == null) {
            return false;
         } else {
            this.cSU.a(var6, var5, var3, var7);
            this.cSU.o(var6, var7);
            var6.def = true;
            var6.deg = var7;
            var6.dbH = var7 + 600L;
            var6.dbI = var11.getLocation().add(0.5, 0.5, 0.5);
            this.c(var6, var3, var11, var7);
            this.cSU.a(var2, Material.OBSIDIAN);
            if (this.ah(var11) && this.cSU.k(var2, var11) && this.a(var11, var2, var3, var5, true, true) && this.b(var2, var3, var5, var11, 0.01, true, true)) {
               this.b(var1, var2, var11, var6);
               var11.setType(Material.OBSIDIAN);
               this.cSU.IH();
               var2.swingMainHand();
               this.cSU.m(var2, Material.OBSIDIAN);
               this.cSV.BD().b(var2, () -> {
                  this.cSU.v0(var2);
                  var6.daB = false;
               }, 1L);
               return true;
            } else {
               var6.dbH = 0L;
               var6.dbI = null;
               this.n(var6);
               var6.daB = false;
               return false;
            }
         }
      } else {
         return false;
      }
   }

   private Block a(Player var1, Player var2, Location var3, qQ var4, sR var5, long var6) {
      if (var1 != null && var2 != null && var3 != null && var3.getWorld() != null) {
         World var8 = var3.getWorld();
         Location var9 = var2.getLocation();
         Location var10 = var1.getLocation();
         Location var11 = var1.getEyeLocation();
         int var12 = (int)Math.floor(var10.getY());
         int var13 = var3.getBlockY();
         int var14 = (int)Math.floor(var9.getY());
         int var15 = Math.max(var8.getMinHeight(), Math.min(var12 - 1, var13 - 1));
         int var16 = Math.min(var8.getMaxHeight() - 1, Math.max(var12 + 2, var14 - 1));
         var15 = Math.max(var15, (int)Math.ceil(var11.getY() - 4.5 - 1.0));
         var16 = Math.min(var16, (int)Math.floor(var11.getY() + 4.5 - 1.0));
         Block var17 = null;
         double var18 = -9999.0;
         int var20 = Math.max(Math.min(var3.getBlockX(), var9.getBlockX()) - 3, (int)Math.ceil(var11.getX() - 4.5 - 0.5));
         int var21 = Math.min(Math.max(var3.getBlockX(), var9.getBlockX()) + 3, (int)Math.floor(var11.getX() + 4.5 - 0.5));
         int var22 = Math.max(Math.min(var3.getBlockZ(), var9.getBlockZ()) - 3, (int)Math.ceil(var11.getZ() - 4.5 - 0.5));
         int var23 = Math.min(Math.max(var3.getBlockZ(), var9.getBlockZ()) + 3, (int)Math.floor(var11.getZ() + 4.5 - 0.5));

         for (int var24 = var20; var24 <= var21; var24++) {
            for (int var25 = var22; var25 <= var23; var25++) {
               for (int var26 = var15; var26 <= var16; var26++) {
                  double var27 = var24 + 0.5;
                  double var29 = var26 + 1.0;
                  double var31 = var25 + 0.5;
                  double var33 = var27 - var11.getX();
                  double var35 = var29 - var11.getY();
                  double var37 = var31 - var11.getZ();
                  double var39 = var33 * var33 + var35 * var35 + var37 * var37;
                  if (!(var39 > 20.25) && !(var39 < 0.64)) {
                     Material var41 = var8.getType(var24, var26, var25);
                     if (this.u(var41)) {
                        Block var42 = this.cSU.c(var8, var24, var26, var25);
                        if (this.cSU.k(var1, var42) && this.a(var42, var1, var2, var4, true, true)) {
                           Location var43 = new Location(var8, var27, var29, var31);
                           double var44 = this.cSU.h(var43, var9);
                           double var46 = this.cSU.h(var43, var3);
                           boolean var48 = var42.getX() == var9.getBlockX() && var42.getZ() == var9.getBlockZ();
                           boolean var49 = var42.getX() == var3.getBlockX() && var42.getZ() == var3.getBlockZ();
                           if (!var48 && !var49 && !(var44 <= 0.95) && !(var46 <= 0.95)) {
                              boolean var68 = false;
                           } else {
                              boolean var10000 = true;
                           }

                           int var51 = this.cSU.b(var42, 1, 1);
                           if (var51 < 1) {
                              Block var52 = this.cSU.a(var42, BlockFace.UP);
                              Block var53 = this.cSU.a(var52, BlockFace.UP);
                              if (var52.getType().isAir()
                                 && var53.getType().isAir()
                                 && this.cSU.n(var11, var43)
                                 && this.b(var1, var2, var4, var42, 0.01, true, true)) {
                                 rF var55 = this.cSU.h(var1, var2, var42);
                                 double var56 = this.cSU.h(var43, var9);
                                 double var58 = this.cSU.h(var43, var3);
                                 double var60 = this.cSU.h(var43, var10);
                                 double var62 = Math.abs(var42.getY() + 1.0 - Math.min(var9.getY(), var3.getY() + 1.0));
                                 double var64 = var55.Jr() * 3.0
                                    - var55.Js() * (var4 == null ? 1.0 : var4.Hw())
                                    - var56 * 2.45
                                    - var58 * 1.65
                                    - var62 * 0.35
                                    - var51 * 1.1;
                                 if (var48) {
                                    var64 += 18.0;
                                 }

                                 if (var49) {
                                    var64 += 12.0;
                                 }

                                 if (var56 <= 0.95) {
                                    var64 += 14.0;
                                 } else if (var56 <= 1.35) {
                                    var64 += 8.0;
                                 }

                                 if (var58 <= 0.95) {
                                    var64 += 8.0;
                                 }

                                 if (var42.getY() == var12 || var42.getY() == var12 + 1) {
                                    var64 += 3.0;
                                 }

                                 if (var60 < 1.55) {
                                    var64 -= 2.5;
                                 }

                                 if (var5 != null && var5.ddW != null && this.cSU.h(var43, var5.ddW) <= 1.75) {
                                    var64 += 2.0;
                                 }

                                 if (var64 > var18) {
                                    var18 = var64;
                                    var17 = var42;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         return var18 > -20.0 ? var17 : null;
      } else {
         return null;
      }
   }

   public boolean b(ud var1, Player var2, Player var3, Location var4, qQ var5, sR var6, long var7) {
      if (this.cSU.l(var6)) {
         return false;
      } else if (this.cSU.r(var6, var7) && !this.cSU.aa(var2, var3)) {
         return false;
      } else if (!this.cSU.k(var2, Material.OBSIDIAN)) {
         return false;
      } else if (!this.cSU.k(var2, Material.END_CRYSTAL)) {
         return false;
      } else if (!this.cSU.d(var6, var5, var7)) {
         return false;
      } else if (var6.daH) {
         return false;
      } else {
         World var9 = var4.getWorld();
         if (var9 == null) {
            return false;
         } else {
            boolean var10 = this.cSU.aa(var2, var3);
            boolean var11 = !var10 && this.cSU.ab(var2, var3);
            boolean var12 = var10 || var11;
            if (var11) {
               if (var7 - var6.cZz < 90L) {
                  return false;
               }

               var6.cZz = var7;
            }

            if (var10 && this.aj(var2, var3)) {
               return false;
            } else if (var12 && this.b(var2, var3, var5, var6, var7, var4)) {
               return false;
            } else {
               Location var13 = var3.getLocation();
               if (!var12 && this.c(var2, var3, var13)) {
                  return false;
               } else {
                  double var14 = var13.getY();
                  int var16 = (int)Math.floor(var14);
                  int var17 = (int)Math.floor(var2.getLocation().getY());
                  boolean var18 = var3.isOnGround() && Math.abs(var16 - var17) <= 1;
                  if (var18 && this.m(var2, var3, var6, var7)) {
                     return false;
                  } else {
                     double var19 = var11 ? 26.0 : 13.0;
                     int var21 = var12
                        ? Math.max(var9.getMinHeight(), Math.max((int)Math.ceil(var14 - var19), var17 - 2))
                        : (var18 ? Math.max(var9.getMinHeight(), Math.min(var16, var17)) : var4.getBlockY() - 1);
                     int var22 = var12
                        ? Math.min(var9.getMaxHeight() - 1, Math.min((int)Math.floor(var14 - 0.85), var17 + 4))
                        : (var18 ? Math.min(var9.getMaxHeight() - 1, Math.max(var16, var17) + 1) : var4.getBlockY() + 1);
                     Block var23 = null;
                     double var24 = -999.0;
                     int var26 = this.V(var12);
                     int var27 = this.W(var12);
                     int var28 = 0;
                     Location var29 = var2.getEyeLocation();

                     label192:
                     for (int var30 = -var26; var30 <= var26; var30++) {
                        for (int var31 = -var26; var31 <= var26; var31++) {
                           for (int var32 = var21; var32 <= var22; var32++) {
                              Block var33 = this.cSU.c(var9, var13.getBlockX() + var30, var32, var13.getBlockZ() + var31);
                              if (this.ah(var33) && this.cSU.k(var2, var33) && this.a(var33, var2, var3, var5, var12, true)) {
                                 double var34 = var33.getX() + 0.5 - var29.getX();
                                 double var36 = var33.getY() + 0.5 - var29.getY();
                                 double var38 = var33.getZ() + 0.5 - var29.getZ();
                                 double var40 = Math.sqrt(var34 * var34 + var36 * var36 + var38 * var38);
                                 if (!(var40 > 4.5) && !(var40 < 0.5)) {
                                    Block var42 = this.cSU.a(var33, BlockFace.UP);
                                    Block var43 = this.cSU.a(var42, BlockFace.UP);
                                    if (var42.getType().isAir() && var43.getType().isAir()) {
                                       if (++var28 > var27) {
                                          break label192;
                                       }

                                       if (var12
                                          ? this.b(var2, var3, var5, var33, var10 ? 0.01 : 0.05, var12, true)
                                          : this.a(var2, var3, var5, var33, 0.5, false, false, true)) {
                                          double var44 = this.cSU.h(var33.getLocation().add(0.5, 1.0, 0.5), var13);
                                          double var46 = 20.0 - var44;
                                          if (var33.getY() == var17) {
                                             var46 += 14.0;
                                          }

                                          if (var18 && var33.getY() >= Math.min(var16, var17)) {
                                             var46 += 8.0;
                                          }

                                          if (var11) {
                                             var46 += 6.0;
                                          }

                                          var46 -= Math.max(0, var33.getY() - var17) * 4.0;
                                          var46 -= Math.max(0, var17 - var33.getY()) * (var18 ? 8.0 : 1.25);
                                          var46 -= Math.abs(var33.getY() - var17) * 0.1;
                                          if (var46 > var24) {
                                             var24 = var46;
                                             var23 = var33;
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }

                     if (var23 == null) {
                        return false;
                     } else {
                        this.cSU.a(var6, var5, var3, var7);
                        this.cSU.o(var6, var7);
                        this.c(var6, var3, var23, var7);
                        this.cSU.a(var2, Material.OBSIDIAN);
                        boolean var48 = var12
                           ? this.b(var2, var3, var5, var23, var10 ? 0.01 : 0.05, var12, true)
                           : this.a(var2, var3, var5, var23, 0.5, false, false, true);
                        if (this.ah(var23) && this.cSU.k(var2, var23) && this.a(var23, var2, var3, var5, var12, true) && var48) {
                           this.b(var1, var2, var23, var6);
                           var23.setType(Material.OBSIDIAN);
                           this.cSU.IH();
                           var2.swingMainHand();
                           this.cSU.m(var2, Material.OBSIDIAN);
                           this.cSV.BD().b(var2, () -> {
                              this.cSU.v0(var2);
                              var6.daB = false;
                           }, 1L);
                           return true;
                        } else {
                           this.n(var6);
                           var6.daB = false;
                           return false;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public boolean c(ud var1, Player var2, Player var3, Location var4, qQ var5, sR var6, long var7) {
      if (this.cSU.l(var6)) {
         return false;
      } else if (this.cSU.r(var6, var7)) {
         return false;
      } else if (var6.dbC) {
         return false;
      } else if (this.cSU.n(var6, var7)) {
         return false;
      } else {
         long var9 = this.cSU.a(var5, var6);
         boolean var11 = this.cSU.aa(var2, var3) && this.ap(var2, var3, var5, var6, var7) && (var7 - var6.ddx <= 520L || var7 - var6.dbc <= 520L);
         if (!var11 && var7 - var6.cZu < var9) {
            return false;
         } else if (this.cSU.a(var4, 3.0, var2, var3, var6, var5, var7) >= 3) {
            return false;
         } else {
            double var12 = var3.getLocation().getY();
            if (this.q(var6, var7)) {
               Block var14 = this.cSU.ak(var6.ddw);
               if (var14.getType() == Material.OBSIDIAN && this.cSU.a(var14, var3, var6, var7)) {
                  Location var15 = var14.getLocation().add(0.5, 1.0, 0.5);
                  double var16 = var14.getY() + 1.0;
                  if (this.cSU.e(var16, var12)) {
                     double var18 = var2.getEyeLocation().distance(var15);
                     if (var18 <= 4.5 && var18 >= 0.8) {
                        if (!this.cSU.a(var2, var15, var5)) {
                           this.n(var6);
                        } else {
                           rF var20 = this.cSU.h(var2, var3, var14);
                           if (var20.Jh() && !this.cSU.j(var2, var14)) {
                              boolean var62 = this.cSU.a(var1, var2, var14, var3, var5, var6, var7);
                              if (var62) {
                                 this.n(var6);
                              }

                              return var62;
                           }

                           this.n(var6);
                        }
                     }
                  }
               } else {
                  this.n(var6);
               }
            }

            if (!this.cSU.c(var2, this.cSU.aa(var2, var3))) {
               return false;
            } else {
               Block var58 = null;
               double var59 = -999.0;
               int var17 = var4.getBlockY();
               Location var60 = var2.getEyeLocation();
               Location var19 = var3.getLocation();
               World var61 = var4.getWorld();
               int var21 = Math.max(var17 - 13, (int)Math.ceil(var60.getY() - 4.5 - 1.0));
               int var22 = Math.min(var17, (int)Math.floor(var60.getY() + 4.5 - 1.0));
               int var23 = Math.max(var4.getBlockX() - 3, (int)Math.ceil(var60.getX() - 4.5 - 0.5));
               int var24 = Math.min(var4.getBlockX() + 3, (int)Math.floor(var60.getX() + 4.5 - 0.5));
               int var25 = Math.max(var4.getBlockZ() - 3, (int)Math.ceil(var60.getZ() - 4.5 - 0.5));
               int var26 = Math.min(var4.getBlockZ() + 3, (int)Math.floor(var60.getZ() + 4.5 - 0.5));

               for (int var27 = var23; var27 <= var24; var27++) {
                  for (int var28 = var25; var28 <= var26; var28++) {
                     for (int var29 = var21; var29 <= var22; var29++) {
                        Material var30 = var61.getType(var27, var29, var28);
                        if (var30 == Material.OBSIDIAN || var30 == Material.BEDROCK) {
                           Block var31 = this.cSU.c(var61, var27, var29, var28);
                           double var32 = var31.getY() + 1.0;
                           if (this.cSU.e(var32, var12)) {
                              double var34 = var27 + 0.5;
                              double var36 = var28 + 0.5;
                              double var38 = var34 - var60.getX();
                              double var40 = var32 - var60.getY();
                              double var42 = var36 - var60.getZ();
                              double var44 = var38 * var38 + var40 * var40 + var42 * var42;
                              if (!(var44 > 20.25) && !(var44 < 0.64)) {
                                 Location var46 = new Location(var61, var34, var32, var36);
                                 if (this.cSU.a(var2, var46, var5) && this.cSU.a(var31, var3, var6, var7)) {
                                    rF var47 = this.cSU.h(var2, var3, var31);
                                    if (var47.Jh()) {
                                       double var48 = var47.Jr();
                                       double var50 = var47.Js();
                                       double var52 = this.cSU.h(var46, var19);
                                       double var54 = var12 - var32;
                                       double var56 = var48 * 2.0 - var52 * 0.65 - Math.max(0.0, var54) * 0.05 - var50 * var5.Hw();
                                       if (this.cSU.aa(var2, var3)) {
                                          var56 += 4.0;
                                       }

                                       if (var56 > var59) {
                                          var59 = var56;
                                          var58 = var31;
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               return var58 != null && var59 > (this.cSU.aa(var2, var3) ? -50.0 : 0.0) ? this.cSU.a(var1, var2, var58, var3, var5, var6, var7) : false;
            }
         }
      }
   }
}
