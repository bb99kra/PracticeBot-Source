package com.sheldera.practicebot.x;

import java.util.Locale;
import java.util.Objects;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.EnderCrystal;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

final class rz {
   private final rE cQq;
   private final rl cQr;

   rz(rE var1) {
      this.cQq = var1;
      this.cQr = var1.HZ();
   }

   sc k(Player var1, Player var2, qQ var3, sR var4, long var5) {
      sc var7 = this.k(var1, var2, var4, var5);
      if (var7 != null) {
         return var7;
      } else if (!this.a(var1, var2, var4, var5, "crystal-pressure-plan")) {
         sc var8 = sc.dZ("HIGH_LOAD_THROTTLED");
         this.a(var1, var2, var4, var8, var5);
         return var8;
      } else {
         return this.n(null, var1, var2, var3, var4, var5);
      }
   }

   sc n(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      sc var8 = this.k(var2, var3, var5, var6);
      if (var8 != null) {
         return var8;
      } else {
         sc var9 = this.v(var2, var3, var4, var5, var6);
         this.a(var9, var5, var6);
         this.a(var2, var3, var5, var9, var6);
         return var9;
      }
   }

   private void a(Player var1, Player var2, sR var3, sc var4, long var5) {
      if (var3 != null) {
         var3.daM = var4;
         var3.daN = var5;
         var3.daO = var2 == null ? null : var2.getUniqueId();
         Location var7 = var1 == null ? null : var1.getLocation();
         Location var8 = var2 == null ? null : var2.getLocation();
         var3.daP = var7 == null ? Integer.MIN_VALUE : var7.getBlockX();
         var3.daQ = var7 == null ? Integer.MIN_VALUE : var7.getBlockY();
         var3.daR = var7 == null ? Integer.MIN_VALUE : var7.getBlockZ();
         var3.daS = var8 == null ? Integer.MIN_VALUE : var8.getBlockX();
         var3.daT = var8 == null ? Integer.MIN_VALUE : var8.getBlockY();
         var3.daU = var8 == null ? Integer.MIN_VALUE : var8.getBlockZ();
         var3.daV = var3.cZu;
         var3.daW = var3.cZv;
         var3.daX = var3.cZy;
         var3.daY = this.I(var1);
         var3.daZ = this.J(var1);
         var3.dba = this.I(var2);
      }
   }

   private sc k(Player var1, Player var2, sR var3, long var4) {
      if (var1 != null && var2 != null && var3 != null && var3.daM != null) {
         if (!Objects.equals(var3.daO, var2.getUniqueId())) {
            return null;
         } else if (var3.daN == var4) {
            return this.b(var3.daM) ? var3.daM : null;
         } else {
            boolean var6 = this.t(var3, var4);
            if (var6 && this.a(var3.daM)) {
               return null;
            } else {
               long var7 = var4 - var3.daN;
               long var9 = this.a(var3.daM) ? 150L : this.cQr.R(var6);
               if (var7 >= 0L && var7 <= var9) {
                  Location var11 = var1.getLocation();
                  Location var12 = var2.getLocation();
                  if (var3.daP == var11.getBlockX()
                     && var3.daQ == var11.getBlockY()
                     && var3.daR == var11.getBlockZ()
                     && var3.daS == var12.getBlockX()
                     && var3.daT == var12.getBlockY()
                     && var3.daU == var12.getBlockZ()
                     && var3.daV == var3.cZu
                     && var3.daW == var3.cZv
                     && var3.daX == var3.cZy) {
                     int var13 = this.I(var1);
                     int var14 = this.J(var1);
                     boolean var15 = !var6 && this.cQr.Cu() >= 150;
                     if (!var15) {
                        if (var3.daY != var13 || var3.daZ != var14 || var3.dba != this.I(var2)) {
                           return null;
                        }
                     } else {
                        int var16 = var3.daY + var3.daZ;
                        int var17 = var13 + var14;
                        if (var17 + 10 < var16) {
                           return null;
                        }

                        if (var17 <= 80 && var17 != var16) {
                           return null;
                        }
                     }

                     return this.b(var3.daM) ? var3.daM : null;
                  } else {
                     return null;
                  }
               } else {
                  return null;
               }
            }
         }
      } else {
         return null;
      }
   }

   private int I(Player var1) {
      return var1 == null ? Integer.MIN_VALUE : (int)Math.round(var1.getHealth() * 10.0);
   }

   private int J(Player var1) {
      return var1 == null ? Integer.MIN_VALUE : (int)Math.round(Math.max(0.0, var1.getAbsorptionAmount()) * 10.0);
   }

   private boolean t(sR var1, long var2) {
      if (var1 == null) {
         return false;
      } else {
         long var4 = Math.max(var1.cZu, var1.cZv);
         boolean var6 = var1.daB && (var1.dbg > var2 || var1.deh > var2 || var2 - var4 <= 450L);
         return var1.dbC || var1.daJ || var6 || var1.dbB != null || this.cQr.q(var1, var2) || var1.daK > var2 || var2 < var1.daI || var2 < var1.dbH;
      }
   }

   private boolean a(Player var1, Player var2, sR var3, long var4, String var6) {
      if (var3 == null || this.t(var3, var4)) {
         return true;
      } else if (!this.cQr.IG()) {
         return true;
      } else if (this.cQr.g(var1, var3)) {
         return true;
      } else {
         return this.ae(var1, var2) ? true : this.cQr.b(var1, var6, false);
      }
   }

   private boolean ae(Player var1, Player var2) {
      if (var1 == null || var2 == null || var2.getHealth() > 8.0) {
         return false;
      } else if (!var1.getWorld().equals(var2.getWorld())) {
         return false;
      } else {
         Location var3 = var1.getLocation();
         Location var4 = var2.getLocation();
         double var5 = var3.getX() - var4.getX();
         double var7 = var3.getY() - var4.getY();
         double var9 = var3.getZ() - var4.getZ();
         if (var5 * var5 + var7 * var7 + var9 * var9 > 56.25) {
            return false;
         } else {
            return this.cQr.Cu() < 150 ? true : this.cQr.d(var1, "low-health-crystal-pressure", false);
         }
      }
   }

   private boolean a(sc var1) {
      return var1 != null && var1.KB() == sd.NONE && "HIGH_LOAD_THROTTLED".equals(var1.hk());
   }

   private boolean b(sc var1) {
      if (var1 == null) {
         return false;
      } else {
         EnderCrystal var2 = var1.KM();
         return var2 == null || var2.isValid() && !var2.isDead() ? var1.KA() : false;
      }
   }

