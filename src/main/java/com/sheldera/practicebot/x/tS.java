package com.sheldera.practicebot.x;

import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.HashMap;
import java.util.PriorityQueue;
import java.util.concurrent.atomic.AtomicLong;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

public final class tS {
   private static final int dnK = 112;
   private static final int dnL = 7;
   private static final int dnM = 3;
   private static final int dnN = 3;
   private static final int dnO = 64;
   private static final int dnP = 4;
   private static final int dnQ = 6;
   private static final long dnR = 950L;
   private static final long dnS = 250L;
   private static final long dnT = 650L;
   private static final double dnU = 0.0256;
   private static final double dnV = 0.2304;
   private static final int[][] dnW = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
   private static final double[] dnX = new double[]{35.0, -35.0, 60.0, -60.0, 90.0, -90.0, 125.0, -125.0, 180.0};
   private static final double[] dnY = new double[]{0.78, 1.35, 1.9, 2.35};
   private static final AtomicLong dnZ = new AtomicLong(-1L);

   public tU a(Player var1, Location var2, tY var3, tV var4, long var5) {
      return this.a(var1, var2, var3, var4, var5, null);
   }

   public tU a(Player var1, Location var2, Vector var3, tY var4, tV var5, long var6) {
      return var3 != null && !(var3.lengthSquared() < 1.0E-8) ? this.a(var1, var2, var4, var5, var6, var3.clone().setY(0.0).normalize()) : this.NH();
   }

   private tU a(Player var1, Location var2, tY var3, tV var4, long var5, Vector var7) {
      if (var1 != null && var2 != null && var3 != null && var4 != null && var2.getWorld() != null && var2.getWorld().equals(var1.getWorld())) {
         this.a(var1, var3);
         Location var8 = var1.getLocation();
         Vector var9 = var2.toVector().subtract(var8.toVector()).setY(0.0);
         boolean var10 = Math.abs(var2.getY() - var8.getY()) >= 0.75;
         if (var9.lengthSquared() < 1.0E-8 && !var10) {
            this.b(var3);
            return new tU(new Vector(), false, false, tW.DIRECT);
         } else {
            if (var9.lengthSquared() < 1.0E-8) {
               var9 = var8.getDirection().setY(0.0);
               if (var9.lengthSquared() < 1.0E-8) {
                  var9 = new Vector((double)var3.dov, 0.0, 0.0);
               }
            }

            var9.normalize();
            boolean var11 = this.a(var8, var3, var5);
            if (var11) {
               this.b(var3);
               var3.dou++;
               var3.dov *= -1;
               var3.cAs = var5 + Math.min(1250L, 500L + var3.dou * 175L);
               var3.dor = 0L;
            }

            tZ var12 = this.b(var1, var9, var4, 0.78);
            boolean var13 = !var10 && var12 != tZ.BLOCKED && var12 != tZ.DROP && this.a(var1, var9, var4, 2.35);
            if (!var11 && var13 && var3.don.isEmpty()) {
               var3.dou = Math.max(0, var3.dou - 1);
               return new tU(var9, var12 == tZ.JUMP, false, tW.DIRECT);
            } else {
               if (!this.a(var3, var2, var7, var5)) {
                  this.b(var3);
               }

               tU var14 = this.a(var1, var3, var4);
               if (var14 == null || var13 && var3.don.size() <= 1) {
                  if (var13 && var14 != null) {
                     this.b(var3);
                     return new tU(var9, var12 == tZ.JUMP, false, tW.DIRECT);
                  } else {
                     if (var5 >= var3.dor && bw(var5)) {
                        var3.dor = var5 + 250L + Math.floorMod(var1.getEntityId() * 37L, 151L);
                        if (this.a(var1, var2, var3, var4, var7, var5)) {
                           tU var15 = this.a(var1, var3, var4);
                           if (var15 != null) {
                              return new tU(var15.NK(), var15.NL(), var15.NM(), true, tW.LOCAL_ROUTE);
                           }
                        }
                     }

                     tU var16 = this.a(var1, var9, var7, var3, var4, var11, var5);
                     return var16.NJ() ? var16 : this.NH();
                  }
               } else {
                  return var14;
               }
            }
         }
      } else {
         return this.NH();
      }
   }

