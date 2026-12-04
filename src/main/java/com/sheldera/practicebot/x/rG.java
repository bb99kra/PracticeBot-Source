package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.EnderCrystal;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

public final class rG {
   private static final double cRg = 4.5;
   private static final double cRh = 4.5;
   private static final long cRi = 600L;
   private static final double cRj = 0.45;
   private static final double cRk = 13.0;
   private static final double cRl = 26.0;
   private static final long cRm = 1600L;
   private static final double cRn = 4.5;
   private static final double cRo = 2.25;
   private static final double cRp = 3.25;
   private static final double cRq = 2.85;
   private static final double cRr = 1.85;
   private static final long cRs = 980L;
   private static final long cRt = 260L;
   private static final int cRu = 24;
   private static final long cRv = 260L;
   private final rl cRw;
   private final PracticeBotPlugin cRx;

   public rG(rl var1) {
      this.cRw = var1;
      this.cRx = var1.Ia();
   }

   private boolean p(Player var1, Player var2, sR var3, long var4) {
      return var3 == null ? true : var3.daB || var3.daJ || var3.dbC || var4 < var3.dbH || var4 < var3.daK || this.cRw.q(var3, var4) || this.ag(var1, var2);
   }

   private boolean ag(Player var1, Player var2) {
      return var1 != null && var2 != null && this.cRw.aa(var1, var2) ? var2.getVelocity().getY() < -0.08 || this.cRw.v1(var2) <= 3.25 : false;
   }

   private boolean a(Player var1, Player var2, sR var3, long var4, boolean var6, boolean var7) {
      if (var3 == null) {
         return true;
      } else if (var3.daB || var3.daJ || var3.dbC || var4 < var3.dbH || this.cRw.q(var3, var4)) {
         return true;
      } else if (var2 != null && this.cRw.h(var2, var3) && var4 <= var3.dbV + 120L) {
         return true;
      } else {
         return var6 && var2 != null
            ? var2.getVelocity().getY() < -0.08 || this.cRw.v1(var2) <= 3.25
            : var7 && var2 != null && var2.getVelocity().getY() < -0.16;
      }
   }

   private boolean a(Player var1, sR var2, long var3, boolean var5) {
      if (!var5 && this.cRw.IG()) {
         long var6 = Math.max(260L, this.cRw.P(false) * 50L);
         if (var2 != null && var3 - var2.cZz < var6) {
            return false;
         } else {
            boolean var8 = this.cRw.b(var1, "strict-obsidian-search", false);
            if (var8 && var2 != null) {
               var2.cZz = var3;
            }

            return var8;
         }
      } else {
         return true;
      }
   }

   private int e(boolean var1, boolean var2) {
      if (!var1 && this.cRw.IG()) {
         int var3 = this.cRw.Cu();
         if (var3 >= 350) {
            return var2 ? 1 : 1;
         } else if (var3 >= 300) {
            return var2 ? 2 : 1;
         } else if (var3 >= 250) {
            return var2 ? 2 : 2;
         } else if (var3 >= 150) {
            return var2 ? 2 : 2;
         } else if (var3 >= 100) {
            return var2 ? 3 : 2;
         } else {
            return 3;
         }
      } else {
         return 4;
      }
   }

   private int T(boolean var1) {
      if (!var1 && this.cRw.IG()) {
         int var2 = this.cRw.Cu();
         if (var2 >= 350) {
            return 5;
         } else if (var2 >= 300) {
            return 6;
         } else if (var2 >= 250) {
            return 8;
         } else if (var2 >= 150) {
            return 10;
         } else if (var2 >= 100) {
            return 14;
         } else {
            return var2 >= 35 ? 20 : 28;
         }
      } else {
         return Integer.MAX_VALUE;
      }
   }

   private int U(boolean var1) {
      if (!var1 && this.cRw.IG()) {
         int var2 = this.cRw.Cu();
         if (var2 >= 350) {
            return 5;
         } else if (var2 >= 300) {
            return 6;
         } else if (var2 >= 250) {
            return 7;
         } else if (var2 >= 150) {
            return 8;
         } else if (var2 >= 100) {
            return 10;
         } else {
            return var2 >= 35 ? 14 : 18;
         }
      } else {
         return 24;
      }
   }