   private sc v(Player var1, Player var2, qQ var3, sR var4, long var5) {
      Block var7 = var2 == null ? null : this.cQr.x0(var2);
      if (var1 == null || var2 == null || var3 == null || var4 == null) {
         return this.a(sd.INVALID_STALE, "MISSING_CONTEXT", var7, var7, null, null, null, null, 0.0, 0.0, 0.0, 0.0, false, false, false, false, false, false);
      } else if (var1.isValid() && !var1.isDead() && var2.isValid() && !var2.isDead()) {
         if (!var1.getWorld().equals(var2.getWorld())) {
            return this.a(
               sd.INVALID_STALE,
               "DIFFERENT_WORLD",
               var7,
               var7,
               null,
               null,
               null,
               null,
               var1.getHealth(),
               Math.max(0.0, var1.getAbsorptionAmount()),
               0.0,
               0.0,
               false,
               false,
               false,
               false,
               false,
               false
            );
         } else {
            rB var9 = this.a(var1, var2, var3, var4, var5, null);
            if (var9 != null) {
               rF var15 = this.a(var1, var2, var9.Jj().getLocation(), var9.Jk());
               return new sc(
                  sd.BREAK_SAFE,
                  "BREAK_SAFE",
                  var7,
                  var7 != null ? var7 : var9.Jk(),
                  var9.Jk(),
                  null,
                  var9.Jj().getLocation().clone(),
                  var15.Js(),
                  var15.Jr(),
                  var15.xn(),
                  var15.Jt(),
                  var15.Ji(),
                  true,
                  this.cQr.a(var1, var9.Jj().getLocation(), var3),
                  true,
                  true,
                  true,
                  true,
                  var9.Jj()
               );
            } else {
               rJ var10 = this.cQr.Iw().an(var1, var2, var3, var4, var5);
               Block var11 = this.a(var10.JE(), var10.JF());
               if (var11 != null) {
                  rB var16 = this.a(var1, var2, var3, var4, var5, var11);
                  if (var16 != null) {
                     rF var18 = this.a(var1, var2, var16.Jj().getLocation(), var16.Jk());
                     return new sc(
                        sd.BREAK_SAFE,
                        "BREAK_SAFE",
                        var7,
                        var7 != null ? var7 : var16.Jk(),
                        var16.Jk(),
                        null,
                        var16.Jj().getLocation().clone(),
                        var18.Js(),
                        var18.Jr(),
                        var18.xn(),
                        var18.Jt(),
                        var18.Ji(),
                        true,
                        this.cQr.a(var1, var16.Jj().getLocation(), var3),
                        true,
                        true,
                        true,
                        true,
                        var16.Jj()
                     );
                  } else {
                     return this.a(var1, var2, var3, var4, var5, var7, var7, var11);
                  }
               } else {
                  Block var12 = this.w(var1, var2, var3, var4, var5);
                  if (var12 != null) {
                     Location var17 = var12.getLocation().add(0.5, 1.0, 0.5);
                     rF var19 = this.a(var1, var2, var17, var12);
                     return new sc(
                        sd.CREATE_OBSIDIAN_PRESSURE,
                        "CREATE_OBSIDIAN_PRESSURE",
                        var7,
                        var7 != null ? var7 : var12,
                        null,
                        var12,
                        var17,
                        var19.Js(),
                        var19.Jr(),
                        var19.xn(),
                        var19.Jt(),
                        var19.Ji(),
                        this.cQr.n(var1.getEyeLocation(), var17),
                        this.cQr.a(var1, var17, var3),
                        this.cQr.e(var12.getY() + 1.0, var2.getLocation().getY()),
                        var1.getEyeLocation().distance(var12.getLocation().add(0.5, 0.5, 0.5)) <= 4.5,
                        true,
                        this.cQr.k(var1, Material.OBSIDIAN) && this.cQr.k(var1, Material.END_CRYSTAL),
                        null
                     );
                  } else {
                     String var13 = var10.JH() != null && !var10.JH().isBlank() ? var10.JH() : "INVALID_NO_BASE";
                     sd var14 = this.dT(var13);
                     return this.a(
                        var14,
                        var13,
                        var7,
                        var7,
                        null,
                        null,
                        null,
                        null,
                        var1.getHealth(),
                        Math.max(0.0, var1.getAbsorptionAmount()),
                        0.0,
                        0.0,
                        false,
                        false,
                        false,
                        false,
                        false,
                        this.cQr.k(var1, Material.END_CRYSTAL)
                     );
                  }
               }
            }
         }
      } else {
         return this.a(
            sd.INVALID_STALE,
            "INVALID_ENTITY",
            var7,
            var7,
            null,
            null,
            null,
            null,
            var1.getHealth(),
            Math.max(0.0, var1.getAbsorptionAmount()),
            0.0,
            0.0,
            false,
            false,
            false,
            false,
            false,
            false
         );
      }
   }

   private sc a(Player var1, Player var2, qQ var3, sR var4, long var5, Block var7, Block var8, Block var9) {
      Location var10 = var9.getLocation().add(0.5, 1.0, 0.5);
      boolean var11 = this.cQr.k(var1, Material.END_CRYSTAL);
      boolean var12 = this.a(var1, var2, var4, var5, var9);
      boolean var13 = this.cQr.a(var9, var2, var4, var5);
      boolean var14 = var1.getEyeLocation().distance(var10) <= 4.5 && var1.getEyeLocation().distance(var10) >= 0.8;
      boolean var15 = this.cQr.n(var1.getEyeLocation(), var10);
      boolean var16 = this.cQr.a(var1, var10, var3);
      boolean var17 = this.cQr.a(var1, var2, var9, var4, var5);
      rF var18 = this.a(var1, var2, var10, var9);
      double var19 = var2.getLocation().getY() - (var9.getY() + 1.0);
      boolean var21 = this.b(var1, var2, var4, var5, var9);
      double var22 = var21 ? Math.min(0.05, this.cQr.am(var19)) : this.cQr.am(var19);
      boolean var24 = var18.Jr() >= var22;
      boolean var25 = this.a(var1, var2, var9, var18);
      sd var26;
      String var27;
      if (!var11) {
         var26 = sd.INVALID_NO_RESOURCES;
         var27 = "INVALID_NO_RESOURCES";
      } else if (var12) {
         var26 = sd.INVALID_STALE;
         var27 = "WAITING_POST_MELEE_LIFT";
      } else if (!var13) {
         var26 = sd.INVALID_NO_SPACE;
         var27 = "INVALID_NO_SPACE";
      } else if (!var14) {
         var26 = sd.INVALID_OUT_OF_REACH;
         var27 = "INVALID_OUT_OF_REACH";
      } else if (!var15) {
         var26 = sd.INVALID_NO_LOS;
         var27 = "INVALID_NO_LOS";
      } else if (!var17) {
         var26 = sd.INVALID_VERTICAL;
         var27 = "INVALID_VERTICAL";
      } else if (!var24) {
         var26 = sd.INVALID_LOW_DAMAGE;
         var27 = "INVALID_LOW_DAMAGE";
      } else if (var25) {
         var26 = sd.INVALID_STALE;
         var27 = "BAD_SELF_DAMAGE_PLACEMENT:" + var18.Jo();
      } else if (var18.Jh()) {
         var26 = sd.PLACE_SAFE;
         var27 = "PLACE_SAFE";
      } else if (this.c(var18) && this.a(var2, var9, var18)) {
         var26 = sd.SELF_DAMAGE_UNSAFE_RECOVERY;
         var27 = "SELF_DAMAGE_UNSAFE:" + var18.Jm() + ":" + var18.Jn();
      } else {
         var26 = sd.INVALID_STALE;
         var27 = "INVALID_STALE:" + var18.Jm() + ":" + var18.Jn();
      }

      return new sc(
         var26,
         var27,
         var7,
         var8 != null ? var8 : var9,
         var9,
         null,
         var10,
         var18.Js(),
         var18.Jr(),
         var18.xn(),
         var18.Jt(),
         var18.Ji(),
         var15,
         var16,
         var17,
         var14,
         var13,
         var11,
         null
      );
   }

   private sc a(
      sd var1,
      String var2,
      Block var3,
      Block var4,
      Block var5,
      Block var6,
      Location var7,
      EnderCrystal var8,
      double var9,
      double var11,
      double var13,
      double var15,
      boolean var17,
      boolean var18,
      boolean var19,
      boolean var20,
      boolean var21,
      boolean var22
   ) {
      return new sc(
         var1, var2, var3, var4, sc.aj(var5) ? var5 : null, var6, var7, var13, var15, var9, var11, 0.0, var17, var18, var19, var20, var21, var22, var8
      );
   }

   private Block a(Block var1, Block var2) {
      if (sc.aj(var1)) {
         return var1;
      } else {
         return sc.aj(var2) ? var2 : null;
      }
   }

   private Block w(Player var1, Player var2, qQ var3, sR var4, long var5) {
      if (this.m(var1, var2, var4, var5)) {
         return null;
      } else {
         return this.cQr.i(var3) && this.cQr.d(var4, var3, var5) && !var4.daH && this.cQr.k(var1, Material.OBSIDIAN) && this.cQr.k(var1, Material.END_CRYSTAL)
            ? this.cQr.e(var1, var2, var3, var4, var5)
            : null;
      }
   }

   private sd dT(String var1) {
      if (var1 == null) {
         return sd.INVALID_NO_BASE;
      } else if (var1.contains("NO_RESOURCE") || var1.contains("NO_END_CRYSTAL")) {
         return sd.INVALID_NO_RESOURCES;
      } else if (var1.contains("LOS")) {
         return sd.INVALID_NO_LOS;
      } else if (var1.contains("OUT_OF_REACH")) {
         return sd.INVALID_OUT_OF_REACH;
      } else if (var1.contains("VERTICAL")) {
         return sd.INVALID_VERTICAL;
      } else if (var1.contains("SPACE") || var1.contains("COLLISION")) {
         return sd.INVALID_NO_SPACE;
      } else {
         return var1.contains("LOW_ENEMY_DAMAGE") ? sd.INVALID_LOW_DAMAGE : sd.INVALID_NO_BASE;
      }
   }