   public void a(tY var1) {
      if (var1 != null) {
         var1.reset();
      }
   }

   private void a(Player var1, tY var2) {
      if (var2.dov == 0) {
         var2.dov = (var1.getUniqueId().hashCode() & 1) == 0 ? 1 : -1;
      }
   }

   private boolean a(Location var1, tY var2, long var3) {
      if (var2.dos != null && var2.dos.getWorld() != null && var2.dos.getWorld().equals(var1.getWorld())) {
         double var5 = var1.getX() - var2.dos.getX();
         tT var7 = var2.don.peekFirst();
         boolean var8 = var7 != null && Math.abs(var7.Gq() - var2.dos.getY()) >= 0.35 || var2.dop != null && Math.abs(var2.dop.getY() - var1.getY()) >= 0.75;
         double var9 = 0.0;
         if (var8) {
            double var11 = var7 != null ? var7.Gq() : var2.dop.getY();
            double var13 = Math.signum(var11 - var2.dos.getY());
            var9 = Math.max(0.0, (var1.getY() - var2.dos.getY()) * var13);
         }

         double var15 = var1.getZ() - var2.dos.getZ();
         if (var5 * var5 + var9 * var9 + var15 * var15 >= 0.0256) {
            var2.dos = var1.clone();
            var2.dot = var3;
            var2.dou = 0;
            return false;
         } else if (var3 - var2.dot < 650L) {
            return false;
         } else {
            var2.dos = var1.clone();
            var2.dot = var3;
            return true;
         }
      } else {
         var2.dos = var1.clone();
         var2.dot = var3;
         return false;
      }
   }

   private boolean a(tY var1, Location var2, Vector var3, long var4) {
      if (!var1.don.isEmpty() && var1.doo != null && var1.doo.equals(var2.getWorld().getUID()) && var1.dop != null && var4 < var1.doq) {
         if (var3 == null) {
            if (var1.dow != null) {
               return false;
            }
         } else if (var1.dow == null || var1.dow.dot(var3) < 0.94) {
            return false;
         }

         double var6 = var2.getX() - var1.dop.getX();
         double var8 = var2.getZ() - var1.dop.getZ();
         return var6 * var6 + var8 * var8 <= 9.0 && Math.abs(var2.getY() - var1.dop.getY()) <= 1.5;
      } else {
         return false;
      }
   }

   private tU a(Player var1, tY var2, tV var3) {
      Location var4 = var1.getLocation();

      while (!var2.don.isEmpty()) {
         tT var5 = var2.don.peekFirst();
         double var6 = var5.Gp() + 0.5 - var4.getX();
         double var8 = var5.Gr() + 0.5 - var4.getZ();
         if (var6 * var6 + var8 * var8 <= 0.2304 && Math.abs(var5.Gq() - var4.getY()) <= 0.65) {
            var2.don.removeFirst();
         } else {
            Vector var10 = new Vector(var6, 0.0, var8);
            if (!(var10.lengthSquared() < 1.0E-8)) {
               var10.normalize();
               tZ var11 = this.b(var1, var10, var3, 0.78);
               boolean var12 = var3.maximumControlledDrop > 1 && var5.Gq() < var4.getY() - 0.35;
               if (var11 != tZ.BLOCKED && (var11 != tZ.DROP || var12)) {
                  boolean var13 = var5.Gq() > var4.getY() + 0.35 || var11 == tZ.JUMP;
                  return new tU(var10, var13, var12, true, tW.CACHED_ROUTE);
               }

               this.b(var2);
               return null;
            }

            var2.don.removeFirst();
         }
      }

      this.b(var2);
      return null;
   }

