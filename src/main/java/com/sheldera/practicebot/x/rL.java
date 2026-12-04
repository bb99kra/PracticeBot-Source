package com.sheldera.practicebot.x;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

public final class rL {
   private static final double cRP = 4.5;
   private static final double cRQ = 4.5;
   private static final double cRR = 0.31;
   private static final double cRS = 1.85;
   private static final double cRT = 2.6;
   private static final long cRU = 900L;
   private static final int cRV = 2;
   private static final int cRW = 4;
   private final rl cRX;

   public rL(rl var1) {
      this.cRX = var1;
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

   public boolean b(Block var1, Player var2) {
      if (var1 != null && var2 != null) {
         Location var3 = var2.getLocation();
         Location var4 = var1.getLocation().add(0.5, 0.5, 0.5);
         double var5 = Math.sqrt(Math.pow(var4.getX() - var3.getX(), 2.0) + Math.pow(var4.getZ() - var3.getZ(), 2.0));
         if (var5 > 1.0) {
            return false;
         } else {
            int var7 = var1.getY();
            int var8 = (int)Math.floor(var3.getY());
            if (var7 == var8 - 1) {
               return true;
            } else if (var7 == var8) {
               return true;
            } else {
               int var9 = var8 + 1;
               return var7 >= var9 && var7 <= var9 + 2;
            }
         }
      } else {
         return false;
      }
   }

   public boolean w0(Player var1) {
      return this.K(var1) != null;
   }

   public Block w1(Player var1) {
      if (var1 != null && var1.getWorld() != null) {
         Block var2 = this.K(var1);
         if (var2 != null) {
            return var2;
         } else {
            Location var3 = var1.getLocation();
            World var4 = var3.getWorld();
            int var5 = (int)Math.floor(var3.getY());
            Integer var6 = this.cRX.o(var1, 3);
            return this.a(var4, var3, var6, var5);
         }
      } else {
         return null;
      }
   }

   public Block x0(Player var1) {
      if (var1 != null && var1.getWorld() != null) {
         Location var2 = var1.getLocation();
         World var3 = var2.getWorld();
         int var4 = (int)Math.floor(var2.getY());
         Integer var5 = this.cRX.o(var1, 3);
         int var6 = var5 != null ? var5 - 1 : var4 - 1;
         int[] var7 = this.as(var2.getX());
         int[] var8 = this.as(var2.getZ());
         Block var9 = null;
         double var10 = Double.MAX_VALUE;

         for (int var15 : var7) {
            for (int var19 : var8) {
               Block var20 = this.cRX.c(var3, var15, var6, var19);
               if (var20.getType().isSolid() && !this.cRX.ab(var20)) {
                  double var21 = var20.getX() + 0.5 - var2.getX();
                  double var23 = var20.getZ() + 0.5 - var2.getZ();
                  double var25 = var21 * var21 + var23 * var23;
                  if (var25 < var10) {
                     var10 = var25;
                     var9 = var20;
                  }
               }
            }
         }

         return var9;
      } else {
         return null;
      }
   }

   public boolean c(Block var1, Player var2) {
      if (var1 != null && var2 != null) {
         Location var3 = var2.getLocation();
         int var4 = var1.getY();
         int var5 = (int)Math.floor(var3.getY());
         if (var4 != var5 - 1) {
            return false;
         } else {
            int[] var6 = this.as(var3.getX());
            int[] var7 = this.as(var3.getZ());

            for (int var11 : var6) {
               for (int var15 : var7) {
                  if (var1.getX() == var11 && var1.getZ() == var15) {
                     return true;
                  }
               }
            }

            return false;
         }
      } else {
         return false;
      }
   }

   public Block z(Player var1, Player var2) {
      Block var3 = this.w1(var2);
      if (var3 == null) {
         return null;
      } else {
         Block var4 = null;
         double var5 = -999.0;

         for (int var7 = -2; var7 <= 2; var7++) {
            for (int var8 = -2; var8 <= 2; var8++) {
               for (int var9 = -1; var9 <= 1; var9++) {
                  Block var10 = this.cRX.a(var3, var7, var9, var8);
                  double var11 = this.j(var1, var2, var10);
                  if (!(var11 <= -900.0) && var11 > var5) {
                     var5 = var11;
                     var4 = var10;
                  }
               }
            }
         }

         return var4;
      }
   }

   public Block ah(Player var1, Player var2) {
      return this.e(var1, var2, null, null, 0L);
   }

   public Block e(Player var1, Player var2, qQ var3, sR var4, long var5) {
      if (var1 != null && var2 != null && var2.getWorld() != null) {
         Location var7 = var2.getLocation();
         World var8 = var7.getWorld();
         double var9 = var7.getY();
         Block var11 = this.w1(var2);
         Block var12 = null;
         double var13 = -999.0;
         boolean var15 = var4 != null && this.cRX.h(var2, var4) && var5 <= var4.dbV;
         boolean var16 = this.cRX.aa(var1, var2);
         boolean var17 = !var16 && this.cRX.ab(var1, var2);
         boolean var18 = var16 || var17;
         boolean var19 = var15 || var16 || var4 != null && (var4.daJ || var4.dbC || var4.dbB != null || this.cRX.q(var4, var5));
         if (!var18 && this.af(var1, var2) && !var15) {
            return null;
         } else if (!var18 && this.cRX.Iv().c(var1, var2, var7)) {
            return null;
         } else if (!var19 && this.cRX.IG() && !this.cRX.b(var1, "adjacent-obsidian-search", false)) {
            return null;
         } else {
            List var20 = this.s(var1, var2, var4, var5);
            Set var21 = this.r(var1, var2, var4, var5);
            HashSet var22 = new HashSet();

            for (int var24 : var21) {
               if (var24 >= var8.getMinHeight() && var24 < var8.getMaxHeight()) {
                  for (Location var26 : var20) {
                     int var27 = var26.getBlockX();
                     int var28 = var26.getBlockZ();
                     int var29 = this.f(var19, var18);

                     for (int var30 = -var29; var30 <= var29; var30++) {
                        for (int var31 = -var29; var31 <= var29; var31++) {
                           Block var32 = this.cRX.c(var8, var27 + var30, var24, var28 + var31);
                           String var33 = var32.getX() + ":" + var32.getY() + ":" + var32.getZ();
                           if (var22.add(var33)
                              && this.ah(var32)
                              && (!this.a(var32, var7) || this.o(var2, var32) || this.a(var2, var4, var5, var32))
                              && !this.a(var32, var1.getLocation())
                              && this.cRX.k(var1, var32)
                              && (var3 == null || this.cRX.a(var32, var1, var2, var3, var18, true))
                              && (var3 == null || this.cRX.a(var1, var2, var3, var32, var16 ? 0.01 : 1.0, var15, var18, true))) {
                              Block var34 = this.cRX.a(var32, BlockFace.UP);
                              Block var35 = this.cRX.a(var34, BlockFace.UP);
                              if (var34.getType().isAir() && var35.getType().isAir() && this.c(var7, var32)) {
                                 Location var36 = var32.getLocation().add(0.5, 1.0, 0.5);
                                 if ((var17 || this.cRX.e(var32.getY() + 1.0, var9)) && !(this.h(var7, var36) > 2.6)) {
                                    double var37 = var1.getEyeLocation().distance(var32.getLocation().add(0.5, 0.5, 0.5));
                                    if (!(var37 > 4.5) && !(var37 < 0.8)) {
                                       rF var39 = this.cRX.h(var1, var2, var32);
                                       double var40 = var16 ? 0.01 : 1.0;
                                       if (var39.Jh() && !(var39.Jr() < var40)) {
                                          double var42 = var39.Jr() * 3.0 - var39.Js() * 2.0 - this.h(var7, var36) + this.b(var2, var4, var5, var32);
                                          if (var16) {
                                             var42 += 4.0;
                                          } else if (var17) {
                                             var42 += 2.5;
                                          }

                                          if (var11 != null && var24 == var11.getY()) {
                                             var42++;
                                          }

                                          if (var4 != null
                                             && var4.dbb != null
                                             && var4.dbd != null
                                             && var4.dbd.equals(var2.getUniqueId())
                                             && var5 > 0L
                                             && var5 - var4.dbc <= 900L
                                             && var24 == var4.dbb.getBlockY()) {
                                             var42 += 0.75;
                                          }

                                          if (var42 > var13) {
                                             var13 = var42;
                                             var12 = var32;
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

            return var12;
         }
      } else {
         return null;
      }
   }

   private int f(boolean var1, boolean var2) {
      if (!var1 && this.cRX.IG()) {
         int var3 = this.cRX.Cu();
         if (var3 >= 350) {
            return 1;
         } else if (var3 >= 300) {
            return var2 ? 2 : 1;
         } else {
            return 2;
         }
      } else {
         return 2;
      }
   }

   public Block c(Player var1, Player var2, qQ var3) {
      return this.z(var1, var2);
   }

   private int[] as(double var1) {
      int var3 = (int)Math.floor(var1 - 0.31);
      int var4 = (int)Math.floor(var1 + 0.31);
      return var3 == var4 ? new int[]{var3} : new int[]{var3, var4};
   }

   private Block K(Player var1) {
      if (var1 != null && var1.getWorld() != null) {
         Location var2 = var1.getLocation();
         World var3 = var2.getWorld();
         int var4 = (int)Math.floor(var2.getY());
         Integer var5 = this.cRX.o(var1, 3);
         int[] var6 = this.as(var2.getX());
         int[] var7 = this.as(var2.getZ());
         return this.a(var3, var2, var6, var7, this.a(var5, var4));
      } else {
         return null;
      }
   }

   private Block a(World var1, Location var2, int[] var3, int[] var4, int[] var5) {
      Block var6 = null;
      double var7 = Double.MAX_VALUE;

      for (int var12 : var5) {
         for (int var16 : var3) {
            for (int var20 : var4) {
               Block var21 = this.cRX.c(var1, var16, var12, var20);
               if (this.t(var21.getType())) {
                  double var22 = var21.getX() + 0.5 - var2.getX();
                  double var24 = var21.getZ() + 0.5 - var2.getZ();
                  double var26 = var22 * var22 + var24 * var24;
                  if (var26 < var7) {
                     var7 = var26;
                     var6 = var21;
                  }
               }
            }
         }
      }

      return var6;
   }

   private Block a(World var1, Location var2, Integer var3, int var4) {
      Block var5 = null;
      double var6 = -999.0;
      int var9 = Math.max(var1.getMinHeight(), var4);
      int var10 = Math.min(var1.getMaxHeight() - 1, var4 + 1);

      for (int var11 = var9; var11 <= var10; var11++) {
         for (int var12 = -2; var12 <= 2; var12++) {
            for (int var13 = -2; var13 <= 2; var13++) {
               Block var14 = this.cRX.c(var1, var2.getBlockX() + var12, var11, var2.getBlockZ() + var13);
               double var15 = this.a(var2, var3, var4, var14);
               if (var14.getY() == var4) {
                  var15 += 2.0;
               }

               if (var15 > var6) {
                  var6 = var15;
                  var5 = var14;
               }
            }
         }
      }

      return var5;
   }

   private double j(Player var1, Player var2, Block var3) {
      if (var1 == null || var2 == null || var3 == null) {
         return -999.0;
      } else if (!this.t(var3.getType())) {
         return -999.0;
      } else if (!this.c(var2.getLocation(), var3)) {
         return -999.0;
      } else if (this.c(var3, var2) || this.cRX.j(var1, var3)) {
         return -999.0;
      } else if (!this.cRX.ad(var3)) {
         return -999.0;
      } else {
         Location var4 = var3.getLocation().add(0.5, 1.0, 0.5);
         if (!this.cRX.e(var3.getY() + 1.0, var2.getLocation().getY())) {
            return -999.0;
         } else {
            double var5 = var1.getEyeLocation().distance(var4);
            if (!(var5 > 4.5) && !(var5 < 0.8)) {
               if (!this.cRX.n(var1.getEyeLocation(), var4)) {
                  return -999.0;
               } else {
                  rF var7 = this.cRX.h(var1, var2, var3);
                  if (var7.Jh() && !(var7.Jr() < 0.5)) {
                     double var8 = this.h(var2.getLocation(), var4);
                     double var10 = var7.Jr() * 4.0 - var7.Js() * 2.0 - var8;
                     if (var8 <= 1.5) {
                        var10 += 5.0;
                     }

                     return var10;
                  } else {
                     return -999.0;
                  }
               }
            } else {
               return -999.0;
            }
         }
      }
   }

   private double a(Location var1, Integer var2, int var3, Block var4) {
      if (var4 == null || !this.t(var4.getType())) {
         return -999.0;
      } else if (!this.c(var1, var4)) {
         return -999.0;
      } else if (!this.cRX.e(var4.getY() + 1.0, var1.getY())) {
         return -999.0;
      } else {
         Location var5 = var4.getLocation().add(0.5, 1.0, 0.5);
         double var6 = this.h(var1, var5);
         if (var6 > 1.85) {
            return -999.0;
         } else {
            double var9 = 8.0 - var6 * 3.0 - Math.abs(var4.getY() - var3) * 1.5;
            if (var4.getY() == var3) {
               var9++;
            }

            if (var4.getY() == var3 - 2) {
               var9 += 0.5;
            }

            if (this.a(var4, var1)) {
               var9 += 0.75;
            }

            return var9;
         }
      }
   }

   private int[] a(Integer var1, int var2) {
      int var4 = var1 != null ? var1 - 1 : var2 - 1;
      return var2 == var4 ? new int[]{var2} : new int[]{var2, var4};
   }

   private boolean t(Material var1) {
      return var1 == Material.OBSIDIAN || var1 == Material.BEDROCK;
   }

   private Set<Integer> r(Player var1, Player var2, sR var3, long var4) {
      LinkedHashSet var6 = new LinkedHashSet();
      Location var7 = var2.getLocation();
      World var8 = var7.getWorld();
      int var9 = (int)Math.floor(var7.getY());
      Integer var10 = this.cRX.o(var2, 3);
      int var11 = (int)Math.floor(var1.getLocation().getY());
      boolean var12 = var2.isOnGround() && Math.abs(var9 - var11) <= 1;
      var6.add(var9);
      var6.add(var11);
      if (!var12) {
         for (int var16 : this.a(var10, var9)) {
            var6.add(var16);
         }

         var6.add(var9 - 2);
      }

      boolean var22 = this.cRX.aa(var1, var2);
      boolean var23 = !var22 && this.cRX.ab(var1, var2);
      if (var22 || var23) {
         double var24 = var23 ? 26.0 : 13.0;
         int var17 = Math.max(var8.getMinHeight(), Math.max((int)Math.ceil(var7.getY() - var24), var11 - 2));
         int var18 = Math.min(var8.getMaxHeight() - 1, Math.min((int)Math.floor(var7.getY() - 0.85), var11 + 4));

         for (int var19 = var17; var19 <= var18; var19++) {
            var6.add(var19);
         }
      }

      Block var25 = this.w1(var2);
      if (var25 != null) {
         var6.add(var25.getY());
      }

      int var26 = Math.max(var8.getMinHeight(), var12 ? var9 : var9 - 4);
      int var27 = Math.min(var8.getMaxHeight() - 1, var12 ? var9 + 1 : var9 - 1);

      for (int var28 = var26; var28 <= var27; var28++) {
         for (int var29 = -2; var29 <= 2; var29++) {
            for (int var20 = -2; var20 <= 2; var20++) {
               Block var21 = this.cRX.c(var8, var7.getBlockX() + var29, var28, var7.getBlockZ() + var20);
               if (this.t(var21.getType()) && this.a(var7, var10, var9, var21) > -900.0) {
                  var6.add(var28);
               }
            }
         }
      }

      if (var3 != null && var3.dbb != null && var3.dbd != null && var3.dbd.equals(var2.getUniqueId()) && var4 > 0L && var4 - var3.dbc <= 900L) {
         var6.add(var3.dbb.getBlockY());
      }

      return var6;
   }

   private List<Location> s(Player var1, Player var2, sR var3, long var4) {
      ArrayList var6 = new ArrayList();
      var6.add(var2.getLocation());
      Block var7 = this.w1(var2);
      if (var7 != null) {
         var6.add(var7.getLocation().add(0.5, 0.5, 0.5));
      }

      var6.add(var1.getLocation());
      if (var3 != null && var3.dbb != null && var3.dbd != null && var3.dbd.equals(var2.getUniqueId()) && var4 > 0L && var4 - var3.dbc <= 900L) {
         var6.add(var3.dbb.clone().add(0.5, 0.5, 0.5));
      }

      return var6;
   }

   private boolean c(Location var1, Block var2) {
      return var1 != null && var2 != null && Math.floor(var1.getY()) >= var2.getY();
   }

   private boolean a(Block var1, Location var2) {
      if (var1 != null && var2 != null) {
         int[] var3 = this.as(var2.getX());
         int[] var4 = this.as(var2.getZ());

         for (int var8 : var3) {
            for (int var12 : var4) {
               if (var1.getX() == var8 && var1.getZ() == var12) {
                  return true;
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private boolean o(Player var1, Block var2) {
      if (var1 != null && var2 != null && !var1.isOnGround()) {
         return this.cRX.v1(var1) < 0.45 ? false : Math.floor(var1.getLocation().getY()) > var2.getY();
      } else {
         return false;
      }
   }

   private boolean a(Player var1, sR var2, long var3, Block var5) {
      return var1 != null && var2 != null && var5 != null && this.cRX.h(var1, var2) && var3 <= var2.dbV && Math.floor(var1.getLocation().getY()) > var5.getY();
   }

   private double b(Player var1, sR var2, long var3, Block var5) {
      if (var1 != null && var2 != null && var5 != null && this.cRX.h(var1, var2) && var3 <= var2.dbV && var2.dca != null) {
         Location var6 = var1.getLocation();
         Vector var7 = var5.getLocation().add(0.5, 0.5, 0.5).toVector().subtract(var6.toVector()).setY(0.0);
         if (var7.lengthSquared() < 0.05) {
            return 0.75;
         } else {
            Vector var8 = var2.dca.clone().setY(0.0);
            if (var8.lengthSquared() < 0.01) {
               return 0.0;
            } else {
               var7.normalize();
               var8.normalize();
               Vector var9 = new Vector(-var8.getZ(), 0.0, var8.getX());
               double var10 = Math.abs(var7.dot(var9));
               double var12 = Math.abs(var7.dot(var8));
               if (var10 >= 0.62) {
                  return 6.0;
               } else {
                  return var12 >= 0.62 ? 3.0 : 1.0;
               }
            }
         }
      } else {
         return 0.0;
      }
   }

   private double h(Location var1, Location var2) {
      double var3 = var1.getX() - var2.getX();
      double var5 = var1.getZ() - var2.getZ();
      return Math.sqrt(var3 * var3 + var5 * var5);
   }
}