   private rB a(Player var1, Player var2, qQ var3, sR var4, long var5, Block var7) {
      if (var1 != null && var2 != null && var4 != null) {
         if (var4.dbB != null) {
            Entity var8 = Bukkit.getEntity(var4.dbB);
            if (var8 instanceof EnderCrystal var9 && Bukkit.isOwnedByCurrentRegion(var8) && var9.isValid() && !var9.isDead()) {
               Block var10 = this.cQr.a(var9.getLocation(), 0, -1, 0);
               if (sc.aj(var10)
                  && (var7 == null || this.b(var10, var7))
                  && !this.a(var1, var2, var4, var5, var10)
                  && this.cQr.a(var1, var2, var3, var9, var4, var5)) {
                  return new rB(var9, var10);
               }
            }
         }

         if (var7 != null && var7.getWorld() != null) {
            Location var11 = var7.getLocation().add(0.5, 1.0, 0.5);

            for (EnderCrystal var13 : this.cQr.c(var11, 1.1)) {
               if (Math.abs(var13.getLocation().getX() - var11.getX()) <= 0.7
                  && Math.abs(var13.getLocation().getZ() - var11.getZ()) <= 0.7
                  && !this.a(var1, var2, var4, var5, var7)
                  && this.cQr.a(var1, var2, var3, var13, var4, var5)) {
                  return new rB(var13, var7);
               }
            }

            return null;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private void a(sc var1, sR var2, long var3) {
      if (var1 != null) {
         if (!var1.KA()) {
         }

         if (var1.Kw() && !var1.Kt()) {
         }
      }
   }

   boolean y1(Player var1) {
      if (var1 == null) {
         return false;
      } else {
         return var1.isOnGround() ? false : this.cQq.HZ().v1(var1) > 0.45;
      }
   }

   boolean aa(Player var1, Player var2) {
      if (var1 == null || var2 == null) {
         return false;
      } else if (var2.isOnGround()) {
         return false;
      } else {
         double var3 = var2.getLocation().getY() - var1.getLocation().getY();
         return !(var3 <= 0.5) && !(var3 > 13.0) ? this.cQr.h(var1.getLocation(), var2.getLocation()) <= 12.0 : false;
      }
   }

   long a(qQ var1, boolean var2) {
      return var1.HK();
   }

   long b(qQ var1, boolean var2) {
      return var1.HN();
   }

   long e(qQ var1, sR var2) {
      if (var1 == null) {
         return 0L;
      } else if (var2 == null) {
         return var1.a(this.cQq.Ib());
      } else {
         if (var2.cZw < 1L || var2.cZw < var1.HJ() || var2.cZw > var1.HK()) {
            var2.cZw = var1.a(this.cQq.Ib());
         }

         return var2.cZw;
      }
   }

   long f(qQ var1, sR var2) {
      if (var1 == null) {
         return 0L;
      } else if (var2 == null) {
         return var1.b(this.cQq.Ib());
      } else {
         if (var2.cZx < 1L || var2.cZx < var1.HM() || var2.cZx > var1.HN()) {
            var2.cZx = var1.b(this.cQq.Ib());
         }

         return var2.cZx;
      }
   }

   void c(qQ var1, sR var2) {
      if (var2 != null) {
         var2.cZw = var1 == null ? -1L : var1.a(this.cQq.Ib());
         this.s(var2);
      }
   }

   void d(qQ var1, sR var2) {
      if (var2 != null) {
         var2.cZx = var1 == null ? -1L : var1.b(this.cQq.Ib());
         this.s(var2);
      }
   }

   boolean a(qQ var1, sR var2, long var3, String var5, boolean var6) {
      if (var1 == null || var2 == null || var6 || var5 == null || var5.isBlank()) {
         return false;
      } else if (!var1.HV()) {
         this.s(var2);
         return false;
      } else if (var5.equals(var2.dbn) && var3 < var2.dbk) {
         return true;
      } else if (var5.equals(var2.dbn) && var3 < var2.dbl) {
         return false;
      } else if (var3 < var2.dbm) {
         return false;
      } else {
         var2.dbm = var3 + 120L;
         int var7 = var1.HR();
         if (var7 > 0 && this.cQq.Ib().nextInt(100) < var7) {
            long var8 = var1.d(this.cQq.Ib());
            if (var8 > 0L) {
               var2.dbn = var5;
               var2.dbk = var3 + var8;
               var2.dbl = var2.dbk + 220L;
               return true;
            }
         }

         int var11 = var1.HO();
         if (var11 > 0 && this.cQq.Ib().nextInt(100) < var11) {
            long var9 = var1.c(this.cQq.Ib());
            if (var9 > 0L) {
               var2.dbn = var5;
               var2.dbk = var3 + var9;
               var2.dbl = var2.dbk + 220L;
               return true;
            }
         }

         return false;
      }
   }

   void s(sR var1) {
      if (var1 != null) {
         var1.dbk = 0L;
         var1.dbl = 0L;
         var1.dbm = 0L;
         var1.dbn = "";
      }
   }

   boolean k(Player var1, Block var2) {
      if (var1 != null && var2 != null && var2.getWorld() != null) {
         if (!var1.getWorld().equals(var2.getWorld())) {
            return false;
         } else {
            Block var3 = this.cQr.a(var2, BlockFace.DOWN);
            if (var3.getType() == Material.OBSIDIAN) {
               return false;
            } else {
               if (!var3.getType().isSolid() || this.ab(var3)) {
                  boolean var4 = false;

                  for (BlockFace var8 : new BlockFace[]{BlockFace.NORTH, BlockFace.SOUTH, BlockFace.EAST, BlockFace.WEST, BlockFace.DOWN}) {
                     Block var9 = this.cQr.a(var2, var8);
                     if (var9.getType().isSolid() && !this.ab(var9) && var9.getType() != Material.OBSIDIAN) {
                        var4 = true;
                        break;
                     }
                  }

                  if (!var4) {
                     return false;
                  }
               }

               if (this.ab(var2)) {
                  return false;
               } else {
                  Location var10 = var2.getLocation().add(0.5, 0.5, 0.5);
                  double var11 = var1.getEyeLocation().distance(var10);
                  if (var11 > 4.5) {
                     return false;
                  } else {
                     return !this.cQr.b(var1, var2, 4.5) ? false : this.cQr.aa(var2);
                  }
               }
            }
         }
      } else {
         return false;
      }
   }

   boolean ab(Block var1) {
      return this.cQq.HZ().ab(var1);
   }

   boolean ac(Block var1) {
      return this.cQq.HZ().ac(var1);
   }

   rF h(Player var1, Player var2, Block var3) {
      Location var4 = var3 == null ? null : var3.getLocation().add(0.5, 1.0, 0.5);
      return this.a(var1, var2, var4, var3);
   }

   rF a(Player var1, Player var2, Location var3, Block var4) {
      double var5 = 0.0;
      double var7 = 0.0;
      double var9 = var1 == null ? 0.0 : var1.getHealth();
      double var11 = var1 == null ? 0.0 : Math.max(0.0, var1.getAbsorptionAmount());
      if (var2 != null && var3 != null) {
         var5 = this.cQr.c(var3, var2);
      }

      if (var1 != null && var3 != null) {
         var7 = this.b(var1, var3, this.cQr.c(var3, var1));
      }

      sH var13 = this.cQr.a(var1, var7, var5);
      rA var14 = this.a(var1, var2, var3, var4, var7, var5);
      boolean var15 = var14.Jh();
      String var16 = var14.hk();
      if (this.b(var1, var2, var3, var4)) {
         var15 = false;
         var16 = "UNCOVERED_EXPOSED_LOWER_BASE";
      }

      return new rF(var4, var3, var5, var7, var9, var11, var13.Ju(), var13.Ji(), var14.Ji(), var13.Jh(), var13.hk(), var15, var16);
   }

   private boolean b(Player var1, Player var2, Location var3, Block var4) {
      if (var1 != null && var2 != null && var3 != null && var4 != null && var4.getWorld() != null) {
         if (!var1.getWorld().equals(var4.getWorld()) || !var2.getWorld().equals(var4.getWorld())) {
            return true;
         } else if (Math.floor(var2.getLocation().getY()) <= var4.getY()) {
            return false;
         } else {
            double var5 = var3.getY() - var1.getLocation().getY();
            return !(var5 <= -0.75) && !(var5 >= 1.75) ? !this.f(var1, var3) : false;
         }
      } else {
         return true;
      }
   }

   private boolean f(Player var1, Location var2) {
      Location var3 = var1.getLocation();
      double[][] var4 = new double[][]{
         {0.0, 0.2, 0.0}, {0.0, 0.9, 0.0}, {0.0, 1.6, 0.0}, {0.32, 0.9, 0.0}, {-0.32, 0.9, 0.0}, {0.0, 0.9, 0.32}, {0.0, 0.9, -0.32}
      };
      int var5 = 0;

      for (double[] var9 : var4) {
         Location var10 = var3.clone().add(var9[0], var9[1], var9[2]);
         if (!this.cQr.o(var2, var10)) {
            var5++;
         }
      }

      return var5 >= 2;
   }

   boolean b(Player var1, Location var2, Block var3) {
      double var4 = var1 != null && var2 != null ? this.b(var1, var2, this.cQq.HZ().c(var2, var1)) : 0.0;
      return this.a(var1, null, var2, var3, var4, 0.0).Jh();
   }

   private double b(Player var1, Location var2, double var3) {
      if (var1 != null && var2 != null && var2.getWorld() != null) {
         Location var5 = var1.getLocation();
         if (var5.getWorld() != null && var5.getWorld().equals(var2.getWorld())) {
            double var6 = Math.max(0.0, var3) * 1.35 + (var3 > 0.0 ? 0.5 : 0.0);
            double var8 = this.cQr.h(var5, var2);
            double var10 = var2.getY() - var5.getY();
            if (var10 > -0.75 && var10 < 2.5) {
               if (var8 < 1.75) {
                  var6 = Math.max(var6, 12.0);
               } else if (var8 < 2.5) {
                  var6 = Math.max(var6, 8.0);
               } else if (var8 < 3.25) {
                  var6 = Math.max(var6, 5.0);
               }
            }

            return var6;
         } else {
            return Double.MAX_VALUE;
         }
      } else {
         return Math.max(0.0, var3);
      }
   }

   boolean j(Player var1, Block var2) {
      Location var3 = var1.getLocation();
      double var4 = Math.abs(var3.getX() - (var2.getX() + 0.5));
      double var6 = Math.abs(var3.getZ() - (var2.getZ() + 0.5));
      double var8 = var3.getY() - var2.getY();
      return var4 < 0.8 && var6 < 0.8 && var8 > 0.8 && var8 < 1.6;
   }

   boolean e(Player var1, Location var2) {
      Location var3 = var1.getLocation().add(0.0, 1.0, 0.0);
      Vector var4 = var3.toVector().subtract(var2.toVector());
      double var5 = var4.length();
      if (var5 < 0.5) {
         return false;
      } else {
         var4.normalize();

         for (double var7 = 0.3; var7 < var5; var7 += 0.3) {
            Location var9 = var2.clone().add(var4.clone().multiply(var7));
            Block var10 = this.cQr.ak(var9);
            Material var11 = var10.getType();
            if (var11 == Material.OBSIDIAN
               || var11 == Material.BEDROCK
               || var11 == Material.CRYING_OBSIDIAN
               || var11 == Material.ANCIENT_DEBRIS
               || var11 == Material.RESPAWN_ANCHOR) {
               return true;
            }
         }

         return false;
      }
   }

   void f(Player var1, Player var2, qQ var3, sR var4, long var5) {
      if (var4 != null) {
         if (this.cQr.q(var4, var5) && !this.x(var1, var2, var3, var4, var5)) {
            long var7 = this.t(var4);
            long var9 = this.a(var3, var2);
            if (var7 <= 0L || var5 - var7 > var9) {
               this.cQr.n(var4);
            }
         }

         if (var4.dbB != null && !this.z(var1, var2, var3, var4, var5)) {
            this.cQr.o(var4);
         }

         boolean var11 = var4.daB || var4.dbC || var5 < var4.deh;
         if (var11) {
            long var8 = Math.max(Math.max(var4.cZu, var4.cZv), var4.ddx);
            if (var8 <= 0L || var5 - var8 >= 180L) {
               if (!this.g(var1, var2, var3, var4, var5)) {
                  var4.daB = false;
                  var4.dbC = false;
                  var4.deh = 0L;
                  this.cQr.o(var4);
                  this.cQr.n(var4);
               }
            }
         }
      }
   }

   boolean x(Player var1, Player var2, qQ var3, sR var4, long var5) {
      if (!this.cQr.q(var4, var5)) {
         return false;
      } else {
         Block var7 = this.cQr.ak(var4.ddw);
         if (this.cQr.Iq().e(var4, var7, var5)) {
            if (this.cQr.Iq().c(var2, var4, var7, var5)) {
               return true;
            } else {
               Location var8 = var7.getLocation().add(0.5, 1.0, 0.5);
               rF var9 = this.a(var1, var2, var8, var7);
               return this.cQr.a(var7, var2, var4, var5) && this.cQr.a(var1, var2, var7, var4, var5) && var9.Jh();
            }
         } else {
            return this.b(var1, var2, var3, var4, var5, var7);
         }
      }
   }

   boolean g(Player var1, Player var2, qQ var3, sR var4, long var5) {
      if (this.cQr.IG() && var4 != null && !this.t(var4, var5) && !this.cQr.b(var1, "safe-crystal-action", false)) {
         sc var7 = this.k(var1, var2, var4, var5);
         return var7 != null && var7.Kt();
      } else {
         return this.h(var1, var2, var3, var4, var5) ? true : this.i(var1, var2, var3, var4, var5);
      }
   }

   boolean y(Player var1, Player var2, qQ var3, sR var4, long var5) {
      if (var4 != null && var4.dbB != null) {
         Entity var7 = Bukkit.getEntity(var4.dbB);
         return var7 instanceof EnderCrystal var8 && Bukkit.isOwnedByCurrentRegion(var7) && this.a(var1, var2, var3, var8, var4, var5);
      } else {
         return false;
      }
   }

   boolean z(Player var1, Player var2, qQ var3, sR var4, long var5) {
      if (var4 != null && var4.dbB != null) {
         Entity var7 = Bukkit.getEntity(var4.dbB);
         if (!(var7 instanceof EnderCrystal var8 && Bukkit.isOwnedByCurrentRegion(var7) && var8.isValid() && !var8.isDead())) {
            this.cQr.o(var4);
            return false;
         } else if (var1 != null && var2 != null && var1.getWorld().equals(var8.getWorld()) && var1.getWorld().equals(var2.getWorld())) {
            Location var9 = var8.getLocation();
            if (var1.getEyeLocation().distance(var9) > 4.5) {
               return false;
            } else if (!this.cQr.n(var1.getEyeLocation(), var9)) {
               return false;
            } else {
               Block var10 = this.cQr.a(var9, 0, -1, 0);
               return !this.cQr.a(var1, var2, var10, var4, var5) ? false : this.a(var1, var2, var3, var8, var4, var5);
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   boolean h(Player var1, Player var2, qQ var3, sR var4, long var5) {
      if (this.y(var1, var2, var3, var4, var5)) {
         return true;
      } else if (var1 != null && var2 != null && var1.getWorld().equals(var2.getWorld())) {
         for (EnderCrystal var8 : this.cQr.a(var1, 6.0)) {
            if (this.a(var1, var2, var3, var8, var4, var5)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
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

   private boolean l(Player var1, Player var2, sR var3, long var4) {
      if (!this.af(var1, var2)) {
         return false;
      } else {
         return this.cQr.Iq().j(var2, var3, var4) ? false : var3 == null || var4 - var3.dbW > 980L;
      }
   }

   private boolean m(Player var1, Player var2, sR var3, long var4) {
      return this.af(var1, var2) && !this.cQr.Iq().j(var2, var3, var4);
   }

   private boolean a(Player var1, Player var2, sR var3, long var4, Block var6) {
      return this.af(var1, var2) && !this.cQr.b(var2, var3, var6, var4);
   }

   private boolean b(Player var1, Player var2, sR var3, long var4, Block var6) {
      return var1 != null && var2 != null && var3 != null && var6 != null && this.cQr.aa(var1, var2) && this.cQr.a(var1, var2, var6, var3, var4);
   }

   boolean a(Player var1, Player var2, qQ var3, EnderCrystal var4, sR var5, long var6) {
      if (var1 == null || var2 == null || var3 == null || var4 == null) {
         return false;
      } else if (var4.isValid() && !var4.isDead()) {
         if (var1.getWorld().equals(var4.getWorld()) && var1.getWorld().equals(var2.getWorld())) {
            Location var8 = var4.getLocation();
            if (var1.getEyeLocation().distance(var8) > 4.5) {
               return false;
            } else if (!this.cQr.a(var1, var8, var3) && !this.cQr.aa(var1, var2)) {
               return false;
            } else if (!this.cQr.n(var1.getEyeLocation(), var8)) {
               return false;
            } else {
               Block var9 = this.cQr.a(var8, 0, -1, 0);
               if (!this.cQr.a(var1, var2, var9, var5, var6)) {
                  return false;
               } else {
                  rF var10 = this.a(var1, var2, var8, var9);
                  boolean var11 = this.b(var1, var2, var5, var6, var9);
                  double var12 = var2.getLocation().getY() - (var9.getY() + 1.0);
                  double var14 = var11 ? Math.min(0.05, this.cQr.am(var12)) : 0.75;
                  if (var10.Jr() < var14) {
                     return false;
                  } else {
                     return this.a(var1, var2, var9, var10) ? false : var10.Jh();
                  }
               }
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   boolean i(Player var1, Player var2, qQ var3, sR var4, long var5) {
      sc var7 = this.k(var1, var2, var3, var4, var5);
      if (var7.KB() == sd.PLACE_SAFE || var7.KB() == sd.CREATE_OBSIDIAN_PRESSURE) {
         return true;
      } else if (this.a(var7)) {
         return false;
      } else if (var7.Kw()) {
         return false;
      } else if (this.cQq.a(var1, var2, var4, var3, var5)) {
         return false;
      } else if (this.cQr.Iw().am(var1, var2, var3, var4, var5) != null) {
         return true;
      } else {
         double var8 = this.cQr.b(var1, var2, var3);
         if (this.cQr.q(var4, var5)) {
            Block var10 = this.cQr.ak(var4.ddw);
            if (this.b(var1, var2, var3, var4, var5, var10)) {
               return true;
            }

            this.cQr.n(var4);
         }

         if (var5 < var4.dbH && var4.dbI != null) {
            var8 = Math.max(var8, this.cQr.a(var1, var2, var3, this.cQr.ak(var4.dbI)));
         }

         if (this.cQr.i(var3) && this.cQr.d(var4, var3, var5) && this.cQr.k(var1, Material.OBSIDIAN) && !var4.daH && !this.cQq.a(var1, var2, var4, var3, var5)) {
            var8 = Math.max(var8, this.cQr.a(var1, var2, var3));
         }

         return var8 > 1.5;
      }
   }

   boolean ao(double var1) {
      return Double.isFinite(var1) && var1 > -900.0;
   }

   boolean aa(Player var1, Player var2, qQ var3, sR var4, long var5) {
      sc var7 = this.k(var1, var2, var3, var4, var5);
      if (var7.KB() == sd.PLACE_SAFE || var7.KB() == sd.BREAK_SAFE || var7.KB() == sd.CREATE_OBSIDIAN_PRESSURE) {
         return true;
      } else if (this.a(var7)) {
         return false;
      } else if (var7.Kw()) {
         return false;
      } else if (var1 == null || var2 == null || var3 == null || var4 == null) {
         return false;
      } else if (!var1.isValid() || var1.isDead() || !var2.isValid() || var2.isDead()) {
         return false;
      } else if (!var1.getWorld().equals(var2.getWorld()) || !this.cQr.k(var1, Material.END_CRYSTAL)) {
         return false;
      } else if (this.cQq.a(var1, var2, var4, var3, var5)) {
         return false;
      } else {
         if (this.cQr.q(var4, var5)) {
            Block var8 = this.cQr.ak(var4.ddw);
            if (this.b(var1, var2, var3, var4, var5, var8)) {
               return true;
            }

            this.cQr.n(var4);
         }

         if (var5 < var4.dbH && var4.dbI != null) {
            Block var9 = this.cQr.ak(var4.dbI);
            if (this.ao(this.cQr.a(var1, var2, var3, var9))) {
               return true;
            }
         }

         if (this.ae(var1, var2, var3, var4, var5)) {
            return true;
         } else {
            return this.cQr.Iw().am(var1, var2, var3, var4, var5) != null ? true : this.ao(this.cQr.b(var1, var2, var3));
         }
      }
   }

   boolean ab(Player var1, Player var2, qQ var3, sR var4, long var5) {
      if (var1 == null || var2 == null || var3 == null || var4 == null) {
         return false;
      } else if (var1.isValid() && !var1.isDead() && var2.isValid() && !var2.isDead()) {
         if (!var1.getWorld().equals(var2.getWorld())) {
            return false;
         } else if (this.x(var1, var2, var3, var4, var5)) {
            return true;
         } else if (var5 < var4.dbH && var4.dbI != null) {
            return true;
         } else {
            if (var4.dbB != null) {
               Entity var7 = Bukkit.getEntity(var4.dbB);
               if (var7 instanceof EnderCrystal var8 && Bukkit.isOwnedByCurrentRegion(var7) && var8.isValid() && !var8.isDead()) {
                  return true;
               }

               this.cQr.o(var4);
            }

            if (this.ae(var1, var2, var3, var4, var5)) {
               return true;
            } else if (this.cQr.IG() && !this.t(var4, var5) && !this.cQr.b(var1, "crystal-spam-continuation", false)) {
               sc var9 = this.k(var1, var2, var4, var5);
               return var9 != null && var9.Kt();
            } else {
               return this.h(var1, var2, var3, var4, var5) ? true : this.aa(var1, var2, var3, var4, var5);
            }
         }
      } else {
         return false;
      }
   }

   boolean ac(Player var1, Player var2, qQ var3, sR var4, long var5) {
      if (var1 != null && var2 != null && var3 != null && var4 != null) {
         if (this.cQq.HZ().r(var4, var5)) {
            return false;
         } else if (var4.daB || var4.daJ || var4.dbC || var5 < var4.deh) {
            return true;
         } else if (var5 < var4.daI) {
            return true;
         } else if (this.z(var1, var2, var3, var4, var5)) {
            return true;
         } else if (this.cQr.IG() && !this.t(var4, var5) && !this.cQr.b(var1, "live-crystal-spam", false)) {
            sc var7 = this.k(var1, var2, var4, var5);
            return var7 != null && var7.Kt();
         } else {
            return this.h(var1, var2, var3, var4, var5) ? true : this.aa(var1, var2, var3, var4, var5);
         }
      } else {
         return false;
      }
   }

   boolean m(Player var1, Player var2, qQ var3, sR var4, long var5) {
      if (var1 == null || var2 == null || var3 == null || var4 == null) {
         return false;
      } else if (var1.isValid() && !var1.isDead() && var2.isValid() && !var2.isDead()) {
         if (!var1.getWorld().equals(var2.getWorld())) {
            return false;
         } else {
            this.f(var1, var2, var3, var4, var5);
            sc var7 = this.k(var1, var2, var3, var4, var5);
            if (this.a(var7)) {
               boolean var12 = var4.daB || var4.daJ || var4.dbC || var4.dbB != null || this.cQr.q(var4, var5) || var5 < var4.dbH && var4.dbI != null;
               if (var12) {
                  this.cQr.a(var4, var2, var5 + this.a(var3, var2));
                  return true;
               } else {
                  this.cQr.r(var4);
                  return false;
               }
            } else if (var7.Kt()) {
               this.cQr.a(var4, var2, var5 + this.a(var3, var2));
               return true;
            } else if (var7.Kw()) {
               this.cQr.a(var4, var2, var5 + this.a(var3, var2));
               return true;
            } else if (var4.dbS || var4.dbT) {
               return true;
            } else if (this.p(var1, var2, var3, var4, var5)) {
               return true;
            } else {
               long var8 = this.a(var3, var2);
               boolean var10 = this.x(var1, var2, var3, var4, var5);
               boolean var11 = var4.daB || var4.daJ || var4.dbC || var10 || var5 < var4.dbH && var4.dbI != null || this.z(var1, var2, var3, var4, var5);
               if (var11) {
                  this.cQr.a(var4, var2, var5 + var8);
                  return true;
               } else {
                  this.cQr.r(var4);
                  return false;
               }
            }
         }
      } else {
         return false;
      }
   }

   boolean n(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.m(var1, var2, var3, var4, var5);
   }

   boolean o(Player var1, Player var2, qQ var3, sR var4, long var5) {
      if (var1 == null || var2 == null || var3 == null || var4 == null) {
         return false;
      } else if (var1.isValid() && !var1.isDead() && var2.isValid() && !var2.isDead()) {
         if (!var1.getWorld().equals(var2.getWorld())) {
            return false;
         } else {
            this.f(var1, var2, var3, var4, var5);
            sc var7 = this.k(var1, var2, var3, var4, var5);
            if (var7.Ku()) {
               return true;
            } else if (this.a(var7)) {
               return false;
            } else {
               Block var8 = this.ag(var1, var2, var3, var4, var5);
               if (this.b(var1, var2, var3, var4, var5, var8)) {
                  return true;
               } else if (this.c(var1, var2, var3, var4, var5, var8).Jl()) {
                  return true;
               } else {
                  Block var9 = this.cQr.w1(var2);
                  return !this.b(var8, var9) && (this.b(var1, var2, var3, var4, var5, var9) || this.c(var1, var2, var3, var4, var5, var9).Jl());
               }
            }
         }
      } else {
         return false;
      }
   }

   boolean q(Player var1, Player var2, qQ var3, sR var4, long var5) {
      if (this.n(var1, var2, var4, var5)) {
         return var4.ddc;
      } else {
         sc var8 = this.k(var1, var2, var3, var4, var5);
         boolean var7;
         if (var8.Ku() || var8.Kw()) {
            var7 = true;
         } else if (this.a(var8)) {
            var7 = false;
         } else {
            var7 = this.o(var1, var2, var3, var4, var5) || this.m(var1, var2, var3, var4, var5);
         }

         this.c(var1, var2, var4, var5, var7);
         return var7;
      }
   }

   boolean r(Player var1, Player var2, qQ var3, sR var4, long var5) {
      if (var1 == null || var2 == null || var3 == null || var4 == null) {
         return false;
      } else if (var1.isValid() && !var1.isDead() && var2.isValid() && !var2.isDead()) {
         return !var1.getWorld().equals(var2.getWorld()) ? false : this.k(var1, var2, var3, var4, var5).Kw();
      } else {
         return false;
      }
   }

   boolean p(Player var1, Player var2, qQ var3, sR var4, long var5) {
      if (this.o(var1, var2, var4, var5)) {
         return var4.ddl;
      } else if (this.cQr.IG()
         && var4 != null
         && !var4.dbS
         && !var4.dbT
         && var5 > var4.dci
         && var4.dcf < 3
         && !this.cQr.b(var1, "anchor-melee-suppression", false)) {
         this.d(var1, var2, var4, var5, false);
         return false;
      } else {
         boolean var7 = this.ad(var1, var2, var3, var4, var5);
         this.d(var1, var2, var4, var5, var7);
         return var7;
      }
   }

   private boolean ad(Player var1, Player var2, qQ var3, sR var4, long var5) {
      if (!this.cQr.k(var3)) {
         return false;
      } else if (var1 != null && var2 != null && var4 != null) {
         if (!this.cQr.i(var1.getWorld())) {
            return false;
         } else {
            boolean var7 = var4.dcf >= 3 || var5 <= var4.dci;
            boolean var8 = !this.cQr.i(var3);
            boolean var9 = var7
               || var8
               || var4.dbS
               || var4.dbT
               || var5 < var4.dbM
               || var2.getHealth() <= 10.0
               || this.cQr.h(var1.getLocation(), var2.getLocation()) <= 4.6;
            if (!var9) {
               return false;
            } else if (this.cQr.l(var1, Material.RESPAWN_ANCHOR) > 0 && this.cQr.l(var1, Material.GLOWSTONE) > 0) {
               boolean var10 = var7 || var8 || this.cQr.h(var1, var2, var4, var5);
               if (!var10) {
                  return false;
               } else {
                  boolean var11 = this.cQr.a(var3, var4, var2, var5, 180L);
                  if (!var11 && !var7 && !var8) {
                     return false;
                  } else {
                     sb var12 = this.cQr.b(var1, var2, var3, var4, var5);
                     if (var12 == null) {
                        return false;
                     } else {
                        double var13 = this.cQr.a(var1, var2, var3, var4, var5);
                        boolean var15 = var7 || this.cQr.a(var12, var13, var1, var2, var3, var4, var5);
                        if (var11 && var15) {
                           return true;
                        } else if (var8) {
                           return !this.e(var1, var2, var4, var5, var11);
                        } else {
                           return var15 && var13 <= 1.5 ? !this.e(var1, var2, var4, var5, var11) : false;
                        }
                     }
                  }
               }
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   private boolean n(Player var1, Player var2, sR var3, long var4) {
      return var1 != null
         && var2 != null
         && var3 != null
         && var3.ddd == var4
         && var2.getUniqueId().equals(var3.dde)
         && var1.getLocation().getBlockX() == var3.ddf
         && var1.getLocation().getBlockY() == var3.ddg
         && var1.getLocation().getBlockZ() == var3.ddh
         && var2.getLocation().getBlockX() == var3.ddi
         && var2.getLocation().getBlockY() == var3.ddj
         && var2.getLocation().getBlockZ() == var3.ddk;
   }

   private void c(Player var1, Player var2, sR var3, long var4, boolean var6) {
      if (var1 != null && var2 != null && var3 != null) {
         var3.ddc = var6;
         var3.ddd = var4;
         var3.dde = var2.getUniqueId();
         var3.ddf = var1.getLocation().getBlockX();
         var3.ddg = var1.getLocation().getBlockY();
         var3.ddh = var1.getLocation().getBlockZ();
         var3.ddi = var2.getLocation().getBlockX();
         var3.ddj = var2.getLocation().getBlockY();
         var3.ddk = var2.getLocation().getBlockZ();
      }
   }

   private boolean o(Player var1, Player var2, sR var3, long var4) {
      return var1 != null
         && var2 != null
         && var3 != null
         && var3.ddm == var4
         && var2.getUniqueId().equals(var3.ddn)
         && var1.getLocation().getBlockX() == var3.ddo
         && var1.getLocation().getBlockY() == var3.ddp
         && var1.getLocation().getBlockZ() == var3.ddq
         && var2.getLocation().getBlockX() == var3.ddr
         && var2.getLocation().getBlockY() == var3.dds
         && var2.getLocation().getBlockZ() == var3.ddt;
   }

   private void d(Player var1, Player var2, sR var3, long var4, boolean var6) {
      if (var1 != null && var2 != null && var3 != null) {
         var3.ddl = var6;
         var3.ddm = var4;
         var3.ddn = var2.getUniqueId();
         var3.ddo = var1.getLocation().getBlockX();
         var3.ddp = var1.getLocation().getBlockY();
         var3.ddq = var1.getLocation().getBlockZ();
         var3.ddr = var2.getLocation().getBlockX();
         var3.dds = var2.getLocation().getBlockY();
         var3.ddt = var2.getLocation().getBlockZ();
      }
   }

   boolean e(Player var1, Player var2, sR var3, long var4, boolean var6) {
      if (var6) {
         return false;
      } else if (var1 != null && var2 != null && var3 != null) {
         if (var1.getLocation().distance(var2.getLocation()) > 3.25) {
            return false;
         } else if (!this.cQr.o(var1.getEyeLocation(), var2.getEyeLocation())) {
            return false;
         } else if (var4 - var3.cZB < 500L) {
            return false;
         } else if (var4 < var3.dce) {
            return true;
         } else if (var4 - var3.dcd < 350L) {
            return false;
         } else {
            var3.dcd = var4;
            if (this.cQq.Ib().nextInt(100) < 45) {
               var3.dce = var4 + 240L;
               return true;
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   private long t(sR var1) {
      return Math.max(Math.max(Math.max(var1.cZu, var1.cZv), Math.max(var1.cZy, var1.ddx)), Math.max(var1.dbK, var1.dbW));
   }

   private boolean ae(Player var1, Player var2, qQ var3, sR var4, long var5) {
      if (var1 == null || var2 == null || var3 == null || var4 == null) {
         return false;
      } else if (this.l(var1, var2, var4, var5)) {
         return false;
      } else {
         Block var7 = this.cQr.w1(var2);
         if (var7 == null || !this.n(var2, var7)) {
            return false;
         } else {
            return this.cQr.k(var1, Material.END_CRYSTAL) && this.cQr.z(var1, var2) != null ? true : this.af(var1, var2, var3, var4, var5);
         }
      }
   }

   private boolean af(Player var1, Player var2, qQ var3, sR var4, long var5) {
      if (var1 == null || var2 == null || var3 == null || var4 == null) {
         return false;
      } else if (this.m(var1, var2, var4, var5)) {
         return false;
      } else {
         return this.cQr.i(var3) && this.cQr.d(var4, var3, var5) && !var4.daH && this.cQr.k(var1, Material.END_CRYSTAL) && this.cQr.k(var1, Material.OBSIDIAN)
            ? this.cQr.e(var1, var2, var3, var4, var5) != null
            : false;
      }
   }

   private Block ag(Player var1, Player var2, qQ var3, sR var4, long var5) {
      sc var7 = this.k(var1, var2, var3, var4, var5);
      if (sc.aj(var7.KE())) {
         return var7.KE();
      } else {
         if (this.cQr.q(var4, var5) && var4.ddw != null) {
            Block var8 = this.cQr.ak(var4.ddw);
            if (this.af(var8) && this.b(var1, var2, var3, var4, var5, var8)) {
               return var8;
            }

            this.cQr.n(var4);
         }

         if (var4.dbB != null) {
            Entity var12 = Bukkit.getEntity(var4.dbB);
            if (var12 instanceof EnderCrystal var9 && Bukkit.isOwnedByCurrentRegion(var12) && var9.isValid() && !var9.isDead()) {
               return this.cQr.a(var9.getLocation(), 0, -1, 0);
            }

            this.cQr.o(var4);
         }

         Block var13 = this.cQr.w1(var2);
         if (sc.aj(var13)) {
            return var13;
         } else {
            Block var14 = this.cQr.Iw().ao(var1, var2, var3, var4, var5);
            if (var14 != null) {
               return var14;
            } else {
               Block var10 = this.cQr.Iw().am(var1, var2, var3, var4, var5);
               if (var10 != null) {
                  return var10;
               } else {
                  if (var5 < var4.dbH && var4.dbI != null) {
                     Block var11 = this.cQr.ak(var4.dbI);
                     if (this.b(var1, var2, var3, var4, var5, var11)) {
                        return var11;
                     }
                  }

                  return null;
               }
            }
         }
      }
   }

   private boolean b(Player var1, Player var2, qQ var3, sR var4, long var5, Block var7) {
      if (var7 == null || !this.n(var2, var7)) {
         return false;
      } else if (this.a(var1, var2, var4, var5, var7)) {
         return false;
      } else if (this.e(var1, var2, var3, var4, var5, var7)) {
         return true;
      } else if (this.d(var1, var2, var3, var4, var5, var7)) {
         return true;
      } else if (this.c(var1, var2, var3, var4, var5, var7).Jl()) {
         return true;
      } else {
         Block var8 = this.cQr.w1(var2);
         return this.b(var7, var8) && this.ae(var1, var2, var3, var4, var5);
      }
   }

   private rC c(Player var1, Player var2, qQ var3, sR var4, long var5, Block var7) {
      if (var1 == null || var2 == null || var3 == null || var4 == null) {
         return rC.dW("MISSING_CONTEXT");
      } else if (var7 == null) {
         return rC.dW("NO_BASE");
      } else if (!this.n(var2, var7)) {
         return rC.dW("TARGET_NOT_ABOVE_BASE_PLANE");
      } else if (!this.cQr.k(var1, Material.END_CRYSTAL)) {
         return rC.dW("NO_END_CRYSTAL");
      } else if (!this.cQr.a(var7, var2, var4, var5)) {
         return rC.dW("NO_PLACEMENT_SPACE");
      } else {
         Location var8 = var7.getLocation().add(0.5, 1.0, 0.5);
         double var9 = var1.getEyeLocation().distance(var8);
         if (!(var9 > 4.5) && !(var9 < 0.8)) {
            if (!this.cQr.n(var1.getEyeLocation(), var8)) {
               return rC.dW("LOS_FAIL");
            } else if (!this.cQr.a(var1, var8, var3)) {
               return rC.dW("FOV_FAIL");
            } else if (!this.cQr.a(var1, var2, var7, var4, var5)) {
               return rC.dW("VERTICAL_INVALID");
            } else {
               rF var11 = this.a(var1, var2, var8, var7);
               if (var11.Jh()) {
                  return rC.dW("PLACEMENT_SAFE");
               } else if (!this.a(var2, var7, var11)) {
                  return rC.dW("LOW_VALUE_UNSAFE_CANDIDATE");
               } else {
                  return !this.c(var11)
                     ? rC.dW("NON_SELF_DAMAGE_REJECTION")
                     : rC.a(
                        "TARGET_BASE_PRESSURE_UNSAFE_SELF_RECOVERY:"
                           + var11.Jm()
                           + ":"
                           + var11.Jn()
                           + " enemy="
                           + this.ap(var11.Jr())
                           + " self="
                           + this.ap(var11.Js()),
                        var7
                     );
               }
            }
         } else {
            return rC.dW("OUT_OF_REACH");
         }
      }
   }

   private boolean a(qQ var1, Player var2, Block var3, rF var4) {
      if (var1 == null || var2 == null || var4 == null || !sc.aj(var3)) {
         return false;
      } else if (!this.n(var2, var3)) {
         return false;
      } else {
         return !this.a(var2, var3, var4) ? false : this.a(var4);
      }
   }

   private boolean a(Player var1, Player var2, Block var3, rF var4) {
      if (var1 != null && var2 != null && var3 != null && var4 != null) {
         Location var5 = var3.getLocation().add(0.5, 1.0, 0.5);
         boolean var6 = this.b(var1, var2, var5, var3, var4.Js(), var4.Jr());
         if (this.c(var1, var5, var3) && !var6) {
            return true;
         } else {
            double var7 = this.cQr.h(var1.getLocation(), var5);
            double var9 = Math.abs(var1.getLocation().getY() - var5.getY());
            boolean var11 = var7 < 1.15 && var9 < 2.1;
            if (this.j(var1, var3) && var4.Js() > 0.35) {
               return true;
            } else if (var6 && var4.Jx()) {
               return false;
            } else if (var11 && var4.Js() > 0.65) {
               return true;
            } else {
               boolean var12 = this.cQr.aa(var1, var2) && this.cQr.f(var1, var2, var3);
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

   private boolean a(rF var1) {
      if (var1 == null || var1.Jh() || var1.Jx()) {
         return false;
      } else {
         return !this.dU(var1.Jy()) ? false : var1.Jz() || "LETHAL_BUFFER".equals(var1.JA());
      }
   }

   private boolean dU(String var1) {
      return "EFFECTIVE_HEALTH_BUFFER".equals(var1) || "HIGH_SELF_DAMAGE_RATIO".equals(var1);
   }

   private double b(rF var1) {
      return var1.xn() + var1.Jt() - var1.Js();
   }

   private boolean a(Player var1, Block var2, rF var3) {
      if (var1 != null && var2 != null && var3 != null) {
         double var4 = var1.getLocation().getY() - (var2.getY() + 1.0);
         double var6 = Math.max(4.0, this.cQq.HZ().am(var4));
         return var3.Jr() >= var6 || var3.Jr() >= var1.getHealth();
      } else {
         return false;
      }
   }

   private boolean c(rF var1) {
      return var1 != null && !var1.Jh() ? !var1.Jx() || !var1.Jz() && this.dV(var1.JA()) : false;
   }

   private boolean dV(String var1) {
      return var1 == null
         ? false
         : var1.equals("EFFECTIVE_HEALTH_BUFFER")
            || var1.equals("LETHAL_BUFFER")
            || var1.equals("LOWER_LEVEL_CLOSE_RANGE")
            || var1.equals("HIGH_SELF_DAMAGE_RATIO");
   }

   private boolean d(Player var1, Player var2, qQ var3, sR var4, long var5, Block var7) {
      if (var7 == null || !this.cQr.k(var1, Material.END_CRYSTAL)) {
         return false;
      } else if (this.a(var1, var2, var4, var5, var7)) {
         return false;
      } else if (!this.cQr.a(var7, var2, var4, var5)) {
         return false;
      } else {
         Location var8 = var7.getLocation().add(0.5, 1.0, 0.5);
         if (var1.getEyeLocation().distance(var8) > 4.5) {
            return false;
         } else if (!this.cQr.n(var1.getEyeLocation(), var8)) {
            return false;
         } else if (!this.cQr.a(var1, var2, var7, var4, var5)) {
            return false;
         } else {
            rF var9 = this.a(var1, var2, var8, var7);
            double var10 = this.b(var1, var2, var4, var5, var7) ? 0.05 : 0.5;
            return var9.Jr() < var10 ? false : var9.Jh();
         }
      }
   }

   private boolean e(Player var1, Player var2, qQ var3, sR var4, long var5, Block var7) {
      if (var7 == null) {
         return false;
      } else {
         if (var4.dbB != null) {
            Entity var8 = Bukkit.getEntity(var4.dbB);
            if (var8 instanceof EnderCrystal var9 && Bukkit.isOwnedByCurrentRegion(var8) && var9.isValid() && !var9.isDead()) {
               Block var10 = this.cQr.a(var9.getLocation(), 0, -1, 0);
               if (this.b(var7, var10) && this.a(var1, var2, var3, var4, var9, var5)) {
                  return true;
               }
            } else {
               this.cQr.o(var4);
            }
         }

         Location var11 = var7.getLocation().add(0.5, 1.0, 0.5);

         for (EnderCrystal var13 : this.cQr.c(var11, 1.1)) {
            if (Math.abs(var13.getLocation().getX() - var11.getX()) <= 0.7
               && Math.abs(var13.getLocation().getZ() - var11.getZ()) <= 0.7
               && this.a(var1, var2, var3, var4, var13, var5)) {
               return true;
            }
         }

         return false;
      }
   }

   private boolean a(Player var1, Player var2, qQ var3, sR var4, EnderCrystal var5, long var6) {
      if (var5 != null && var5.isValid() && !var5.isDead()) {
         if (var1.getWorld().equals(var5.getWorld()) && var1.getWorld().equals(var2.getWorld())) {
            Location var8 = var5.getLocation();
            if (var1.getEyeLocation().distance(var8) > 4.5) {
               return false;
            } else if (!this.cQr.n(var1.getEyeLocation(), var8)) {
               return false;
            } else {
               Block var9 = this.cQr.a(var8, 0, -1, 0);
               if (!this.cQr.a(var1, var2, var9, var4, var6)) {
                  return false;
               } else {
                  double var10 = this.cQr.c(var8, var2);
                  double var12 = this.b(var1, var2, var4, var6, var9) ? 0.05 : 0.75;
                  if (var10 < var12) {
                     return false;
                  } else {
                     rF var14 = this.a(var1, var2, var8, var9);
                     return this.a(var1, var2, var9, var14) ? false : var14.Jh();
                  }
               }
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private Block ah(Player var1, Player var2, qQ var3, sR var4, long var5) {
      sc var7 = this.k(var1, var2, var3, var4, var5);
      if (sc.aj(var7.KE())) {
         return var7.KE();
      } else if (var4 == null) {
         Block var14 = var2 == null ? null : this.cQq.HZ().w1(var2);
         return sc.aj(var14) ? var14 : null;
      } else {
         if (this.u(var4, var5) && var4.ddw != null) {
            Block var8 = this.cQr.ak(var4.ddw);
            if (this.af(var8)) {
               return var8;
            }
         }

         EnderCrystal var13 = this.u(var4);
         if (var13 != null) {
            return this.cQr.a(var13.getLocation(), 0, -1, 0);
         } else {
            Block var9 = var2 == null ? null : this.cQq.HZ().w1(var2);
            if (sc.aj(var9)) {
               return var9;
            } else {
               Block var10 = this.cQq.HZ().Iw().ao(var1, var2, var3, var4, var5);
               if (var10 != null) {
                  return var10;
               } else {
                  Block var11 = this.cQq.HZ().Iw().am(var1, var2, var3, var4, var5);
                  if (var11 != null) {
                     return var11;
                  } else {
                     if (var5 < var4.dbH && var4.dbI != null) {
                        Block var12 = this.cQr.ak(var4.dbI);
                        if (this.b(var1, var2, var3, var4, var5, var12)) {
                           return var12;
                        }
                     }

                     return null;
                  }
               }
            }
         }
      }
   }

   private boolean u(sR var1, long var2) {
      if (var1 != null && var1.ddw != null) {
         if (var2 - var1.ddx > 800L) {
            return false;
         } else {
            Material var4 = this.cQr.ak(var1.ddw).getType();
            return var4 == Material.OBSIDIAN || var4 == Material.BEDROCK;
         }
      } else {
         return false;
      }
   }

   private EnderCrystal u(sR var1) {
      if (var1 != null && var1.dbB != null) {
         Entity var2 = Bukkit.getEntity(var1.dbB);
         return var2 instanceof EnderCrystal var3 && Bukkit.isOwnedByCurrentRegion(var2) && var3.isValid() && !var3.isDead() ? var3 : null;
      } else {
         return null;
      }
   }

   private boolean ai(Player var1, Player var2, qQ var3, sR var4, long var5) {
      EnderCrystal var7 = this.u(var4);
      return var7 != null && this.a(var1, var2, var3, var7, var4, var5);
   }

   private boolean f(Player var1, Player var2, qQ var3, sR var4, long var5, Block var7) {
      if (var7 == null) {
         return false;
      } else {
         EnderCrystal var8 = this.u(var4);
         if (var8 != null) {
            Block var9 = this.cQr.a(var8.getLocation(), 0, -1, 0);
            if (this.b(var7, var9) && this.a(var1, var2, var3, var4, var8, var5)) {
               return true;
            }
         }

         Location var12 = var7.getLocation().add(0.5, 1.0, 0.5);

         for (EnderCrystal var11 : this.cQr.c(var12, 1.1)) {
            if (Math.abs(var11.getLocation().getX() - var12.getX()) <= 0.7
               && Math.abs(var11.getLocation().getZ() - var12.getZ()) <= 0.7
               && this.a(var1, var2, var3, var4, var11, var5)) {
               return true;
            }
         }

         return false;
      }
   }

   private boolean aj(Player var1, Player var2, qQ var3, sR var4, long var5) {
      if (this.u(var4, var5) && var4.ddw != null) {
         Block var7 = this.cQr.ak(var4.ddw);
         if (this.cQr.Iq().e(var4, var7, var5)) {
            if (this.cQr.Iq().c(var2, var4, var7, var5)) {
               return true;
            } else {
               Location var8 = var7.getLocation().add(0.5, 1.0, 0.5);
               rF var9 = this.a(var1, var2, var8, var7);
               return this.cQr.a(var7, var2, var4, var5) && this.cQr.a(var1, var2, var7, var4, var5) && var9.Jh();
            }
         } else {
            return this.b(var1, var2, var3, var4, var5, var7);
         }
      } else {
         return false;
      }
   }

   private rA a(Player var1, Player var2, Location var3, Block var4, double var5, double var7) {
      if (var1 != null && var3 != null && var4 != null) {
         double var9 = var1.getHealth() + Math.max(0.0, var1.getAbsorptionAmount());
         double var11 = Math.max(0.0, var9 - 0.01);
         if (var5 >= var11) {
            return new rA(false, "LETHAL_SELF_DAMAGE", var11);
         } else {
            return this.c(var1, var3, var4) && !this.b(var1, var2, var3, var4, var5, var7)
               ? new rA(false, "CRYSTAL_TOO_CLOSE_TO_BOT_BODY", var11)
               : new rA(true, "SAFE_FOR_BOT", var11);
         }
      } else {
         return new rA(false, "MISSING_CONTEXT", 0.0);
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
               double var13 = this.cQr.h(var9, var3);
               if (var13 < 0.85 || var13 > 1.35) {
                  return false;
               } else if (this.cQr.h(var10, var3) > 2.35) {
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
            double var5 = this.cQr.h(var4, var2);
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
            double var4 = var2.getX() + 0.5;
            double var6 = var2.getZ() + 0.5;
            double var8 = var4 - var3.getX();
            double var10 = var6 - var3.getZ();
            if (var8 * var8 + var10 * var10 > 0.81) {
               return false;
            } else {
               int var12 = var2.getY();
               int var13 = (int)Math.floor(var3.getY());
               return var12 >= var13 - 1 && var12 <= var13 + 1;
            }
         }
      } else {
         return true;
      }
   }

   private boolean c(sR var1, Player var2, long var3) {
      return var1 != null && var2 != null && var1.daL != null && var1.daL.equals(var2.getUniqueId()) && var3 <= var1.daK;
   }

   private boolean i(Player var1, Player var2, Block var3) {
      if (var1 != null && var2 != null && var3 != null) {
         return Math.floor(var2.getLocation().getY()) <= var3.getY() ? false : Math.abs(var1.getLocation().getY() - (var3.getY() + 1.0)) <= 0.75;
      } else {
         return false;
      }
   }

   private boolean af(Block var1) {
      return var1 != null && (var1.getType() == Material.OBSIDIAN || var1.getType() == Material.BEDROCK);
   }

   private String ag(Block var1) {
      return var1 == null ? "null" : var1.getX() + "," + var1.getY() + "," + var1.getZ();
   }

   private String ap(double var1) {
      return String.format(Locale.ROOT, "%.2f", var1);
   }

   private boolean n(Player var1, Block var2) {
      return var1 != null && var2 != null ? Math.floor(var1.getLocation().getY()) > var2.getY() : false;
   }

   private boolean b(Block var1, Block var2) {
      return var1 != null && var2 != null
         ? var1.getWorld() != null
            && var1.getWorld().equals(var2.getWorld())
            && var1.getX() == var2.getX()
            && var1.getY() == var2.getY()
            && var1.getZ() == var2.getZ()
         : false;
   }

   private long a(qQ var1, Player var2) {
      boolean var3 = this.y1(var2);
      long var4 = this.a(var1, var3);
      long var6 = this.b(var1, var3);
      return Math.max(260L, Math.max(var4, var6) + 140L);
   }
}