   private boolean a(Player var1, Location var2, tY var3, tV var4, Vector var5, long var6) {
      World var8 = var1.getWorld();
      Location var9 = var1.getLocation();
      tT var10 = new tT(var9.getBlockX(), var9.getBlockY(), var9.getBlockZ());
      PriorityQueue var11 = new PriorityQueue<>(Comparator.comparingDouble(tX::NS).thenComparingInt(tX::NT));
      HashMap var12 = new HashMap();
      int var13 = 0;
      tX var14 = new tX(var10, null, 0.0, this.a(var10, var2), var13++);
      var11.add(var14);
      var12.put(var10, var14);
      tX var15 = var14;
      double var16 = this.a(var10, var2);
      int var18 = 0;

      while (!var11.isEmpty() && var18++ < 112) {
         tX var19 = (tX)var11.poll();
         if (var12.get(var19.NP()) == var19) {
            double var20 = this.a(var19.NP(), var2);
            if (var20 + 0.001 < var16 || Math.abs(var20 - var16) < 0.001 && var19.NR() < var15.NR()) {
               var15 = var19;
               var16 = var20;
            }

            if (var20 <= 1.15) {
               var15 = var19;
               break;
            }

            for (int[] var25 : this.a(var19.NP(), var2, var3.dov)) {
               if (this.a(var25[0], var25[1], var5)) {
                  tT var26 = this.a(var8, var19.NP(), var25[0], var25[1], var10, var2, var4);
                  if (var26 != null) {
                     int var27 = Math.max(Math.abs(var26.Gp() - var10.Gp()), Math.abs(var26.Gr() - var10.Gr()));
                     int var28 = Math.max(3, var4.maximumControlledDrop);
                     if (var27 <= 7 && Math.abs(var26.Gq() - var10.Gq()) <= var28) {
                        double var29 = 1.0 + Math.abs(var26.Gq() - var19.NP().Gq()) * 0.35;
                        double var31 = var19.NR() + var29;
                        tX var33 = (tX)var12.get(var26);
                        if (var33 == null || !(var33.NR() <= var31)) {
                           tX var34 = new tX(var26, var19, var31, var31 + this.a(var26, var2) * 0.78, var13++);
                           var12.put(var26, var34);
                           var11.add(var34);
                        }
                     }
                  }
               }
            }
         }
      }

      if (var15 == var14) {
         return false;
      } else {
         ArrayDeque var36 = new ArrayDeque();

         for (tX var37 = var15; var37 != null && var37 != var14; var37 = var37.NQ()) {
            var36.addFirst(var37.NP());
         }

         if (var36.isEmpty()) {
            return false;
         } else {
            var3.don.clear();
            var3.don.addAll(var36);
            var3.doo = var8.getUID();
            var3.dop = var2.clone();
            var3.dow = var5 == null ? null : var5.clone();
            var3.doq = var6 + (var4 == tV.UHC_MLG ? 2400L : 950L);
            var3.cAs = Math.max(var3.cAs, var6 + 450L);
            return true;
         }
      }
   }

   private int[][] a(tT var1, Location var2, int var3) {
      double var4 = var2.getX() - (var1.Gp() + 0.5);
      double var6 = var2.getZ() - (var1.Gr() + 0.5);
      double var8 = var4 * var4 + var6 * var6;
      if (var8 > 1.0E-8) {
         double var10 = 1.0 / Math.sqrt(var8);
         var4 *= var10;
         var6 *= var10;
      }

      int[][] var19 = (int[][])dnW.clone();

      for (int var11 = 1; var11 < var19.length; var11++) {
         int[] var12 = var19[var11];
         double var13 = this.a(var12[0], var12[1], var4, var6, var3);

         int var15;
         for (var15 = var11; var15 > 0; var15--) {
            int[] var16 = var19[var15 - 1];
            double var17 = this.a(var16[0], var16[1], var4, var6, var3);
            if (var13 <= var17) {
               break;
            }

            var19[var15] = var16;
         }

         var19[var15] = var12;
      }

      return var19;
   }

   private double a(int var1, int var2, double var3, double var5, int var7) {
      double var8 = var1 * var3 + var2 * var5;
      double var10 = var3 * var2 - var5 * var1;
      return var8 * 3.0 + var10 * var7 * 0.08;
   }