   private rJ q(Player var1, Player var2, sR var3, long var4) {
      if (var1 != null && var2 != null && var3 != null && var3.dcv) {
         int var6 = Bukkit.getCurrentTick();
         int var7 = this.cRw.S(this.p(var1, var2, var3, var4));
         if (var3.dcw != Long.MIN_VALUE && var6 - var3.dcw < var7) {
            UUID var8 = var2.getUniqueId();
            Location var9 = var1.getLocation();
            Location var10 = var2.getLocation();
            if (var3.dcx != null
               && var3.dcx.equals(var8)
               && var3.dcy == var9.getBlockX()
               && var3.dcz == var9.getBlockY()
               && var3.dcA == var9.getBlockZ()
               && var3.dcB == var10.getBlockX()
               && var3.dcC == var10.getBlockY()
               && var3.dcD == var10.getBlockZ()
               && var3.dcE == var3.cZu
               && var3.dcF == var3.cZv
               && var3.dcG == var3.cZy) {
               Block var11 = this.g(var1, var3.dcH);
               Block var12 = this.g(var1, var3.dcI);
               return new rJ(var11, var12, var3.dcJ, var3.dcK, var3.dcL);
            } else {
               return null;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private rJ a(Player var1, Player var2, sR var3, rJ var4) {
      if (var1 != null && var2 != null && var3 != null && var4 != null) {
         Location var5 = var1.getLocation();
         Location var6 = var2.getLocation();
         var3.dcv = true;
         var3.dcw = Bukkit.getCurrentTick();
         var3.dcx = var2.getUniqueId();
         var3.dcy = var5.getBlockX();
         var3.dcz = var5.getBlockY();
         var3.dcA = var5.getBlockZ();
         var3.dcB = var6.getBlockX();
         var3.dcC = var6.getBlockY();
         var3.dcD = var6.getBlockZ();
         var3.dcE = var3.cZu;
         var3.dcF = var3.cZv;
         var3.dcG = var3.cZy;
         var3.dcH = var4.JE() == null ? null : var4.JE().getLocation().clone();
         var3.dcI = var4.JF() == null ? null : var4.JF().getLocation().clone();
         var3.dcJ = var4.JG();
         var3.dcK = var4.JH();
         var3.dcL = var4.JD();
         return var4;
      } else {
         return var4;
      }
   }

   private Block g(Player var1, Location var2) {
      return var1 != null && var2 != null && var2.getWorld() != null && var2.getWorld().equals(var1.getWorld()) ? this.cRw.ak(var2) : null;
   }

   private boolean a(Player var1, int var2, int var3, int var4) {
      if (var1 == null) {
         return false;
      } else {
         Location var5 = var1.getEyeLocation();
         double var6 = var2 + 0.5 - var5.getX();
         double var8 = var3 + 1.0 - var5.getY();
         double var10 = var4 + 0.5 - var5.getZ();
         double var12 = 4.62;
         return var6 * var6 + var8 * var8 + var10 * var10 <= var12 * var12;
      }
   }

   private boolean b(Player var1, int var2, int var3, int var4) {
      if (var1 == null) {
         return false;
      } else {
         Location var5 = var1.getEyeLocation();
         double var6 = var2 + 0.5 - var5.getX();
         double var8 = var3 + 0.5 - var5.getY();
         double var10 = var4 + 0.5 - var5.getZ();
         double var12 = 4.65;
         return var6 * var6 + var8 * var8 + var10 * var10 <= var12 * var12;
      }
   }

   private boolean af(Player var1, Player var2) {
      if (var1 != null && var2 != null && var2.isOnGround()) {
         int var3 = (int)Math.floor(var1.getLocation().getY());
         int var4 = (int)Math.floor(var2.getLocation().getY());
         return Math.abs(var3 - var4) <= 1;
      } else {
         return false;
      }
   }

   private boolean m(Player var1, Player var2, sR var3, long var4) {
      return this.af(var1, var2) && !this.cRw.Iq().j(var2, var3, var4);
   }

   private boolean a(Player var1, Player var2, sR var3, long var4, Block var6) {
      return this.af(var1, var2) && !this.cRw.b(var2, var3, var6, var4);
   }

   private boolean a(sR var1, Player var2, Block var3, long var4) {
      if (var1 == null || var3 == null || var3.getWorld() == null) {
         return false;
      } else if (!this.cRw.c(var1, var3, var4)) {
         return false;
      } else {
         this.b(var1, var2, var3, var4);
         Location var6 = var3.getLocation().add(0.5, 1.0, 0.5);
         var1.dbf = var6.clone();
         var1.dbg = Math.max(var1.dbg, var4 + 260L);
         if (var2 != null && this.cRw.h(var2, var1) && var4 >= var1.dbW && var4 <= var1.dbV + 120L) {
            var1.dcb = var3.getLocation().clone();
            long var7 = var1.dbW + 980L;
            var1.dcc = Math.max(var1.dcc, var7);
         }

         return true;
      }
   }

   private boolean al(Player var1, Player var2, qQ var3, sR var4, long var5) {
      if (!this.cRw.r(var4, var5)) {
         return false;
      } else {
         boolean var7 = this.cRw.d(var1, var2, var4)
            || this.cRw.aa(var1, var2)
            || this.cRw.q(var4, var5)
            || var4 != null && var5 < var4.dbH && var4.dbI != null
            || var2 != null && var4 != null && this.cRw.h(var2, var4) && (var5 <= var4.dbV || var5 <= var4.dcc)
            || var2 != null && var4 != null && var4.dbd != null && var4.dbd.equals(var2.getUniqueId()) && var5 - var4.dbc <= 1600L;
         if (var7) {
            this.cRw.q(var4);
            return false;
         } else {
            return true;
         }
      }
   }

   private boolean ah(Block var1) {
      if (var1 == null) {
         return false;
      } else {
         Material var2 = var1.getType();
         return var2.isAir()
            || var2 == Material.FIRE
            || var2 == Material.SOUL_FIRE
            || var2 == Material.SHORT_GRASS
            || var2 == Material.TALL_GRASS
            || var2 == Material.SNOW;
      }
   }

   public boolean a(ud var1, Player var2, Player var3, Block var4, qQ var5, sR var6, long var7) {
      if (this.cRw.l(var6)) {
         return false;
      } else {
         sc var9 = this.cRw.k(var2, var3, var5, var6, var7);
         if (var9.Kw() && this.b(var9.KE(), var4)) {
            this.b(var6, var4);
            return false;
         } else if (this.al(var2, var3, var5, var6, var7)) {
            return false;
         } else if (!this.cRw.k(var2, Material.END_CRYSTAL)) {
            return false;
         } else if (var4.getType() != Material.OBSIDIAN && var4.getType() != Material.BEDROCK) {
            return false;
         } else if (!this.cRw.d(var6, var4, var7)) {
            return false;
         } else if (this.a(var2, var3, var6, var7, var4)) {
            return false;
         } else if (!this.a(var4, var3, var6, var7)) {
            this.b(var6, var4);
            return false;
         } else if (var6.dbC) {
            return false;
         } else if (this.cRw.n(var6, var7)) {
            return false;
         } else {
            boolean var10 = this.cRw.aa(var2, var3)
               && this.cRw.q(var6, var7)
               && var6.ddw != null
               && this.b(this.cRw.ak(var6.ddw), var4)
               && var7 - var6.ddx <= 260L;
            boolean var11 = this.cRw.aa(var2, var3) && var7 < var6.dbH && var6.dbI != null && this.b(this.cRw.ak(var6.dbI), var4);
            long var12 = this.cRw.a(var5, var6);
            if (!var10 && !var11 && var7 - var6.cZu < var12) {
               return false;
            } else {
               if (var6.dbB != null) {
                  Entity var14 = Bukkit.getEntity(var6.dbB);
                  if (var14 != null && Bukkit.isOwnedByCurrentRegion(var14) && var14.isValid() && !var14.isDead()) {
                     if (this.cRw.a(var14, var6, var5, var7)) {
                        return false;
                     }

                     if (var14 instanceof EnderCrystal var27 && this.cRw.a(var2, var3, var5, var27, var6, var7) && var7 - var6.cZv >= this.cRw.b(var5, var6)) {
                        return this.cRw.a(var1, var2, var27, var3, var5, var6, var7);
                     }

                     return false;
                  }

                  this.cRw.o(var6);
               }

               if (this.cRw.a(var2, var3, var6, var5, var7)) {
                  return false;
               } else {
                  Location var26 = var4.getLocation().add(0.5, 1.0, 0.5);
                  double var15 = var4.getY() + 1.0;
                  double var17 = var3.getLocation().getY();
                  if (!this.cRw.a(var2, var26, var5)) {
                     return false;
                  } else if (!this.cRw.a(var2, var3, var4, var6, var7) && !this.cRw.e(var15, var17)) {
                     return false;
                  } else {
                     double var19 = var2.getEyeLocation().distance(var26);
                     if (var19 > 4.5) {
                        return false;
                     } else if (!this.cRw.n(var2.getEyeLocation(), var26)) {
                        return false;
                     } else {
                        rF var21 = this.cRw.h(var2, var3, var4);
                        if (this.b(var2, var3, var4, var21)) {
                           this.b(var6, var4);
                           return false;
                        } else if (!var21.Jh()) {
                           this.b(var6, var4);
                           return false;
                        } else {
                           boolean var22 = this.cRw.aa(var2, var3) || this.cRw.d(var2, var3, var6) || var6.def || this.cRw.h(var3, var6);
                           if (this.cRw.a(var5, var6, var7, "PLACE", var22)) {
                              return false;
                           } else if (!this.cRw.c(var2, var3, var22)) {
                              return false;
                           } else if (!this.a(var6, var3, var4, var7)) {
                              return false;
                           } else {
                              this.cRw.a(var6, var5, var3, var7);
                              if (!this.cRw.a(var2, Material.END_CRYSTAL)) {
                                 var6.daB = false;
                                 return false;
                              } else {
                                 this.cRw.x1(var2);
                                 if (!this.a(var4, var3, var6, var7)) {
                                    var6.daB = false;
                                    this.b(var6, var4);
                                    return false;
                                 } else {
                                    this.cRw.a(var1, var2, var4, var6);
                                    Location var23 = var4.getLocation().add(0.5, 1.0, 0.5);

                                    try {
                                       EnderCrystal var24 = var2.getWorld().spawn(var23, EnderCrystal.class, var0 -> var0.setShowingBottom(false));
                                       var2.swingMainHand();
                                       this.cRw.m(var2, Material.END_CRYSTAL);
                                       this.cRw.a(var2, Material.END_CRYSTAL);
                                       if (!this.cRw.a(var6, var24, var7)) {
                                          var24.remove();
                                          var6.daB = false;
                                          return false;
                                       }

                                       var6.dan = var24.getUniqueId();
                                       var6.cZu = var7;
                                       this.cRw.c(var5, var6);
                                       this.a(var6, var3, var4, var7);
                                       var6.daB = false;
                                       var6.dbC = false;
                                    } catch (Exception var25) {
                                       var6.daB = false;
                                       var6.dbC = false;
                                    }

                                    return true;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public double am(double var1) {
      if (var1 <= 1.0) {
         return 1.0;
      } else if (var1 <= 2.0) {
         return 0.8;
      } else if (var1 <= 4.0) {
         return 0.5;
      } else if (var1 <= 8.0) {
         return 0.3;
      } else {
         return var1 <= 12.0 ? 0.2 : 0.1;
      }
   }

   public boolean k(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      if (this.cRw.l(var5)) {
         return false;
      } else if (this.al(var2, var3, var4, var5, var6)) {
         return false;
      } else if (!this.cRw.k(var2, Material.OBSIDIAN)) {
         return false;
      } else if (!this.cRw.k(var2, Material.END_CRYSTAL)) {
         return false;
      } else if (!this.cRw.d(var5, var4, var6)) {
         return false;
      } else if (this.cRw.q(var5, var6)) {
         return false;
      } else if (var5.daH) {
         return false;
      } else {
         Location var8 = var3.getLocation();
         double var9 = var8.getY();
         boolean var11 = !var3.isOnGround() && this.cRw.v1(var3) >= 0.45 && this.cRw.aa(var2, var3);
         boolean var12 = !var11 && !var3.isOnGround() && this.cRw.v1(var3) >= 0.45 && this.cRw.ab(var2, var3);
         boolean var13 = var11 || var12;
         boolean var14 = this.a(var2, var3, var5, var6, var11, var12);
         if (!this.a(var2, var5, var6, var14)) {
            return false;
         } else {
            Block var15 = this.ao(var2, var3, var4, var5, var6);
            if (var15 == null && !this.cRw.a(var2, var3, var4, var5, var6, var8)) {
               Block var16 = null;
               double var17 = -999.0;
               if (var12 && (var14 || !this.cRw.IG())) {
                  if (var6 - var5.cZz < 90L) {
                     return false;
                  }

                  var5.cZz = var6;
               }

               if (var11 && this.cRw.Iv().aj(var2, var3)) {
                  return false;
               } else if (var13 && this.cRw.Iv().b(var2, var3, var4, var5, var6, var8)) {
                  return false;
               } else {
                  int var19 = (int)Math.floor(var2.getLocation().getY());
                  int var20 = (int)Math.floor(var9);
                  boolean var21 = var3.isOnGround() && Math.abs(var20 - var19) <= 1;
                  if (var21 && this.m(var2, var3, var5, var6)) {
                     return false;
                  } else {
                     int var68;
                     int var69;
                     if (var13) {
                        double var24 = var12 ? 26.0 : 13.0;
                        var68 = (int)Math.ceil(var9 - var24);
                        var69 = (int)Math.floor(var9 - 0.85);
                        var68 = Math.max(var68, var19 - 2);
                        var69 = Math.min(var69, var19 + 4);
                     } else if (var21) {
                        var68 = Math.max(var8.getWorld().getMinHeight(), Math.min(var19, var20));
                        var69 = Math.min(var8.getWorld().getMaxHeight() - 1, Math.max(var19, var20) + 1);
                     } else {
                        var69 = var20 - 1;
                        var68 = var20 - 3;
                     }

                     Location var70 = var2.getEyeLocation();
                     int var25 = var8.getBlockX();
                     int var26 = var8.getBlockZ();
                     int var27 = this.e(var14, var13);
                     int var28 = this.T(var14);
                     int var29 = 0;

                     label279:
                     for (int var30 = -var27; var30 <= var27; var30++) {
                        for (int var31 = -var27; var31 <= var27; var31++) {
                           int var32 = var25 + var30;
                           int var33 = var26 + var31;

                           for (int var34 = var68; var34 <= var69; var34++) {
                              if (this.b(var2, var32, var34, var33)) {
                                 Block var35 = this.cRw.c(var8.getWorld(), var32, var34, var33);
                                 if (this.ah(var35)) {
                                    Block var36 = this.cRw.a(var35, BlockFace.DOWN);
                                    if (var36.getType() != Material.OBSIDIAN) {
                                       Block var37 = this.cRw.a(var35, BlockFace.UP);
                                       Block var38 = this.cRw.a(var37, BlockFace.UP);
                                       if (var37.getType().isAir() && var38.getType().isAir()) {
                                          double var39 = var32 + 0.5 - var70.getX();
                                          double var41 = var34 + 0.5 - var70.getY();
                                          double var43 = var33 + 0.5 - var70.getZ();
                                          double var45 = Math.sqrt(var39 * var39 + var41 * var41 + var43 * var43);
                                          if (!(var45 > 4.5) && !(var45 < 0.5)) {
                                             boolean var47 = this.cRw.h(var3, var5) && var6 <= var5.dbV;
                                             boolean var48 = var13 || !var3.isOnGround() || this.cRw.v1(var3) >= 0.45;
                                             if (this.cRw.k(var2, var35) && this.cRw.a(var35, var2, var3, var4, var48, true)) {
                                                if (++var29 > var28) {
                                                   break label279;
                                                }

                                                Location var49 = var35.getLocation().add(0.5, 1.0, 0.5);
                                                double var50 = var35.getY() + 1.0;
                                                boolean var52 = this.cRw.a(var2, var3, var35, var5, var6) || this.cRw.e(var50, var9);
                                                if (var52 || var12) {
                                                   rF var53 = this.cRw.h(var2, var3, var35);
                                                   double var54 = var53.Jr();
                                                   double var56 = var9 - var50;
                                                   double var58 = var11 ? Math.min(0.05, this.am(var56)) : this.am(var56);
                                                   if ((var12 || !(var54 < var58))
                                                      && var53.Jh()
                                                      && (
                                                         var12
                                                            ? this.cRw.n(var2.getEyeLocation(), var49)
                                                            : this.cRw.a(var2, var3, var4, var35, var58, var47, var48, true)
                                                      )
                                                      && (var12 || !this.cRw.e(var3, var49))) {
                                                      double var60 = Math.sqrt(var30 * var30 + var31 * var31);
                                                      double var62 = var35.getY() == var19 ? 14.0 : 0.0;
                                                      if (var21 && var35.getY() >= Math.min(var19, var20)) {
                                                         var62 += 8.0;
                                                      }

                                                      var62 -= Math.max(0, var35.getY() - var19) * 4.0;
                                                      var62 -= Math.max(0, var19 - var35.getY()) * (var21 ? 8.0 : 1.25);
                                                      double var64 = Math.max(0.0, 3.0 - this.cRw.h(var49, var8)) * 1.8;
                                                      double var66 = 18.0 - var60 + var62 + var64 + var54 * 1.5;
                                                      if (var12) {
                                                         var66 += 6.0;
                                                         var66 -= Math.max(0.0, var9 - (var19 + 13.0)) * 0.12;
                                                      }

                                                      if (var66 > var17) {
                                                         var17 = var66;
                                                         var16 = var35;
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }

                     if (var16 != null && var17 > (var13 ? -50.0 : 5.0)) {
                        Location var71 = var16.getLocation().add(0.5, 0.5, 0.5);
                        this.cRw.a(var2, Material.OBSIDIAN);
                        Block var72 = this.cRw.a(var16, BlockFace.DOWN);
                        boolean var73 = this.cRw.h(var3, var5) && var6 <= var5.dbV;
                        boolean var74 = var13 || !var3.isOnGround() || this.cRw.v1(var3) >= 0.45;
                        double var75 = var11 ? 0.01 : this.am(var9 - (var16.getY() + 1.0));
                        boolean var76 = var12
                           ? this.cRw.n(var2.getEyeLocation(), var16.getLocation().add(0.5, 1.0, 0.5))
                           : this.cRw.a(var2, var3, var4, var16, var75, var73, var74, true);
                        if (this.ah(var16)
                           && this.cRw.k(var2, var16)
                           && this.cRw.a(var16, var2, var3, var4, var74, true)
                           && var72.getType() != Material.OBSIDIAN
                           && var76) {
                           this.cRw.c(var1, var2, var71, var5);
                           var16.setType(Material.OBSIDIAN);
                           this.cRw.IH();
                           var2.swingMainHand();
                           this.cRw.m(var2, Material.OBSIDIAN);
                           this.cRw.a(var5, var4, var3, var6);
                           this.cRw.o(var5, var6);
                           var5.dbH = var6 + 600L;
                           var5.dbI = var16.getLocation().add(0.5, 0.5, 0.5);
                           this.a(var5, var3, var16, var6);
                           this.cRx.BD().b(var2, () -> {
                              this.cRw.v0(var2);
                              var5.daB = false;
                           }, 1L);
                           return true;
                        }
                     }

                     return false;
                  }
               }
            } else {
               return false;
            }
         }
      }
   }

   public boolean j(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      if (this.cRw.l(var5)) {
         return false;
      } else if (this.al(var2, var3, var4, var5, var6)) {
         return false;
      } else if (var5.dbC) {
         return false;
      } else if (this.cRw.n(var5, var6)) {
         return false;
      } else {
         long var8 = this.cRw.a(var4, var5);
         if (var6 - var5.cZu < var8) {
            return false;
         } else {
            if (var5.dbB != null) {
               Entity var10 = Bukkit.getEntity(var5.dbB);
               if (var10 != null && Bukkit.isOwnedByCurrentRegion(var10) && var10.isValid() && !var10.isDead()) {
                  return false;
               }

               this.cRw.o(var5);
            }

            double var22 = var3.getLocation().getY();
            sc var12 = this.cRw.k(var2, var3, var4, var5, var6);
            Block var13 = this.ao(var2, var3, var4, var5, var6);
            if (var13 != null && this.g(var2, var3, var4, var5, var6, var13)) {
               this.w(var5);
               var13 = null;
               var12 = this.cRw.k(var2, var3, var4, var5, var6);
            }

            if (var13 != null && var12.KB() != sd.PLACE_SAFE && var12.KB() != sd.BREAK_SAFE) {
               this.w(var5);
               var13 = null;
               var12 = this.cRw.k(var2, var3, var4, var5, var6);
            }

            if (var12.Kw()) {
               return false;
            } else if (var12.KB() == sd.PLACE_SAFE && var12.KE() != null) {
               return this.a(var1, var2, var3, var12.KE(), var4, var5, var6);
            } else if (var12.KB() == sd.CREATE_OBSIDIAN_PRESSURE && var12.KF() != null && this.a(var1, var2, var3, var4, var5, var6, var12.KF())) {
               return true;
            } else {
               Block var14 = var12.KE();
               if (var14 != null) {
                  Block var15 = this.cRw.z(var2, var3);
                  if (var15 != null) {
                     return this.a(var1, var2, var3, var15, var4, var5, var6);
                  }

                  if (this.cRw.d(var5, var4, var6)
                     && this.cRw.k(var2, Material.OBSIDIAN)
                     && this.cRw.k(var2, Material.END_CRYSTAL)
                     && !var5.daH
                     && !this.cRw.Iv().c(var2, var3, var3.getLocation())) {
                     Block var16 = this.cRw.e(var2, var3, var4, var5, var6);
                     if (var16 != null) {
                        if (this.m(var2, var3, var5, var6)) {
                           return false;
                        }

                        if (this.cRw.aa(var2, var3) && this.cRw.Iv().aj(var2, var3)) {
                           return false;
                        }

                        if (!this.cRw.a(var2, var16, var4)) {
                           return false;
                        }

                        if (!this.a(var5, var3, var16, var6)) {
                           return false;
                        }

                        this.cRw.a(var5, var4, var3, var6);
                        this.cRw.o(var5, var6);
                        this.cRw.a(var2, Material.OBSIDIAN);
                        boolean var31 = this.cRw.aa(var2, var3);
                        if (this.ah(var16)
                           && this.cRw.k(var2, var16)
                           && this.cRw.a(var16, var2, var3, var4, var31, true)
                           && this.cRw.a(var2, var3, var4, var16, var31 ? 0.01 : 0.5, false, var31, true)) {
                           this.cRw.c(var1, var2, var16.getLocation().add(0.5, 0.5, 0.5), var5);
                           var16.setType(Material.OBSIDIAN);
                           this.cRw.IH();
                           var2.swingMainHand();
                           this.cRw.m(var2, Material.OBSIDIAN);
                           this.a(var5, var3, var16, var6);
                           this.cRx.BD().b(var2, () -> {
                              this.cRw.v0(var2);
                              var5.daB = false;
                           }, 1L);
                           return true;
                        }

                        var5.daB = false;
                        this.cRw.n(var5);
                        return false;
                     }
                  }

                  if (this.cRw.n(var2, var3, var4, var5, var6)) {
                     this.cRw.v0(var2);
                  }
               }

               if (this.cRw.a(var2, var3, var5, var4, var6)) {
                  return false;
               } else {
                  if (this.cRw.q(var5, var6)) {
                     Block var24 = this.cRw.ak(var5.ddw);
                     if (var24.getType() == Material.OBSIDIAN && this.a(var24, var3, var5, var6)) {
                        Location var26 = var24.getLocation().add(0.5, 1.0, 0.5);
                        double var17 = var24.getY() + 1.0;
                        if (!this.cRw.e(var17, var22)) {
                           this.cRw.n(var5);
                        } else {
                           double var19 = var2.getEyeLocation().distance(var26);
                           if (var19 <= 4.5 && var19 >= 0.8) {
                              if (!this.cRw.a(var2, var26, var4)) {
                                 this.cRw.n(var5);
                              } else {
                                 rF var21 = this.cRw.h(var2, var3, var24);
                                 if (var21.Jh() && !this.b(var2, var3, var24, var21)) {
                                    if (this.a(var1, var2, var3, var24, var4, var5, var6)) {
                                       this.a(var5, var3, var24, var6);
                                       return true;
                                    }
                                 } else {
                                    this.b(var5, var24);
                                 }
                              }
                           }
                        }
                     }

                     this.cRw.n(var5);
                  }

                  rJ var25 = this.an(var2, var3, var4, var5, var6);
                  Block var27 = var25.JE();
                  if (var27 != null) {
                     double var30 = this.h(var2, var3, var4, var5, var6, var27);
                     return this.cRw.a(var1, var2, var27, var3, var4, var5, var6);
                  } else {
                     String var28 = var25.JH();
                     if (var28 != null
                        && var28.contains("LOS_FAIL")
                        && var25.JF() != null
                        && this.cRw.a(var1, var2, var3, var25.JF().getLocation().add(0.5, 1.0, 0.5), var5, var6)) {
                        return true;
                     } else {
                        if (this.cRw.r(var2, var3, var4, var5, var6)) {
                           var28 = "TARGET_BASE_PRESSURE_NEEDS_RECOVERY:" + var28;
                        }

                        return false;
                     }
                  }
               }
            }
         }
      }
   }

   public Block am(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.an(var1, var2, var3, var4, var5).JE();
   }

   private boolean a(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6, Block var8) {
      if (var8 != null && this.cRw.d(var5, var4, var6) && this.cRw.k(var2, Material.OBSIDIAN) && this.cRw.k(var2, Material.END_CRYSTAL) && !var5.daH) {
         boolean var9 = this.cRw.aa(var2, var3);
         if (this.m(var2, var3, var5, var6)) {
            return false;
         } else if (var9 && this.cRw.Iv().aj(var2, var3)) {
            return false;
         } else if (!var9 && this.cRw.Iv().c(var2, var3, var3.getLocation())) {
            return false;
         } else if (!this.cRw.a(var2, var8, var4)) {
            return false;
         } else if (!this.a(var5, var3, var8, var6)) {
            return false;
         } else {
            this.cRw.a(var5, var4, var3, var6);
            this.cRw.o(var5, var6);
            this.cRw.a(var2, Material.OBSIDIAN);
            if (this.ah(var8)
               && this.cRw.k(var2, var8)
               && this.cRw.a(var8, var2, var3, var4, var9, true)
               && this.cRw.a(var2, var3, var4, var8, var9 ? 0.01 : 0.5, false, var9, true)) {
               this.cRw.c(var1, var2, var8.getLocation().add(0.5, 0.5, 0.5), var5);
               var8.setType(Material.OBSIDIAN);
               this.cRw.IH();
               var2.swingMainHand();
               this.cRw.m(var2, Material.OBSIDIAN);
               this.a(var5, var3, var8, var6);
               this.cRx.BD().b(var2, () -> {
                  this.cRw.v0(var2);
                  var5.daB = false;
               }, 1L);
               return true;
            } else {
               var5.daB = false;
               this.cRw.n(var5);
               return false;
            }
         }
      } else {
         return false;
      }
   }

   public rJ an(Player var1, Player var2, qQ var3, sR var4, long var5) {
      if (var1 == null || var2 == null || var3 == null || var4 == null) {
         return new rJ(null, null, -999.0, "MISSING_CONTEXT", false);
      } else if (var1.isValid() && !var1.isDead() && var2.isValid() && !var2.isDead()) {
         if (!var1.getWorld().equals(var2.getWorld())) {
            return new rJ(null, null, -999.0, "DIFFERENT_WORLD", false);
         } else if (!this.cRw.k(var1, Material.END_CRYSTAL)) {
            return new rJ(null, null, -999.0, "NO_END_CRYSTAL", false);
         } else {
            rJ var7 = this.q(var1, var2, var4, var5);
            if (var7 != null) {
               return var7;
            } else {
               boolean var8 = this.p(var1, var2, var4, var5);
               if (!var8 && this.cRw.IG() && !this.cRw.b(var1, "crystal-placement-search", false)) {
                  return new rJ(null, null, -999.0, "HIGH_LOAD_THROTTLED", false);
               } else {
                  rI var9 = new rI();
                  var9.cRG = this.U(var8);
                  Block var10 = this.ao(var1, var2, var3, var4, var5);
                  if (var10 != null) {
                     rH var11 = this.j(var1, var2, var3, var4, var5, var10);
                     if (var11.JB()) {
                        double var12 = this.d(var10, var2);
                        if (!this.cRw.aa(var1, var2) || var12 <= 1.85) {
                           return this.a(var1, var2, var4, new rJ(var10, null, Math.max(var11.Dk(), 2.25), "REUSABLE_PRESSURE_BASE", false));
                        }

                        this.a(var1, var2, var3, var4, var5, var10, 0.65, var9);
                     } else {
                        if (!this.cRw.aa(var1, var2)) {
                           return this.a(var1, var2, var4, new rJ(null, var10, var11.Dk(), "LOCKED_SINGLE_PRESSURE_BASE:" + var11.Jn(), var11.JD()));
                        }

                        this.w(var4);
                     }
                  }

                  Block var28 = this.cRw.w1(var2);
                  if (var28 != null) {
                     this.a(var1, var2, var3, var4, var5, var28, 2.5, var9);
                  }

                  Block var29 = this.cRw.z(var1, var2);
                  if (var29 != null) {
                     this.a(var1, var2, var3, var4, var5, var29, 2.0, var9);
                  }

                  Location var13 = var2.getLocation();
                  int var14 = (int)Math.floor(var13.getY());
                  int var15 = var14 - 13;
                  Location var16 = var1.getEyeLocation();
                  int var17 = (int)Math.floor(var16.getY() - 4.5 - 1.1);
                  int var18 = (int)Math.ceil(var16.getY() + 4.5 - 0.85);
                  var15 = Math.max(var15, var17);
                  var14 = Math.min(var14, var18);
                  if (var15 <= var14) {
                     int var19 = var13.getBlockX();
                     int var20 = var13.getBlockZ();
                     int var21 = 4;
                     if (!var8 && this.cRw.IG()) {
                        int var22 = this.cRw.Cu();
                        var21 = var22 >= 350 ? 1 : (var22 >= 250 ? 2 : (var22 >= 150 ? 2 : 3));
                     }

                     for (int var33 = -var21; var33 <= var21; var33++) {
                        for (int var23 = -var21; var23 <= var21; var23++) {
                           int var24 = var19 + var33;
                           int var25 = var20 + var23;

                           for (int var26 = var15; var26 <= var14; var26++) {
                              if (this.a(var1, var24, var26, var25)) {
                                 Block var27 = this.cRw.c(var13.getWorld(), var24, var26, var25);
                                 this.a(var1, var2, var3, var4, var5, var27, var9);
                              }
                           }
                        }
                     }
                  }

                  this.a(var1, var2, var3, var4, var5, var9);
                  if (var9.cRC != null && var9.cRD > (this.cRw.aa(var1, var2) ? -50.0 : 2.0)) {
                     return this.a(var1, var2, var4, new rJ(var9.cRC, null, var9.cRD, "BEST_SCORE=" + var9.cRD, false));
                  } else {
                     String var32;
                     if (var9.cRB) {
                        var32 = var9.cRd == null ? "CANDIDATE_REJECTED_SELF_DAMAGE_UNSAFE" : "CANDIDATE_REJECTED_SELF_DAMAGE_UNSAFE:" + var9.cRd;
                     } else if (var9.cRA != null) {
                        var32 = var9.cRA;
                     } else if (var9.cRE) {
                        var32 = "BEST_SCORE_TOO_LOW=" + var9.cRD;
                     } else {
                        var32 = "NO_CANDIDATE_BASE";
                     }

                     return this.a(var1, var2, var4, new rJ(null, var9.cRF, var9.cRD, var32, var9.cRB));
                  }
               }
            }
         }
      } else {
         return new rJ(null, null, -999.0, "INVALID_ENTITY", false);
      }
   }

   private void a(Player var1, Player var2, qQ var3, sR var4, long var5, Block var7, double var8, rI var10) {
      rH var11 = this.j(var1, var2, var3, var4, var5, var7);
      if (var11.JC()) {
         var10.cRE = true;
         if (var11.JB()) {
            double var12 = var11.Dk() + var8;
            if (var12 > var10.cRD) {
               var10.cRD = var12;
               var10.cRC = var7;
            }
         } else {
            if (var11.JD()) {
               var10.cRB = true;
               if (var10.cRd == null) {
                  var10.cRd = var11.Jn();
               }

               if (var10.cRF == null) {
                  var10.cRF = var7;
               }
            }

            if (var10.cRA == null || this.ag(var11.Jn(), var10.cRA)) {
               var10.cRA = var11.Jn();
               var10.cRF = var7;
            }
         }
      }
   }

   private void a(Player var1, Player var2, qQ var3, sR var4, long var5, Block var7, rI var8) {
      rH var9 = this.i(var1, var2, var3, var4, var5, var7);
      if (var9.JC()) {
         var8.cRE = true;
         if (var9.JB()) {
            this.a(var8, var7, var9.Dk());
         } else {
            if (var8.cRA == null || this.ag(var9.Jn(), var8.cRA)) {
               var8.cRA = var9.Jn();
               var8.cRF = var7;
            }
         }
      }
   }

   private void a(Player var1, Player var2, qQ var3, sR var4, long var5, rI var7) {
      if (!var7.cRH.isEmpty()) {
         for (rK var9 : var7.cRH) {
            this.a(var1, var2, var3, var4, var5, var9.JI(), 0.0, var7);
         }
      }
   }

   private void a(rI var1, Block var2, double var3) {
      for (int var5 = 0; var5 < var1.cRH.size(); var5++) {
         rK var6 = var1.cRH.get(var5);
         if (this.b(var6.JI(), var2)) {
            if (var3 > var6.JJ()) {
               var1.cRH.set(var5, new rK(var2, var3));
            }

            return;
         }
      }

      if (var1.cRH.size() < var1.cRG) {
         var1.cRH.add(new rK(var2, var3));
      } else {
         int var11 = -1;
         double var12 = Double.MAX_VALUE;

         for (int var8 = 0; var8 < var1.cRH.size(); var8++) {
            double var9 = var1.cRH.get(var8).JJ();
            if (var9 < var12) {
               var12 = var9;
               var11 = var8;
            }
         }

         if (var11 >= 0 && var3 > var12) {
            var1.cRH.set(var11, new rK(var2, var3));
         }
      }
   }

   private boolean ag(String var1, String var2) {
      return this.dX(var1) > this.dX(var2);
   }

   private int dX(String var1) {
      if (var1 == null) {
         return 0;
      } else if (var1.startsWith("SELF_DAMAGE_UNSAFE")) {
         return 60;
      } else if (var1.startsWith("OUT_OF_REACH")) {
         return 50;
      } else if (var1.equals("NO_PLACEMENT_SPACE")) {
         return 45;
      } else if (var1.equals("LOS_FAIL")) {
         return 40;
      } else if (var1.equals("OUTSIDE_FOV")) {
         return 38;
      } else if (var1.equals("VERTICAL_INVALID")) {
         return 35;
      } else if (var1.equals("LOW_ENEMY_DAMAGE")) {
         return 30;
      } else {
         return var1.equals("BLOCKED_BY_PLAYER_POSITION") ? 25 : 10;
      }
   }

   public Block ao(Player var1, Player var2, qQ var3, sR var4, long var5) {
      if (var1 != null && var2 != null && var4 != null && var4.dbb != null) {
         if (var4.dbd != null && var4.dbd.equals(var2.getUniqueId())) {
            long var7 = 1600L;
            if (var3 != null) {
               boolean var9 = this.cRw.y1(var2);
               long var10 = this.cRw.a(var3, var9);
               long var12 = this.cRw.b(var3, var9);
               var7 = Math.max(var7, Math.max(var10, var12) + 260L);
            }

            if (var5 - var4.dbc > var7) {
               this.v(var4);
               return null;
            } else {
               Block var17 = this.cRw.ak(var4.dbb);
               if (this.aj(var17) && var17.getWorld().equals(var2.getWorld())) {
                  Location var18 = var17.getLocation().add(0.5, 1.0, 0.5);
                  if (this.a(var4, var2, var18)) {
                     this.v(var4);
                     return null;
                  } else if (this.g(var1, var2, var3, var4, var5, var17)) {
                     this.w(var4);
                     return null;
                  } else {
                     double var11 = this.cRw.h(var18, var2.getLocation());
                     double var13 = this.cRw.aa(var1, var2) ? 2.85 : 4.5;
                     if (var11 > var13) {
                        this.v(var4);
                        return null;
                     } else if (!this.cRw.a(var1, var2, var17, var4, var5)) {
                        this.v(var4);
                        return null;
                     } else {
                        double var15 = var1.getEyeLocation().distance(var18);
                        if (!(var15 > 4.5) && !(var15 < 0.8)) {
                           if (!this.cRw.n(var1.getEyeLocation(), var18)) {
                              this.v(var4);
                              return null;
                           } else {
                              return var17;
                           }
                        } else {
                           this.v(var4);
                           return null;
                        }
                     }
                  }
               } else {
                  this.v(var4);
                  return null;
               }
            }
         } else {
            this.v(var4);
            return null;
         }
      } else {
         return null;
      }
   }

   public boolean ad(Block var1) {
      if (!this.ai(var1)) {
         return false;
      } else {
         Location var2 = var1.getLocation().add(0.5, 1.0, 0.5);
         if (!Bukkit.isOwnedByCurrentRegion(var2, 1)) {
            return false;
         } else {
            for (Entity var4 : var1.getWorld().getNearbyEntities(var2, 0.6, 0.9, 0.6)) {
               if (Bukkit.isOwnedByCurrentRegion(var4) && (var4 instanceof EnderCrystal || var4 instanceof Player)) {
                  Location var5 = var4.getLocation();
                  double var6 = Math.abs(var5.getY() - var2.getY());
                  double var8 = Math.sqrt(Math.pow(var5.getX() - var2.getX(), 2.0) + Math.pow(var5.getZ() - var2.getZ(), 2.0));
                  if (var6 < 1.2 && var8 < 0.6) {
                     return false;
                  }
               }
            }

            return true;
         }
      }
   }

   public boolean a(Block var1, Player var2, sR var3, long var4) {
      if (!this.ai(var1)) {
         return false;
      } else {
         Location var6 = var1.getLocation().add(0.5, 1.0, 0.5);
         if (!Bukkit.isOwnedByCurrentRegion(var6, 1)) {
            return false;
         } else {
            for (Entity var8 : var1.getWorld().getNearbyEntities(var6, 0.6, 0.9, 0.6)) {
               if (Bukkit.isOwnedByCurrentRegion(var8)
                  && (var8 instanceof EnderCrystal || var8 instanceof Player)
                  && (!(var2 != null && var8 instanceof Player var9) || !var9.getUniqueId().equals(var2.getUniqueId()) || !this.a(var2, var3, var1, var4))) {
                  Location var14 = var8.getLocation();
                  double var10 = Math.abs(var14.getY() - var6.getY());
                  double var12 = Math.sqrt(Math.pow(var14.getX() - var6.getX(), 2.0) + Math.pow(var14.getZ() - var6.getZ(), 2.0));
                  if (var10 < 1.2 && var12 < 0.6) {
                     return false;
                  }
               }
            }

            return true;
         }
      }
   }

   private boolean ai(Block var1) {
      if (var1 == null) {
         return false;
      } else {
         Block var2 = this.cRw.a(var1, BlockFace.UP);
         Block var3 = this.cRw.a(var2, BlockFace.UP);
         return var2.getType().isAir() && var3.getType().isAir();
      }
   }

   public boolean a(Player var1, sR var2, Block var3, long var4) {
      if (var1 != null && var3 != null) {
         double var6 = var3.getY() + 1.0;
         return this.cRw.b(var1, var2, var3, var4) ? true : !var1.isOnGround() && this.cRw.v1(var1) >= 0.45 && this.cRw.e(var6, var1.getLocation().getY());
      } else {
         return false;
      }
   }

   private void b(sR var1, Player var2, Block var3, long var4) {
      if (var1 != null && var3 != null && var3.getWorld() != null) {
         var1.dbb = var3.getLocation().clone();
         var1.dbc = var4;
         var1.dbd = var2 == null ? null : var2.getUniqueId();
         var1.dbe = var2 == null ? null : var2.getLocation().clone();
      }
   }

   private void v(sR var1) {
      if (var1 != null) {
         var1.dbb = null;
         var1.dbc = 0L;
         var1.dbd = null;
         var1.dbe = null;
      }
   }

   private boolean a(sR var1, Player var2, Location var3) {
      if (var1 != null && var2 != null && var3 != null && var1.dbe != null && var1.dbe.getWorld() != null && var1.dbe.getWorld().equals(var2.getWorld())) {
         Location var4 = var2.getLocation();
         double var5 = this.cRw.h(var1.dbe, var4);
         double var7 = this.cRw.h(var3, var4);
         return var5 > 2.25 && var7 > 3.25;
      } else {
         return false;
      }
   }

   private boolean g(Player var1, Player var2, qQ var3, sR var4, long var5, Block var7) {
      if (var1 == null || var2 == null || var4 == null || var7 == null) {
         return false;
      } else if (this.k(var1, var2, var3, var4, var5, var7)) {
         return false;
      } else if (!this.a(var7, var2, var4, var5)) {
         return true;
      } else if (!this.cRw.a(var1, var2, var7, var4, var5)) {
         return true;
      } else {
         Location var8 = var7.getLocation().add(0.5, 1.0, 0.5);
         if (this.cRw.aa(var1, var2) && this.cRw.h(var8, var2.getLocation()) > 2.85) {
            return true;
         } else {
            double var9 = var1.getEyeLocation().distance(var8);
            if (!(var9 > 4.5) && !(var9 < 0.8)) {
               if (!this.cRw.n(var1.getEyeLocation(), var8)) {
                  return true;
               } else {
                  rF var11 = this.cRw.h(var1, var2, var7);
                  return !var11.Jh() || this.b(var1, var2, var7, var11);
               }
            } else {
               return true;
            }
         }
      }
   }

   private void w(sR var1) {
      if (var1 != null) {
         this.v(var1);
         this.cRw.n(var1);
         this.cRw.o(var1);
         this.cRw.r(var1);
         var1.dbf = null;
         var1.dbg = 0L;
         var1.daB = false;
         var1.daJ = false;
         var1.dbC = false;
      }
   }

   private void b(sR var1, Block var2) {
      if (var1 != null && var2 != null) {
         if (var1.ddw != null && this.b(this.cRw.ak(var1.ddw), var2)) {
            this.cRw.n(var1);
         }

         if (var1.dbI != null && this.b(this.cRw.ak(var1.dbI), var2)) {
            var1.dbI = null;
            var1.dbH = 0L;
         }

         if (var1.dbb != null && this.b(this.cRw.ak(var1.dbb), var2)) {
            this.v(var1);
         }
      }
   }

   private double h(Player var1, Player var2, qQ var3, sR var4, long var5, Block var7) {
      return this.j(var1, var2, var3, var4, var5, var7).Dk();
   }

   private rH i(Player var1, Player var2, qQ var3, sR var4, long var5, Block var7) {
      if (var1 == null || var2 == null || var3 == null || var4 == null || var7 == null) {
         return new rH(false, -999.0, "MISSING_CONTEXT", false);
      } else if (!this.aj(var7)) {
         return new rH(false, -999.0, "NO_CANDIDATE_BASE", false);
      } else if (!this.cRw.a(var1, var2, var7, var4, var5)) {
         return new rH(true, -999.0, "VERTICAL_INVALID", false);
      } else if (this.a(var1, var2, var4, var5, var7)) {
         return new rH(true, -999.0, "WAITING_POST_MELEE_LIFT", false);
      } else {
         Location var8 = var7.getLocation().add(0.5, 1.0, 0.5);
         Location var9 = var1.getEyeLocation();
         double var10 = var8.getX() - var9.getX();
         double var12 = var8.getY() - var9.getY();
         double var14 = var8.getZ() - var9.getZ();
         double var16 = var10 * var10 + var12 * var12 + var14 * var14;
         if (var16 > 20.25 || var16 < 0.64) {
            return new rH(true, -999.0, "OUT_OF_REACH", false);
         } else if (this.cRw.j(var1, var7) || this.cRw.c(var7, var2)) {
            return new rH(true, -999.0, "BLOCKED_BY_PLAYER_POSITION", false);
         } else if (!this.ai(var7)) {
            return new rH(true, -999.0, "NO_PLACEMENT_SPACE", false);
         } else if (!this.cRw.a(var1, var8, var3)) {
            return new rH(true, -999.0, "OUTSIDE_FOV", false);
         } else {
            double var18 = this.cRw.h(var8, var2.getLocation());
            double var20 = var2.getLocation().getY() - (var7.getY() + 1.0);
            double var22 = 16.0 - var18 * 3.0 - Math.abs(var20) * 0.85 - Math.sqrt(var16) * 0.2 - this.h(var1, var8);
            if (var20 <= 1.0) {
               var22 += 4.0;
            }

            if (this.cRw.aa(var1, var2)) {
               var22 += var18 <= 1.85 ? 4.0 : 1.0;
            }

            return new rH(true, var22, "FAST_ACCEPTED", false);
         }
      }
   }

   private rH j(Player var1, Player var2, qQ var3, sR var4, long var5, Block var7) {
      if (var1 == null || var2 == null || var3 == null || var4 == null || var7 == null) {
         return new rH(false, -999.0, "MISSING_CONTEXT", false);
      } else if (!this.aj(var7)) {
         return new rH(false, -999.0, "NO_CANDIDATE_BASE", false);
      } else {
         Location var8 = var7.getLocation().add(0.5, 1.0, 0.5);
         double var9 = var7.getY() + 1.0;
         if (!this.cRw.a(var1, var2, var7, var4, var5)) {
            return new rH(true, -999.0, "VERTICAL_INVALID", false);
         } else if (this.a(var1, var2, var4, var5, var7)) {
            return new rH(true, -999.0, "WAITING_POST_MELEE_LIFT", false);
         } else {
            double var11 = var1.getEyeLocation().distance(var8);
            if (var11 > 4.5 || var11 < 0.8) {
               return new rH(true, -999.0, "OUT_OF_REACH", false);
            } else if (this.cRw.j(var1, var7) || this.cRw.c(var7, var2)) {
               return new rH(true, -999.0, "BLOCKED_BY_PLAYER_POSITION", false);
            } else if (!this.cRw.a(var1, var8, var3)) {
               return new rH(true, -999.0, "OUTSIDE_FOV", false);
            } else if (!this.cRw.n(var1.getEyeLocation(), var8)) {
               return new rH(true, -999.0, "LOS_FAIL", false);
            } else if (!this.a(var7, var2, var4, var5)) {
               return new rH(true, -999.0, "NO_PLACEMENT_SPACE", false);
            } else {
               rF var13 = this.cRw.h(var1, var2, var7);
               if (this.b(var1, var2, var7, var13)) {
                  return new rH(true, -999.0, "BAD_SELF_DAMAGE_PLACEMENT " + var13.Jo(), true);
               } else if (!var13.Jh()) {
                  boolean var25 = !var13.Jx() || !var13.Jz();
                  return new rH(true, -999.0, "SELF_DAMAGE_UNSAFE " + var13.Jo(), var25);
               } else {
                  double var14 = var13.Jr();
                  double var16 = var13.Js();
                  double var18 = var2.getLocation().getY() - var9;
                  boolean var20 = this.cRw.aa(var1, var2) && this.cRw.a(var1, var2, var7, var4, var5);
                  double var21 = var20 ? Math.min(0.05, this.am(var18)) : this.am(var18);
                  if (var14 < var21) {
                     return new rH(true, -999.0, "LOW_ENEMY_DAMAGE", false);
                  } else {
                     double var23 = var14 * var3.Hv() * 2.0 - var16 * var3.Hw() * 2.0 - this.h(var1, var8);
                     if (var20) {
                        var23 += 3.0;
                     }

                     if (var18 <= 1.0) {
                        var23 += 5.0;
                     }

                     if (var14 >= var2.getHealth()) {
                        var23 += 150.0;
                     }

                     return new rH(true, var23, "ACCEPTED", false);
                  }
               }
            }
         }
      }
   }

   private double h(Player var1, Location var2) {
      if (var1 != null && var2 != null && var2.getWorld() != null && var2.getWorld().equals(var1.getWorld())) {
         Location var3 = var1.getEyeLocation();
         Vector var4 = var2.toVector().subtract(var3.toVector());
         double var5 = Math.sqrt(var4.getX() * var4.getX() + var4.getZ() * var4.getZ());
         if (var5 < 1.0E-6 && Math.abs(var4.getY()) < 1.0E-6) {
            return 0.0;
         } else {
            float var7 = (float)Math.toDegrees(Math.atan2(-var4.getX(), var4.getZ()));
            float var8 = (float)(-Math.toDegrees(Math.atan2(var4.getY(), Math.max(1.0E-6, var5))));
            double var9 = Math.abs(this.ar(var7 - var3.getYaw()));
            double var11 = Math.abs(var8 - var3.getPitch());
            return var9 / 180.0 * 1.25 + var11 / 90.0 * 0.45;
         }
      } else {
         return 0.0;
      }
   }

   private double ar(double var1) {
      var1 %= 360.0;
      if (var1 >= 180.0) {
         var1 -= 360.0;
      }

      if (var1 < -180.0) {
         var1 += 360.0;
      }

      return var1;
   }

   private double d(Block var1, Player var2) {
      return var1 != null && var2 != null ? this.cRw.h(var1.getLocation().add(0.5, 1.0, 0.5), var2.getLocation()) : Double.MAX_VALUE;
   }

   private boolean b(Player var1, Player var2, Block var3, rF var4) {
      if (var1 != null && var2 != null && var3 != null && var4 != null) {
         Location var5 = var3.getLocation().add(0.5, 1.0, 0.5);
         boolean var6 = this.b(var1, var2, var5, var3, var4.Js(), var4.Jr());
         if (this.c(var1, var5, var3) && !var6) {
            return true;
         } else {
            double var7 = Math.sqrt(Math.pow(var1.getLocation().getX() - var5.getX(), 2.0) + Math.pow(var1.getLocation().getZ() - var5.getZ(), 2.0));
            double var9 = Math.abs(var1.getLocation().getY() - var5.getY());
            boolean var11 = var7 < 1.15 && var9 < 2.1;
            if (this.cRw.j(var1, var3) && var4.Js() > 0.35) {
               return true;
            } else if (var6 && var4.Jx()) {
               return false;
            } else if (var11 && var4.Js() > 0.65) {
               return true;
            } else {
               boolean var12 = this.cRw.aa(var1, var2) && this.cRw.f(var1, var2, var3);
               if (var12 && var4.Jh()) {
                  return false;
               } else {
                  return var4.Jr() < 0.75 && var4.Js() > 0.35 ? true : var4.Jr() < var2.getHealth() && var4.Js() > Math.max(1.25, var4.Jr() * 1.35);
               }
            }
         }
      } else {
         return true;
      }
   }

   private boolean b(Player var1, Player var2, Location var3, Block var4, double var5, double var7) {
      if (var1 != null && var2 != null && var3 != null && var4 != null && var4.getWorld() != null) {
         if (var1.getWorld().equals(var2.getWorld()) && var1.getWorld().equals(var4.getWorld())) {
            Location var9 = var1.getLocation();
            Location var10 = var2.getLocation();
            double var11 = var10.getY() - var9.getY();
            if (var11 < 0.75 || var11 > 1.45) {
               return false;
            } else if (var4.getY() != (int)Math.floor(var9.getY())) {
               return false;
            } else {
               double var13 = this.cRw.h(var9, var3);
               if (var13 < 0.85 || var13 > 1.35) {
                  return false;
               } else if (this.cRw.h(var10, var3) > 2.35) {
                  return false;
               } else {
                  double var15 = var1.getHealth() + Math.max(0.0, var1.getAbsorptionAmount());
                  return var5 >= Math.max(0.0, var15 - 0.01) ? false : var7 >= Math.max(0.75, var5 * 0.65);
               }
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean c(Player var1, Location var2, Block var3) {
      if (var1 != null && var2 != null && var3 != null && var3.getWorld() != null) {
         Location var4 = var1.getLocation();
         if (!var4.getWorld().equals(var3.getWorld())) {
            return true;
         } else if (this.m(var1, var3)) {
            return true;
         } else {
            double var5 = this.cRw.h(var4, var2);
            double var7 = var2.getY() - var4.getY();
            return var5 < 1.25 && var7 > -0.75 && var7 < 2.05;
         }
      } else {
         return true;
      }
   }

   private boolean m(Player var1, Block var2) {
      if (var1 != null && var2 != null && var2.getWorld() != null) {
         Location var3 = var1.getLocation();
         if (!var3.getWorld().equals(var2.getWorld())) {
            return true;
         } else {
            double var4 = var2.getX() + 0.5 - var3.getX();
            double var6 = var2.getZ() + 0.5 - var3.getZ();
            if (var4 * var4 + var6 * var6 > 0.81) {
               return false;
            } else {
               int var8 = var2.getY();
               int var9 = (int)Math.floor(var3.getY());
               return var8 >= var9 - 1 && var8 <= var9 + 1;
            }
         }
      } else {
         return true;
      }
   }

   private boolean aj(Block var1) {
      return var1 != null && (var1.getType() == Material.OBSIDIAN || var1.getType() == Material.BEDROCK);
   }

   private boolean b(Block var1, Block var2) {
      return var1 != null && var2 != null
         ? var1.getWorld().equals(var2.getWorld()) && var1.getX() == var2.getX() && var1.getY() == var2.getY() && var1.getZ() == var2.getZ()
         : false;
   }

   private boolean k(Player var1, Player var2, qQ var3, sR var4, long var5, Block var7) {
      if (var1 != null && var2 != null && var3 != null && var7 != null) {
         Location var8 = var7.getLocation().add(0.5, 1.0, 0.5);
         if (!Bukkit.isOwnedByCurrentRegion(var8, 1)) {
            return false;
         } else {
            for (Entity var10 : var7.getWorld().getNearbyEntities(var8, 0.7, 1.1, 0.7)) {
               if (var10 instanceof EnderCrystal var11 && Bukkit.isOwnedByCurrentRegion(var10) && this.cRw.a(var1, var2, var3, var11, var4, var5)) {
                  return true;
               }
            }

            return false;
         }
      } else {
         return false;
      }
   }

   public boolean a(ud var1, Player var2, Block var3, Player var4, qQ var5, sR var6, long var7) {
      return this.a(var1, var2, var4, var3, var5, var6, var7);
   }
}