   private tT a(World var1, tT var2, int var3, int var4, tT var5, Location var6, tV var7) {
      int var8 = var2.Gp() + var3;
      int var9 = var2.Gr() + var4;
      if (!this.c(var1, var8, var9)) {
         return null;
      } else {
         tT var10 = new tT(var8, var2.Gq(), var9);
         if (this.a(var1, var10, var7)) {
            return var10;
         } else {
            tT var11 = new tT(var8, var2.Gq() + 1, var9);
            if (var2.Gq() + 1 - var5.Gq() <= 3 && this.a(var1.getBlockAt(var2.Gp(), var2.Gq() + 2, var2.Gr()), var7) && this.a(var1, var11, var7)) {
               return var11;
            } else {
               boolean var12 = var6.getY() <= var2.Gq() - 0.75;
               int var13 = var7 != tV.CART && !var12 ? 1 : var7.maximumControlledDrop;
               int var14 = 1;

               while (var14 <= var13) {
                  tT var15 = new tT(var8, var2.Gq() - var14, var9);
                  int var16 = Math.max(3, var7.maximumControlledDrop);
                  if (var5.Gq() - var15.Gq() <= var16) {
                     if (!this.a(var1, var15, var7) || var7 == tV.UHC_MLG && !this.a(var1, var15)) {
                        var14++;
                        continue;
                     }

                     return var15;
                  }
                  break;
               }

               return null;
            }
         }
      }
   }

   private boolean a(World var1, tT var2) {
      Block var3 = var1.getBlockAt(var2.Gp(), var2.Gq(), var2.Gr());
      return var3.getType() == Material.WATER || var3.isReplaceable();
   }

   private boolean a(World var1, tT var2, tV var3) {
      if (!this.c(var1, var2.Gp(), var2.Gr())) {
         return false;
      } else {
         Block var4 = var1.getBlockAt(var2.Gp(), var2.Gq(), var2.Gr());
         Block var5 = var1.getBlockAt(var2.Gp(), var2.Gq() + 1, var2.Gr());
         Block var6 = var1.getBlockAt(var2.Gp(), var2.Gq() - 1, var2.Gr());
         return this.a(var4, var3) && this.a(var5, var3) && this.ao(var6);
      }
   }

   private tU a(Player var1, Vector var2, Vector var3, tY var4, tV var5, boolean var6, long var7) {
      Vector var9 = null;
      tZ var10 = tZ.BLOCKED;
      double var11 = Double.NEGATIVE_INFINITY;

      for (double var16 : dnX) {
         Vector var18 = this.h(var2, var16 * var4.dov);
         if (this.a(var18.getX(), var18.getZ(), var3)) {
            tZ var19 = this.b(var1, var18, var5, 0.78);
            if (var19 != tZ.BLOCKED && var19 != tZ.DROP) {
               tZ var20 = this.b(var1, var18, var5, 1.45);
               double var21 = var18.dot(var2);
               double var23 = var2.getX() * var18.getZ() - var2.getZ() * var18.getX();
               double var25 = var21 * (var6 ? 1.4 : 3.2)
                  + var23 * var4.dov * 0.8
                  + (var20 == tZ.SAFE ? 3.0 : (var20 == tZ.JUMP ? 2.2 : 0.0))
                  + (var19 == tZ.JUMP ? 0.25 : 0.75);
               if (var6 && var21 < 0.1) {
                  var25++;
               }

               if (var25 > var11) {
                  var11 = var25;
                  var9 = var18;
                  var10 = var19;
               }
            }
         }
      }

      if (var9 == null) {
         return this.NH();
      } else {
         var4.cAs = Math.max(var4.cAs, var7 + 350L);
         tW var27 = var9.dot(var2) < -0.15 ? tW.ESCAPE : tW.WALL_FOLLOW;
         return new tU(var9, var10 == tZ.JUMP, true, var27);
      }
   }

   private boolean a(double var1, double var3, Vector var5) {
      return var5 == null ? true : ua.c(var5.getX(), var5.getZ(), var1, var3);
   }

   private boolean a(Player var1, Vector var2, tV var3, double var4) {
      for (int var6 = 0; var6 < dnY.length; var6++) {
         double var7 = var6 == dnY.length - 1 ? var4 : dnY[var6];
         tZ var9 = this.b(var1, var2, var3, var7);
         if (var9 == tZ.BLOCKED || var9 == tZ.DROP) {
            return false;
         }
      }

      return true;
   }

   private tZ b(Player var1, Vector var2, tV var3, double var4) {
      if (var2 != null && !(var2.lengthSquared() < 1.0E-8)) {
         Location var6 = var1.getLocation();
         Vector var7 = var2.clone().setY(0.0).normalize();
         Location var8 = var6.clone().add(var7.multiply(var4));
         if (!this.c(var1.getWorld(), var8.getBlockX(), var8.getBlockZ())) {
            return tZ.BLOCKED;
         } else {
            Block var9 = var8.getBlock();
            Block var10 = var9.getRelative(0, 1, 0);
            if (this.a(var9, var3) && this.a(var10, var3)) {
               Block var14 = var9.getRelative(0, -1, 0);
               if (this.ao(var14)) {
                  return this.k(var1, var7) ? tZ.BLOCKED : tZ.SAFE;
               } else {
                  Block var15 = var14.getRelative(0, -1, 0);
                  if (this.a(var14, var3) && this.ao(var15)) {
                     return this.k(var1, var7) ? tZ.BLOCKED : tZ.SAFE;
                  } else {
                     return tZ.DROP;
                  }
               }
            } else {
               Block var11 = var9.getRelative(0, 1, 0);
               Block var12 = var9.getRelative(0, 2, 0);
               Block var13 = var6.clone().add(0.0, 2.0, 0.0).getBlock();
               return this.ao(var9) && this.a(var13, var3) && this.a(var11, var3) && this.a(var12, var3) ? tZ.JUMP : tZ.BLOCKED;
            }
         }
      } else {
         return tZ.BLOCKED;
      }
   }

   private boolean k(Player var1, Vector var2) {
      try {
         Vector var3 = var2.clone().setY(0.0).normalize().multiply(0.16);
         return var1.wouldCollideUsing(var1.getBoundingBox().clone().shift(var3));
      } catch (RuntimeException var4) {
         return false;
      }
   }

   private boolean a(Block var1, tV var2) {
      Material var3 = var1.getType();
      return var1.isPassable() && !this.ag(var3) && var3 != Material.COBWEB ? !var2.avoidWater || var3 != Material.WATER : false;
   }

   private boolean ao(Block var1) {
      Material var2 = var1.getType();
      return var2.isSolid() && !this.ag(var2) && var2 != Material.COBWEB;
   }

   private boolean ag(Material var1) {
      return var1 == Material.LAVA
         || var1 == Material.FIRE
         || var1 == Material.SOUL_FIRE
         || var1 == Material.CACTUS
         || var1 == Material.SWEET_BERRY_BUSH
         || var1 == Material.POWDER_SNOW
         || var1 == Material.MAGMA_BLOCK
         || var1 == Material.CAMPFIRE
         || var1 == Material.SOUL_CAMPFIRE;
   }

   private boolean c(World var1, int var2, int var3) {
      return var1.isChunkLoaded(var2 >> 4, var3 >> 4);
   }

   private double a(tT var1, Location var2) {
      double var3 = var1.Gp() + 0.5 - var2.getX();
      double var5 = var1.Gr() + 0.5 - var2.getZ();
      double var7 = Math.abs(var1.Gq() - var2.getY());
      return Math.sqrt(var3 * var3 + var5 * var5) + var7 * 1.35;
   }

   private Vector h(Vector var1, double var2) {
      double var4 = Math.toRadians(var2);
      double var6 = Math.cos(var4);
      double var8 = Math.sin(var4);
      double var10 = var1.getX() * var6 - var1.getZ() * var8;
      double var12 = var1.getX() * var8 + var1.getZ() * var6;
      return new Vector(var10, 0.0, var12).normalize();
   }

   private void b(tY var1) {
      var1.don.clear();
      var1.doo = null;
      var1.dop = null;
      var1.doq = 0L;
      var1.dow = null;
   }

   private tU NH() {
      return new tU(new Vector(), false, true, tW.BLOCKED);
   }

   private static boolean bw(long var0) {
      long var2 = Math.floorDiv(var0, 50L);

      long var4;
      long var9;
      do {
         var4 = dnZ.get();
         long var6 = var4 >>> 8;
         int var8 = (int)(var4 & 255L);
         if (var6 != var2) {
            var9 = var2 << 8 | 1L;
         } else {
            if (var8 >= 6) {
               return false;
            }

            var9 = var2 << 8 | var8 + 1L;
         }
      } while (!dnZ.compareAndSet(var4, var9));

      return true;
   }
}
