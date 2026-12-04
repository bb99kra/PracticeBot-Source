package com.sheldera.practicebot.x;

import com.destroystokyo.paper.event.entity.EntityRemoveFromWorldEvent;
import com.sheldera.practicebot.PracticeBotPlugin;
import io.papermc.paper.event.entity.EntityLoadCrossbowEvent;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.bukkit.Bukkit;
import org.bukkit.FluidCollisionMode;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.SoundCategory;
import org.bukkit.Tag;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.AbstractArrow;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.EnderPearl;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.entity.ThrownPotion;
import org.bukkit.entity.AbstractArrow.PickupStatus;
import org.bukkit.entity.minecart.ExplosiveMinecart;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.event.entity.EntityShootBowEvent;
import org.bukkit.event.entity.ExplosionPrimeEvent;
import org.bukkit.event.entity.PotionSplashEvent;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.event.vehicle.VehicleDestroyEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.CrossbowMeta;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.BoundingBox;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.Vector;

final class oE implements Listener {
   private static final long cxL = 50L;
   private static final long cxM = 1610L;
   private static final long cxN = 4200L;
   private static final long cxO = 240L;
   private static final long cxP = 180L;
   private static final long cxQ = 260L;
   private static final long cxR = 850L;
   private static final long cxS = 4000L;
   private static final long cxT = 450L;
   private static final long cxU = 900L;
   private static final long cxV = 2200L;
   private static final long cxW = 650L;
   private static final long cxX = 950L;
   private static final long cxY = 1000L;
   private static final long cxZ = 1100L;
   private static final long cya = 2750L;
   private static final long cyb = 200L;
   private static final double cyc = 3.85;
   private static final double cyd = 6.75;
   private static final double cye = 3.2;
   private static final List<BlockFace> cyf = List.of(BlockFace.EAST, BlockFace.WEST, BlockFace.SOUTH, BlockFace.NORTH);
   private final PracticeBotPlugin cyg;
   private final pR cyh;
   private final tS cyi = new tS();
   private final Map<Integer, oR> cyj = new ConcurrentHashMap<>();
   private final Map<UUID, Integer> cyk = new ConcurrentHashMap<>();
   private final Map<UUID, Integer> cyl = new ConcurrentHashMap<>();
   private final Map<UUID, UUID> cym = new ConcurrentHashMap<>();
   private final Map<UUID, Integer> cyn = new ConcurrentHashMap<>();
   private final Map<UUID, Integer> cyo = new ConcurrentHashMap<>();
   private final Map<Long, oK> cyp = new ConcurrentHashMap<>();
   private final Map<UUID, Long> cyq = new ConcurrentHashMap<>();
   private final Map<UUID, Long> cyr = new ConcurrentHashMap<>();
   private final AtomicLong cys = new AtomicLong(1L);

   oE(PracticeBotPlugin var1, pR var2) {
      this.cyg = Objects.requireNonNull(var1, "plugin");
      this.cyh = Objects.requireNonNull(var2, "worldActions");
      Bukkit.getPluginManager().registerEvents(this, var1);
   }

   private void bf(Player var1) {
      pZ.bw(var1);
   }

   void b(ud var1, Player var2, Player var3, nM var4, long var5) {
      this.bh(var2);
      this.a(var2, var4, var5);
      if (var1 != null && var2 != null && this.cyg.BA() != null && this.cyg.BA().cy(var1.mY())) {
         oR var30 = this.cyj.get(var1.mY());
         if (var30 != null) {
            this.d(var2, var30, var5);
         }

         this.bn(var2);
         var1.NX().cancelNavigation();
         var2.setSprinting(false);
      } else if (!this.a(var1, var2, var3, var4)) {
         if (var1 != null && var2 != null) {
            this.g(var1, var2);
         }
      } else {
         this.ai(var1);
         if (var1.NX().isNavigating()) {
            var1.NX().cancelNavigation();
         }

         oR var7 = this.cyj.computeIfAbsent(var1.mY(), var3x -> {
            this.bf(var2);
            return new oR(var1.mY(), var2);
         });
         var7.skillLevel = var4.uR();
         var7.aggression = var4.uS();
         this.bi(var2);
         var7.cBB = var4.cee ? Math.max(0L, var5 - var4.cef) : Long.MAX_VALUE;
         this.cyk.put(var2.getUniqueId(), var1.mY());
         var7.adaptiveMindGames = var4.vv();
         if (!var3.getUniqueId().equals(var7.cyL)) {
            this.j(var7);
            var7.c(var3.getUniqueId(), var5);
         }

         this.f(var7, var5);
         Location var8 = var3.getLocation();
         Vector var9 = var3.getVelocity();
         var7.cAj.a(var5, var8.getX(), var8.getY(), var8.getZ(), var9.getX(), var9.getY(), var9.getZ(), var3.isOnGround());
         var7.cAm = var5;
         var7.DV();
         this.b(var7, var5);
         this.b(var2, var4, var7, var5);
         boolean var10 = qi.g1(var2);
         var4.cfc = qi.h0(var2);
         if (var10) {
            this.a(var1, var2, var3, var4, var7, var5);
         } else if (var7.eating) {
            this.d(var1, var2, var3, var4, var7, var5);
         } else if (!this.e(var1, var2, var3, var4, var7, var5)) {
            oI var11 = this.b(var2, var3, var7, var5);
            oU var12 = this.a(var7, var2, var3);
            if (var12 != null && var4.vb()) {
               this.d(var2, var7, var5);
               if (var11.Dr()) {
                  this.a(var1, var2, var3, var4, var7, var11, true, var5);
               } else {
                  this.a(var1, var2, var3, var4, var7, var12, var5);
               }
            } else {
               double var13 = switch (var4.uR()) {
                  case 0 -> 14.0;
                  case 1 -> 15.0;
                  case 2 -> 16.0;
                  default -> 18.0;
               };
               double var15 = this.bs(var2);
               double var17 = this.h(var2, var3);
               boolean var19 = oB.a(var4.uR(), var2.getHealth(), var15, var17);
               boolean var20 = var4.uY()
                  && var2.getHealth() <= var13
                  && var15 <= var13 + 3.0
                  && var5 - var7.cBb >= 4200L
                  && this.a(var2, Material.GOLDEN_APPLE, var4.vu(), var7);
               if (var20) {
                  double var21 = h(var2.getLocation(), var3.getLocation());
                  boolean var23 = oB.a(var19, var21, this.g(var3, var2), var5 - var7.cAn <= 450L);
                  if (var23) {
                     this.d(var7);
                     this.e(var7);
                     var7.cBc = var5 + var7.czN.bc(450L);
                     var7.cAp = Math.max(var7.cAp, var5 + 900L);
                     var7.cAq = Math.max(var7.cAq, var5 + 900L);
                     var7.cAt = Math.min(var7.cAt, var5);
                  } else {
                     this.a(var7, var19, var5);
                     this.d(var2, var7, var5);
                     if (var5 < var7.cBc || var5 < var7.cBe) {
                        this.a(var1, var2, var3, var7, 0.2);
                        this.g(var1, var2, var3, var4, var7, var5);
                        return;
                     }

                     boolean var24 = this.a(var2, Material.ENDER_PEARL, var4.vu(), var7);
                     boolean var25 = this.b(var2, var7, var5);
                     if (oB.a(var19, var4.uX(), var24, var25, var21) && this.a(var1, var2, var3, var4, var7, var11, var5)) {
                        return;
                     }

                     this.d(var7);
                     if (this.a(var1, var2, var4, var7, var5, var19)) {
                        this.e(var7);
                        this.d(var1, var2, var3, var4, var7, var5);
                        return;
                     }
                  }
               } else {
                  this.d(var7);
                  this.e(var7);
               }

               if (!this.b(var1, var2, var3, var4, var7, var11, var5)) {
                  this.f(var7);
                  boolean var31 = var7.cBV > 0L && var5 - var7.cBV <= 1200L && !qh.am(var2) && Math.abs(var2.getVelocity().getY()) >= 0.08;
                  if (var31) {
                     this.d(var2, var7, var5);
                     var7.cAs = Math.max(var7.cAs, var5 + 180L);
                     this.g(var1, var2, var3, var4, var7, var5);
                  } else if (var7.cAK) {
                     this.c(var1, var2, var3, var4, var7, var5);
                  } else if (var7.cAl != null) {
                     this.b(var1, var2, var3, var4, var7, var5);
                  } else if (var5 < var7.cAs) {
                     this.h(var1, var2, var3, var4, var7, var5);
                     this.g(var1, var2, var3, var4, var7, var5);
                  } else if (!this.f(var1, var2, var3, var4, var7, var5)) {
                     if (!this.i(var1, var2, var3, var4, var7, var5)) {
                        double var22 = h(var2.getLocation(), var3.getLocation());
                        oN var32 = this.a(var2, var3, var7, null);
                        pb var33 = this.a(var2, var3, var4, var7, var32, var22);
                        pc var26 = oY.b(var33, var7.czO.nextDouble());
                        boolean var27 = var22 <= 4.25 + var7.czN.Ej() && this.b(var2, var3, var7);
                        if (!this.j(var1, var2, var3, var4, var7, var5)) {
                           if (!this.a(var1, var2, var3, var4, var7, var26.EB() == pd.EXECUTE_TECHNIQUE, var5)) {
                              boolean var28 = var26.EE() == pe.CONTINUE && var5 - var7.cAo >= this.l(var4) && (var4.uZ() || var26.EB() == pd.EXECUTE_TECHNIQUE);
                              if (var28) {
                                 this.a(var7, var5);
                              }

                              boolean var29 = var26.EE() == pe.CONTINUE
                                 && var5 >= var7.cAt
                                 && (var28 || var27 || !oB.a(true, this.a(var7), this.b(var7), var7.cAo, var5));
                              if (var29) {
                                 if (this.a(var2, var3, var4, var7, var26.EC(), var5)) {
                                    this.a(var7, var5);
                                    this.b(var1, var2, var3, var4, var7, var5);
                                    return;
                                 }

                                 var7.cAt = var5 + this.a(var7, false);
                                 if (var4.uZ()) {
                                    var7.cAq = Math.max(var7.cAq, var5 + 850L);
                                    if (!this.g(var1, var2, var3, var4, var7, var5)) {
                                       this.b(var1, var2, var3, var7, 0.25 + var4.uS() * 0.009);
                                       var7.czQ.a(var2, this.a(var2, var3, var4, var7, var5, false), var4.uR(), var4.vw(), var5, oD.COMBAT);
                                    }

                                    return;
                                 }
                              }

                              if (var28) {
                                 var7.cAp = var5 + 1100L;
                                 if (var22 <= 3.2 && this.b(var2, var3, var7)) {
                                    this.g(var1, var2, var3, var4, var7, var5);
                                 } else {
                                    this.b(var1, var2, var3, var7, 0.25 + var4.uS() * 0.008);
                                    var7.czQ.a(var2, this.a(var2, var3, var4, var7, var5, false), var4.uR(), var4.vw(), var5, oD.COMBAT);
                                 }
                              } else if (!this.k(var1, var2, var3, var4, var7, var5)) {
                                 if (!this.l(var1, var2, var3, var4, var7, var5)) {
                                    if (this.a(var2, var3, var4, var7, var22, var5)) {
                                       this.a(var2, var4, var7, var5);
                                       if (var7.cAK) {
                                          this.c(var1, var2, var3, var4, var7, var5);
                                          return;
                                       }
                                    }

                                    if (!this.a(var1, var2, var3, var4, var7, var26, var5)) {
                                       this.a(var1, var2, var3, var4, var7, var26.EF(), var5);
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

   private void a(ud var1, Player var2, Player var3, nM var4, oR var5, long var6) {
      this.d(var2, var5, var6);
      var5.cAy = null;
      var5.cAB = null;
      var5.cAR = 0L;
      if (var5.eating && var2.getHealth() >= 10.0) {
         this.e(var2, var5, var6);
      }

      if (var2.getHealth() >= 10.0) {
         this.e(var5);
      }

      if (!var5.eating
         && var2.getHealth() < 10.0
         && var4.uY()
         && var6 >= var5.cBc
         && var6 - var5.cBb >= 4200L
         && this.a(var2, Material.GOLDEN_APPLE, var4.vu(), var5)) {
         this.a(var1, var2, var4, var5, var6, true);
      }

      double var8 = h(var2.getLocation(), var3.getLocation());
      Location var10 = this.a(var2, var3, var4, var5, var6, false);
      if (var10 != null) {
         var5.czQ.a(var2, var10, var4.uR(), var4.vw(), var6, oD.COMBAT);
      }

      boolean var12 = var5.eating;
      qk var11;
      if (var5.eating) {
         this.d(var1, var2, var3, var4, var5, var6);
         var11 = qk.RETREAT;
      } else {
         this.b(var2, var4.vu(), var5);
         this.a(var1, var2, var3, var4, var5, var6, false);
         var11 = var8 <= 3.2 ? qk.STRAFE : qk.APPROACH;
      }

      qi.a(var1, var2, var3.getLocation(), var4, qi.a(var11, var8), var5.czI, var5.czN.Ee(), var12, var6);
   }

   private boolean a(oR var1) {
      return var1.cBr > 0L || var1.cBg != null || var1.cAy != null || var1.cAB != null;
   }

   private long b(oR var1) {
      if (var1.cBr > 0L) {
         return var1.cBr;
      } else if (var1.cBg != null) {
         return var1.cBi;
      } else if (var1.cAy != null) {
         return var1.cAx;
      } else {
         return var1.cAB == null ? 0L : var1.cAA;
      }
   }

   private void a(oR var1, long var2) {
      this.d(this.ac(var1.czM), var1);
      var1.cBg = null;
      var1.cBh = 0L;
      var1.cBi = 0L;
      var1.cBj = 0.0F;
      var1.cBk = 0.0F;
      var1.cBl = 0;
      var1.czQ.reset();
      var1.cAy = null;
      var1.cAx = 0L;
      var1.cAB = null;
      var1.cAA = 0L;
      var1.cAC = Math.max(var1.cAC, var2 + 500L);
   }

   private boolean a(ud var1, Player var2, Player var3, nM var4, oR var5, pc var6, long var7) {
      return switch (var6.EB()) {
         case HEAL -> {
            this.a(var1, var2, var3, var5, 0.22);
            this.g(var1, var2, var3, var4, var5, var7);
            yield true;
         }
         case ESCAPE -> {
            double var9 = h(var2.getLocation(), var3.getLocation());
            if (var4.uX() && var9 < 6.0 && this.b(var2, var5, var7) && this.a(var2, var3, var4, var5, var7)) {
               var5.cAs = var7 + 180L;
            } else {
               this.a(var1, var2, var3, var5, 0.28);
               this.g(var1, var2, var3, var4, var5, var7);
            }

            yield true;
         }
         case DEFEND -> {
            this.a(var1, var2, var3, var5, 0.22);
            this.g(var1, var2, var3, var4, var5, var7);
            yield true;
         }
         default -> false;
      };
   }

   void c(int var1, Player var2) {
      oR var3 = this.cyj.remove(var1);
      if (var3 != null) {
         this.i(var3);
      }

      if (var2 != null) {
         this.bn(var2);
         this.cyk.remove(var2.getUniqueId());
         var2.setSprinting(false);
         this.bh(var2);
      }

      this.cyh.cw(var1);
   }

   void g(ud var1, Player var2) {
      if (var1 != null) {
         oR var3 = this.cyj.remove(var1.mY());
         if (var3 != null) {
            this.i(var3);
         }

         if (var2 != null) {
            this.cyk.remove(var2.getUniqueId());
            this.bn(var2);
            var2.setSprinting(false);
            this.bh(var2);
         }

         var1.NX().cancelNavigation();
         this.cyh.cw(var1.mY());
      }
   }

   void cw(int var1) {
      oR var2 = this.cyj.remove(var1);
      if (var2 != null) {
         this.cyk.remove(var2.czM);
         this.i(var2);
      }

      this.cyh.cw(var1);
   }

   void b(ud var1, Player var2, UUID var3, Location var4, long var5) {
      if (var1 != null && var2 != null && var3 != null && var4 != null) {
         oR var7 = this.cyj.get(var1.mY());
         if (var7 != null && var7.cyL != null && var7.cyL.equals(var3)) {
            var7.cAj = new pL();
            var7.czQ.reset();
            var7.czR.reset();
            var7.cAB = null;
            var7.cAA = 0L;
            var7.cAy = null;
            var7.cAx = 0L;
            var7.czJ = false;
            var7.cBE = 0L;
            var7.cBF = null;
            var7.cBJ = 0L;
            var7.cBL = null;
            var7.DW();
            var7.DV();
            var7.cAt = Math.min(var7.cAt, var5 + 100L);
            var7.cAr = Math.min(var7.cAr, var5 + 100L);
            var1.NX().cancelNavigation();
         }
      }
   }

   void Dh() {
      for (oR var2 : new ArrayList<>(this.cyj.values())) {
         Player var3 = this.ac(var2.czM);
         if (var3 != null) {
            this.bn(var3);
            var3.setSprinting(false);
            this.bh(var3);
         }

         this.i(var2);
      }

      this.cyj.clear();
      this.cyk.clear();
      this.cyl.clear();
      this.cym.clear();
      this.cyo.clear();
      this.cyp.clear();
      this.cyq.clear();
      this.cyr.clear();
      this.cyn.clear();
      this.cyh.Dh();
      HandlerList.unregisterAll(this);
   }

   private pb a(Player var1, Player var2, nM var3, oR var4, oN var5, double var6) {
      boolean var8 = var3.vu();
      pf var9 = new pf(
         this.a(var1, Material.RAIL, var8),
         this.a(var1, Material.TNT_MINECART, var8),
         this.a(var1, Material.OBSIDIAN, var8),
         this.a(var1, Material.ENDER_PEARL, var8),
         this.a(var1, Material.ARROW, var8),
         this.a(var1, var8, var4),
         this.a(var1, Material.CROSSBOW, var8, var4),
         this.a(var1, Material.FLINT_AND_STEEL, var8, var4)
      );
      boolean var10 = var5 != null;
      int var11 = var10 ? var5.czh.getY() - var2.getLocation().getBlockY() : 0;
      pj var12 = new pj(
         var10, var10 && var5.czp, var10 && var5.czq, var10 && var5.czr, var10 && var5.czm != null, var10 && var5.czo, var10 && var5.czn != null, var11
      );
      boolean var13 = this.g(var2, var1);
      boolean var14 = var13 && var6 < 5.4 || System.currentTimeMillis() - var4.cAn < 650L;
      boolean var15 = var2.getVelocity().clone().setY(0.0).lengthSquared() < 0.012 || this.bq(var2);
      pa var16 = new pa(
         var1.getHealth(),
         var1.getAbsorptionAmount(),
         this.h(var1, var2),
         var6,
         this.b(var1, var2, var4),
         var13,
         var14,
         var15,
         false,
         this.br(var1),
         var3.uY() && this.a(var1, Material.GOLDEN_APPLE, var8, var4)
      );
      return new pb(var3.uR(), var3.uS(), var9, var12, var16);
   }

   private boolean a(Player var1, Player var2, nM var3, oR var4, pO var5, long var6) {
      return this.a(var1, var2, var3, var4, var5, var6, false);
   }

   private boolean a(Player var1, Player var2, nM var3, oR var4, pO var5, long var6, boolean var8) {
      EnumMap var9 = new EnumMap<>(pO.class);
      EnumMap var10 = new EnumMap<>(pO.class);
      int var11 = 0;
      double var12 = h(var1.getLocation(), var2.getLocation());

      for (pO var17 : pO.values()) {
         if (this.a(var17, var3)) {
            int var18 = this.b(var17, var3);
            if (var18 > 0) {
               oN var19 = this.a(var1, var2, var4, var17);
               double var20 = var8 && var19 != null ? Math.max(var12, Math.min(9.5, a(var1.getEyeLocation(), var19.czh))) : var12;
               pb var22 = var19 == null ? null : this.a(var1, var2, var3, var4, var19, var20);
               boolean var23 = var22 != null && (oY.a(var17, var22) || var8 && var17 == pO.CHAIN && oY.d(var22));
               if (var19 != null
                  && var22 != null
                  && var23
                  && this.a(var1, var3, var4, var17, var19)
                  && (var3.va() || var19.czi == null && var19.czk == null)
                  && !this.a(var17, var19).isEmpty()) {
                  int var24 = var4.czN.d(var17);
                  int var25 = var17 == var5 ? 32 : 0;

                  int var26 = switch (var17) {
                     case INSTA, BLOCK_CART, CHAIN -> var3.uS() * 8;
                     case PRE_RAIL, LEDGE -> var3.uS() * 4;
                     case PRE_CART, XBOW, PEARL_CART -> 0;
                  };
                  long var27 = var4.czY.getOrDefault(var17, 0L);
                  int var29 = oB.p(var27, var6);
                  int var30 = var17 == var4.cAk ? 78 : 0;
                  byte var39;
                  if (var8) {
                     switch (var17) {
                        case INSTA:
                        case BLOCK_CART:
                           var39 = 82;
                           break;
                        case CHAIN:
                           var39 = 58;
                           break;
                        case PRE_RAIL:
                        case PRE_CART:
                           var39 = 34;
                           break;
                        case LEDGE:
                        case XBOW:
                           var39 = 62;
                           break;
                        case PEARL_CART:
                           var39 = 48;
                           break;
                        default:
                           throw new MatchException(null, null);
                     }
                  } else {
                     var39 = 0;
                  }

                  byte var31 = var39;
                  int var32 = Math.max(1, var18 + var24 + var25 + var26 + var29 + var31 - (var8 ? var30 / 2 : var30));
                  var9.put(var17, var32);
                  var10.put(var17, var19);
                  var11 += var32;
               }
            }
         }
      }

      if (var11 <= 0) {
         return false;
      } else {
         int var33 = var4.czO.nextInt(var11);

         for (Entry var36 : var9.entrySet()) {
            var33 -= var36.getValue();
            if (var33 < 0) {
               boolean var38 = this.a(var1, var2, var3, var4, (pO)var36.getKey(), (oN)var10.get(var36.getKey()), var6);
               if (var38) {
                  this.a(var4, (pO)var36.getKey(), var6);
               }

               return var38;
            }
         }

         pO var35 = (pO)var9.keySet().iterator().next();
         boolean var37 = this.a(var1, var2, var3, var4, var35, (oN)var10.get(var35), var6);
         if (var37) {
            this.a(var4, var35, var6);
         }

         return var37;
      }
   }

   private void a(oR var1, pO var2, long var3) {
      var1.cAk = var2;
      var1.czY.put(var2, var3);
      var1.cAR = 0L;
      var1.cAt = var3 + this.a(var1, true);
   }

   private long a(oR var1, boolean var2) {
      long var3 = (var2 ? 520L : 360L) - var1.skillLevel * 70L - var1.aggression * 55L;
      long var5 = Math.max(80L, 260L - var1.skillLevel * 35L - var1.aggression * 20L);
      return var1.czN.bc(Math.max(120L, var3) + var1.czO.nextLong(var5 + 1L));
   }

   private void b(oR var1, long var2) {
      if (var2 >= var1.czP) {
         if (var1.cAl == null && !var1.cAK && !var1.eating && var1.cBr <= 0L && var1.cBE <= 0L && var1.cBG <= 0L && var1.cBT <= 0L) {
            double var4 = var1.czO.nextDouble();
            if (var4 < 0.48) {
               var1.czI *= -1;
            } else if (var4 < 0.76) {
               var1.czI = var1.czN.Ef();
            }

            var1.czP = var2 + var1.czN.a(650L, 1450L, var1.czO.nextDouble());
         }
      }
   }

   private boolean a(Player var1, Player var2, nM var3, oR var4, pO var5, oN var6, long var7) {
      if (this.a(var5, var3) && this.b(var5, var3) > 0 && this.a(var1, var3, var4, var5, var6) && (var3.va() || var6.czi == null && var6.czk == null)) {
         boolean var9 = var4.czJ;
         List var10 = this.a(var5, var6);
         if (var10.isEmpty()) {
            return false;
         } else {
            pn var11 = pk.ai(var3.uR(), var3.uS());
            po var12 = pk.a(var11, var5, var4.czN.x(var4.czO.nextDouble()), var4.czO.nextDouble(), var4.czO.nextDouble());
            boolean var13 = var4.czO.nextInt(100) < var3.uT();
            boolean var14 = var4.czO.nextInt(100) < var3.uU();

            long var15 = switch (var5) {
               case CHAIN -> 10500L;
               case XBOW -> 7000L;
               case PEARL_CART -> 8000L;
               default -> 5800L;
            };
            var4.cAl = new oS(var5, var6, var10, var12, var13, var14, var9, var7, var7 + var15);
            var4.cAl.cCh = var7 + var12.Fe() * 50L;
            var4.czQ.reset();
            return true;
         }
      } else {
         return false;
      }
   }

   private boolean a(Player var1, nM var2, oR var3, pO var4, oN var5) {
      boolean var6 = var2.vu();
      int var7 = var4 == pO.CHAIN ? 2 : 1;
      int var9 = (var5.czi != null ? 1 : 0) + (var5.czk != null ? 1 : 0) + (var4 == pO.BLOCK_CART && var5.czm != null ? 1 : 0);
      if (var6
         || this.a(var1, Material.TNT_MINECART, false) >= var7 && this.a(var1, Material.RAIL, false) >= var7 && this.a(var1, Material.OBSIDIAN, false) >= var9) {
         if (var4 == pO.PEARL_CART && !this.a(var1, Material.ENDER_PEARL, var6, var3)) {
            return false;
         } else if (var4 == pO.XBOW) {
            return this.a(var1, Material.CROSSBOW, var6, var3)
               && this.a(var1, Material.FLINT_AND_STEEL, var6, var3)
               && (this.bj(var1) >= 0 || this.a(var1, Material.ARROW, var6, var3));
         } else {
            int var10 = var4 == pO.CHAIN ? 2 : 1;
            return this.a(var1, var6, var3) && this.a(var1, Material.ARROW, var6) >= var10;
         }
      } else {
         return false;
      }
   }

   private List<oT> a(pO var1, oN var2) {
      ArrayList var3 = new ArrayList();
      switch (var1) {
         case INSTA:
            if (var2.czi != null) {
               return List.of();
            }

            var3.add(oT.DRAW_BOW);
            var3.add(oT.SHOOT_BOW);
            var3.add(oT.RAIL);
            var3.add(oT.CART);
            break;
         case BLOCK_CART:
            this.a(var3, var2, false);
            var3.add(oT.DRAW_BOW);
            var3.add(oT.SHOOT_BOW);
            var3.add(oT.RAIL);
            var3.add(oT.CART);
            if (var2.czm != null) {
               var3.add(oT.COVER);
            }
            break;
         case CHAIN:
            this.a(var3, var2, false);
            var3.add(oT.RAIL);
            var3.add(oT.CART);
            var3.add(oT.DRAW_BOW);
            var3.add(oT.SHOOT_BOW);
            var3.add(oT.WAIT_CHAIN_IMPACT);
            var3.add(oT.SECONDARY_SUPPORT);
            var3.add(oT.SECONDARY_RAIL);
            var3.add(oT.SECONDARY_CART);
            var3.add(oT.DRAW_BOW);
            var3.add(oT.SHOOT_BOW);
            break;
         case PRE_RAIL:
            this.a(var3, var2, false);
            var3.add(oT.RAIL);
            var3.add(oT.DRAW_BOW);
            var3.add(oT.SHOOT_BOW);
            var3.add(oT.CART);
            break;
         case LEDGE:
            this.a(var3, var2, false);
            var3.add(oT.RAIL);
            var3.add(oT.CART);
            var3.add(oT.DRAW_BOW);
            var3.add(oT.SHOOT_BOW);
            break;
         case PRE_CART:
            this.a(var3, var2, false);
            var3.add(oT.RAIL);
            var3.add(oT.CART);
            var3.add(oT.DRAW_BOW);
            var3.add(oT.SHOOT_BOW);
            break;
         case XBOW:
            var3.add(oT.LOAD_XBOW);
            this.a(var3, var2, false);
            var3.add(oT.RAIL);
            var3.add(oT.CART);
            var3.add(oT.FIRE);
            var3.add(oT.SHOOT_XBOW);
            break;
         case PEARL_CART:
            if (var2.czi != null || var2.czn == null) {
               return List.of();
            }

            var3.add(oT.THROW_PEARL);
            var3.add(oT.WAIT_PEARL);
            var3.add(oT.DRAW_BOW);
            var3.add(oT.SHOOT_BOW);
            var3.add(oT.RAIL);
            var3.add(oT.CART);
      }

      var3.add(oT.EVADE);
      return var3;
   }

   private void a(List<oT> var1, oN var2, boolean var3) {
      if (var3 ? var2.czk != null : var2.czi != null) {
         var1.add(var3 ? oT.SECONDARY_SUPPORT : oT.SUPPORT);
      }
   }

   private void b(ud var1, Player var2, Player var3, nM var4, oR var5, long var6) {
      oS var8 = var5.cAl;
      if (var8 != null) {
         double var9 = h(var2.getLocation(), var3.getLocation());
         boolean var11 = var4.uZ() && !var8.cCt && var9 <= 3.2 && this.b(var2, var3, var5) && (this.g(var3, var2) || var6 - var5.cAn <= 550L);
         if (var11) {
            this.bn(var2);
            this.b(var5, var8, var6);
            var5.cAl = null;
            var5.cAK = false;
            this.c(var5);
            var5.cAq = var6 + 1000L + var4.uS() * 250L;
            this.g(var1, var2, var3, var4, var5, var6);
         } else if (var6 > var8.cCf || !this.a(var2, var3, var4, var5, var8)) {
            this.a(var1, var2, var3, var5, var6, var8.cCr);
         } else if (var6 < var8.cCh) {
            this.a(var1, var2, var3, var8, var5, var6);
         } else if (var8.index >= var8.cBZ.size()) {
            this.c(var5, var6);
         } else {
            oT var12 = var8.cBZ.get(var8.index);
            pp var13 = this.a(var12);
            if (!var8.cCa.b(var13)) {
               if (var12 == oT.CART || var12 == oT.SECONDARY_CART) {
                  var2.swingMainHand();
               }

               this.a(var1, var2, var3, var5, var6, var8.cCr);
            } else {
               boolean var14 = switch (var12) {
                  case SUPPORT -> this.a(var1, var2, var3, var4, var5, var8, var8.cBY.czi, oM.SUPPORT, var6);
                  case SECONDARY_SUPPORT -> var8.cBY.czk == null || this.a(var1, var2, var3, var4, var5, var8, var8.cBY.czk, oM.SUPPORT, var6);
                  case RAIL -> this.a(var1, var2, var3, var4, var5, var8, var8.cBY.czh, oM.RAIL, var6);
                  case SECONDARY_RAIL -> this.a(var1, var2, var3, var4, var5, var8, var8.cBY.czj, oM.RAIL, var6);
                  case CART -> this.a(var1, var2, var3, var4, var5, var8, var8.cBY.czh, oM.CART, var6);
                  case SECONDARY_CART -> this.a(var1, var2, var3, var4, var5, var8, var8.cBY.czj, oM.CART, var6);
                  case FIRE -> this.a(var1, var2, var3, var4, var5, var8, this.b(var2, var8), oM.FIRE, var6);
                  case COVER -> this.a(var1, var2, var3, var4, var5, var8, var8.cBY.czm, oM.SUPPORT, var6);
                  case LOAD_XBOW -> this.b(var1, var2, var3, var4, var5, var8, var6);
                  case DRAW_BOW -> this.a(var1, var2, var3, var4, var5, var8, var6);
                  case SHOOT_BOW -> this.a(var1, var2, var3, var4, var5, var8, false, var6);
                  case SHOOT_XBOW -> this.a(var1, var2, var3, var4, var5, var8, true, var6);
                  case THROW_PEARL -> this.c(var1, var2, var3, var4, var5, var8, var6);
                  case WAIT_PEARL -> this.d(var1, var2, var3, var4, var5, var8, var6);
                  case WAIT_CHAIN_IMPACT -> this.e(var1, var2, var3, var4, var5, var8, var6);
                  case EVADE -> this.a(var1, var2, var3, var5, var8, var6);
               };
               if (var5.cAl == var8) {
                  if (var14) {
                     var8.index++;
                     var8.cCi = 0L;
                     var8.cCL = null;
                     var8.cCh = var6 + this.a(var8, var12);
                     if (var8.index >= var8.cBZ.size()) {
                        this.c(var5, var6);
                     } else if (var8.cCh <= var6) {
                        this.b(var1, var2, var3, var4, var5, var6);
                     }
                  }
               }
            }
         }
      }
   }

   private boolean a(ud var1, Player var2, Player var3, nM var4, oR var5, oS var6, Block var7, oM var8, long var9) {
      if (var7 != null && this.k(var7)) {
         if (var6.cCi == 0L) {
            var6.cCi = var9;
         }
         Material var11 = switch (var8) {
            case SUPPORT -> Material.OBSIDIAN;
            case RAIL -> Material.RAIL;
            case CART -> Material.TNT_MINECART;
            case FIRE -> Material.FLINT_AND_STEEL;
         };

         int var12 = switch (var8) {
            case SUPPORT -> 5;
            case RAIL -> 4;
            case CART -> var6.cBZ.get(var6.index) == oT.SECONDARY_CART ? 8 : 3;
            case FIRE -> 6;
         };
         if (!this.a(var2, var11, var12, var4.vu(), var5)) {
            this.a(var1, var2, var3, var5, var9, var6.cCr);
            return false;
         } else if (!(a(var2.getEyeLocation(), var7) > 4.35)) {
            var1.NX().cancelNavigation();

            pT var13 = switch (var8) {
               case SUPPORT -> this.cyh.a(var5.czL, var2, var7, Material.OBSIDIAN);
               case RAIL -> this.cyh.a(var5.czL, var2, var7);
               case CART -> this.cyh.c(var5.czL, var2, var7);
               case FIRE -> this.cyh.b(var5.czL, var2, var7);
            };
            if (var13 != null) {
               var6.cCL = var13;
               double var19 = var5.czQ.a(var2, var13.Ge(), var4.uR(), var4.vw(), var9, oD.PLACEMENT);
               if (var19 <= 2.35) {
                  var5.czQ.a(var2, var13.Ge(), 2.5);
               }

               if (!this.cyh.a(var2, var13)) {
                  if (var9 - var6.cCi > 1200L) {
                     this.a(var1, var2, var3, var5, var9, var6.cCr);
                  }

                  return false;
               } else if (!var6.cCb && !var6.cCq) {
                  var6.cCq = true;
                  var2.swingMainHand();
                  this.a(var1, var2, var3, var5, var9, var6.cCr);
                  return false;
               } else {
                  boolean var16 = var4.vu();
                  boolean var17;
                  switch (var8) {
                     case SUPPORT:
                        var17 = this.cyh.a(var5.czL, var2, var13, var16, 240L);
                        break;
                     case RAIL:
                        var17 = this.cyh.b(var5.czL, var2, var13, var16, 180L);
                        break;
                     case CART:
                        ExplosiveMinecart var18 = this.cyh.d(var5.czL, var2, var13, var16, 260L);
                        var17 = var18 != null;
                        if (var18 != null) {
                           var6.cCr = true;
                           var6.cCg.add(var18.getUniqueId());
                           var5.czU.add(var18.getUniqueId());
                           this.cyo.put(var18.getUniqueId(), var5.czL);
                           this.a(var5, var6, var3, var18, var7, var9);
                           if (var6.cBX == pO.CHAIN && var6.DX() == oT.CART && var6.cCA == null) {
                              var6.cCA = var18.getUniqueId();
                           }
                        }
                        break;
                     case FIRE:
                        var17 = this.cyh.c(var5.czL, var2, var13, var16, 90L);
                        break;
                     default:
                        var17 = false;
                  }

                  if (!var17) {
                     if (var9 - var6.cCi > 1350L) {
                        this.a(var1, var2, var3, var5, var9, var6.cCr);
                     }

                     return false;
                  } else {
                     if (var16) {
                        this.a(var2, var11, var12, var5);
                     }

                     if (var6.cBX == pO.CHAIN && (var6.DX() == oT.SECONDARY_SUPPORT || var6.DX() == oT.SECONDARY_RAIL || var6.DX() == oT.SECONDARY_CART)) {
                        var6.cCF = true;
                     }

                     var6.cCt = true;
                     var5.cAo = var9;
                     return true;
                  }
               }
            } else if (this.a(var7, var8, var5)) {
               return true;
            } else {
               var5.czQ.a(var2, this.a(var2, var3, var4, var5, var9, false), var4.uR(), var4.vw(), var9, oD.COMBAT);
               long var14 = var6.cCd ? 300L : 900L;
               if (var9 - var6.cCi > var14) {
                  this.a(var1, var2, var3, var5, var9, var6.cCr);
               } else if (!var6.cCd) {
                  this.a(var2, var7.getLocation().add(0.5, 0.4, 0.5), var5);
               } else {
                  var2.setSprinting(false);
               }

               return false;
            }
         } else if (var6.cCd) {
            this.a(var1, var2, var3, var5, var9, var6.cCr);
            return false;
         } else {
            this.a(var1, var2, var7.getLocation().add(0.5, 0.0, 0.5), var5);
            if (var9 - var6.cCi > 1650L) {
               this.a(var1, var2, var3, var5, var9, var6.cCr);
            }

            return false;
         }
      } else {
         this.a(var1, var2, var3, var5, var9, var6.cCr);
         return false;
      }
   }

   private boolean a(ud var1, Player var2, Player var3, nM var4, oR var5, oS var6, long var7) {
      if (!this.a(var2, Material.BOW, 1, var4.vu(), var5)) {
         this.a(var1, var2, var3, var5, var7, var6.cCr);
         return false;
      } else {
         Location var9 = this.c(var6, var2);
         if (var9 == null) {
            this.a(var1, var2, var3, var5, var7, var6.cCr);
            return false;
         } else {
            if (var6.cCj == 0L) {
               var6.cCj = var7;
               var6.cCk = px.a(var6.cBX, var2.getEyeLocation().distance(var9), var4.uR(), var5.czN.Ee());
               var6.cCl = var7 + 50L;
               var6.cCm = var6.cCl;
               var6.cCn = 0L;
               var6.cCp = false;
               var6.cCo = 0;
            }

            float var10 = px.bg(var6.cCk);
            Location var11 = this.a(var2, var9, var10);
            if (var11 == null) {
               this.a(var1, var2, var3, var5, var7, var6.cCr);
               return false;
            } else {
               if (!var6.cCd) {
                  this.a(var1, var2, var3, var5, 0.055);
               } else {
                  var2.setSprinting(false);
               }

               var5.czQ.a(var2, var11, var4.uR(), var4.vw(), var7, oD.PROJECTILE);
               if (!this.a(var2, var6, Material.BOW, var7)) {
                  this.a(var1, var2, var3, var5, var7, var6.cCr);
                  return false;
               } else if (!this.f(var2, Material.BOW)) {
                  return false;
               } else {
                  int var12 = Math.max(2, (int)Math.ceil(var6.cCk / 50.0));
                  return this.bm(var2) >= var12 && var5.czQ.a(var2, var11, 3.15);
               }
            }
         }
      }
   }

   private boolean a(ud var1, Player var2, Player var3, nM var4, oR var5, oS var6, boolean var7, long var8) {
      Material var10 = var7 ? Material.CROSSBOW : Material.BOW;
      int var11 = var7 ? 2 : 1;
      if (!this.a(var2, var10, var11, var4.vu(), var5)) {
         this.a(var1, var2, var3, var5, var8, var6.cCr);
         return false;
      } else if (var7 && this.bj(var2) < 0) {
         this.a(var1, var2, var3, var5, var8, var6.cCr);
         return false;
      } else {
         Location var12 = this.c(var6, var2);
         if (var12 == null) {
            this.a(var1, var2, var3, var5, var8, var6.cCr);
            return false;
         } else if (this.a(var2, var3, var12)) {
            this.a(var1, var2, var3, var5, var8, var6.cCr);
            return false;
         } else {
            Location var13 = var7 ? var12 : this.a(var2, var12, this.a(var6, var8));
            if (var13 == null) {
               this.a(var1, var2, var3, var5, var8, var6.cCr);
               return false;
            } else {
               double var14 = var5.czQ.a(var2, var13, var4.uR(), var4.vw(), var8, oD.PROJECTILE);
               if (!(var14 > 3.1) && var5.czQ.a(var2, var13, 3.4)) {
                  this.bn(var2);
                  boolean var16 = this.a(var2, var4, var5, var6, var7, var6.cCc, var12, var8);
                  if (!var16) {
                     this.a(var1, var2, var3, var5, var8, var6.cCr);
                     return false;
                  } else {
                     if (!var7) {
                        this.a(var6);
                     }

                     var6.cCs = true;
                     var6.cCt = true;
                     if (!var6.cCc) {
                        this.a(var1, var2, var3, var5, var8, var6.cCr);
                        return false;
                     } else {
                        return true;
                     }
                  }
               } else {
                  if (var6.cCi == 0L) {
                     var6.cCi = var8;
                  } else if (var8 - var6.cCi > (var7 ? 850L : 200L)) {
                     this.a(var1, var2, var3, var5, var8, var6.cCr);
                  }

                  return false;
               }
            }
         }
      }
   }

   private boolean b(ud var1, Player var2, Player var3, nM var4, oR var5, oS var6, long var7) {
      if (this.bj(var2) >= 0) {
         var5.cAK = false;
         this.c(var5);
         return true;
      } else {
         if (!var5.cAK) {
            this.a(var2, var4, var5, var7);
         }

         this.c(var1, var2, var3, var4, var5, var7);
         return var5.cAl != var6 ? false : !var5.cAK && this.bj(var2) >= 0;
      }
   }

   private void a(Player var1, nM var2, oR var3, long var4) {
      if (this.bj(var1) < 0 && var4 >= var3.cAP && this.a(var1, Material.CROSSBOW, 2, var2.vu(), var3) && this.a(var1, Material.ARROW, var2.vu(), var3)) {
         var3.cAK = true;
         var3.cAR = 0L;
         var3.cAL = var4;
         var3.cAM = var4 + 50L;
         var3.cAN = var3.cAM;
         var3.cAO = 0L;
         var3.cAS = 0;
         var3.cAT = false;
      }
   }

   private void c(ud var1, Player var2, Player var3, nM var4, oR var5, long var6) {
      if (var5.cAK) {
         if (!this.a(var2, Material.CROSSBOW, 2, var4.vu(), var5)) {
            this.a(var2, var5, var6);
         } else {
            Location var8 = this.a(var2, var3, var4, var5, var6, false);
            var5.czQ.a(var2, var8, var4.uR(), var4.vw(), var6, oD.COMBAT);
            if (var5.cAl != null && var5.cAl.cCd) {
               var2.setSprinting(false);
            } else {
               this.a(var1, var2, var3, var5, 0.055);
            }

            double var9 = h(var2.getLocation(), var3.getLocation());
            if (var9 < 2.65 && this.g(var3, var2)) {
               this.a(var2, var5, var6);
               this.g(var1, var2, var3, var4, var5, var6);
            } else {
               long var11 = var6 - var5.cAL;
               if (this.h(var2, var5, var6) && var11 <= 3200L) {
                  int var13 = this.u(var2.getInventory().getItemInMainHand());
                  if (this.f(var2, Material.CROSSBOW) && this.bm(var2) >= var13) {
                     if (!this.a(var2, var4, var5)) {
                        this.a(var2, var5, var6);
                     } else {
                        var5.cAK = false;
                        var5.cAL = 0L;
                        this.c(var5);
                        var5.cAP = var6 + var5.czN.bc(350L);
                     }
                  }
               } else {
                  this.a(var2, var5, var6);
               }
            }
         }
      }
   }

   private boolean a(Player var1, nM var2, oR var3) {
      int var4 = this.c(var1, Material.CROSSBOW);
      if (var4 < 0) {
         return false;
      } else {
         ItemStack var5 = var1.getInventory().getItem(var4);
         if (var5 != null && var5.getItemMeta() instanceof CrossbowMeta) {
            EntityLoadCrossbowEvent var6 = new EntityLoadCrossbowEvent(var1, var5, EquipmentSlot.HAND);
            Bukkit.getPluginManager().callEvent(var6);
            if (var6.isCancelled()) {
               return false;
            } else {
               this.bn(var1);
               if (!var2.vu() && var6.shouldConsumeItem() && !this.a(var1, Material.ARROW)) {
                  return false;
               } else {
                  ItemStack var7 = var1.getInventory().getItem(var4);
                  if (var7 != null && var7.getItemMeta() instanceof CrossbowMeta var8) {
                     var8.setChargedProjectiles(List.of(new ItemStack(Material.ARROW)));
                     var7.setItemMeta(var8);
                     var1.getInventory().setItem(var4, var7);
                     var1.getWorld().playSound(var1.getLocation(), Sound.ITEM_CROSSBOW_LOADING_END, 0.7F, 1.0F);
                     if (var2.vu()) {
                        this.a(var1, Material.ARROW, var3);
                     }

                     return true;
                  } else {
                     return false;
                  }
               }
            }
         } else {
            return false;
         }
      }
   }

   private void a(Player var1, oR var2, long var3) {
      this.bn(var1);
      var2.cAK = false;
      var2.cAL = 0L;
      this.c(var2);
      var2.cAP = var3 + var2.czN.bc(650L);
      var2.cAR = 0L;
      if (var2.cAl != null && var2.cAl.DX() == oT.LOAD_XBOW) {
         this.b(var2, var2.cAl, var3);
         var2.cAl = null;
         var2.cAs = var3 + 250L;
      }
   }

   private void c(oR var1) {
      var1.cAM = 0L;
      var1.cAN = 0L;
      var1.cAO = 0L;
      var1.cAS = 0;
      var1.cAT = false;
   }

   private boolean c(ud var1, Player var2, Player var3, nM var4, oR var5, oS var6, long var7) {
      Location var9 = var6.cBY.czn;
      if (!this.b(var2, var5, var7)) {
         return false;
      } else if (var9 != null && this.ae(var9) && this.a(var2, Material.ENDER_PEARL, 7, var4.vu(), var5)) {
         Location var10 = var9.clone().add(0.0, 0.55, 0.0);
         Vector var11 = this.f(var2.getEyeLocation(), var10);
         if (var11 != null && this.a(var2.getEyeLocation(), var11, var10)) {
            Location var12 = var2.getEyeLocation().add(var11.clone().multiply(4.0));
            var5.czQ.a(var2, var12, var4.uR(), var4.vw(), var7, oD.PROJECTILE);
            if (!var5.czQ.a(var2, var12, 3.25)) {
               return false;
            } else {
               EnderPearl var13 = var2.launchProjectile(EnderPearl.class, var11);
               if (var13 == null || !var13.isValid()) {
                  return false;
               } else if (!var4.vu() && !this.a(var2, Material.ENDER_PEARL)) {
                  var13.remove();
                  return false;
               } else {
                  var2.swingMainHand();
                  var6.cCt = true;
                  var6.cCx = var13.getUniqueId();
                  var6.cCy = var7;
                  var6.cCz = var2.getLocation().clone();
                  this.cyl.put(var13.getUniqueId(), var5.czL);
                  var5.czT.add(var13.getUniqueId());
                  this.c(var2, var5, var7);
                  if (!this.a(var2, Material.BOW, 1, var4.vu(), var5)) {
                     return true;
                  } else {
                     var6.cCj = var7;
                     var6.cCp = this.bl(var2);
                     return true;
                  }
               }
            }
         } else {
            return false;
         }
      } else {
         this.a(var1, var2, var3, var5, var7, var6.cCr);
         return false;
      }
   }

   private boolean a(ud var1, Player var2, Player var3, nM var4, oR var5, oI var6, long var7) {
      this.ai(var1);
      var1.NX().cancelNavigation();
      if (var5.cBG == 0L) {
         var5.cBG = var7;
         var5.cBH = var7;
         var5.czQ.reset();
      }

      if (var5.cBI == null && var7 >= var5.cBH) {
         var5.cBI = var6.Dr() ? this.d(var2, var3) : this.a(var2, var3, var5);
         var5.cBH = var7 + 180L;
      }

      if (var5.cBI != null && this.a(var2, var5.cBI, var4, var5, var7)) {
         this.d(var5);
         var5.cAs = var7 + 250L;
         return true;
      } else if (var7 - var5.cBG <= 1100L) {
         if (var6.Dr()) {
            this.a(var1, var2, var5);
         } else {
            this.a(var1, var2, var3, var5, 0.13);
         }

         return true;
      } else {
         this.d(var5);
         return false;
      }
   }

   private void d(oR var1) {
      if (var1.cBG != 0L || var1.cBI != null) {
         var1.cBG = 0L;
         var1.cBH = 0L;
         var1.cBI = null;
         var1.czQ.reset();
      }
   }

   private boolean a(Player var1, Player var2, nM var3, oR var4, long var5) {
      Location var7 = this.a(var1, var2, var4);
      return this.a(var1, var7, var3, var4, var5);
   }

   private boolean a(Player var1, Location var2, nM var3, oR var4, long var5) {
      if (this.b(var1, var4, var5) && var2 != null && this.ae(var2) && this.a(var1, Material.ENDER_PEARL, 7, var3.vu(), var4)) {
         Location var7 = var2.clone().add(0.0, 0.55, 0.0);
         Vector var8 = this.f(var1.getEyeLocation(), var7);
         if (var8 != null && this.a(var1.getEyeLocation(), var8, var7)) {
            Location var9 = var1.getEyeLocation().add(var8.clone().multiply(4.0));
            var4.czQ.a(var1, var9, var3.uR(), var3.vw(), var5, oD.PROJECTILE);
            if (!var4.czQ.a(var1, var9, 3.35)) {
               return false;
            } else {
               EnderPearl var10 = var1.launchProjectile(EnderPearl.class, var8);
               if (var10 != null && var10.isValid()) {
                  if (!var3.vu() && !this.a(var1, Material.ENDER_PEARL)) {
                     var10.remove();
                     return false;
                  } else {
                     var1.swingMainHand();
                     this.cyl.put(var10.getUniqueId(), var4.czL);
                     var4.czT.add(var10.getUniqueId());
                     this.c(var1, var4, var5);
                     if (var3.vu()) {
                        this.a(var1, Material.ENDER_PEARL, var4);
                     }

                     return true;
                  }
               } else {
                  if (var10 != null) {
                     var10.remove();
                  }

                  return false;
               }
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean b(Player var1, oR var2, long var3) {
      return var3 - var2.cAI >= 1000L && var1.getCooldown(Material.ENDER_PEARL) <= 0;
   }

   private void c(Player var1, oR var2, long var3) {
      var2.cAI = var3;
      var1.setCooldown(Material.ENDER_PEARL, 20);
   }

   private Vector f(Location var1, Location var2) {
      Vector var3 = var2.toVector().subtract(var1.toVector());
      double var4 = Math.hypot(var3.getX(), var3.getZ());
      if (var4 < 0.05) {
         return null;
      } else {
         double var6 = 1.5;
         double var8 = 0.03;
         double var10 = var6 * var6;
         double var12 = var10 * var10 - var8 * (var8 * var4 * var4 + 2.0 * var3.getY() * var10);
         if (var12 < 0.0) {
            return null;
         } else {
            double var14 = (var10 - Math.sqrt(var12)) / (var8 * var4);
            double var16 = var6 / Math.sqrt(1.0 + var14 * var14);
            double var18 = var16 / var4;
            return new Vector(var3.getX() * var18, var14 * var16, var3.getZ() * var18);
         }
      }
   }

   private boolean a(Location var1, Vector var2, Location var3) {
      double var4 = h(var1, var3);
      double var6 = 0.0;

      for (double var8 = 0.25; var8 <= 30.0; var8 += 0.25) {
         Location var10 = var1.clone().add(var2.getX() * var8, var2.getY() * var8 - 0.015 * var8 * var8, var2.getZ() * var8);
         var6 = h(var1, var10);
         if (var6 >= var4 - 0.35) {
            return true;
         }

         Block var11 = var10.getBlock();
         if (!var11.isPassable() || !this.k(var11)) {
            return false;
         }
      }

      return var6 >= var4 - 0.35;
   }

   private boolean d(ud var1, Player var2, Player var3, nM var4, oR var5, oS var6, long var7) {
      Location var9 = this.c(var6, var2);
      if (var9 != null) {
         var5.czQ.a(var2, var9, var4.uR(), var4.vw(), var7, oD.PROJECTILE);
      }

      Entity var10 = var6.cCx == null ? null : var2.getWorld().getEntity(var6.cCx);
      boolean var11 = var10 == null || !var10.isValid() || var10.isDead();
      boolean var12 = var2.getLocation().distanceSquared(var6.cBY.czn) < 4.0 || var6.cCz != null && var2.getLocation().distanceSquared(var6.cCz) > 9.0;
      boolean var13 = var11 && var12;
      if (var11 && !var12) {
         this.a(var1, var2, var3, var5, var7, var6.cCr);
         return false;
      } else if (!var13) {
         return false;
      } else {
         if (var6.cCj == 0L) {
            if (!this.a(var2, Material.BOW, 1, var4.vu(), var5)) {
               this.a(var1, var2, var3, var5, var7, false);
               return false;
            }

            var6.cCj = var7;
            var6.cCp = this.bl(var2);
         }

         return var7 - var6.cCj >= 720L;
      }
   }

   private boolean e(ud var1, Player var2, Player var3, nM var4, oR var5, oS var6, long var7) {
      if (var6.cCi == 0L) {
         var6.cCi = var7;
      }

      Location var9 = var6.cCH != null ? var6.cCH : var6.cBY.czh.getLocation().add(0.5, 0.2, 0.5);
      if (var6.cCd) {
         var2.setSprinting(false);
      } else {
         this.a(var1, var2, var9, var5, 0.31);
      }

      var5.czQ.a(var2, this.a(var2, var3, var4, var5, var7, false), var4.uR(), var4.vw(), var7, oD.COMBAT);
      this.a(var5, var6, var7);
      if (!var6.cCC) {
         if (var7 - var6.cCi > 1800L) {
            this.a(var1, var2, var3, var5, var7, var6.cCr);
         }

         return false;
      } else if (var6.cCD && var7 - var6.cCG >= 50L) {
         if (!this.b(var2, var4, var5)) {
            this.a(var1, var2, var3, var5, var7, var6.cCr);
            return false;
         } else {
            oH var10 = this.a(var3, var6);
            if (var10 == null && var6.cCd && this.bq(var3)) {
               var10 = this.a(var2, var3, var6, var5);
            }

            boolean var11 = var4.va() && (var4.vu() || this.a(var2, Material.OBSIDIAN, false) > 0);
            oN var12 = var10 == null ? null : this.a(var2, var3, var5, var6, var10, var11);
            if (var12 == null) {
               if (var7 - var6.cCG > 900L) {
                  this.a(var1, var2, var3, var5, var7, var6.cCr);
               }

               return false;
            } else {
               var6.cBY = var12;
               var6.cCE = true;
               var6.cCF = false;
               var6.cCs = false;
               var6.cCw = null;
               var6.cCj = 0L;
               var6.cCl = 0L;
               var6.cCm = 0L;
               var6.cCn = 0L;
               var6.cCo = 0;
               var6.cCp = false;
               var6.cCL = null;
               var5.czQ.reset();
               return true;
            }
         }
      } else {
         if (var7 - var6.cCG > 900L) {
            this.a(var1, var2, var3, var5, var7, var6.cCr);
         }

         return false;
      }
   }

   private oH a(Player var1, Player var2, oS var3, oR var4) {
      if (var3.cCH == null) {
         return null;
      } else {
         Vector var5 = var2.getLocation().toVector().subtract(var3.cCH.toVector());
         Vector var6 = var2.getLocation().toVector().subtract(var1.getLocation().toVector());
         return a(var5, var6, var4.czI);
      }
   }

   private void a(oR var1, oS var2, long var3) {
      if (var2.cCB && !var2.cCC && var2.cCA != null) {
         Entity var5 = Bukkit.getEntity(var2.cCA);
         if (var5 == null || Bukkit.isOwnedByCurrentRegion(var5)) {
            if (var5 == null || !var5.isValid() || var5.isDead()) {
               var2.cCC = true;
               var2.cCG = var3;
               this.cyo.remove(var2.cCA);
               var1.czU.remove(var2.cCA);
               var2.cCg.remove(var2.cCA);
               var2.cCr = !var2.cCg.isEmpty();
               this.cyh.ag(var2.cCA);
            }
         }
      }
   }

   private boolean b(Player var1, nM var2, oR var3) {
      boolean var4 = var2.vu();
      return this.a(var1, Material.RAIL, var4) >= 1
         && this.a(var1, Material.TNT_MINECART, var4) >= 1
         && this.a(var1, Material.ARROW, var4) >= 1
         && this.a(var1, var4, var3);
   }

   private oH a(Player var1, oS var2) {
      if (var2.cCI != null && var2.cCH != null) {
         Vector var3 = var2.cCI.toVector().subtract(var2.cCH.toVector());
         Vector var4 = var1.getLocation().toVector().subtract(var2.cCI.toVector());
         Vector var5 = var1.getVelocity().clone();
         if (var2.cCJ != null && var2.cCJ.lengthSquared() > var5.lengthSquared()) {
            var5 = var5.multiply(0.65).add(var2.cCJ.clone().multiply(0.35));
         }

         return a(var3, var4, var5);
      } else {
         return null;
      }
   }

   static oH a(Vector var0, Vector var1, Vector var2) {
      if (l(var0) && l(var1) && l(var2)) {
         Vector var3 = var0.clone().setY(0.0);
         Vector var4 = var1.clone().setY(0.0);
         Vector var5 = var2.clone().setY(0.0);
         if (var3.lengthSquared() < 0.01) {
            return null;
         } else {
            double var6 = var4.length();
            double var8 = var5.length();
            if (var6 < 0.15) {
               return null;
            } else {
               Vector var10 = new Vector();
               if (var6 >= 0.15) {
                  var10.add(var4.multiply(0.72));
               }

               if (var8 >= 0.08) {
                  var10.add(var5.multiply(1.65));
               }

               if (var10.lengthSquared() < 0.01) {
                  return null;
               } else {
                  var3.normalize();
                  Vector var11 = var10.normalize();
                  if (var11.dot(var3) < 0.3) {
                     return null;
                  } else {
                     double var12 = d(0.75 + var6 * 0.7 + var8 * 2.4, 0.8, 2.25);
                     return new oH(var11, var12);
                  }
               }
            }
         }
      } else {
         return null;
      }
   }

   static oH a(Vector var0, Vector var1, int var2) {
      if (l(var0) && l(var1)) {
         Vector var3 = var0.clone().setY(0.0);
         if (var3.lengthSquared() < 0.01) {
            var3 = var1.clone().setY(0.0);
         }

         if (var3.lengthSquared() < 0.01) {
            return null;
         } else {
            var3.normalize();
            int var4 = var2 < 0 ? -1 : 1;
            Vector var5 = new Vector(-var3.getZ(), 0.0, var3.getX()).multiply(var4 * 0.34);
            var3.add(var5).normalize();
            return new oH(var3, 0.85);
         }
      } else {
         return null;
      }
   }

   private static boolean l(Vector var0) {
      return var0 != null && Double.isFinite(var0.getX()) && Double.isFinite(var0.getZ());
   }

   static boolean a(UUID var0, UUID var1, boolean var2) {
      return !var2 && var0 != null && var0.equals(var1);
   }

   private oN a(Player var1, Player var2, oR var3, oS var4, oH var5, boolean var6) {
      Vector var7 = var5.Dp();
      Vector var8 = new Vector(-var7.getZ(), 0.0, var7.getX()).multiply(var3.czI);
      Location var9 = var2.getLocation().clone().add(var7.clone().multiply(var5.Dq()));
      pM var10 = new pM(var9.getX(), var9.getY(), var9.getZ(), 0.96, 0.08, var3.czI);
      List var11 = List.of(
         var8.clone().multiply(0.85),
         var7.clone().multiply(0.55).add(var8.clone().multiply(0.6)),
         var8.clone().multiply(-0.85),
         var7.clone().multiply(-0.45).add(var8.clone().multiply(0.55)),
         new Vector(0.0, 0.0, 0.0)
      );
      oO var12 = new oO(var1.getLocation(), var1.getEyeLocation(), var1.getBoundingBox(), var2.getLocation(), var2.getBoundingBox(), var10);
      HashSet var13 = new HashSet();
      oG var14 = null;
      int var15 = (int)Math.floor(var9.getY());

      for (Vector var17 : var11) {
         int var18 = (int)Math.floor(var9.getX() + var17.getX());
         int var19 = (int)Math.floor(var9.getZ() + var17.getZ());

         for (int var20 = var15 - 3; var20 <= var15 + 3; var20++) {
            Block var21 = var1.getWorld().getBlockAt(var18, var20, var19);
            if (var13.add(var21) && !var21.equals(var4.cBY.czh) && !(a(var12.czt, var21) > 4.35)) {
               oG var22 = this.a(var1, var21, var12, pO.CHAIN, var3);
               if (var22 != null && (var22.cyx == null || var6) && (var14 == null || var22.cyy > var14.cyy)) {
                  var14 = var22;
               }
            }
         }
      }

      return var14 == null
         ? null
         : new oN(var4.cBY.czh, var4.cBY.czi, var14.cyw, var14.cyx, null, var4.cBY.czm, var4.cBY.czn, var14.cyA, true, var14.cyB, var14.cyC);
   }

   private boolean a(ud var1, Player var2, Player var3, oR var4, oS var5, long var6) {
      if (var5.cCd) {
         var2.setSprinting(false);
         if (var5.cCi == 0L) {
            var5.cCi = var6;
         }

         return var6 - var5.cCi >= 250L;
      } else {
         Location var8 = this.a(var5, var2);
         this.a(var1, var2, var8, var4, 0.31);
         if (var5.cCi == 0L) {
            var5.cCi = var6;
         }

         return var6 - var5.cCi >= 350L;
      }
   }

   private void a(ud var1, Player var2, Player var3, oS var4, oR var5, long var6) {
      oT var8 = var4.DX();
      if (var4.cCd) {
         var2.setSprinting(false);
      } else if (var8 == oT.EVADE) {
         this.a(var1, var2, this.a(var4, var2), var5, 0.29);
      } else if (var8 == oT.WAIT_CHAIN_IMPACT) {
         Location var10 = var4.cCH != null ? var4.cCH : var4.cBY.czh.getLocation().add(0.5, 0.2, 0.5);
         this.a(var1, var2, var10, var5, 0.31);
      } else if (var8 != oT.DRAW_BOW && var8 != oT.WAIT_PEARL && var8 != oT.LOAD_XBOW) {
         Block var9 = switch (var8) {
            case SUPPORT -> var4.cBY.czi;
            case SECONDARY_SUPPORT -> var4.cBY.czk;
            default -> var4.cBY.czh;
            case SECONDARY_RAIL, SECONDARY_CART -> var4.cBY.czj;
            case FIRE -> var4.cBY.czl;
            case COVER -> var4.cBY.czm;
         };
         if (var9 != null && a(var2.getEyeLocation(), var9) > 4.25) {
            this.a(var1, var2, var9.getLocation().add(0.5, 0.0, 0.5), var5);
         }
      } else {
         if (!var4.cCd) {
            this.a(var1, var2, var3, var5, 0.055);
         } else {
            var2.setSprinting(false);
         }
      }
   }

   private Location a(oS var1, Player var2) {
      for (int var3 = var1.cCg.size() - 1; var3 >= 0; var3--) {
         Entity var4 = var2.getWorld().getEntity(var1.cCg.get(var3));
         if (var4 instanceof ExplosiveMinecart && var4.isValid() && !var4.isDead()) {
            return var4.getLocation();
         }
      }

      Block var5 = var1.cBX == pO.CHAIN && var1.cCE && var1.cBY.czj != null ? var1.cBY.czj : var1.cBY.czh;
      return var5.getLocation().add(0.5, 0.2, 0.5);
   }

   private void c(oR var1, long var2) {
      this.bn(this.ac(var1.czM));
      this.b(var1, var1.cAl, var2);
      var1.cAl = null;
      var1.cAo = var2;
      var1.cAs = var2 + 250L + var1.czO.nextLong(250L);
      var1.cAt = var2 + this.a(var1, true);
   }

   private void a(ud var1, Player var2, Player var3, oR var4, long var5, boolean var7) {
      this.bn(var2);
      var4.cAK = false;
      this.c(var4);
      this.b(var4, var4.cAl, var5);
      var4.cAl = null;
      var4.cAs = var7 ? var5 + 600L : var5;
      var4.cAt = var5 + this.a(var4, false);
      if (var7) {
         this.a(var1, var2, var3, var4, 0.28);
      } else {
         this.g(var1, var2, var3, var1.ah(nM.class), var4, var5);
      }
   }

   private void d(Player var1, oR var2, long var3) {
      if (var2.cBr > 0L) {
         this.d(var1, var2);
         var2.cAC = Math.max(var2.cAC, var3 + 1250L);
      }

      if (var2.cAl != null || var2.cAK) {
         this.bn(var1);
         boolean var5 = var2.cAl != null && var2.cAl.cCr;
         this.b(var2, var2.cAl, var3);
         var2.cAl = null;
         var2.cAK = false;
         this.c(var2);
         var2.cAs = Math.max(var2.cAs, var3 + (var5 ? 650L : 200L));
      }
   }

   private boolean a(ud var1, Player var2, nM var3, oR var4, long var5, boolean var7) {
      if (!this.a(var2, Material.GOLDEN_APPLE, 4, var3.vu(), var4)) {
         return false;
      } else {
         this.ai(var1);
         var1.NX().cancelNavigation();
         var4.eating = true;
         var4.cAR = 0L;
         var4.cAW = var5;
         var4.cAX = var5 + 1610L;
         var4.cAZ = this.a(var2, Material.GOLDEN_APPLE, false);
         var4.cBa = var2.getAbsorptionAmount();
         var4.cAV = var7;
         var4.cAU = this.bl(var2);
         return true;
      }
   }

   private void a(oR var1, boolean var2, long var3) {
      if (var1.cBd <= 0L || var1.cBf != var2) {
         var1.cBd = var3;
         var1.cBf = var2;
         var1.cBe = var3 + var1.czN.a(var2 ? 0L : 55L, var2 ? 55L : 190L, var1.czO.nextDouble());
      }
   }

   private void e(oR var1) {
      var1.cBd = 0L;
      var1.cBe = 0L;
      var1.cBf = false;
   }

   private void d(ud var1, Player var2, Player var3, nM var4, oR var5, long var6) {
      double var8 = h(var2.getLocation(), var3.getLocation());
      boolean var10 = this.g(var3, var2);
      boolean var11 = var6 - var5.cAn <= 450L;
      if (oB.a(var5.cAV, var8, var10, var11)) {
         this.e(var2, var5, var6);
         if (!this.g(var1, var2, var3, var4, var5, var6)) {
            this.b(var1, var2, var3, var5, 0.25 + var4.uS() * 0.009);
            var5.czQ.a(var2, this.a(var2, var3, var4, var5, var6, false), var4.uR(), var4.vw(), var6, oD.COMBAT);
         }
      } else {
         this.a(var1, var2, var3, var5, 0.055);
         var5.czQ.a(var2, this.a(var2, var3, var4, var5, var6, false), var4.uR(), var4.vw(), var6, oD.COMBAT);
         if (var6 < var5.cAX) {
            if (!this.f(var2, Material.GOLDEN_APPLE) && var6 - var5.cAW > 120L && var6 - var5.cAY > 160L) {
               var5.cAY = var6;
               var5.cAU = var5.cAU | this.bl(var2);
            }

            if (!var5.cAU && (var6 - var5.cAW) / 240L != (var6 - var5.cAW - 50L) / 240L) {
               var2.getWorld().playSound(var2.getLocation(), Sound.ENTITY_GENERIC_EAT, 0.48F, 0.94F + var5.czO.nextFloat() * 0.12F);
            }
         } else {
            boolean var12 = false;
            boolean var13 = false;
            if (var5.cAU && this.f(var2, Material.GOLDEN_APPLE)) {
               var13 = true;

               try {
                  var2.completeUsingActiveItem();
                  var12 = this.a(var2, Material.GOLDEN_APPLE, false) < var5.cAZ || var2.getAbsorptionAmount() > var5.cBa + 0.25;
               } catch (RuntimeException var15) {
                  var5.cAU = false;
               }
            } else if (var5.cAU) {
               var5.cAU = false;
            }

            if (!var12 && !var5.cAU && !var13) {
               var12 = this.b(var2, var4.vu());
            }

            this.bn(var2);
            var5.eating = false;
            var5.cAU = false;
            var5.cAV = false;
            this.e(var5);
            var5.cBb = var12 ? var6 : var5.cBb;
            var5.cAs = var6 + (var12 ? 650L : 250L);
            if (var4.vu()) {
               this.a(var2, Material.GOLDEN_APPLE, var5);
            }
         }
      }
   }

   private void e(Player var1, oR var2, long var3) {
      this.bn(var1);
      var2.eating = false;
      var2.cAU = false;
      var2.cAV = false;
      var2.cAZ = 0;
      var2.cBa = 0.0;
      var2.cAs = Math.min(var2.cAs, var3);
      this.e(var2);
      var2.cBc = var3 + var2.czN.bc(650L);
      var2.cAp = Math.max(var2.cAp, var3 + 1100L);
      var2.cAq = Math.max(var2.cAq, var3 + 1100L);
      var2.cAr = var3;
      var2.cAt = Math.min(var2.cAt, var3);
      var2.czQ.reset();
   }

   private boolean b(Player var1, boolean var2) {
      PlayerItemConsumeEvent var3 = new PlayerItemConsumeEvent(var1, new ItemStack(Material.GOLDEN_APPLE), EquipmentSlot.HAND);
      Bukkit.getPluginManager().callEvent(var3);
      if (!var3.isCancelled() && (var2 || this.a(var1, Material.GOLDEN_APPLE))) {
         var1.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 100, 1, false, true, true));
         var1.addPotionEffect(new PotionEffect(PotionEffectType.ABSORPTION, 2400, 0, false, true, true));
         pZ.bv(var1);
         var1.getWorld().playSound(var1.getLocation(), Sound.ENTITY_PLAYER_BURP, 0.55F, 1.0F);
         return true;
      } else {
         return false;
      }
   }

   private boolean a(Player var1, nM var2, oR var3, oS var4, boolean var5, boolean var6, Location var7, long var8) {
      ItemStack var10 = var1.getInventory().getItemInMainHand();
      Material var11 = var5 ? Material.CROSSBOW : Material.BOW;
      if (var10 != null && var10.getType() == var11) {
         boolean var12 = !var2.vu() && !var5;
         if (var12 && !this.a(var1, Material.ARROW, false, var3)) {
            return false;
         } else {
            Vector var13 = var7.toVector().subtract(var1.getEyeLocation().toVector());
            if (var13.lengthSquared() < 0.01) {
               return false;
            } else {
               float var14 = var5 ? 1.0F : this.a(var4, var8);
               if (!var5 && var14 < 0.1F) {
                  return false;
               } else {
                  Vector var15 = var5 ? var13.normalize().multiply(3.15) : px.b(var13, var14);
                  if (var15 != null && !(var15.lengthSquared() < 0.01)) {
                     if (!var6) {
                        double var16 = var15.length();
                        Vector var18 = var15.clone().normalize();
                        Vector var19 = new Vector(-var18.getZ(), 0.0, var18.getX());
                        if (var19.lengthSquared() > 0.01) {
                           var15 = var18.add(var19.normalize().multiply(0.24 * var3.czI)).normalize().multiply(var16);
                        }
                     }

                     ItemStack var21 = var10.clone();
                     Arrow var17 = var1.launchProjectile(Arrow.class, var15, var4x -> {
                        var4x.setShooter(var1);
                        var4x.setCritical(!var5 && var14 >= 0.999F);
                        var4x.setPickupStatus(PickupStatus.ALLOWED);
                        if (!var5 && var21.containsEnchantment(Enchantment.FLAME)) {
                           var4x.setFireTicks(200);
                        }

                        try {
                           var4x.setWeapon(var21.clone());
                        } catch (Throwable var6x) {
                        }
                     });
                     if (var17 != null && var17.isValid()) {
                        EntityShootBowEvent var22 = new EntityShootBowEvent(var1, var21, new ItemStack(Material.ARROW), var17, EquipmentSlot.HAND, var14, var12);
                        Bukkit.getPluginManager().callEvent(var22);
                        if (var22.isCancelled()) {
                           var17.remove();
                           if (var22.getProjectile() != var17) {
                              var22.getProjectile().remove();
                           }

                           return false;
                        } else {
                           Entity var23 = var22.getProjectile();
                           if (var23 != var17) {
                              var17.remove();
                           }

                           if (var12 && var22.shouldConsumeItem() && !this.a(var1, Material.ARROW)) {
                              var23.remove();
                              return false;
                           } else {
                              if (var23 instanceof AbstractArrow var20 && var2.vu()) {
                                 var20.setPickupStatus(PickupStatus.CREATIVE_ONLY);
                              }

                              if (var23 instanceof Projectile) {
                                 this.cyl.put(var23.getUniqueId(), var3.czL);
                                 var3.czT.add(var23.getUniqueId());
                                 var4.cCw = var23.getUniqueId();
                                 if (var4.cCv != null) {
                                    this.cym.put(var23.getUniqueId(), var4.cCv);
                                 }

                                 if (var4.cCv == null) {
                                    this.a(var3, var4, var23, this.a(var4, var7), var8);
                                 }
                              }

                              if (var5) {
                                 this.bk(var1);
                                 var3.cAP = System.currentTimeMillis() + 500L;
                              }

                              if (!var2.vu()) {
                                 this.e(var1, var11);
                              }

                              var1.swingMainHand();
                              var1.getWorld()
                                 .playSound(
                                    var1.getLocation(), var5 ? Sound.ITEM_CROSSBOW_SHOOT : Sound.ENTITY_ARROW_SHOOT, 0.86F, 0.96F + var3.czO.nextFloat() * 0.1F
                                 );
                              var3.cAo = var8;
                              if (var2.vu()) {
                                 this.a(var1, Material.ARROW, var3);
                              }

                              return true;
                           }
                        }
                     } else {
                        if (var17 != null) {
                           var17.remove();
                        }

                        return false;
                     }
                  } else {
                     return false;
                  }
               }
            }
         }
      } else {
         return false;
      }
   }

   private float a(oS var1, long var2) {
      long var4 = var1.cCj <= 0L ? 0L : Math.max(0L, var2 - var1.cCj);
      long var6 = px.s(var1.cCk, var4);
      return px.bg(var6);
   }

   private Location a(Player var1, Location var2, float var3) {
      Location var4 = var1.getEyeLocation();
      Vector var5 = var2.toVector().subtract(var4.toVector());
      Vector var6 = px.b(var5, var3);
      if (var6 == null) {
         return null;
      } else {
         double var7 = Math.max(2.0, var5.length());
         return var4.clone().add(var6.normalize().multiply(var7));
      }
   }

   private void a(oS var1) {
      var1.cCj = 0L;
      var1.cCk = 0L;
      var1.cCl = 0L;
      var1.cCm = 0L;
      var1.cCn = 0L;
      var1.cCo = 0;
      var1.cCp = false;
   }

   private oN a(Player var1, Player var2, oR var3, pO var4) {
      var3.a(var1, var2, this.cyh.i(var1.getLocation(), var2.getLocation()));
      pO var5 = b(var4);
      if (var3.cAb.contains(var5)) {
         return var3.cAa.get(var5);
      } else {
         oN var6 = this.b(var1, var2, var3, var4);
         var3.cAb.add(var5);
         if (var6 != null) {
            var3.cAa.put(var5, var6);
         }

         return var6;
      }
   }

   private oN b(Player var1, Player var2, oR var3, pO var4) {
      oQ var5 = c(var4);
      List var6 = var3.czZ.get(var5);
      if (var6 == null) {
         var6 = this.a(var1, var2, var3, a(var4));
         var3.czZ.put(var5, var6);
      }

      oG var7 = null;

      for (oG var9 : var6) {
         if (a(var4, var9.cyx != null, var9.cyz, var9.cyA) && (var7 == null || var9.cyy > var7.cyy)) {
            var7 = var9;
         }
      }

      if (var7 == null) {
         return null;
      } else {
         Block var11 = var4 == pO.XBOW ? this.a(var1, var7.cyw) : null;
         if (var4 == pO.XBOW && var11 == null) {
            return null;
         } else {
            Block var12 = var4 == pO.BLOCK_CART ? this.b(var1, var7.cyw) : this.c(var1, var7.cyw);
            if (var4 == pO.BLOCK_CART && var12 == null) {
               return null;
            } else {
               Location var10 = var4 == pO.PEARL_CART ? this.a(var1, var2, var7.cyw, var3) : this.a(var1, var2, var3);
               return var4 == pO.PEARL_CART && var10 == null
                  ? null
                  : new oN(var7.cyw, var7.cyx, null, null, var11, var12, var10, var7.cyA, true, var7.cyB, var7.cyC);
            }
         }
      }
   }

   private List<oG> a(Player var1, Player var2, oR var3, long var4) {
      Location var6 = var1.getLocation();
      Location var7 = var2.getLocation();
      pM var8 = var3.adaptiveMindGames ? var3.cAj.a(var4, var6.getX(), var6.getZ()) : new pM(var7.getX(), var7.getY(), var7.getZ(), 0.72, 0.0, 0.0);
      World var9 = var1.getWorld();
      Vector var10 = var2.getVelocity().clone().setY(0.0);
      if (var10.lengthSquared() < 0.002) {
         var10 = var7.getDirection().clone().setY(0.0);
      }

      if (var10.lengthSquared() < 0.002) {
         var10 = var7.toVector().subtract(var6.toVector()).setY(0.0);
      }

      var10.normalize();
      Vector var11 = new Vector(var8.x() - var6.getX(), 0.0, var8.z() - var6.getZ());
      if (var11.lengthSquared() < 0.002) {
         var11 = var10.clone();
      }

      var11.normalize();
      Vector var12 = var11.clone().multiply(-1.0);
      Vector var13 = new Vector(-var11.getZ(), 0.0, var11.getX());
      double var14 = var3.czI;
      List var16 = List.of(
         var13.clone().multiply(0.95 * var14),
         var13.clone().multiply(-0.95 * var14),
         var12.clone().multiply(0.9),
         var12.clone().multiply(0.7).add(var13.clone().multiply(0.72 * var14)),
         var12.clone().multiply(0.7).add(var13.clone().multiply(-0.72 * var14)),
         var10.clone().multiply(0.42).add(var13.clone().multiply(1.05 * var14))
      );
      oO var17 = new oO(var6, var1.getEyeLocation(), var1.getBoundingBox(), var7, var2.getBoundingBox(), var8);
      ArrayList var18 = new ArrayList();
      HashSet var19 = new HashSet();
      int var20 = (int)Math.floor(var8.y());

      for (Vector var22 : var16) {
         int var23 = (int)Math.floor(var8.x() + var22.getX());
         int var24 = (int)Math.floor(var8.z() + var22.getZ());
         int var25 = var20 - 3;
         int var26 = var20 + 3;

         for (int var27 = var25; var27 <= var26; var27++) {
            Block var28 = var9.getBlockAt(var23, var27, var24);
            if (var19.add(var28)) {
               oG var29 = this.a(var1, var28, var17, null, var3);
               if (var29 != null) {
                  var18.add(var29);
               }
            }
         }
      }

      return List.copyOf(var18);
   }

   private oG a(Player var1, Player var2, Block var3, pM var4, pO var5, oR var6) {
      oO var7 = new oO(var1.getLocation(), var1.getEyeLocation(), var1.getBoundingBox(), var2.getLocation(), var2.getBoundingBox(), var4);
      return this.a(var1, var3, var7, var5, var6);
   }

   private oG a(Player var1, Block var2, oO var3, pO var4, oR var5) {
      if (var2 != null && var2.isReplaceable() && this.a(var2, var5)) {
         BoundingBox var6 = new BoundingBox(var2.getX(), var2.getY(), var2.getZ(), var2.getX() + 1.0, var2.getY() + 1.0, var2.getZ() + 1.0);
         if (!a(var3.czu.overlaps(var6), var3.czw.overlaps(var6))) {
            return null;
         } else {
            Block var7 = var2.getRelative(0, -1, 0);
            Block var8 = null;
            if (!var7.getType().isSolid()) {
               Block var9 = var7.getRelative(0, -1, 0);
               if (!var7.isReplaceable() || !var9.getType().isSolid() || !this.a(var7, var5)) {
                  return null;
               }

               var8 = var7;
            }

            Location var26 = var2.getLocation().add(0.5, 0.25, 0.5);
            Location var10 = var2.getLocation().add(0.5, 0.35, 0.5);
            if (pw.b(var3.czt.getX(), var3.czt.getZ(), var3.czx.x(), var3.czx.z(), var26.getX(), var26.getZ()) && !this.a(var3, var10) && !this.b(var3, var10)) {
               double var11 = var3.czt.distance(var26);
               if (var11 > 10.5 || var11 < 2.25) {
                  return null;
               } else if (var5.czJ && var11 > 4.25) {
                  return null;
               } else if (!a(var4, var8 != null, var11, true)) {
                  return null;
               } else {
                  double var13 = h(var26, var3.czv);
                  if (var13 > 2.65) {
                     return null;
                  } else {
                     boolean var15 = this.g(var3.czt, var26);
                     if (!var15) {
                        return null;
                     } else {
                        boolean var16 = this.a(var1, var3.czs, var26);
                        boolean var17 = var5.czJ && this.b(var1, var3.czs, var26);
                        if (!var16 && !var17) {
                           return null;
                        } else {
                           var16 |= var17;
                           int var18 = var2.getY() - var3.czv.getBlockY();
                           boolean var19 = Math.abs(var18) >= 1
                              || var2.getRelative(1, 0, 0).getType().isSolid()
                              || var2.getRelative(-1, 0, 0).getType().isSolid()
                              || var2.getRelative(0, 0, 1).getType().isSolid()
                              || var2.getRelative(0, 0, -1).getType().isSolid();
                           if (!a(var4, var8 != null, var11, var19)) {
                              return null;
                           } else {
                              double var20 = Math.hypot(var26.getX() - var3.czx.x(), var26.getZ() - var3.czx.z());
                              double var22 = var5.czN.Ed();
                              double var24 = 100.0
                                 - var20 * 16.0
                                 - Math.abs(var11 - var22) * 4.0
                                 + var3.czx.FT() * 9.0
                                 - var3.czx.FU() * 4.0
                                 + (var8 == null ? 7.0 : 0.0);
                              return new oG(var2, var8, var24, var11, var19, var15, var16);
                           }
                        }
                     }
                  }
               }
            } else {
               return null;
            }
         }
      } else {
         return null;
      }
   }

   static long a(pO var0) {
      return switch (var0 == null ? pO.PRE_CART : var0) {
         case INSTA, BLOCK_CART -> 180L;
         case CHAIN, PRE_RAIL, XBOW -> 300L;
         case LEDGE, PRE_CART -> 240L;
         case PEARL_CART -> 550L;
      };
   }

   static pO b(pO var0) {
      if (var0 != null && var0 != pO.PRE_CART) {
         return var0 == pO.CHAIN ? pO.PRE_RAIL : var0;
      } else {
         return pO.PRE_CART;
      }
   }

   static boolean a(pO var0, boolean var1, double var2, boolean var4) {
      if ((var0 == pO.INSTA || var0 == pO.PEARL_CART) && var1) {
         return false;
      } else {
         return (var0 == pO.INSTA || var0 == pO.BLOCK_CART) && var2 > 4.3 ? false : var0 != pO.LEDGE || var4;
      }
   }

   private static oQ c(pO var0) {
      return switch (var0 == null ? pO.PRE_CART : var0) {
         case INSTA, BLOCK_CART -> oQ.CLOSE;
         case CHAIN, PRE_RAIL, XBOW -> oQ.RANGED;
         case LEDGE, PRE_CART -> oQ.STANDARD;
         case PEARL_CART -> oQ.PEARL;
      };
   }

   private Block a(Player var1, Block var2) {
      return this.a(var1, var2.getLocation().add(0.5, 0.35, 0.5), var2);
   }

   private Block a(Player var1, Location var2, Block var3) {
      Location var4 = var1.getEyeLocation();
      if (var2 != null && var2.getWorld() != null && var2.getWorld().equals(var4.getWorld())) {
         Vector var5 = var2.toVector().subtract(var4.toVector());
         double var6 = var5.length();
         if (var6 < 2.0) {
            return null;
         } else {
            var5.normalize();
            HashSet var8 = new HashSet();

            for (double var9 = 0.75; var9 <= var6 - 0.75; var9 += 0.18) {
               Block var11 = var4.clone().add(var5.clone().multiply(var9)).getBlock();
               if (var8.add(var11)
                  && !var11.equals(var3)
                  && var11.isReplaceable()
                  && this.k(var11)
                  && var11.getRelative(0, -1, 0).getType().isSolid()
                  && a(var1.getEyeLocation(), var11) <= 4.45) {
                  return var11;
               }
            }

            return null;
         }
      } else {
         return null;
      }
   }

   private Block b(Player var1, oS var2) {
      Block var3 = var2.cCK;
      Location var4 = this.c(var2, var1);
      if (var3 != null
         && var4 != null
         && (var3.getType() == Material.FIRE || var3.isReplaceable())
         && this.k(var3)
         && var3.getRelative(0, -1, 0).getType().isSolid()
         && this.a(var1.getEyeLocation(), var4, var3)) {
         return var3;
      } else {
         var3 = this.a(var1, var4, var2.cBY.czh);
         var2.cCK = var3;
         return var3;
      }
   }

   private boolean a(Location var1, Location var2, Block var3) {
      if (var1 != null
         && var2 != null
         && var3 != null
         && var1.getWorld() != null
         && var1.getWorld().equals(var2.getWorld())
         && var1.getWorld().equals(var3.getWorld())) {
         Vector var4 = var2.toVector().subtract(var1.toVector());
         double var5 = var4.length();
         if (var5 < 0.01) {
            return false;
         } else {
            Vector var7 = var4.multiply(1.0 / var5);

            for (double var8 = 0.0; var8 <= var5; var8 += 0.08) {
               Location var10 = var1.clone().add(var7.clone().multiply(var8));
               if (var10.getBlockX() == var3.getX() && var10.getBlockY() == var3.getY() && var10.getBlockZ() == var3.getZ()) {
                  return true;
               }
            }

            return false;
         }
      } else {
         return false;
      }
   }

   private Block b(Player var1, Block var2) {
      Vector var3 = var1.getLocation().toVector().subtract(var2.getLocation().add(0.5, 0.0, 0.5).toVector()).setY(0.0);
      if (var3.lengthSquared() < 0.01) {
         return null;
      } else {
         var3.normalize();
         Location var4 = var1.getLocation().add(var3.multiply(-1.15));
         Block var5 = var4.getBlock();
         return var5.isReplaceable()
               && this.k(var5)
               && var5.getRelative(0, -1, 0).getType().isSolid()
               && !var5.getBoundingBox().overlaps(var1.getBoundingBox())
            ? var5
            : null;
      }
   }

   private Block c(Player var1, Block var2) {
      Block var3 = this.b(var1, var2);
      return var3 != null && a(var1.getEyeLocation(), var3) <= 4.4 ? var3 : null;
   }

   private Location a(Player var1, Player var2, Block var3, oR var4) {
      Vector var5 = var3.getLocation().toVector().subtract(var2.getLocation().toVector()).setY(0.0);
      if (var5.lengthSquared() < 0.01) {
         var5 = var1.getLocation().toVector().subtract(var2.getLocation().toVector()).setY(0.0);
      }

      var5.normalize();
      Vector var6 = new Vector(-var5.getZ(), 0.0, var5.getX()).multiply(var4.czI * 1.4);
      Location var7 = var3.getLocation().add(0.5, 0.0, 0.5).add(var5.multiply(3.2)).add(var6);
      return this.d(var7, 2);
   }

   private Location a(Player var1, Player var2, oR var3) {
      Vector var4 = var1.getLocation().toVector().subtract(var2.getLocation().toVector()).setY(0.0);
      if (var4.lengthSquared() < 0.01) {
         return null;
      } else {
         var4.normalize();
         Vector var5 = new Vector(-var4.getZ(), 0.0, var4.getX());
         double var6 = var3.czI;
         List var8 = List.of(
            var4.clone().add(var5.clone().multiply(0.42 * var6)).normalize(),
            var4.clone().subtract(var5.clone().multiply(0.42 * var6)).normalize(),
            var4.clone(),
            var5.clone().multiply(var6),
            var5.clone().multiply(-var6)
         );
         double var9 = h(var1.getLocation(), var2.getLocation());
         double var11 = Math.max(4.5, var9 + 1.75);
         Location var13 = null;
         double var14 = -Double.MAX_VALUE;

         for (Vector var17 : var8) {
            for (double var21 : new double[]{5.5, 7.0, 8.5}) {
               Location var23 = var1.getLocation().add(var17.clone().multiply(var21));
               Location var24 = this.d(var23, 1);
               if (var24 != null) {
                  double var25 = h(var24, var2.getLocation());
                  if (!(var25 < var11)) {
                     Location var27 = var24.clone().add(0.0, 0.55, 0.0);
                     Vector var28 = this.f(var1.getEyeLocation(), var27);
                     if (var28 != null && this.a(var1.getEyeLocation(), var28, var27)) {
                        double var29 = Math.abs(var24.getY() - var1.getLocation().getY()) * 0.85;
                        double var31 = var17.dot(var5) * var6 * 0.35;
                        double var33 = var25 * 2.0 + var21 * 0.12 + var31 - var29;
                        if (var33 > var14) {
                           var14 = var33;
                           var13 = var24;
                        }
                     }
                  }
               }
            }
         }

         return var13;
      }
   }

   private Location d(Location var1, int var2) {
      World var3 = var1.getWorld();
      if (var3 == null) {
         return null;
      } else {
         for (int var4 = 0; var4 <= var2; var4++) {
            for (int var5 = -var4; var5 <= var4; var5++) {
               for (int var6 = -var4; var6 <= var4; var6++) {
                  Location var7 = new Location(var3, Math.floor(var1.getX()) + var5 + 0.5, Math.floor(var1.getY()), Math.floor(var1.getZ()) + var6 + 0.5);

                  for (int var8 = 2; var8 >= -3; var8--) {
                     Location var9 = var7.clone().add(0.0, var8, 0.0);
                     if (this.ae(var9)) {
                        return var9;
                     }
                  }
               }
            }
         }

         return null;
      }
   }

   private boolean ae(Location var1) {
      if (var1 != null && var1.getWorld() != null) {
         Block var2 = var1.getBlock();
         Block var3 = var2.getRelative(0, 1, 0);
         Block var4 = var2.getRelative(0, -1, 0);
         return var2.isPassable() && var3.isPassable() && var4.getType().isSolid() && this.k(var2) && this.k(var3) && this.k(var4);
      } else {
         return false;
      }
   }

   private boolean e(ud var1, Player var2, Player var3, nM var4, oR var5, long var6) {
      Block var8 = this.bg(var2);
      if (var8 == null) {
         this.b(var2, var5);
         return false;
      } else {
         this.d(var2, var5, var6);
         var5.cAy = null;
         var5.cAx = 0L;
         var5.cAB = null;
         var5.cAA = 0L;
         this.ai(var1);
         var1.NX().cancelNavigation();
         var2.setSprinting(false);
         boolean var9 = var2.getWorld().equals(var3.getWorld()) && var2.getLocation().distanceSquared(var3.getLocation()) <= 16.0;
         boolean var10 = var9 && var4.uX() && this.b(var2, var5, var6) && this.a(var2, Material.ENDER_PEARL, var4.vu(), var5);
         if (var5.cBU > var6) {
            this.a(var1, var2, var5);
            return true;
         } else {
            if (var10) {
               this.a(var2, var5);
               if (var5.cBT == 0L) {
                  var5.cBT = var6;
                  var5.cBS = this.a(var2, var3, var5);
                  if (var5.cBS == null) {
                     var5.cBS = this.d(var2, var3);
                  }

                  var5.czQ.reset();
               }

               if (var5.cBS != null && this.a(var2, var5.cBS, var4, var5, var6)) {
                  var5.cBU = var6 + 1200L;
                  var5.cBT = 0L;
                  var5.cBS = null;
                  var5.cAs = Math.max(var5.cAs, var6 + 350L);
                  return true;
               }

               if (var5.cBS != null && var6 - var5.cBT <= 1100L) {
                  this.a(var1, var2, var5);
                  return true;
               }

               var5.cBT = 0L;
               var5.cBS = null;
               var5.czQ.reset();
            } else {
               var5.cBT = 0L;
               var5.cBS = null;
            }

            return this.a(var1, var2, var4, var5, var8, var6);
         }
      }
   }

   private boolean a(ud var1, Player var2, nM var3, oR var4, Block var5, long var6) {
      if (var4.cBM == null || !var4.cBM.equals(var5) || var4.cBM.getType() != Material.COBWEB) {
         this.a(var2, var4);
         var4.cBM = var5;

         long var8 = switch (var3.uR()) {
            case 0 -> 160L + var4.czO.nextLong(121L);
            case 1 -> 90L + var4.czO.nextLong(111L);
            case 2 -> 40L + var4.czO.nextLong(91L);
            default -> var4.czO.nextLong(71L);
         };

         long var10 = switch (var3.uR()) {
            case 0 -> 130L + var4.czO.nextLong(131L);
            case 1 -> 80L + var4.czO.nextLong(101L);
            case 2 -> 35L + var4.czO.nextLong(86L);
            default -> var4.czO.nextLong(81L);
         };
         var4.cBN = var6 + var8;
         var4.cBO = var4.cBN + 400L + var10;
         var4.cBP = var4.cBO + 650L;
         var4.cBQ = var4.cBN;
      }

      this.a(var1, var2, var4);
      this.bn(var2);
      if (!this.b(var2, var3.vu(), var4)) {
         this.b(var2, var4);
         return false;
      } else {
         Location var14 = this.cyh.d(var2, var5);
         if (var14 == null && var2.getBoundingBox().overlaps(this.j(var5))) {
            var14 = var5.getLocation().add(0.5, 0.5, 0.5);
         }

         if (var14 == null) {
            if (var6 >= var4.cBP) {
               this.a(var2, var4);
            }

            return true;
         } else {
            double var9 = var4.czQ.a(var2, var14, var3.uR(), var3.vw(), var6, oD.PLACEMENT);
            if (var6 < var4.cBN) {
               return true;
            } else {
               double var11 = 5.5 - var3.uR() * 0.75;
               if (var9 > var11) {
                  if (var6 < var4.cBP) {
                     var4.cBN += 50L;
                     var4.cBO += 50L;
                  } else {
                     this.a(var2, var4);
                  }

                  return true;
               } else {
                  float var13 = (float)Math.min(0.99, (double)(var6 - var4.cBN) / Math.max(1L, var4.cBO - var4.cBN));
                  this.cyh.a(var5, var13, var2);
                  if (var6 >= var4.cBQ) {
                     var2.swingMainHand();
                     var4.cBQ = var6 + 175L + var4.czO.nextLong(101L);
                  }

                  if (var6 >= var4.cBO) {
                     var2.swingMainHand();
                     if (this.cyh.c(var4.czL, var2, var5, Material.COBWEB)) {
                        this.cyh.a(var5, 0.0F, var2);
                        this.b(var2, var4);
                        var4.cAs = Math.max(var4.cAs, var6 + 150L);
                     } else {
                        var4.cBR++;
                        if (var4.cBR < 2 && var6 < var4.cBP) {
                           var4.cBN = var6 + 100L + var4.czO.nextLong(101L);
                           var4.cBO = var4.cBN + 400L;
                        } else {
                           this.a(var2, var4);
                        }
                     }
                  }

                  return true;
               }
            }
         }
      }
   }

   private Block bg(Player var1) {
      BoundingBox var2 = var1.getBoundingBox();
      double var3 = 1.0E-7;
      int var5 = (int)Math.floor(var2.getMinX() + var3);
      int var6 = (int)Math.floor(var2.getMaxX() - var3);
      int var7 = (int)Math.floor(var2.getMinY() + var3);
      int var8 = (int)Math.floor(var2.getMaxY() - var3);
      int var9 = (int)Math.floor(var2.getMinZ() + var3);
      int var10 = (int)Math.floor(var2.getMaxZ() - var3);
      Block var11 = null;
      double var12 = -1.0;

      for (int var14 = var5; var14 <= var6; var14++) {
         for (int var15 = var7; var15 <= var8; var15++) {
            for (int var16 = var9; var16 <= var10; var16++) {
               Block var17 = var1.getWorld().getBlockAt(var14, var15, var16);
               if (var17.getType() == Material.COBWEB) {
                  BoundingBox var18 = this.j(var17);
                  double var19 = Math.max(0.0, Math.min(var2.getMaxX(), var18.getMaxX()) - Math.max(var2.getMinX(), var18.getMinX()));
                  double var21 = Math.max(0.0, Math.min(var2.getMaxY(), var18.getMaxY()) - Math.max(var2.getMinY(), var18.getMinY()));
                  double var23 = Math.max(0.0, Math.min(var2.getMaxZ(), var18.getMaxZ()) - Math.max(var2.getMinZ(), var18.getMinZ()));
                  double var25 = var19 * var21 * var23;
                  if (!(var25 <= 1.0E-9)) {
                     boolean var27 = this.cyh.d(var1, var17) != null;
                     boolean var28 = var11 != null && this.cyh.d(var1, var11) != null;
                     if (var11 == null || var27 && !var28 || var27 == var28 && (var17.getY() < var11.getY() || var17.getY() == var11.getY() && var25 > var12)) {
                        var11 = var17;
                        var12 = var25;
                     }
                  }
               }
            }
         }
      }

      return var11;
   }

   private BoundingBox j(Block var1) {
      return new BoundingBox(var1.getX(), var1.getY(), var1.getZ(), var1.getX() + 1.0, var1.getY() + 1.0, var1.getZ() + 1.0);
   }

   private void a(Player var1, oR var2) {
      if (var2.cBM != null && var1 != null && var1.isValid()) {
         this.cyh.a(var2.cBM, 0.0F, var1);
      }

      var2.cBM = null;
      var2.cBN = 0L;
      var2.cBO = 0L;
      var2.cBP = 0L;
      var2.cBQ = 0L;
      var2.cBR = 0;
   }

   private void b(Player var1, oR var2) {
      this.a(var1, var2);
      var2.cBS = null;
      var2.cBT = 0L;
      var2.cBU = 0L;
   }

   private void f(Player var1, oR var2, long var3) {
      if (var3 >= var2.cAF) {
         var2.cAF = var3 + 200L;
         Location var5 = var1.getLocation();
         BoundingBox var6 = var1.getBoundingBox().expand(18.0, 18.0, 18.0);

         for (Entity var8 : var1.getWorld().getNearbyEntities(var6, var0 -> var0 instanceof ExplosiveMinecart && Bukkit.isOwnedByCurrentRegion(var0))) {
            ExplosiveMinecart var9 = (ExplosiveMinecart)var8;
            UUID var10 = var9.getUniqueId();
            if (var9.isValid() && !var9.isDead()) {
               if (!(var9.getLocation().distanceSquared(var5) > 324.0)) {
                  boolean var11 = this.cyh.b(var2.czL, var10) || var2.czU.contains(var10);
                  if (var11 || var1.hasLineOfSight(var9)) {
                     var2.czW.put(var10, var3);
                  }
               }
            } else {
               var2.czW.remove(var10);
            }
         }
      }

      var2.czW
         .entrySet()
         .removeIf(
            var2x -> {
               if (var3 - var2x.getValue() > 2750L) {
                  return true;
               } else {
                  Entity var3x = Bukkit.getEntity(var2x.getKey());
                  return var3x != null && !Bukkit.isOwnedByCurrentRegion(var3x)
                     ? false
                     : !(var3x instanceof ExplosiveMinecart var4 && var4.isValid() && !var4.isDead());
               }
            }
         );
   }

   private boolean f(ud var1, Player var2, Player var3, nM var4, oR var5, long var6) {
      this.f(var2, var5, var6);
      HashSet var8 = new HashSet<>(var5.czV);
      var8.addAll(var5.czW.keySet());
      if (var8.isEmpty()) {
         return false;
      } else {
         ExplosiveMinecart var9 = null;
         ExplosiveMinecart var10 = null;
         double var11 = Double.MAX_VALUE;
         double var13 = Double.MAX_VALUE;

         for (UUID var16 : var8) {
            if (!(var2.getWorld().getEntity(var16) instanceof ExplosiveMinecart var18 && var18.isValid() && !var18.isDead())) {
               var5.czV.remove(var16);
               var5.czW.remove(var16);
            } else if (!var18.isIgnited()) {
               double var19 = var2.getLocation().distance(var18.getLocation());
               if (var19 <= 2.9 && var19 < var11) {
                  var9 = var18;
                  var11 = var19;
               }

               double var21 = var3.getLocation().distance(var18.getLocation());
               if (var21 <= 3.65 && var19 >= 2.9 && var19 <= 14.0 && var21 < var13) {
                  var10 = var18;
                  var13 = var21;
               }
            }
         }

         if (var9 != null) {
            this.a(var1, var2, var5);
            this.bn(var2);
            if (!this.b(var2, var4.vu(), var5)) {
               return false;
            } else {
               if (!var9.getUniqueId().equals(var5.cAG)) {
                  var5.cAG = var9.getUniqueId();
                  var5.cAH = var6 + 75L + var5.czO.nextLong(51L);
                  var5.czQ.reset();
               }

               Location var24 = var9.getLocation().add(0.0, 0.35, 0.0);
               double var26 = var5.czQ.a(var2, var24, var4.uR(), var4.vw(), var6, oD.COMBAT);
               if (var6 >= var5.cAH && var6 >= var5.cAE && var26 <= 3.6 && var5.czQ.a(var2, var24, 3.9)) {
                  var2.swingMainHand();
                  var2.attack(var9);
                  var5.cAE = var6 + 300L + var5.czO.nextLong(251L);
                  var5.cAo = var6;
               }

               return true;
            }
         } else {
            var5.cAG = null;
            var5.cAH = 0L;
            if (var10 != null && var6 >= var5.cAE && this.a(var2, var4.vu(), var5) && this.a(var2, Material.ARROW, var4.vu(), var5)) {
               Location var23 = var10.getLocation().add(0.0, 0.35, 0.0);
               if (!this.g(var2.getEyeLocation(), var23)) {
                  return false;
               } else if (this.a(var2, var3, var23)) {
                  this.a(var1, var2, var3, var5, h(var2.getLocation(), var3.getLocation()), 0.22);
                  var5.czQ.a(var2, var23, var4.uR(), var4.vw(), var6, oD.PROJECTILE);
                  return true;
               } else {
                  Block var25 = var10.getLocation().getBlock();
                  oN var27 = new oN(var25, null, null, null, null, null, null, false, this.k(var25), true, true);
                  pn var28 = pk.ai(var4.uR(), var4.uS());
                  po var29 = pk.a(var28, pO.PRE_CART, var5.czN.x(var5.czO.nextDouble()), 0.0, var5.czO.nextDouble());
                  oS var20 = new oS(pO.PRE_CART, var27, List.of(oT.DRAW_BOW, oT.SHOOT_BOW, oT.EVADE), var29, true, true, false, var6, var6 + 4500L);
                  var20.cCg.add(var10.getUniqueId());
                  var20.cCv = var10.getUniqueId();
                  var20.cCr = true;
                  var20.cCt = true;
                  var20.cCh = var6 + var29.Fe() * 50L;
                  var5.cAl = var20;
                  var5.cAE = var6 + 550L + var5.czO.nextLong(351L);
                  var5.cAo = var6;
                  var5.czQ.reset();
                  this.b(var1, var2, var3, var4, var5, var6);
                  return true;
               }
            } else {
               return false;
            }
         }
      }
   }

   private oU a(oR var1, Player var2, Player var3) {
      oU var4 = null;
      Location var5 = var2.getLocation();
      boolean var6 = var3.isHandRaised();
      Material var7 = var6 ? this.bo(var3) : Material.AIR;
      oS var8 = var1.cAl;
      if (!Bukkit.isOwnedByCurrentRegion(var5, 1)) {
         return null;
      } else {
         BoundingBox var9 = var2.getBoundingBox().expand(8.0, 5.0, 8.0);
         oV var10 = this.bp(var2);

         for (ExplosiveMinecart var12 : var10.Ea()) {
            if (var12.getBoundingBox().overlaps(var9)) {
               Location var13 = var12.getLocation();
               double var14 = var5.distance(var13);
               if (!(var14 > 6.75)) {
                  boolean var16 = this.cyh.b(var1.czL, var12.getUniqueId());
                  boolean var17 = var8 != null && var8.cCg.contains(var12.getUniqueId());
                  boolean var18 = var8 != null && (var8.DX() == oT.WAIT_CHAIN_IMPACT || var8.DX() == oT.EVADE);
                  if (!a(var16, var17, var12.isIgnited(), var18)) {
                     boolean var19 = var16 && var17 && !var8.cCs && !var12.isIgnited();
                     boolean var20 = !var19 && var6 && (var7 == Material.BOW || var7 == Material.CROSSBOW);
                     boolean var21 = var12.isIgnited() || var20 || !var16 && !var19 && var14 < 3.25;
                     boolean var22 = var21 || this.a(var1, var12, var10.Eb());
                     if (var22) {
                        double var23 = var14 - (var12.isIgnited() ? 2.0 : 0.0) + (var16 ? 0.35 : 0.0);
                        if (var4 == null || var23 < var4.cCN) {
                           var4 = new oU(var13, var23, var16);
                        }
                     }
                  }
               }
            }
         }

         return var4;
      }
   }

   static boolean a(boolean var0, boolean var1) {
      return !var0;
   }

   static boolean a(boolean var0, boolean var1, boolean var2, boolean var3) {
      return var0 && var1 && (!var2 || var3);
   }

   private void a(ud var1, Player var2, Player var3, nM var4, oR var5, oU var6, long var7) {
      this.a(var1, var2, var6.cCM, var5, 0.34);
      var5.czQ.a(var2, this.a(var2, var3, var4, var5, var7, false), var4.uR(), var4.vw(), var7, oD.COMBAT);
      int var9 = var4.vs();
      if (var9 > 0 && var7 >= var5.cAu) {
         var5.cAu = var7 + 350L;
         if (var5.czO.nextInt(100) < var9 && this.a(var2, Material.OBSIDIAN, 5, var4.vu(), var5)) {
            Block var10 = this.b(var2, var6.cCM.getBlock());
            if (var10 != null && !(a(var2.getEyeLocation(), var10) > 4.4)) {
               pT var11 = this.cyh.a(var5.czL, var2, var10, Material.OBSIDIAN);
               if (var11 != null) {
                  double var12 = var5.czQ.a(var2, var11.Ge(), var4.uR(), var4.vw(), var7, oD.PLACEMENT);
                  if (var12 <= 2.1 && var5.czQ.a(var2, var11.Ge(), 2.3) && this.cyh.a(var2, var11)) {
                     this.cyh.a(var5.czL, var2, var11, var4.vu(), 100L);
                  }
               }
            }
         }
      }
   }

   private oI b(Player var1, Player var2, oR var3, long var4) {
      Location var6 = var1.getLocation();
      Location var7 = var2.getLocation();
      Vector var8 = var6.toVector();
      Vector var9 = var7.toVector();
      Block var10 = var6.getBlock();
      Vector var11 = var8.clone().subtract(var9).setY(0.0);
      if (var11.lengthSquared() > 1.0E-6) {
         var11.normalize();
      }

      Vector var12 = var9.clone().subtract(var8).setY(0.0);
      if (var12.lengthSquared() > 1.0E-6) {
         var12.normalize();
      }

      double var13 = var7.getY() - var6.getY();
      Vector var15 = Math.abs(var13) >= 0.85 && var12.lengthSquared() > 1.0E-6 ? var12 : var11;
      Vector var16 = new Vector();
      Location var17 = var3.cBW;
      boolean var18 = var3.cBV > 0L && var4 - var3.cBV <= 2600L && var17 != null;
      if (var18) {
         var16 = var8.clone().subtract(var17.toVector()).setY(0.0);
         if (var16.lengthSquared() > 1.0E-6) {
            var16.normalize();
         }
      }

      int var19 = 0;
      Vector var20 = null;
      boolean var21 = false;
      double var22 = -Double.MAX_VALUE;

      for (BlockFace var25 : cyf) {
         Vector var26 = new Vector((double)var25.getModX(), 0.0, (double)var25.getModZ());
         Block var27 = var10.getRelative(var25);
         Block var28 = var27.getRelative(0, 1, 0);
         if (!var27.isPassable()) {
            var19++;
         }

         boolean var29 = var27.isPassable() && var28.isPassable() && var27.getRelative(0, -1, 0).getType().isSolid() && this.k(var27) && this.k(var28);
         Block var30 = var27.getRelative(0, 1, 0);
         Block var31 = var27.getRelative(0, 2, 0);
         boolean var32 = !var27.isPassable()
            && var27.getType().isSolid()
            && var10.getRelative(0, 2, 0).isPassable()
            && var30.isPassable()
            && var31.isPassable()
            && this.k(var30)
            && this.k(var31);
         if (var29 || var32) {
            double var33 = (var29 ? 7.0 : 5.0) + var26.dot(var15) * 3.0 + var26.dot(var16) * 4.0;
            Block var35 = var10.getRelative(var25, 2).getRelative(0, var32 ? 1 : 0, 0);
            if (var35.isPassable() && var35.getRelative(0, 1, 0).isPassable() && var35.getRelative(0, -1, 0).getType().isSolid()) {
               var33 += 2.5;
            }

            if (var33 > var22) {
               var22 = var33;
               var20 = var26;
               var21 = var32;
            }
         }
      }

      int var39 = var19;
      Vector var40 = null;
      double var41 = -Double.MAX_VALUE;

      for (BlockFace var44 : cyf) {
         if (var10.getRelative(var44).isPassable()) {
            Vector var46 = new Vector((double)var44.getModX(), 0.0, (double)var44.getModZ());
            boolean var48 = false;

            for (int var50 = 1; var50 <= 3; var50++) {
               Block var52 = var10.getRelative(var44, var50);
               Block var34 = var52.getRelative(0, 1, 0);
               Block var53 = var52.getRelative(0, -1, 0);
               if (!var52.isPassable() || !var34.isPassable() || !var53.getType().isSolid()) {
                  var39++;
                  var48 = true;
                  boolean var36 = !var52.isPassable()
                     && var52.getType().isSolid()
                     && var10.getRelative(var44, Math.max(0, var50 - 1)).getRelative(BlockFace.UP, 2).isPassable()
                     && var52.getRelative(0, 1, 0).isPassable()
                     && var52.getRelative(0, 2, 0).isPassable();
                  if (var36) {
                     double var37 = 5.0 - var50 * 0.55 + var46.dot(var15) * 3.0 + var46.dot(var16) * 4.0;
                     if (var37 > var41) {
                        var41 = var37;
                        var40 = var46;
                     }
                  }
                  break;
               }
            }

            if (!var48) {
               double var51 = 7.0 + var46.dot(var15) * 3.0 + var46.dot(var16) * 4.0;
               if (var51 > var41) {
                  var41 = var51;
                  var40 = var46;
               }
            }
         }
      }

      boolean var43 = var18 && var6.getY() + 0.45 < var17.getY();
      boolean var45 = qh.am(var2) && var7.getY() - var6.getY() >= 0.9;
      boolean var47 = var19 >= 2 && var40 != null && this.a(var1, var12, qh.am(var1)) == oJ.BLOCKED;
      boolean var49 = var19 >= 3 || var19 >= 2 && var43 || var47 || var39 >= 3 && (var43 || var45);
      if (var49 && var19 < 3 && var40 != null) {
         var20 = var40;
         var21 = false;
      }

      return new oI(var49, var20, var21, var19);
   }

   private boolean b(ud var1, Player var2, Player var3, nM var4, oR var5, oI var6, long var7) {
      if (!var6.Dr()) {
         var5.czJ = false;
         return false;
      } else {
         if (var5.cBD == 0L) {
            var5.cBD = var7;
            var5.cBF = null;
            var5.cBE = 0L;
            var5.cAt = Math.min(var5.cAt, var7);
         }

         var5.czJ = true;

         label109: {
            boolean var23;
            try {
               if (var5.cAl != null) {
                  var5.cAl.cCd = true;
                  this.b(var1, var2, var3, var4, var5, var7);
                  return true;
               }

               if (var5.cAK) {
                  this.c(var1, var2, var3, var4, var5, var7);
                  if (var5.cAK) {
                     return true;
                  }
               }

               if (var7 < var5.cAt || var7 < var5.cAs) {
                  break label109;
               }

               double var9 = h(var2.getLocation(), var3.getLocation());
               oN var11 = this.a(var2, var3, var5, null);
               double var12 = var11 == null ? var9 : Math.max(var9, Math.min(9.5, a(var2.getEyeLocation(), var11.czh)));
               pO var14 = null;
               boolean var15 = true;
               if (var11 != null) {
                  pb var16 = this.a(var2, var3, var4, var5, var11, var12);
                  pc var17 = oY.b(var16, var5.czO.nextDouble());
                  var15 = var17.EE() == pe.CONTINUE;
                  if (var15) {
                     var14 = var17.EC();
                  }
               }

               if (!var15 || !this.a(var2, var3, var4, var5, var14, var7, true)) {
                  var5.cAt = var7 + this.a(var5, false);
                  break label109;
               }

               this.a(var5, var7);
               this.b(var1, var2, var3, var4, var5, var7);
               var23 = true;
            } finally {
               var5.czJ = false;
            }

            return var23;
         }

         this.a(var1, var2, var3, var4, var5, var6, false, var7);
         return true;
      }
   }

   private void a(ud var1, Player var2, Player var3, nM var4, oR var5, oI var6, boolean var7, long var8) {
      if (var5.cBD == 0L) {
         var5.cBD = var8;
         var5.cBF = null;
         var5.cBE = 0L;
      }

      this.d(var2, var5, var8);
      this.ai(var1);
      var1.NX().cancelNavigation();
      var5.cAs = Math.max(var5.cAs, var8 + 250L);
      double var10 = h(var2.getLocation(), var3.getLocation());
      boolean var12 = var2.getLocation().distance(var3.getLocation()) <= 3.2 && this.b(var2, var3, var5);
      boolean var13 = var7 || var8 - var5.cAn <= 650L || var10 < 4.1 && this.g(var3, var2);
      double var14 = var3.getLocation().getY() - var2.getLocation().getY();
      if (Math.abs(var14) >= 0.85) {
         tU var16 = this.cyi.a(var2, var3.getLocation(), var5.czR, tV.CART, var8);
         if (var16.NJ()) {
            var5.cBF = null;
            var5.cBE = 0L;
            if (var12) {
               this.a(var1, var2, var3, var4, var5, var8, false);
            }

            this.a(var1, var2, var16, var13 ? 0.25 : 0.22, var5, var8);
            var5.czQ.a(var2, this.a(var2, var3, var4, var5, var8, false), var4.uR(), var4.vw(), var8, oD.COMBAT);
            return;
         }
      }

      if (var6.Ds() != null) {
         var5.cBF = null;
         var5.cBE = 0L;
         if (var12) {
            this.a(var1, var2, var3, var4, var5, var8, false);
         }

         if (var6.Dt()) {
            this.a(var1, var2, var6.Ds(), var5, var8);
         } else {
            this.a(var1, var2, var6.Ds(), var13 ? 0.27 : 0.24, var5);
         }
      } else {
         Vector var20 = var2.getLocation().toVector().subtract(var3.getLocation().toVector()).setY(0.0);
         if (var20.lengthSquared() < 1.0E-6) {
            var20 = var2.getLocation().getDirection().setY(0.0).multiply(-1.0);
         }

         if (var20.lengthSquared() > 1.0E-6) {
            var20.normalize();
            Location var17 = var2.getLocation().add(var20.clone().multiply(6.0));
            tU var18 = this.cyi.a(var2, var17, var5.czR, tV.CART, var8);
            if (var18.NJ()) {
               var5.cBF = null;
               var5.cBE = 0L;
               if (var12) {
                  this.a(var1, var2, var3, var4, var5, var8, false);
               }

               this.a(var2, var18, var13 ? 0.27 : 0.24, var5, var8);
               return;
            }
         }

         var2.setSprinting(false);
         long var21 = Math.max(0L, var8 - var5.cBD);
         boolean var19 = var4.uX() && this.b(var2, var5, var8) && this.a(var2, Material.ENDER_PEARL, var4.vu(), var5);
         if (var19 && (var7 || var21 >= 650L)) {
            if (var5.cBE == 0L) {
               var5.cBE = var8;
               var5.cBF = this.d(var2, var3);
               var5.czQ.reset();
            }

            if (var5.cBF != null && this.a(var2, var5.cBF, var4, var5, var8)) {
               var5.cAs = var8 + 500L;
               var5.cBE = 0L;
               var5.cBF = null;
            } else if (var8 - var5.cBE > 1100L) {
               var5.cBE = 0L;
               var5.cBF = null;
            }
         } else {
            if (var12) {
               this.g(var1, var2, var3, var4, var5, var8);
            } else {
               this.b(var2, var4.vu(), var5);
               var5.czQ.a(var2, this.a(var2, var3, var4, var5, var8, false), var4.uR(), var4.vw(), var8, oD.COMBAT);
            }
         }
      }
   }

   private void a(Player var1, tU var2, double var3, oR var5, long var6) {
      if (var2.NL() && qh.am(var1) && var6 >= var5.cBC) {
         Vector var8 = var1.getVelocity();
         var8.setY(Math.max(0.42, var8.getY()));
         var1.setVelocity(var8);
         var5.cBC = var6 + 300L;
      }

      this.a(var1, var2.NK().multiply(var3), var3 >= 0.23, var5);
   }

   private void a(ud var1, Player var2, Vector var3, oR var4, long var5) {
      this.ai(var1);
      var1.NX().cancelNavigation();
      Vector var7 = var3.clone().setY(0.0).normalize();
      if (qh.am(var2) && var5 >= var4.cBC) {
         Vector var8 = var2.getVelocity();
         var8.setY(Math.max(0.42, var8.getY()));
         var2.setVelocity(var8);
         var4.cBC = var5 + 300L;
      }

      this.a(var2, var7.multiply(0.27), true, var4);
   }

   private Location d(Player var1, Player var2) {
      Vector var3 = var1.getLocation().toVector().subtract(var2.getLocation().toVector()).setY(0.0);
      if (var3.lengthSquared() < 1.0E-6) {
         var3 = var1.getLocation().getDirection().multiply(-1.0).setY(0.0);
      }

      var3.normalize();
      Vector var4 = new Vector(-var3.getZ(), 0.0, var3.getX());
      List var5 = List.of(
         var3,
         var3.clone().add(var4.clone().multiply(0.65)).normalize(),
         var3.clone().subtract(var4.clone().multiply(0.65)).normalize(),
         var4,
         var4.clone().multiply(-1.0),
         var3.clone().multiply(-1.0)
      );
      Location var6 = null;
      double var7 = -Double.MAX_VALUE;
      int var9 = var1.getLocation().getBlockY();

      for (Vector var11 : var5) {
         for (double var15 : new double[]{4.0, 5.5, 7.0}) {
            Location var17 = var1.getLocation().add(var11.clone().multiply(var15));

            for (int var18 = var9 + 6; var18 >= var9 + 1; var18--) {
               Location var19 = new Location(var1.getWorld(), Math.floor(var17.getX()) + 0.5, var18, Math.floor(var17.getZ()) + 0.5);
               if (this.ae(var19) && !(h(var19, var2.getLocation()) < 3.0)) {
                  Location var20 = var19.clone().add(0.0, 0.55, 0.0);
                  Vector var21 = this.f(var1.getEyeLocation(), var20);
                  if (var21 != null && this.a(var1.getEyeLocation(), var21, var20)) {
                     double var22 = h(var19, var2.getLocation()) * 1.8 + (var19.getY() - var9) * 1.4 - var15 * 0.18;
                     if (var22 > var7) {
                        var7 = var22;
                        var6 = var19;
                     }
                  }
               }
            }
         }
      }

      return var6;
   }

   private void f(oR var1) {
      var1.cBD = 0L;
      var1.cBE = 0L;
      var1.cBF = null;
   }

   private void a(ud var1, Player var2, Player var3, nM var4, oR var5, pi var6, long var7) {
      double var9 = h(var2.getLocation(), var3.getLocation());
      if (var4.uZ() && var9 <= 3.2 && this.b(var2, var3, var5)) {
         this.g(var1, var2, var3, var4, var5, var7);
      } else {
         boolean var11 = var7 - var5.cAo >= this.l(var4);
         if (!(var9 > 3.3800000000000003) || !var11 && var7 >= var5.cAp) {
            switch (var6) {
               case CREATE_SPACE:
               case EVADE_CART:
                  this.a(var1, var2, var3, var5, 0.24);
                  break;
               case CLOSE_DISTANCE:
                  this.b(var1, var2, var3, var5, 0.25);
                  break;
               case HOLD:
                  this.a(var1, var2, var3, var5, var9, 0.22);
            }

            var5.czQ.a(var2, this.a(var2, var3, var4, var5, var7, false), var4.uR(), var4.vw(), var7, oD.COMBAT);
         } else {
            if (var11 && var7 >= var5.cAp) {
               var5.cAp = var7 + 700L;
            }

            this.b(var1, var2, var3, var5, 0.25 + var4.uS() * 0.008);
            var5.czQ.a(var2, this.a(var2, var3, var4, var5, var7, false), var4.uR(), var4.vw(), var7, oD.COMBAT);
         }
      }
   }

   private long l(nM var1) {
      return Math.max(450L, 1150L - var1.uS() * 170L - var1.uR() * 100L);
   }

   private boolean a(ud var1, Player var2, Player var3, nM var4, oR var5, boolean var6, long var7) {
      if (!var4.uZ()) {
         var5.cAq = 0L;
         return false;
      } else {
         double var9 = h(var2.getLocation(), var3.getLocation());
         boolean var11 = this.b(var2, var3, var5);
         boolean var12 = var11 && (this.g(var3, var2) || var7 - var5.cAn <= 650L);
         boolean var13 = var7 - var5.cAo >= this.l(var4);
         boolean var14 = this.bs(var2) <= 9.0;
         boolean var15 = var7 < var5.cAq;
         boolean var16 = var7 < var5.cAp;
         boolean var17 = var6 && var7 >= var5.cAt;
         if (var15 && var6 && !var14 && var17) {
            var5.cAq = 0L;
            return false;
         } else {
            boolean var18 = oB.a(true, var11, var14, var6 && !var16, var17, Math.max(0.0, var9 - var5.czN.Ej()));
            if (!var15 && (var18 || oB.a(true, var11, var14, var12, var6 && !var16, var13, var9, var5.cAr, var7))) {
               long var19 = var5.czN.bc(1150L + var4.uS() * 350L + var5.czO.nextLong(451L));
               var5.cAq = var7 + var19;
               var5.cAr = var5.cAq + var5.czN.bc(Math.max(450L, 1450L - var4.uS() * 250L) + var5.czO.nextLong(501L));
               var15 = true;
               var5.czQ.reset();
            }

            if (!var15) {
               return false;
            } else if (!var14 && !(var9 > 7.25)) {
               if (var9 <= 3.2 && var11) {
                  this.g(var1, var2, var3, var4, var5, var7);
               } else {
                  this.b(var1, var2, var3, var5, 0.25 + var4.uS() * 0.009);
                  var5.czQ.a(var2, this.a(var2, var3, var4, var5, var7, false), var4.uR(), var4.vw(), var7, oD.COMBAT);
               }

               return true;
            } else {
               var5.cAq = 0L;
               return false;
            }
         }
      }
   }

   private Location a(Player var1, Player var2, nM var3, oR var4, long var5, boolean var7) {
      return var4.czQ.a(var1, var2, var3.uR(), var3.vw(), var5, var7);
   }

   private boolean g(ud var1, Player var2, Player var3, nM var4, oR var5, long var6) {
      return this.a(var1, var2, var3, var4, var5, var6, true);
   }

   private boolean a(ud var1, Player var2, Player var3, nM var4, oR var5, long var6, boolean var8) {
      if (var4 != null && var4.uZ() && !(var2.getLocation().distance(var3.getLocation()) > 3.2) && this.b(var2, var3, var5)) {
         this.bn(var2);
         this.b(var2, var4.vu(), var5);

         boolean var9;
         try {
            var9 = var2.getCooledAttackStrength(0.0F) >= 0.91F;
         } catch (Throwable var15) {
            var9 = var2.getAttackCooldown() >= 0.91F;
         }

         Location var10 = this.a(var2, var3, var4, var5, var6, var9);
         if (var10 == null) {
            return false;
         } else {
            double var11 = var5.czQ.a(var2, var10, var4.uR(), var4.vw(), var6, oD.COMBAT);
            double var13 = h(var2.getLocation(), var3.getLocation());
            if (!var9) {
               if (var8) {
                  this.a(var1, var2, var3, var5, var13, 0.2);
               }

               return false;
            } else if (!(var11 > 4.25) && var5.czQ.a(var2, var10, 4.5)) {
               if (this.cyg.BF().Db().g(var1, var2, var3, var4, var6)) {
                  var5.cAo = var6;
                  return true;
               } else {
                  return false;
               }
            } else {
               if (var8) {
                  this.a(var1, var2, var3, var5, var13, 0.2);
               }

               return false;
            }
         }
      } else {
         return false;
      }
   }

   private void h(ud var1, Player var2, Player var3, nM var4, oR var5, long var6) {
      double var8 = h(var2.getLocation(), var3.getLocation());
      boolean var10 = var6 - var5.cAn <= 500L || var8 < 2.35 && this.g(var3, var2);
      if (var10 || this.bs(var2) <= 9.0) {
         this.a(var1, var2, var3, var5, 0.22);
      } else if (var4.uS() < 2 && var6 >= var5.cAp) {
         this.a(var1, var2, var3, var5, var8, 0.19);
      } else if (var8 > 3.45) {
         this.b(var1, var2, var3, var5, 0.23);
      } else {
         this.a(var1, var2, var3, var5, var8, 0.19);
      }

      var5.czQ.a(var2, this.a(var2, var3, var4, var5, var6, false), var4.uR(), var4.vw(), var6, oD.COMBAT);
   }

   private boolean i(ud var1, Player var2, Player var3, nM var4, oR var5, long var6) {
      Location var8 = var2.getLocation();
      Location var9 = var3.getLocation();
      int var10 = var9.getBlockY() - var8.getBlockY();
      double var11 = var9.getY() - var8.getY();
      double var13 = h(var8, var9);
      boolean var15 = this.bq(var2);
      if (!pu.a(var10, var11, var13, var15, var3.isOnGround())) {
         var5.cBJ = 0L;
         var5.cBK = var8.getY();
         var5.cBL = null;
         return false;
      } else {
         this.a(var5, var8.getY(), var11, var6);
         tU var16 = this.cyi.a(var2, var9, var5.czR, tV.CART, var6);
         if (var16.NJ()) {
            var5.cBL = null;
            if (var11 > 0.85 && var16.NN() && var6 - var5.cBJ >= 1400L && this.b(var2, var9, var4, var5, var6)) {
               return true;
            } else {
               double var17 = var16.NM() ? 0.19 : (var15 ? 0.21 : 0.24);
               this.a(var1, var2, var16, var17, var5, var6);
               var5.czQ.a(var2, this.a(var2, var3, var4, var5, var6, false), var4.uR(), var4.vw(), var6, oD.COMBAT);
               return true;
            }
         } else {
            this.c(var2, var5);
            var5.czQ.a(var2, this.a(var2, var3, var4, var5, var6, false), var4.uR(), var4.vw(), var6, oD.COMBAT);
            if (var11 > 0.85 && var6 - var5.cBJ >= 950L) {
               this.b(var2, var9, var4, var5, var6);
            }

            return true;
         }
      }
   }

   private void a(oR var1, double var2, double var4, long var6) {
      if (var1.cBJ == 0L) {
         var1.cBJ = var6;
         var1.cBK = var2;
      } else {
         boolean var8 = var4 > 0.0 ? var2 >= var1.cBK + 0.45 : var2 <= var1.cBK - 0.45;
         if (var8) {
            var1.cBJ = var6;
            var1.cBK = var2;
         }
      }
   }

   private boolean b(Player var1, Location var2, nM var3, oR var4, long var5) {
      if (var3.uX() && this.b(var1, var4, var5) && this.a(var1, Material.ENDER_PEARL, var3.vu(), var4)) {
         if (var4.cBL == null) {
            var4.cBL = this.d(var2.clone().add(0.0, 0.1, 0.0), 2);
         }

         if (var4.cBL != null && this.a(var1, var4.cBL, var3, var4, var5)) {
            var4.cAs = var5 + 450L;
            var4.cBJ = 0L;
            var4.cBK = var1.getLocation().getY();
            var4.cBL = null;
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private void a(ud var1, Player var2, tU var3, double var4, oR var6, long var7) {
      this.ai(var1);
      var1.NX().cancelNavigation();
      boolean var9 = qh.am(var2);
      if (var9 && var3.NL() && var7 >= var6.cBC) {
         Vector var10 = var2.getVelocity();
         var10.setY(Math.max(0.42, var10.getY()));
         var2.setVelocity(var10);
         var6.cBC = var7 + 300L;
      }

      boolean var11 = pu.a(var4, this.bq(var2), var3.NN(), var3.NM());
      this.a(var2, var3.NK().multiply(var4), var11, var6);
      if (var3.NM()) {
         var2.setSprinting(false);
      }
   }

   private void a(ud var1, Player var2, Location var3, oR var4) {
      Vector var5 = var3.toVector().subtract(var2.getLocation().toVector()).setY(0.0);
      if (!(var5.lengthSquared() < 0.02)) {
         this.a(var1, var2, var5.normalize(), 0.22 * var4.czN.Ee(), var4);
      }
   }

   private void a(Player var1, Location var2, oR var3) {
      Vector var4 = var2.toVector().subtract(var1.getLocation().toVector()).setY(0.0);
      if (!(var4.lengthSquared() < 0.01)) {
         Vector var5 = new Vector(-var4.getZ(), 0.0, var4.getX()).normalize().multiply(var3.czI * 0.12);
         this.a(var1, var5, false, var3);
      }
   }

   private void a(ud var1, Player var2, Player var3, oR var4, double var5) {
      Vector var7 = var2.getLocation().toVector().subtract(var3.getLocation().toVector()).setY(0.0);
      if (var7.lengthSquared() < 0.01) {
         var7 = var2.getLocation().getDirection().multiply(-1.0).setY(0.0);
      }

      Vector var8 = new Vector(-var7.getZ(), 0.0, var7.getX());
      if (var8.lengthSquared() > 0.01) {
         var8.normalize().multiply(0.28 * var4.czI);
         var7.normalize().add(var8).normalize();
      }

      this.a(var1, var2, var7, var5 * var4.czN.Ee(), var4);
   }

   private void b(ud var1, Player var2, Player var3, oR var4, double var5) {
      Vector var7 = var3.getLocation().toVector().subtract(var2.getLocation().toVector()).setY(0.0);
      this.a(var1, var2, var7, var5 * var4.czN.Ee(), var4);
   }

   private void a(ud var1, Player var2, Player var3, oR var4, double var5, double var7) {
      Vector var9 = var3.getLocation().toVector().subtract(var2.getLocation().toVector()).setY(0.0);
      if (!(var9.lengthSquared() < 0.01)) {
         var9.normalize();
         Vector var10 = new Vector(-var9.getZ(), 0.0, var9.getX()).multiply(var4.czI);
         double var11 = var5 - var4.czN.Ed();
         Vector var13 = var10.multiply(0.8).add(var9.multiply(d(var11 * 0.24, -0.65, 0.65))).normalize();
         this.a(var1, var2, var13, var7 * var4.czN.Ee(), var4);
      }
   }

   private void a(ud var1, Player var2, Location var3, oR var4, double var5) {
      Vector var7 = var2.getLocation().toVector().subtract(var3.toVector()).setY(0.0);
      if (var7.lengthSquared() < 0.01) {
         var7 = new Vector((double)var4.czI, 0.0, 1.0);
      }

      Vector var8 = new Vector(-var7.getZ(), 0.0, var7.getX());
      if (var8.lengthSquared() > 0.01) {
         var7.normalize().multiply(0.78).add(var8.normalize().multiply(0.34 * var4.czI));
      }

      this.a(var1, var2, var7, var5 * var4.czN.Ee(), var4);
   }

   private void a(ud var1, Player var2, Vector var3, double var4, oR var6) {
      boolean var7 = qh.am(var2);
      if (pu.b(var6.cBB, var7) != pv.PRESERVE_RAW) {
         if (qi.g1(var2)) {
            nM var17 = var1.ah(nM.class);
            if (var17 != null && !(var3.lengthSquared() < 1.0E-6)) {
               Vector var9 = var3.clone().setY(0.0).normalize();
               Vector var18 = var2.getEyeLocation().getDirection().setY(0.0);
               if (var18.lengthSquared() < 1.0E-6) {
                  var18 = var9.clone();
               } else {
                  var18.normalize();
               }

               Vector var19 = new Vector(-var18.getZ(), 0.0, var18.getX());
               qi.a(
                  var1,
                  var2,
                  var2.getLocation().add(var9),
                  var17,
                  new qj(var9.dot(var18), var9.dot(var19), var4 >= 0.23),
                  1,
                  var6.czN.Ee(),
                  var6.eating || var6.cAK || var6.cBr > 0L,
                  System.currentTimeMillis()
               );
            }
         } else {
            this.ai(var1);
            var1.NX().cancelNavigation();
            if (!(var3.lengthSquared() < 1.0E-6)) {
               var3 = var3.clone().setY(0.0).normalize();
               long var8 = System.currentTimeMillis();
               Location var10 = var2.getLocation().add(var3.clone().multiply(6.0));
               tU var11 = this.cyi.a(var2, var10, var6.czR, tV.CART, var8);
               if (var11.NJ()) {
                  var3 = var11.NK();
                  if (var11.NN()) {
                     var4 *= 0.92;
                  }
               } else if (var11.NO() == tW.BLOCKED) {
                  this.c(var2, var6);
                  return;
               }

               oJ var12 = this.a(var2, var3, var7);
               if (var7 && var11.NL()) {
                  var12 = oJ.JUMP;
               }

               if (var7 && var12 == oJ.JUMP && var8 >= var6.cBC) {
                  Vector var13 = var2.getVelocity();
                  var13.setY(Math.max(0.42, var13.getY()));
                  var2.setVelocity(var13);
                  var6.cBC = var8 + 300L;
               } else if (var7 && var12 != oJ.SAFE) {
                  this.cyi.a(var6.czR);
                  this.c(var2, var6);
                  return;
               }

               boolean var20 = this.bq(var2) || var11.NN();
               if (var20) {
                  var4 = Math.min(var4, 0.205);
               }

               Vector var14 = var3.clone().multiply(var4);
               boolean var15 = !var20 && var4 >= 0.23;
               this.a(var2, var14, var15, var6);
            }
         }
      }
   }

   private oJ a(Player var1, Vector var2, boolean var3) {
      if (var2 != null && !(var2.lengthSquared() < 1.0E-6)) {
         Vector var4 = var2.clone().setY(0.0).normalize();
         Block var5 = var1.getLocation().add(var4.multiply(0.72)).getBlock();
         Block var6 = var5.getRelative(0, 1, 0);
         if (!var5.isPassable() || !var6.isPassable()) {
            Block var10 = var5.getRelative(0, 1, 0);
            Block var11 = var5.getRelative(0, 2, 0);
            return !var5.isPassable()
                  && var5.getType().isSolid()
                  && var1.getLocation().getBlock().getRelative(0, 2, 0).isPassable()
                  && var10.isPassable()
                  && var11.isPassable()
                  && this.k(var10)
                  && this.k(var11)
               ? oJ.JUMP
               : oJ.BLOCKED;
         } else if (!var3) {
            return oJ.SAFE;
         } else {
            Block var7 = var5.getRelative(0, -1, 0);
            if (var7.getType().isSolid() && this.k(var5) && this.k(var6)) {
               return oJ.SAFE;
            } else {
               Block var8 = var7.getRelative(0, -1, 0);
               boolean var9 = var7.isPassable() && var8.getType().isSolid() && this.k(var5) && this.k(var6) && this.k(var7) && this.k(var8);
               return var9 ? oJ.SAFE : oJ.DROP;
            }
         }
      } else {
         return oJ.BLOCKED;
      }
   }

   private void a(Player var1, Vector var2, boolean var3, oR var4) {
      boolean var5 = qh.am(var1);
      pv var6 = pu.b(var4.cBB, var5);
      if (var6 != pv.PRESERVE_RAW) {
         if (var2 != null && !(var2.lengthSquared() < 1.0E-8)) {
            Vector var7 = var1.getVelocity();
            double var8;
            if (var6 == pv.BLEND) {
               double var10 = pu.be(var4.cBB);
               var7.setX(var7.getX() * (1.0 - var10) + var2.getX() * var10);
               var7.setZ(var7.getZ() * (1.0 - var10) + var2.getZ() * var10);
               var8 = pu.bf(var4.cBB);
            } else {
               var7.setX(var7.getX() * 0.18 + var2.getX());
               var7.setZ(var7.getZ() * 0.18 + var2.getZ());
               var8 = var3 ? 0.286 : 0.216;
            }

            double var14 = Math.hypot(var7.getX(), var7.getZ());
            if (var14 > var8) {
               double var12 = var8 / var14;
               var7.setX(var7.getX() * var12);
               var7.setZ(var7.getZ() * var12);
            }

            var1.setVelocity(var7);
            var1.setSprinting(var6 == pv.NORMAL && var3);
         } else {
            this.c(var1, var4);
         }
      }
   }

   private void c(Player var1, oR var2) {
      if (var1 != null) {
         boolean var3 = qh.am(var1);
         if (pu.b(var2.cBB, var3) != pv.PRESERVE_RAW) {
            Vector var4 = var1.getVelocity();
            var4.setX(var4.getX() * 0.12);
            var4.setZ(var4.getZ() * 0.12);
            var1.setVelocity(var4);
            var1.setSprinting(false);
         }
      }
   }

   private void b(Player var1, nM var2, oR var3, long var4) {
      if (var2.tU()) {
         var3.cAJ = 0L;
      } else {
         ItemStack var6 = var1.getInventory().getItemInOffHand();
         if (var2.wj() > 0 && "totem".equalsIgnoreCase(var2.wi())) {
            if (var6.getType() == Material.TOTEM_OF_UNDYING) {
               var3.v(var6);
               var3.cAJ = 0L;
            } else if (!var2.ai(var4) && var6.getType() == Material.AIR) {
               if (var3.cAJ == 0L) {
                  var3.cAJ = var4 + 100L + var3.czO.nextLong(151L);
               } else if (var4 >= var3.cAJ) {
                  var3.cAJ = 0L;
                  if (var2.vu()) {
                     var1.getInventory().setItemInOffHand(this.a(var1, var3, Material.TOTEM_OF_UNDYING));
                  } else {
                     for (int var7 = 0; var7 < var1.getInventory().getStorageContents().length; var7++) {
                        ItemStack var8 = var1.getInventory().getItem(var7);
                        if (var8 != null && var8.getType() == Material.TOTEM_OF_UNDYING) {
                           ItemStack var9 = var8.clone();
                           var9.setAmount(1);
                           var1.getInventory().setItemInOffHand(var9);
                           if (var8.getAmount() <= 1) {
                              var1.getInventory().setItem(var7, null);
                           } else {
                              var8.setAmount(var8.getAmount() - 1);
                              var1.getInventory().setItem(var7, var8);
                           }

                           return;
                        }
                     }
                  }
               }
            }
         } else {
            var3.cAJ = 0L;
            if (var6.getType() == Material.TOTEM_OF_UNDYING) {
               var1.getInventory().setItemInOffHand(null);
            }
         }
      }
   }

   private boolean j(ud var1, Player var2, Player var3, nM var4, oR var5, long var6) {
      if (var5.cBr > 0L) {
         double var12 = h(var2.getLocation(), var3.getLocation());
         if (!(var12 <= 4.25) && (!(var12 <= 5.0) || !this.g(var3, var2)) && var6 - var5.cAn > 450L) {
            return this.a(var1, var2, var5, var6);
         } else {
            this.d(var2, var5);
            var5.cAC = var6 + 1250L;
            var5.cAp = Math.max(var5.cAp, var6 + 1100L);
            var5.cAq = Math.max(var5.cAq, var6 + 1100L);
            var5.cAt = Math.min(var5.cAt, var6);
            return false;
         }
      } else {
         double var8 = h(var2.getLocation(), var3.getLocation());
         boolean var10 = qh.am(var2) && !var4.cee;
         boolean var11 = var10 && var8 >= 5.0 && var6 - var5.cAn >= 450L && pP.u(var6, var5.cAC);
         return var11 && this.c(var2, var4, var5, var6) ? this.a(var1, var2, var5, var6) : false;
      }
   }

   private boolean c(Player var1, nM var2, oR var3, long var4) {
      ArrayList var6 = new ArrayList(3);
      if (!this.a(var1, PotionEffectType.FIRE_RESISTANCE)) {
         var6.add(PotionEffectType.FIRE_RESISTANCE);
      }

      if (!this.a(var1, PotionEffectType.SPEED)) {
         var6.add(PotionEffectType.SPEED);
      }

      if (!this.a(var1, PotionEffectType.STRENGTH)) {
         var6.add(PotionEffectType.STRENGTH);
      }

      if (var6.isEmpty()) {
         return false;
      } else {
         for (PotionEffectType var8 : var6) {
            boolean var9 = false;

            for (ItemStack var13 : var1.getInventory().getContents()) {
               if (this.a(var13, var8)) {
                  var9 = true;
                  break;
               }
            }

            if (!var9) {
               return false;
            }
         }

         this.bn(var1);
         this.b(var1, var2.vu(), var3);
         int var14 = var1.getInventory().getHeldItemSlot();
         ItemStack var15 = var1.getInventory().getItemInMainHand();
         ArrayList var16 = new ArrayList(var6.size());

         for (PotionEffectType var18 : var6) {
            ItemStack var19 = this.a(var1, var18, var2.vu());
            if (var19 == null) {
               return false;
            }

            var16.add(var19);
         }

         var3.cBs = List.copyOf(var6);
         var3.cBt = List.copyOf(var16);
         var3.cBu.clear();
         var3.cBv = 0;
         var3.cBr = var4;
         var3.cBw = var4;
         var3.cBx = 0L;
         var3.cBy = var2.vu();
         var3.cBz = var14;
         var3.cBA = var15 == null ? null : var15.clone();
         return true;
      }
   }

   private boolean a(ud var1, Player var2, oR var3, long var4) {
      this.a(var1, var2, var3);
      var2.setRotation(var2.getLocation().getYaw(), 90.0F);
      if (var3.cBv < var3.cBt.size() && var4 >= var3.cBw) {
         ItemStack var6 = var3.cBt.get(var3.cBv);
         PotionEffectType var7 = var3.cBs.get(var3.cBv);
         PotionEffect var8 = this.b(var6, var7);
         if (var8 == null || !this.a(var2, var6, var3)) {
            this.d(var2, var3);
            var3.cAC = var4 + 4000L;
            return false;
         }

         var3.cBu.add(var8);
         var3.cBv++;
         var3.cBw = var4 + 100L;
         if (var3.cBv >= var3.cBt.size()) {
            var3.cBx = var4 + 350L;
         }
      }

      if (var3.cBx > 0L && var4 >= var3.cBx) {
         for (PotionEffect var10 : var3.cBu) {
            var2.addPotionEffect(
               new PotionEffect(var10.getType(), var10.getDuration(), var10.getAmplifier(), var10.isAmbient(), var10.hasParticles(), var10.hasIcon()), true
            );
         }

         this.d(var2, var3);
         var3.cAC = var4 + 500L;
      }

      return true;
   }

   private ItemStack a(Player var1, PotionEffectType var2, boolean var3) {
      for (int var4 = 0; var4 < var1.getInventory().getStorageContents().length; var4++) {
         ItemStack var5 = var1.getInventory().getItem(var4);
         if (this.a(var5, var2)) {
            ItemStack var6 = var5.clone();
            var6.setAmount(1);
            if (!var3) {
               if (var5.getAmount() <= 1) {
                  var1.getInventory().setItem(var4, null);
               } else {
                  var5.setAmount(var5.getAmount() - 1);
                  var1.getInventory().setItem(var4, var5);
               }
            }

            return var6;
         }
      }

      return null;
   }

   private boolean a(Player var1, ItemStack var2, oR var3) {
      var1.getInventory().setItemInMainHand(var2.clone());

      try {
         ThrownPotion var4 = var1.launchProjectile(ThrownPotion.class, new Vector(0.0, -0.55, 0.0));
         if (var4 == null || !var4.isValid()) {
            if (var4 != null) {
               var4.remove();
            }

            return false;
         }

         var4.setItem(var2.clone());
         var4.setSilent(true);
      } catch (RuntimeException var5) {
         return false;
      }

      float var6 = 0.4F / (var3.czO.nextFloat() * 0.4F + 0.8F);
      var1.getWorld().playSound(var1.getLocation(), Sound.ENTITY_SPLASH_POTION_THROW, SoundCategory.PLAYERS, 0.5F, var6);
      return true;
   }

   private void d(Player var1, oR var2) {
      if (var1 != null && var1.isValid() && !var2.cBy) {
         for (int var3 = var2.cBv; var3 < var2.cBt.size(); var3++) {
            var1.getInventory().addItem(new ItemStack[]{var2.cBt.get(var3).clone()});
         }
      }

      if (var1 != null && var1.isValid() && var2.cBz >= 0 && var2.cBz < 9) {
         var1.getInventory().setItem(var2.cBz, var2.cBA == null ? null : var2.cBA.clone());
         var1.getInventory().setHeldItemSlot(var2.cBz);
      }

      var2.cBs = List.of();
      var2.cBt = List.of();
      var2.cBu.clear();
      var2.cBv = 0;
      var2.cBr = 0L;
      var2.cBw = 0L;
      var2.cBx = 0L;
      var2.cBy = false;
      var2.cBz = -1;
      var2.cBA = null;
   }

   private boolean d(oR var1, long var2) {
      return var1.cBh > 0L && var2 - var1.cBh > 850L;
   }

   private void e(oR var1, long var2) {
      var1.cBg = null;
      var1.cBr = 0L;
      this.h(var1);
      var1.cAC = var2 + 4000L;
   }

   private float g(oR var1) {
      return 87.0F + var1.czO.nextFloat() * 1.8F;
   }

   private boolean a(ud var1, Player var2, nM var3, oR var4) {
      this.a(var1, var2, var4);
      float var5 = var4.cBl <= 0 ? var2.getLocation().getPitch() : var4.cBk;
      float var6 = pP.c(var5, var4.cBj, 42.0F + var3.uR() * 3.0F);
      var4.cBk = var6;
      var4.cBl++;
      var2.setRotation(var2.getLocation().getYaw(), var6);
      return pP.d(var6, var4.cBj, 1.25F);
   }

   private void a(ud var1, Player var2, oR var3) {
      this.ai(var1);
      var1.NX().cancelNavigation();
      var2.setSprinting(false);
      if (pu.b(var3.cBB, qh.am(var2)) != pv.PRESERVE_RAW) {
         Vector var4 = var2.getVelocity();
         var4.setX(0.0);
         var4.setZ(0.0);
         var2.setVelocity(var4);
      }
   }

   private void h(oR var1) {
      var1.cBh = 0L;
      var1.cBi = 0L;
      var1.cBj = 0.0F;
      var1.cBk = 0.0F;
      var1.cBl = 0;
      var1.czQ.reset();
   }

   private void bh(Player var1) {
      if (var1 != null) {
         var1.setGravity(true);
         if (var1.isFlying()) {
            var1.setFlying(false);
         }

         var1.removePotionEffect(PotionEffectType.LEVITATION);
         var1.removePotionEffect(PotionEffectType.SLOW_FALLING);
      }
   }

   private void bi(Player var1) {
      if (var1.getLevel() != 0 || var1.getTotalExperience() != 0 || var1.getExp() != 0.0F) {
         var1.setLevel(0);
         var1.setExp(0.0F);
         var1.setTotalExperience(0);
      }
   }

   private void a(Player var1, nM var2, long var3) {
      if (var1 != null && var2 != null && var2.cee) {
         long var5 = Math.max(0L, var3 - var2.cef);
         Vector var7 = var1.getVelocity();
         boolean var8 = qh.am(var1);
         if (pu.a(var5, var8, var7.getX(), var7.getY(), var7.getZ())) {
            var2.wX();
            var2.cew = false;
            var2.cev = 0L;
         }
      }
   }

   private boolean a(Player var1, nM var2, oR var3, PotionEffectType var4, long var5) {
      ItemStack var7 = var1.getInventory().getItemInMainHand();
      if (var7 != null && var7.getType() == Material.SPLASH_POTION) {
         ItemStack var8 = var7.clone();
         var8.setAmount(1);
         PotionEffect var9 = this.b(var8, var4);
         if (var9 == null) {
            return false;
         } else {
            Location var10 = var1.getLocation().add(0.0, 0.05, 0.0);
            Vector var11 = var10.toVector().subtract(var1.getEyeLocation().toVector());
            if (var11.lengthSquared() < 0.01) {
               return false;
            } else {
               ThrownPotion var12;
               try {
                  var12 = var1.launchProjectile(ThrownPotion.class, var11.normalize().multiply(0.72));
                  if (var12 == null) {
                     return false;
                  }

                  var12.setItem(var8.clone());
               } catch (RuntimeException var14) {
                  return false;
               }

               if (!var2.vu() && !this.b(var1, Material.SPLASH_POTION)) {
                  var12.remove();
                  return false;
               } else {
                  var1.swingMainHand();
                  var1.getWorld().playSound(var1.getLocation(), Sound.ENTITY_SPLASH_POTION_THROW, 0.65F, 0.96F + var3.czO.nextFloat() * 0.08F);
                  UUID var13 = var12.getUniqueId();
                  this.cyn.put(var13, var3.czL);
                  var3.cBm = var13;
                  var3.cBn = var9;
                  var3.cBo = var5;
                  var3.cBp = 0L;
                  var3.cBq = 0.0;
                  return true;
               }
            }
         }
      } else {
         return false;
      }
   }

   private boolean a(Player var1, PotionEffectType var2, int var3) {
      int var4 = -1;

      for (int var5 = 0; var5 < var1.getInventory().getStorageContents().length; var5++) {
         ItemStack var6 = var1.getInventory().getItem(var5);
         if (this.a(var6, var2)) {
            var4 = var5;
            break;
         }
      }

      if (var4 < 0) {
         return false;
      } else if (var4 < 9) {
         var1.getInventory().setHeldItemSlot(var4);
         return true;
      } else {
         int var7 = ad(var3, 0, 8);
         ItemStack var8 = var1.getInventory().getItem(var7);
         var1.getInventory().setItem(var7, var1.getInventory().getItem(var4));
         var1.getInventory().setItem(var4, var8);
         var1.getInventory().setHeldItemSlot(var7);
         return true;
      }
   }

   private boolean a(ItemStack var1, PotionEffectType var2) {
      return var1 != null && var1.getType() == Material.SPLASH_POTION && var1.getItemMeta() instanceof PotionMeta var3
         ? var3.getCustomEffects().stream().anyMatch(var1x -> var1x.getType().equals(var2))
         : false;
   }

   private PotionEffect b(ItemStack var1, PotionEffectType var2) {
      return var1 != null && var1.getType() == Material.SPLASH_POTION && var2 != null && var1.getItemMeta() instanceof PotionMeta var3
         ? var3.getCustomEffects().stream().filter(var1x -> var1x.getType().equals(var2)).findFirst().orElse(null)
         : null;
   }

   private void g(Player var1, oR var2, long var3) {
      PotionEffect var5 = var2.cBn;
      if (var5 != null) {
         if (this.a(var1, var5.getType())) {
            this.a(var2, var3, true);
         } else if (var2.cBp > 0L && var3 - var2.cBp >= 50L) {
            int var6 = pP.a(var5.getDuration(), var2.cBq);
            if (var6 > 0) {
               var1.addPotionEffect(new PotionEffect(var5.getType(), var6, var5.getAmplifier(), var5.isAmbient(), var5.hasParticles(), var5.hasIcon()), true);
               this.a(var2, var3, true);
            } else {
               this.a(var2, var3, false);
            }
         } else {
            if (pP.b(var3, var2.cBo, 900L)) {
               this.a(var2, var3, false);
            }
         }
      }
   }

   private void a(oR var1, long var2, boolean var4) {
      if (var1.cBm != null) {
         this.cyn.remove(var1.cBm);
      }

      var1.cBm = null;
      var1.cBn = null;
      var1.cBo = 0L;
      var1.cBp = 0L;
      var1.cBq = 0.0;
      if (!var4) {
         var1.cBr = 0L;
      }

      var1.cAC = var4 ? var2 : Math.max(var1.cAC, var2 + 2000L);
   }

   private double a(Location var1, Player var2) {
      if (var1 != null && var1.getWorld() != null && var2 != null && var1.getWorld().equals(var2.getWorld())) {
         Location var3 = var2.getLocation().add(0.0, 0.9, 0.0);
         double var4 = var1.distance(var3);
         return Math.max(0.0, 1.0 - var4 / 4.0);
      } else {
         return 0.0;
      }
   }

   private boolean a(Player var1, PotionEffectType var2) {
      PotionEffect var3 = var1.getPotionEffect(var2);
      return var3 != null && var3.getDuration() > 200;
   }

   private boolean k(ud var1, Player var2, Player var3, nM var4, oR var5, long var6) {
      Material var8 = this.bo(var3);
      boolean var9 = var3.isHandRaised()
         && (var8 == Material.BOW || var8 == Material.CROSSBOW)
         && h(var2.getLocation(), var3.getLocation()) <= 10.5
         && this.b(var3, var2, var5);
      if (var9) {
         var5.cAw = var6;
      }

      boolean var10 = var6 - var5.cAw <= 500L;
      if (!var9 && !var10) {
         var5.cAy = null;
         var5.cAx = 0L;
         return false;
      } else {
         if (var5.cAy == null) {
            if (var6 < var5.cAv) {
               return false;
            }

            var5.cAv = var6 + 900L + var5.czO.nextLong(701L);
            int var11 = var4.vs();
            if (var11 <= 0 || var5.czO.nextInt(100) >= var11 || !this.a(var2, Material.OBSIDIAN, var4.vu(), var5)) {
               return false;
            }

            var5.cAy = this.b(var2, var3.getLocation().getBlock());
            var5.cAx = var6;
            if (var5.cAy == null) {
               return false;
            }
         }

         if (var6 - var5.cAx > 650L) {
            var5.cAy = null;
            var5.cAx = 0L;
            return false;
         } else if (!this.a(var2, Material.OBSIDIAN, 5, var4.vu(), var5)) {
            var5.cAy = null;
            return false;
         } else {
            pT var15 = this.cyh.a(var5.czL, var2, var5.cAy, Material.OBSIDIAN);
            if (var15 == null) {
               var5.cAy = this.b(var2, var3.getLocation().getBlock());
               return var5.cAy != null;
            } else {
               this.a(var1, var2, var3, var5, 0.18);
               double var12 = var5.czQ.a(var2, var15.Ge(), var4.uR(), var4.vw(), var6, oD.PLACEMENT);
               if (!(var12 > 2.3) && var5.czQ.a(var2, var15.Ge(), 2.5) && this.cyh.a(var2, var15)) {
                  boolean var14 = this.cyh.a(var5.czL, var2, var15, var4.vu(), 120L);
                  if (var14) {
                     var5.cAy = null;
                     var5.cAx = 0L;
                  }

                  return true;
               } else {
                  return true;
               }
            }
         }
      }
   }

   private boolean l(ud var1, Player var2, Player var3, nM var4, oR var5, long var6) {
      double var8 = h(var2.getLocation(), var3.getLocation());
      boolean var10 = var8 <= 4.25 && this.b(var2, var3, var5) && (this.g(var3, var2) || var6 - var5.cAn < 550L);
      if (!var10) {
         var5.cAB = null;
         var5.cAA = 0L;
         return false;
      } else {
         if (var5.cAB == null) {
            if (var6 < var5.cAz || !this.a(var2, Material.COBWEB, var4.vu(), var5)) {
               return false;
            }

            var5.cAz = var6 + 1250L + var5.czO.nextLong(1051L);
            int var11 = var4.vs();
            if (var11 <= 0 || var5.czO.nextInt(100) >= var11) {
               return false;
            }

            var5.cAB = this.e(var2, var3);
            var5.cAA = var6;
            if (var5.cAB == null) {
               return false;
            }
         }

         if (var6 - var5.cAA > 650L) {
            var5.cAB = null;
            var5.cAA = 0L;
            return false;
         } else {
            Block var16 = this.e(var2, var3);
            if (var16 != null && h(var16.getLocation().add(0.5, 0.0, 0.5), var5.cAB.getLocation().add(0.5, 0.0, 0.5)) > 1.25) {
               var5.cAB = var16;
               var5.cAA = var6;
            }

            if (!this.a(var2, Material.COBWEB, 5, var4.vu(), var5)) {
               var5.cAB = null;
               return false;
            } else {
               pT var12 = this.cyh.b(var5.czL, var2, var5.cAB, Material.COBWEB);
               if (var12 == null) {
                  var5.cAB = var16;
                  return var16 != null;
               } else {
                  this.a(var1, var2, var3, var5, 0.2);
                  double var13 = var5.czQ.a(var2, var12.Ge(), var4.uR(), var4.vw(), var6, oD.PLACEMENT);
                  if (!(var13 > 2.35) && var5.czQ.a(var2, var12.Ge(), 2.55) && this.cyh.a(var2, var12)) {
                     boolean var15 = this.cyh.a(var5.czL, var2, var12, var4.vu(), 200L);
                     if (var15) {
                        var5.cAB = null;
                        var5.cAA = 0L;
                        var5.cAt = Math.max(var5.cAt, var6 + 90L);
                     }

                     return true;
                  } else {
                     return true;
                  }
               }
            }
         }
      }
   }

   private Block e(Player var1, Player var2) {
      Vector var3 = var2.getVelocity().clone().setY(0.0);
      Location var4 = var2.getLocation().clone().add(var3.multiply(2.0));
      Vector var5 = var1.getLocation().toVector().subtract(var2.getLocation().toVector()).setY(0.0);
      if (var5.lengthSquared() > 1.0E-4) {
         var5.normalize();
      }

      List var6 = List.of(var4, var2.getLocation(), var2.getLocation().add(var5.multiply(0.65)));
      Block var7 = null;
      double var8 = Double.MAX_VALUE;

      for (Location var11 : var6) {
         Block var12 = var11.getBlock();
         if (var12.isReplaceable()
            && this.k(var12)
            && var12.getRelative(0, -1, 0).getType().isSolid()
            && !(a(var1.getEyeLocation(), var12) > 4.35)
            && !var12.getBoundingBox().overlaps(var1.getBoundingBox())) {
            double var13 = h(var12.getLocation().add(0.5, 0.0, 0.5), var4) + a(var1.getEyeLocation(), var12) * 0.08;
            if (var13 < var8) {
               var7 = var12;
               var8 = var13;
            }
         }
      }

      return var7;
   }

   private boolean a(Player var1, Player var2, nM var3, oR var4, double var5, long var7) {
      boolean var9 = var3.vf()
         && var3.vn() > 0
         && this.bj(var1) < 0
         && var7 >= var4.cAP
         && var7 >= var4.cAt
         && var5 >= 6.4
         && (!this.g(var2, var1) || var5 >= 8.0)
         && this.b(var1, var2, var4);
      if (!var9) {
         var4.cAR = 0L;
         return false;
      } else if (var4.cAR > 0L) {
         if (var7 < var4.cAR) {
            return false;
         } else {
            var4.cAR = 0L;
            return true;
         }
      } else if (var7 < var4.cAQ) {
         return false;
      } else {
         var4.cAQ = var7 + var4.czN.bc(750L + var4.czO.nextLong(751L));
         int var10 = 0;

         for (pO var14 : pO.values()) {
            if (this.a(var14, var3)) {
               var10 += Math.max(0, this.b(var14, var3));
            }
         }

         int var15 = var10 <= 0 ? 100 : (int)Math.round(var3.vn() * 100.0 / var10);
         double var16 = Math.max(0.01, Math.min(1.0, var15 / 100.0));
         if (var4.czO.nextDouble() >= var4.czN.y(var16)) {
            return false;
         } else {
            var4.cAR = var7 + var4.czN.a(50L, 220L, var4.czO.nextDouble());
            return var4.cAR <= var7;
         }
      }
   }

   private boolean b(oS var1, Player var2) {
      if (var1.cBX != pO.XBOW) {
         return true;
      } else {
         Block var3 = var1.cCK;
         Location var4 = this.c(var1, var2);
         return var3 != null
            && var3.getType() == Material.FIRE
            && var4 != null
            && this.a(var2.getEyeLocation(), var4, var3)
            && this.g(var2.getEyeLocation(), var4);
      }
   }

   private boolean a(Player var1, Player var2, nM var3, oR var4, oS var5) {
      if (var1.getWorld().equals(var2.getWorld()) && !var2.isDead() && var2.getGameMode() != GameMode.SPECTATOR) {
         if (var5.cCv == null || var1.getWorld().getEntity(var5.cCv) instanceof ExplosiveMinecart var7 && var7.isValid() && !var7.isDead() && !var7.isIgnited()
            )
          {
            if (var5.cBY.czp && this.k(var5.cBY.czh)) {
               if (!var5.cCt) {
                  pM var12 = var4.adaptiveMindGames
                     ? var4.cAj.a(150L, var1.getLocation().getX(), var1.getLocation().getZ())
                     : new pM(var2.getLocation().getX(), var2.getLocation().getY(), var2.getLocation().getZ(), 1.0, 0.0, 0.0);
                  Location var14 = var5.cBY.czh.getLocation().add(0.5, 0.0, 0.5);
                  if (Math.hypot(var14.getX() - var12.x(), var14.getZ() - var12.z()) > 3.15) {
                     oN var8 = this.a(var1, var2, var4, var5.cBX);
                     if (var8 == null || !this.a(var5, var8)) {
                        return false;
                     }

                     var5.cBY = var8;
                     var5.cCK = var8.czl;
                     var5.cCL = null;
                  }
               }

               if (var5.cBX == pO.CHAIN && var5.cCE) {
                  if (var5.cBY.czj == null || !this.k(var5.cBY.czj)) {
                     return false;
                  }

                  if (!var5.cCF) {
                     pM var13 = var4.adaptiveMindGames
                        ? var4.cAj.a(150L, var1.getLocation().getX(), var1.getLocation().getZ())
                        : new pM(var2.getLocation().getX(), var2.getLocation().getY(), var2.getLocation().getZ(), 1.0, 0.0, 0.0);
                     Location var15 = var5.cBY.czj.getLocation().add(0.5, 0.0, 0.5);
                     boolean var16 = Math.hypot(var15.getX() - var13.x(), var15.getZ() - var13.z()) > 3.15 || a(var1.getEyeLocation(), var5.cBY.czj) > 4.45;
                     if (var16) {
                        oH var9 = this.a(var2, var5);
                        boolean var10 = var3.va() && (var3.vu() || this.a(var1, Material.OBSIDIAN, false) > 0);
                        oN var11 = var9 == null ? null : this.a(var1, var2, var4, var5, var9, var10);
                        if (var11 == null) {
                           return false;
                        }

                        var5.cBY = var11;
                        var5.cCL = null;
                     }
                  }
               }

               return var5.DX() == oT.SHOOT_XBOW && !this.b(var5, var1) ? false : h(var1.getLocation(), var2.getLocation()) <= 20.0;
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean a(oS var1, oN var2) {
      return var1.cBZ.contains(oT.SUPPORT) == (var2.czi != null)
         && (var1.cBX == pO.CHAIN || var1.cBZ.contains(oT.SECONDARY_SUPPORT) == (var2.czk != null))
         && (var1.cBX != pO.BLOCK_CART || var1.cBZ.contains(oT.COVER) == (var2.czm != null))
         && (var1.cBX != pO.PEARL_CART || var2.czn != null);
   }

   private Location c(oS var1, Player var2) {
      UUID var3 = var1.cCg.isEmpty() ? null : var1.cCg.get(var1.cCg.size() - 1);
      Entity var4 = var3 == null ? null : var2.getWorld().getEntity(var3);
      return var4 != null && var4.isValid() && !var4.isDead() ? var4.getLocation().add(0.0, 0.35, 0.0) : var1.cBY.czh.getLocation().add(0.5, 0.4, 0.5);
   }

   private boolean a(Block var1, oM var2, oR var3) {
      return switch (var2) {
         case SUPPORT -> var1.getType() == Material.OBSIDIAN && this.cyh.a(var3.czL, var1);
         case RAIL -> Tag.RAILS.isTagged(var1.getType()) && this.cyh.a(var3.czL, var1);
         case CART -> false;
         case FIRE -> var1.getType() == Material.FIRE && this.cyh.a(var3.czL, var1);
      };
   }

   private long a(oS var1, oT var2) {
      if (var2 == oT.DRAW_BOW) {
         return var1.cCa.a(pp.FIRE_OR_RELEASE) * 50L;
      } else if (var1.cBX != pO.INSTA && var1.cBX != pO.PEARL_CART && var1.cBX != pO.BLOCK_CART || var2 != oT.SHOOT_BOW && var2 != oT.RAIL) {
         if (var1.cBX == pO.BLOCK_CART && var2 == oT.CART) {
            return 0L;
         } else if (var1.cBX == pO.XBOW && var2 == oT.FIRE) {
            return 0L;
         } else if (var1.cBX == pO.CHAIN && var2 == oT.WAIT_CHAIN_IMPACT) {
            return var1.cCa.a(pp.REACTION) * 50L;
         } else if (var1.cBX == pO.CHAIN && var2 == oT.SECONDARY_SUPPORT && var1.cBY.czk == null) {
            return 0L;
         } else if (var1.cBX == pO.PRE_RAIL && var2 == oT.SHOOT_BOW) {
            return 0L;
         } else {
            return var2 != oT.SHOOT_BOW && var2 != oT.SHOOT_XBOW ? var1.cCa.a(this.a(var2)) * 50L : 0L;
         }
      } else {
         return 0L;
      }
   }

   private pp a(oT var1) {
      return switch (var1) {
         case SUPPORT, SECONDARY_SUPPORT, COVER -> pp.BLOCK;
         case RAIL, SECONDARY_RAIL -> pp.RAIL;
         case CART, SECONDARY_CART -> pp.CART;
         case FIRE, SHOOT_BOW, SHOOT_XBOW -> pp.FIRE_OR_RELEASE;
         case LOAD_XBOW, DRAW_BOW -> pp.AIM;
         case THROW_PEARL, WAIT_PEARL -> pp.PEARL;
         case WAIT_CHAIN_IMPACT -> pp.REACTION;
         case EVADE -> pp.RECOVERY;
      };
   }

   private boolean a(pO var1, nM var2) {
      return switch (var1) {
         case INSTA -> var2.ve();
         case BLOCK_CART -> var2.vh();
         case CHAIN -> var2.vj();
         case PRE_RAIL -> var2.vd();
         case LEDGE -> var2.vi();
         case PRE_CART -> var2.vc();
         case XBOW -> var2.vf();
         case PEARL_CART -> var2.uX() && var2.vg();
      };
   }

   private int b(pO var1, nM var2) {
      return switch (var1) {
         case INSTA -> var2.vm();
         case BLOCK_CART -> var2.vp();
         case CHAIN -> var2.vr();
         case PRE_RAIL -> var2.vl();
         case LEDGE -> var2.vq();
         case PRE_CART -> var2.vk();
         case XBOW -> var2.vn();
         case PEARL_CART -> var2.vo();
      };
   }

   private boolean a(Player var1, Material var2, int var3, boolean var4, oR var5) {
      int var6 = this.c(var1, var2);
      if (var6 >= 0) {
         var5.v(var1.getInventory().getItem(var6));
         var1.getInventory().setHeldItemSlot(var6);
         return true;
      } else {
         int var7 = this.d(var1, var2);
         int var8 = ad(var3, 0, 8);
         if (var7 >= 0) {
            ItemStack var9 = var1.getInventory().getItem(var7);
            var5.v(var9);
            ItemStack var10 = var1.getInventory().getItem(var8);
            var1.getInventory().setItem(var8, var9);
            var1.getInventory().setItem(var7, var10);
            var1.getInventory().setHeldItemSlot(var8);
            return true;
         } else if (!var4) {
            return false;
         } else {
            var1.getInventory().setItem(var8, this.a(var1, var5, var2));
            var1.getInventory().setHeldItemSlot(var8);
            return true;
         }
      }
   }

   private void a(Player var1, Material var2, int var3, oR var4) {
      ItemStack var5 = var1.getInventory().getItem(var3);
      if (var5 != null && var5.getType() == var2) {
         var4.v(var5);
      }

      if (var5 == null || var5.getType() != var2 || var5.getAmount() <= 0) {
         var1.getInventory().setItem(var3, this.a(var1, var4, var2));
      }
   }

   private void a(Player var1, Material var2, oR var3) {
      ItemStack[] var4 = var1.getInventory().getStorageContents();

      for (ItemStack var8 : var4) {
         if (var8 != null && var8.getType() == var2 && var8.getAmount() > 0) {
            var3.v(var8);
            return;
         }
      }

      int var9 = -1;

      for (int var10 = 0; var10 < var4.length; var10++) {
         ItemStack var11 = var4[var10];
         if (var11 == null || var11.getType().isAir()) {
            var9 = var10;
            break;
         }
      }

      if (var9 < 0) {
         var9 = var2 == Material.ARROW ? 18 : 19;
      }

      var1.getInventory().setItem(var9, this.a(var1, var3, var2));
   }

   private ItemStack a(Player var1, oR var2, Material var3) {
      ItemStack var4 = var2.g(var1, var3);
      if (var4 != null) {
         ItemStack var6 = var4.clone();
         var6.setAmount(var3 == Material.TNT_MINECART ? 1 : Math.min(var3.getMaxStackSize(), Math.max(1, var6.getAmount())));
         return var6;
      } else {
         int var5 = var3 != Material.TNT_MINECART && var3.getMaxStackSize() != 1 ? Math.min(64, var3.getMaxStackSize()) : 1;
         return new ItemStack(var3, var5);
      }
   }

   private boolean a(Player var1, Material var2, boolean var3, oR var4) {
      return var3 || this.a(var1, var2, false) > 0;
   }

   private boolean a(Player var1, boolean var2, oR var3) {
      for (ItemStack var7 : var1.getInventory().getContents()) {
         if (var7 != null && var7.getType() == Material.BOW && var7.containsEnchantment(Enchantment.FLAME)) {
            var3.v(var7);
            return true;
         }
      }

      if (!var2) {
         return false;
      } else {
         ItemStack var8 = var3.czS.get(Material.BOW);
         return var8 != null && var8.containsEnchantment(Enchantment.FLAME);
      }
   }

   private int a(Player var1, Material var2, boolean var3) {
      if (var3) {
         return var2 == Material.TNT_MINECART ? 16 : 64;
      } else {
         int var4 = 0;

         for (ItemStack var8 : var1.getInventory().getContents()) {
            if (var8 != null && var8.getType() == var2) {
               var4 += var8.getAmount();
            }
         }

         return var4;
      }
   }

   private boolean a(Player var1, Material var2) {
      for (int var3 = 0; var3 < var1.getInventory().getStorageContents().length; var3++) {
         ItemStack var4 = var1.getInventory().getItem(var3);
         if (var4 != null && var4.getType() == var2 && var4.getAmount() > 0) {
            if (var4.getAmount() <= 1) {
               var1.getInventory().setItem(var3, null);
            } else {
               var4.setAmount(var4.getAmount() - 1);
               var1.getInventory().setItem(var3, var4);
            }

            return true;
         }
      }

      return false;
   }

   private boolean b(Player var1, Material var2) {
      int var3 = var1.getInventory().getHeldItemSlot();
      ItemStack var4 = var1.getInventory().getItem(var3);
      if (var4 != null && var4.getType() == var2 && var4.getAmount() > 0) {
         if (var4.getAmount() <= 1) {
            var1.getInventory().setItem(var3, null);
         } else {
            var4.setAmount(var4.getAmount() - 1);
            var1.getInventory().setItem(var3, var4);
         }

         return true;
      } else {
         return false;
      }
   }

   private int c(Player var1, Material var2) {
      for (int var3 = 0; var3 < 9; var3++) {
         ItemStack var4 = var1.getInventory().getItem(var3);
         if (var4 != null && var4.getType() == var2) {
            return var3;
         }
      }

      return -1;
   }

   private int d(Player var1, Material var2) {
      for (int var3 = 9; var3 < var1.getInventory().getStorageContents().length; var3++) {
         ItemStack var4 = var1.getInventory().getItem(var3);
         if (var4 != null && var4.getType() == var2) {
            return var3;
         }
      }

      return -1;
   }

   private int bj(Player var1) {
      for (int var2 = 0; var2 < 9; var2++) {
         ItemStack var3 = var1.getInventory().getItem(var2);
         if (var3 != null && var3.getType() == Material.CROSSBOW && var3.getItemMeta() instanceof CrossbowMeta var4 && var4.hasChargedProjectiles()) {
            return var2;
         }
      }

      return -1;
   }

   private void bk(Player var1) {
      int var2 = var1.getInventory().getHeldItemSlot();
      ItemStack var3 = var1.getInventory().getItem(var2);
      if (var3 != null && var3.getType() == Material.CROSSBOW && var3.getItemMeta() instanceof CrossbowMeta var4) {
         var4.setChargedProjectiles(List.of());
         var3.setItemMeta(var4);
         var1.getInventory().setItem(var2, var3);
      }
   }

   private void e(Player var1, Material var2) {
      int var3 = var1.getInventory().getHeldItemSlot();
      ItemStack var4 = var1.getInventory().getItem(var3);
      if (var4 != null && var4.getType() == var2) {
         ItemStack var5 = var4.damage(1, var1);
         var1.getInventory().setItem(var3, var5.isEmpty() ? null : var5);
      }
   }

   private boolean b(Player var1, boolean var2, oR var3) {
      for (int var4 = 0; var4 < 9; var4++) {
         ItemStack var5 = var1.getInventory().getItem(var4);
         if (var5 != null && var5.getType().name().endsWith("_SWORD")) {
            var3.v(var5);
            var1.getInventory().setHeldItemSlot(var4);
            return true;
         }
      }

      for (int var7 = 9; var7 < var1.getInventory().getStorageContents().length; var7++) {
         ItemStack var9 = var1.getInventory().getItem(var7);
         if (var9 != null && var9.getType().name().endsWith("_SWORD")) {
            var3.v(var9);
            ItemStack var6 = var1.getInventory().getItem(0);
            var1.getInventory().setItem(0, var9);
            var1.getInventory().setItem(var7, var6);
            var1.getInventory().setHeldItemSlot(0);
            return true;
         }
      }

      if (var2) {
         for (Entry var10 : var3.czS.entrySet()) {
            if (((Material)var10.getKey()).name().endsWith("_SWORD")) {
               var1.getInventory().setItem(0, ((ItemStack)var10.getValue()).clone());
               var1.getInventory().setHeldItemSlot(0);
               return true;
            }
         }
      }

      return false;
   }

   private int u(ItemStack var1) {
      int var2 = 0;
      if (var1 != null) {
         for (Entry var4 : var1.getEnchantments().entrySet()) {
            if (((Enchantment)var4.getKey()).getKey().getKey().equals("quick_charge")) {
               var2 = (Integer)var4.getValue();
               break;
            }
         }
      }

      return Math.max(5, 25 - var2 * 5);
   }

   private boolean bl(Player var1) {
      Method var2 = this.cyg.BT();
      if (var2 == null) {
         return false;
      } else {
         try {
            var2.invoke(var1, EquipmentSlot.HAND);
            return var1.getInventory().getItemInMainHand().getType() != Material.AIR;
         } catch (RuntimeException | ReflectiveOperationException var4) {
            return false;
         }
      }
   }

   private boolean a(Player var1, oS var2, Material var3, long var4) {
      if (this.f(var1, var3)) {
         var2.cCp = true;
         var2.cCn = 0L;
         return true;
      } else {
         if (var2.cCp) {
            if (var2.cCn == 0L) {
               var2.cCn = var4;
            }

            if (var4 - var2.cCn <= 150L) {
               return true;
            }

            var2.cCp = false;
            var2.cCn = 0L;
            var2.cCm = var4;
         }

         if (var4 >= var2.cCl && var4 >= var2.cCm) {
            if (var2.cCo < 4 && var1.getInventory().getItemInMainHand().getType() == var3) {
               boolean var6 = this.bl(var1);
               var2.cCo++;
               var2.cCm = var4 + 125L;
               if (var6 && this.f(var1, var3)) {
                  var2.cCp = true;
                  var2.cCn = 0L;
               }

               return true;
            } else {
               return false;
            }
         } else {
            return true;
         }
      }
   }

   private boolean h(Player var1, oR var2, long var3) {
      if (this.f(var1, Material.CROSSBOW)) {
         var2.cAT = true;
         var2.cAO = 0L;
         return true;
      } else {
         if (var2.cAT) {
            if (var2.cAO == 0L) {
               var2.cAO = var3;
            }

            if (var3 - var2.cAO <= 150L) {
               return true;
            }

            var2.cAT = false;
            var2.cAO = 0L;
            var2.cAN = var3;
         }

         if (var3 >= var2.cAM && var3 >= var2.cAN) {
            if (var2.cAS < 4 && var1.getInventory().getItemInMainHand().getType() == Material.CROSSBOW) {
               boolean var5 = this.bl(var1);
               var2.cAS++;
               var2.cAN = var3 + 125L;
               if (var2.cAS == 1) {
                  var1.getWorld().playSound(var1.getLocation(), Sound.ITEM_CROSSBOW_LOADING_START, 0.62F, 0.98F);
               }

               if (var5 && this.f(var1, Material.CROSSBOW)) {
                  var2.cAT = true;
                  var2.cAO = 0L;
               }

               return true;
            } else {
               return false;
            }
         } else {
            return true;
         }
      }
   }

   private int bm(Player var1) {
      try {
         return Math.max(0, var1.getActiveItemUsedTime());
      } catch (RuntimeException var3) {
         return Math.max(0, Math.round((float)var1.getHandRaisedTime()));
      }
   }

   private boolean f(Player var1, Material var2) {
      try {
         return var1.isHandRaised() && var1.getActiveItem() != null && var1.getActiveItem().getType() == var2;
      } catch (RuntimeException var4) {
         return false;
      }
   }

   private void bn(Player var1) {
      if (var1 != null) {
         try {
            var1.clearActiveItem();
         } catch (RuntimeException var3) {
         }
      }
   }

   private Material bo(Player var1) {
      try {
         if (var1.isHandRaised() && var1.getActiveItem() != null) {
            return var1.getActiveItem().getType();
         }
      } catch (RuntimeException var3) {
      }

      ItemStack var2 = var1.getInventory().getItemInMainHand();
      return var2 == null ? Material.AIR : var2.getType();
   }

   private boolean k(Block var1) {
      return this.a(var1, null);
   }

   private boolean a(Block var1, oR var2) {
      if (var1 != null && !this.b(var1, var2)) {
         Block var3 = var1.getRelative(0, -1, 0);
         if (this.b(var3, var2)) {
            return false;
         } else {
            for (int var4 = -1; var4 <= 1; var4++) {
               for (int var5 = -1; var5 <= 1; var5++) {
                  if (var4 != 0 || var5 != 0) {
                     Block var6 = var1.getRelative(var4, 0, var5);
                     if (this.b(var6, var2)) {
                        return false;
                     }
                  }
               }
            }

            return true;
         }
      } else {
         return false;
      }
   }

   private boolean b(Block var1, oR var2) {
      if (var2 == null) {
         return qr.c(var1);
      } else {
         Boolean var3 = var2.cAc.get(var1);
         if (var3 != null) {
            return var3;
         } else {
            boolean var4 = qr.c(var1);
            var2.cAc.put(var1, var4);
            return var4;
         }
      }
   }

   private boolean g(Location var1, Location var2) {
      Vector var3 = var2.toVector().subtract(var1.toVector());
      double var4 = var3.length();
      if (var4 < 0.15) {
         return true;
      } else {
         RayTraceResult var6 = var1.getWorld().rayTraceBlocks(var1, var3.normalize(), Math.max(0.0, var4 - 0.35), FluidCollisionMode.ALWAYS, true);
         return var6 == null || var6.getHitBlock() == null;
      }
   }

   private boolean a(Player var1, Player var2, pM var3, Location var4) {
      BoundingBox var5 = var2.getBoundingBox();
      Location var6 = var2.getLocation();
      double var7 = var3.x() - var6.getX();
      double var9 = var3.y() - var6.getY();
      double var11 = var3.z() - var6.getZ();
      return this.a(
         var1.getEyeLocation(),
         var4,
         var5.getMinX() + var7,
         var5.getMinY() + var9,
         var5.getMinZ() + var11,
         var5.getMaxX() + var7,
         var5.getMaxY() + var9,
         var5.getMaxZ() + var11
      );
   }

   private boolean a(oO var1, Location var2) {
      BoundingBox var3 = var1.czw;
      double var4 = var1.czx.x() - var1.czv.getX();
      double var6 = var1.czx.y() - var1.czv.getY();
      double var8 = var1.czx.z() - var1.czv.getZ();
      return this.a(
         var1.czt,
         var2,
         var3.getMinX() + var4,
         var3.getMinY() + var6,
         var3.getMinZ() + var8,
         var3.getMaxX() + var4,
         var3.getMaxY() + var6,
         var3.getMaxZ() + var8
      );
   }

   private boolean a(Player var1, Player var2, Location var3) {
      BoundingBox var4 = var2.getBoundingBox();
      return this.a(var1.getEyeLocation(), var3, var4.getMinX(), var4.getMinY(), var4.getMinZ(), var4.getMaxX(), var4.getMaxY(), var4.getMaxZ());
   }

   private boolean b(oO var1, Location var2) {
      BoundingBox var3 = var1.czw;
      return this.a(var1.czt, var2, var3.getMinX(), var3.getMinY(), var3.getMinZ(), var3.getMaxX(), var3.getMaxY(), var3.getMaxZ());
   }

   private boolean a(Location var1, Location var2, double var3, double var5, double var7, double var9, double var11, double var13) {
      return pw.a(var1.getX(), var1.getY(), var1.getZ(), var2.getX(), var2.getY(), var2.getZ(), var3, var5, var7, var9, var11, var13, 0.1);
   }

   private boolean b(Player var1, Player var2, oR var3) {
      if (var3 != null && var2 != null && var1 != null) {
         UUID var4 = var1.getUniqueId();
         UUID var5 = var2.getUniqueId();
         if (var4.equals(var3.czM) && var5.equals(var3.cyL)) {
            if (!var3.cAf) {
               var3.cAg = f(var1, var2);
               var3.cAf = true;
            }

            return var3.cAg;
         }

         if (var4.equals(var3.cyL) && var5.equals(var3.czM)) {
            if (!var3.cAh) {
               var3.cAi = f(var1, var2);
               var3.cAh = true;
            }

            return var3.cAi;
         }
      }

      return f(var1, var2);
   }

   static boolean f(Player var0, Player var1) {
      return pq.i(var0, var1);
   }

   private boolean a(Player var1, Location var2) {
      return this.a(var1, var1.getLocation(), var2);
   }

   private boolean a(Player var1, Location var2, Location var3) {
      Vector var4 = var2.toVector().subtract(var3.toVector()).setY(0.0);
      if (var4.lengthSquared() < 0.01) {
         return false;
      } else {
         var4.normalize();
         Vector var5 = new Vector(-var4.getZ(), 0.0, var4.getX());

         for (Vector var7 : List.of(var4, var5, var5.clone().multiply(-1.0))) {
            oJ var8 = this.a(var1, var7, true);
            if (var8 == oJ.SAFE || var8 == oJ.JUMP) {
               return true;
            }
         }

         return false;
      }
   }

   private boolean b(Player var1, Location var2, Location var3) {
      if (qh.am(var1) && var2 != null && var3 != null && var2.getWorld().equals(var3.getWorld())) {
         double var4 = var1.getEyeLocation().distance(var3);
         if (!(var4 < 3.0) && !(var4 > 4.45)) {
            Block var6 = var2.getBlock();
            int var7 = 0;

            for (BlockFace var9 : cyf) {
               if (!var6.getRelative(var9).isPassable()) {
                  var7++;
               }
            }

            if (var7 < 2) {
               return false;
            } else {
               Location var11 = var2.clone().add(0.0, 0.62, 0.0);
               boolean var12 = !this.g(var11, var3);
               boolean var10 = var7 >= 3 && var3.getY() >= var2.getY() + 0.7;
               return var12 || var10;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private oV bp(Player var1) {
      ArrayList var2 = new ArrayList();
      ArrayList var3 = new ArrayList();
      BoundingBox var4 = var1.getBoundingBox().expand(12.0, 10.0, 12.0);

      for (Entity var6 : var1.getWorld()
         .getNearbyEntities(var4, var0 -> Bukkit.isOwnedByCurrentRegion(var0) && (var0 instanceof ExplosiveMinecart || var0 instanceof AbstractArrow))) {
         if (var6 instanceof ExplosiveMinecart var7 && var7.isValid() && !var7.isDead()) {
            var2.add(var7);
         } else if (var6 instanceof AbstractArrow var8 && !var8.isDead()) {
            var3.add(var8);
         }
      }

      return new oV(var2, var3);
   }

   private boolean a(oR var1, ExplosiveMinecart var2, List<AbstractArrow> var3) {
      Location var4 = var2.getLocation();
      if (!Bukkit.isOwnedByCurrentRegion(var4, 1)) {
         return false;
      } else {
         Vector var5 = var4.toVector();
         BoundingBox var6 = var2.getBoundingBox().expand(4.0, 4.0, 4.0);

         for (AbstractArrow var8 : var3) {
            if (var8.getBoundingBox().overlaps(var6)) {
               Integer var9 = this.cyl.get(var8.getUniqueId());
               if ((var9 == null || var9 != var1.czL) && !(var8.getShooter() instanceof Player var10 && var10.getUniqueId().equals(var1.czM))) {
                  Location var13 = var8.getLocation();
                  Vector var14 = var5.clone().subtract(var13.toVector());
                  Vector var12 = var8.getVelocity();
                  if (var12.lengthSquared() > 0.04 && var14.lengthSquared() > 0.01 && var12.normalize().dot(var14.normalize()) > 0.72) {
                     return true;
                  }
               }
            }
         }

         return false;
      }
   }

   private boolean g(Player var1, Player var2) {
      Vector var3 = var2.getLocation().toVector().subtract(var1.getLocation().toVector()).setY(0.0);
      Vector var4 = var1.getVelocity().clone().setY(0.0);
      return var3.lengthSquared() > 0.01 && var4.lengthSquared() > 0.006 && var3.normalize().dot(var4.normalize()) > 0.38;
   }

   private boolean bq(Player var1) {
      Block var2 = var1.getLocation().getBlock();
      int var3 = 0;

      for (BlockFace var5 : cyf) {
         if (!var2.getRelative(var5).isPassable()) {
            var3++;
         }
      }

      return var3 >= 2;
   }

   private boolean br(Player var1) {
      Block var2 = var1.getLocation().getBlock();

      for (BlockFace var4 : cyf) {
         if (var2.getRelative(var4).getType().isSolid()) {
            return true;
         }
      }

      return false;
   }

   private double h(Player var1, Player var2) {
      double var3 = h(var1.getLocation(), var2.getLocation());
      if (var3 <= 3.4 && this.g(var2, var1)) {
         return 6.0;
      } else {
         Material var5 = this.bo(var2);
         return var5 != Material.BOW && var5 != Material.CROSSBOW ? 2.0 : 5.0;
      }
   }

   private double bs(Player var1) {
      return var1.getHealth() + var1.getAbsorptionAmount();
   }

   private boolean a(ud var1, Player var2, Player var3, nM var4) {
      return var1 != null
         && var2 != null
         && var3 != null
         && var4 != null
         && var1.nv()
         && var2.isValid()
         && !var2.isDead()
         && var4.uQ()
         && nM.al(var3)
         && var3.getGameMode() != GameMode.SPECTATOR
         && var2.getWorld().equals(var3.getWorld())
         && !var2.getUniqueId().equals(var3.getUniqueId());
   }

   private void ai(ud var1) {
      ub var2 = var1.ah(ub.class);
      if (var2 != null && var2.getFollowing() != null) {
         var2.follow(null);
      }
   }

   private void i(oR var1) {
      if (var1.cBm != null) {
         UUID var2 = var1.cBm;
         this.cyn.remove(var2);
         Entity var3 = Bukkit.getEntity(var2);
         this.af(var3);
         var1.cBm = null;
         var1.cBn = null;
      }

      for (UUID var7 : var1.czT) {
         this.cyl.remove(var7);
         this.cym.remove(var7);
         Entity var4 = Bukkit.getEntity(var7);
         if (var4 instanceof Projectile) {
            this.af(var4);
         }
      }

      for (UUID var8 : var1.czU) {
         this.cyo.remove(var8);
      }

      this.j(var1);
   }

   private void af(Entity var1) {
      if (var1 != null) {
         Runnable var2 = () -> {
            if (var1.isValid() && !var1.isDead()) {
               var1.remove();
            }
         };
         if (Bukkit.isOwnedByCurrentRegion(var1)) {
            var2.run();
         } else {
            this.cyg.BD().c(var1, var2);
         }
      }
   }

   private static double h(Location var0, Location var1) {
      double var2 = var0.getX() - var1.getX();
      double var4 = var0.getZ() - var1.getZ();
      return Math.hypot(var2, var4);
   }

   private static double a(Location var0, Block var1) {
      double var2 = d(var0.getX(), var1.getX(), var1.getX() + 1.0);
      double var4 = d(var0.getY(), var1.getY(), var1.getY() + 1.0);
      double var6 = d(var0.getZ(), var1.getZ(), var1.getZ() + 1.0);
      return Math.sqrt(u(var0.getX() - var2) + u(var0.getY() - var4) + u(var0.getZ() - var6));
   }

   private static double u(double var0) {
      return var0 * var0;
   }

   static double d(double var0, double var2, double var4) {
      return Math.max(var2, Math.min(var4, var0));
   }

   private static int ad(int var0, int var1, int var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onPotionSplash(PotionSplashEvent var1) {
      UUID var2 = var1.getEntity().getUniqueId();
      Integer var3 = this.cyn.get(var2);
      oR var4 = var3 == null ? null : this.cyj.get(var3);
      if (var4 != null && var2.equals(var4.cBm)) {
         Player var5 = this.ac(var4.czM);
         if (var5 != null && var5.isValid() && !var5.isDead()) {
            double var6 = var1.getAffectedEntities().contains(var5) ? var1.getIntensity(var5) : 0.0;
            var4.cBp = System.currentTimeMillis();
            var4.cBq = Math.max(var6, this.a(var1.getEntity().getLocation(), var5));
         } else {
            this.a(var4, System.currentTimeMillis(), false);
         }
      } else {
         this.cyn.remove(var2);
      }
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onProjectileHit(ProjectileHitEvent var1) {
      UUID var2 = var1.getEntity().getUniqueId();
      Long var3 = this.cyq.get(var2);
      UUID var4 = this.cym.remove(var2);
      Integer var5 = this.cyl.get(var2);
      oR var6 = var5 == null ? null : this.cyj.get(var5);
      boolean var7 = var1.getHitEntity() instanceof ExplosiveMinecart var8
         && (
            this.cyo.containsKey(var8.getUniqueId())
               || this.cyr.containsKey(var8.getUniqueId())
               || var8.getUniqueId().equals(var4)
               || var6 != null && var6.cAl != null && var8.getUniqueId().equals(var6.cAl.cCv)
         );
      this.z(var2);
      if (!var7 && var3 != null) {
         this.q(var3, System.currentTimeMillis());
      }

      Integer var10 = this.cyl.remove(var2);
      if (var10 != null) {
         oR var11 = this.cyj.get(var10);
         if (var11 != null) {
            var11.czT.remove(var2);
            if (var7) {
               var11.cAD = System.currentTimeMillis();
            }
         }
      }
   }

   @EventHandler(
      priority = EventPriority.MONITOR
   )
   public void onEntityRemoved(EntityRemoveFromWorldEvent var1) {
      Entity var2 = var1.getEntity();
      UUID var3 = var2.getUniqueId();
      Integer var4 = this.cyn.get(var3);
      oR var5 = var4 == null ? null : this.cyj.get(var4);
      if (var5 != null && var3.equals(var5.cBm) && var5.cBp == 0L) {
         Player var6 = this.ac(var5.czM);
         var5.cBp = System.currentTimeMillis();
         var5.cBq = this.a(var2.getLocation(), var6);
      }

      if (var2 instanceof Projectile) {
         this.cym.remove(var3);
         Long var9 = this.cyq.get(var3);
         this.z(var3);
         Integer var7 = this.cyl.remove(var3);
         oR var8 = var7 == null ? null : this.cyj.get(var7);
         if (var8 != null) {
            var8.czT.remove(var3);
         }

         if (var9 != null) {
            this.q(var9, System.currentTimeMillis());
         }
      }

      if (var2 instanceof ExplosiveMinecart) {
         this.a(var3, System.currentTimeMillis());
      }
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onVehicleDestroyed(VehicleDestroyEvent var1) {
      if (var1.getVehicle() instanceof ExplosiveMinecart) {
         UUID var2 = var1.getVehicle().getUniqueId();
         Location var3 = var1.getVehicle().getLocation().clone();
         this.cyg.BD().b(var3, () -> this.a(var2, System.currentTimeMillis()), 1L);
      }
   }

   private void a(UUID var1, long var2) {
      Integer var4 = this.cyo.remove(var1);
      oR var5 = var4 == null ? null : this.cyj.get(var4);
      if (var5 != null) {
         var5.czU.remove(var1);
         var5.czV.remove(var1);
         if (var1.equals(var5.cAG)) {
            var5.cAG = null;
            var5.cAH = 0L;
         }

         oS var6 = var5.cAl;
         if (var6 != null) {
            var6.cCg.remove(var1);
            var6.cCr = !var6.cCg.isEmpty();
         }
      }

      this.cyh.ag(var1);
      this.b(var1, var2);
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onExplosionPrime(ExplosionPrimeEvent var1) {
      if (var1.getEntity() instanceof ExplosiveMinecart var2) {
         Integer var8 = this.cyo.get(var2.getUniqueId());
         if (var8 != null) {
            UUID var4 = var2.getUniqueId();
            this.cyg.BD().b(var2.getLocation().clone(), () -> this.aa(var4), 2L);
            oR var5 = this.cyj.get(var8);
            if (var5 != null && var5.cAl != null) {
               oS var6 = var5.cAl;
               if (var6.cBX == pO.CHAIN && a(var6.cCA, var2.getUniqueId(), var6.cCC)) {
                  var6.cCB = true;
                  var6.cCH = var2.getLocation().clone();
                  Player var7 = this.ac(var5.cyL);
                  if (var7 != null && var7.getWorld().equals(var2.getWorld())) {
                     var6.cCI = var7.getLocation().clone();
                     var6.cCJ = var7.getVelocity().clone();
                  }
               }
            }
         }
      }
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onExplosion(EntityExplodeEvent var1) {
      if (var1.getEntity() instanceof ExplosiveMinecart var2) {
         long var11 = System.currentTimeMillis();
         Location var5 = var1.getLocation();
         BoundingBox var6 = BoundingBox.of(var5, 10.0, 10.0, 10.0);

         for (Entity var8 : var5.getWorld()
            .getNearbyEntities(var6, var1x -> var1x instanceof Player && Bukkit.isOwnedByCurrentRegion(var1x) && this.cyk.containsKey(var1x.getUniqueId()))) {
            if (!(var8.getLocation().distanceSquared(var5) > 100.0)) {
               Integer var9 = this.cyk.get(var8.getUniqueId());
               oR var10 = var9 == null ? null : this.cyj.get(var9);
               if (var10 != null) {
                  var10.cBV = var11;
                  var10.cBW = var5.clone();
               }
            }
         }

         Integer var12 = this.cyo.remove(var2.getUniqueId());
         if (var12 != null) {
            oR var13 = this.cyj.get(var12);
            this.cyh.ag(var2.getUniqueId());
            this.b(var2.getUniqueId(), var11);
            if (var13 != null) {
               var13.czU.remove(var2.getUniqueId());
               var13.czV.remove(var2.getUniqueId());
               Player var14 = this.ac(var13.cyL);
               oS var15 = var13.cAl;
               if (var15 != null && var15.cBX == pO.CHAIN && a(var15.cCA, var2.getUniqueId(), var15.cCC)) {
                  var15.cCC = true;
                  var15.cCG = var11;
                  var15.cCH = var1.getLocation().clone();
                  if (var14 != null && var14.getWorld().equals(var1.getLocation().getWorld())) {
                     var15.cCI = var14.getLocation().clone();
                     var15.cCJ = var14.getVelocity().clone();
                  }
               }

               if (var15 != null) {
                  var15.cCg.remove(var2.getUniqueId());
                  var15.cCr = !var15.cCg.isEmpty();
               }
            }
         }
      }
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onDamage(EntityDamageByEntityEvent var1) {
      UUID var2 = this.a(var1);
      if (var2 != null && var1.getFinalDamage() > 1.0E-6) {
         oR var3 = this.ab(var2);
         if (var3 != null && var1.getEntity().getUniqueId().equals(var3.cyL)) {
            oS var4 = var3.cAl;
            if (var4 != null && var4.cBX == pO.CHAIN && var2.equals(var4.cCA)) {
               var4.cCD = true;
            }
         }

         if (var1.getEntity() instanceof Player var7) {
            this.a(var2, var7, var1.getFinalDamage());
         }
      }

      Integer var6 = this.cyk.get(var1.getEntity().getUniqueId());
      if (var6 != null) {
         oR var8 = this.cyj.get(var6);
         if (var8 != null) {
            var8.cAn = System.currentTimeMillis();
         }
      }
   }

   private Location a(oS var1, Location var2) {
      Block var3 = var1.cBX == pO.CHAIN && var1.cCF && var1.cBY.czj != null ? var1.cBY.czj : var1.cBY.czh;
      return var3 != null ? var3.getLocation().add(0.5, 0.15, 0.5) : (var2 == null ? null : var2.clone());
   }

   private void a(oR var1, oS var2, Player var3, ExplosiveMinecart var4, Block var5, long var6) {
      Location var8 = var5 == null ? var4.getLocation() : var5.getLocation().add(0.5, 0.15, 0.5);
      oK var9 = this.a(var1, var2, var3, var8, var6);
      if (var9 != null) {
         this.a(var9, var3, var8);
         var9.cyQ.add(var4.getUniqueId());
         if (var9.czb) {
            var1.czV.add(var4.getUniqueId());
         }

         oL var10 = new oL(var8, var3.getLocation(), var3.getVelocity());
         if (var9.cyZ > 0) {
            var10.czg = true;
            var9.cyZ--;
         }

         var9.cyT.put(var4.getUniqueId(), var10);
         this.cyr.put(var4.getUniqueId(), var9.cyJ);
      }
   }

   private void a(oR var1, oS var2, Entity var3, Location var4, long var5) {
      Player var7 = this.ac(var1.cyL);
      oK var8 = this.a(var1, var2, var7, var4, var5);
      if (var8 != null) {
         this.a(var8, var7, var4);
         var8.cyS.add(var3.getUniqueId());
         oL var9 = null;

         for (oL var11 : var8.cyT.values()) {
            if (!var11.czg) {
               var9 = var11;
            }
         }

         if (var9 != null) {
            var9.czg = true;
         } else {
            var8.cyZ++;
         }

         this.cyq.put(var3.getUniqueId(), var8.cyJ);
      }
   }

   private oK a(oR var1, oS var2, Player var3, Location var4, long var5) {
      if (var1 == null || var2 == null || var3 == null || var4 == null || !var3.getUniqueId().equals(var1.cyL)) {
         return null;
      } else if (var2.cCu != 0L) {
         return this.cyp.get(var2.cCu);
      } else {
         long var7 = this.cys.getAndUpdate(var0 -> var0 == Long.MAX_VALUE ? 1L : var0 + 1L);
         oK var9 = new oK(var7, var1.czL, var1.cyL, var1.cyM, var2.cBX, var4, var3.getLocation(), var3.getVelocity(), var5, var5 + 12000L);
         this.cyp.put(var7, var9);
         var1.czX.add(var7);
         var2.cCu = var7;
         return var9;
      }
   }

   private void a(oK var1, Player var2, Location var3) {
      if (var3 != null) {
         var1.cyU = var3.clone();
      }

      if (var2 != null) {
         var1.cyV = var2.getLocation().clone();
         Vector var4 = var2.getVelocity().clone().setY(0.0);
         if (var4.lengthSquared() >= 1.0E-4) {
            var1.cyW = var4;
         }
      }
   }

   private void b(oR var1, oS var2, long var3) {
      if (var1 != null && var2 != null && var2.cCu != 0L) {
         oK var5 = this.cyp.get(var2.cCu);
         if (var5 != null) {
            Player var6 = this.ac(var5.cyL);
            if (var6 != null && var6.isValid() && !var6.isDead()) {
               var5.cyV = var6.getLocation().clone();

               for (oL var8 : var5.cyT.values()) {
                  if (var8.cze <= 1.0E-6) {
                     var8.cyV = var6.getLocation().clone();
                  }
               }
            }

            var5.cza = true;
            this.ay(var5.cyJ);
            this.r(var5.cyJ, var3);
         }
      }
   }

   private void z(UUID var1) {
      Long var2 = this.cyq.remove(var1);
      oK var3 = var2 == null ? null : this.cyp.get(var2);
      if (var3 != null) {
         var3.cyS.remove(var1);
      }
   }

   private void q(long var1, long var3) {
      oK var5 = this.cyp.get(var1);
      if (var5 != null) {
         var5.czb = true;
         oR var6 = this.cyj.get(var5.cyK);
         if (var6 != null && var6.cyM == var5.cyM && Objects.equals(var6.cyL, var5.cyL)) {
            var6.czV.addAll(var5.cyQ);
         }

         var5.cyY = Math.max(var5.cyY, var3 + 100L);
         Player var7 = this.ac(var5.cyL);
         if (var7 != null && var7.isValid() && !var7.isDead()) {
            var5.cyV = var7.getLocation().clone();

            for (oL var9 : var5.cyT.values()) {
               if (var9.cze <= 1.0E-6) {
                  var9.cyV = var7.getLocation().clone();
               }
            }
         }

         this.ay(var1);
      }
   }

   private void b(UUID var1, long var2) {
      Long var4 = this.cyr.get(var1);
      oK var5 = var4 == null ? null : this.cyp.get(var4);
      if (var5 != null && var5.cyQ.contains(var1)) {
         var5.cyR.add(var1);
         oL var6 = var5.cyT.get(var1);
         if (var6 != null) {
            var6.czf = true;
         }

         var5.cyY = Math.max(var5.cyY, var2 + 100L);
         this.ay(var5.cyJ);
      }
   }

   private void aa(UUID var1) {
      Entity var2 = Bukkit.getEntity(var1);
      if (var2 == null || Bukkit.isOwnedByCurrentRegion(var2) && (!var2.isValid() || var2.isDead())) {
         this.b(var1, System.currentTimeMillis());
      }
   }

   private void a(UUID var1, Player var2, double var3) {
      Long var5 = this.cyr.get(var1);
      oK var6 = var5 == null ? null : this.cyp.get(var5);
      if (var6 != null && var2 != null && !(var3 <= 1.0E-6) && var2.getUniqueId().equals(var6.cyL)) {
         var6.cyX += var3;
         var6.cyV = var2.getLocation().clone();
         oL var7 = var6.cyT.get(var1);
         if (var7 != null) {
            var7.cze += var3;
            var7.cyV = var2.getLocation().clone();
         }
      }
   }

   private UUID a(EntityDamageByEntityEvent var1) {
      UUID var2 = this.ag(var1.getDamager());
      if (var2 != null) {
         return var2;
      } else {
         var2 = this.ag(var1.getDamageSource().getDirectEntity());
         return var2 != null ? var2 : this.ag(var1.getDamageSource().getCausingEntity());
      }
   }

   private UUID ag(Entity var1) {
      if (!(var1 instanceof ExplosiveMinecart)) {
         return null;
      } else {
         UUID var2 = var1.getUniqueId();
         return !this.cyo.containsKey(var2) && !this.cyr.containsKey(var2) && this.ab(var2) == null ? null : var2;
      }
   }

   private void ay(long var1) {
      oK var3 = this.cyp.get(var1);
      if (var3 != null && var3.cyU != null) {
         this.cyg.BD().b(var3.cyU.clone(), () -> this.r(var1, System.currentTimeMillis()), 2L);
      }
   }

   private void f(oR var1, long var2) {
      for (Long var5 : new ArrayList<>(var1.czX)) {
         this.r(var5, var2);
      }
   }

   private void r(long var1, long var3) {
      oK var5 = this.cyp.get(var1);
      if (var5 != null) {
         boolean var6 = var3 >= var5.cyP;
         if (var6 || var3 >= var5.cyY) {
            pt var7 = new pt(var5.cza, var5.cyQ.size(), var5.cyR.size(), var5.cyX, var5.cyP);
            boolean var8 = var5.czb && var5.cza;
            if (var8 || pr.a(var7, var3) != ps.WAIT) {
               oR var9 = this.cyj.get(var5.cyK);
               if (var9 != null && var9.cyM == var5.cyM && var5.cyL.equals(var9.cyL) && var9.adaptiveMindGames) {
                  boolean var10 = false;

                  for (oL var12 : var5.cyT.values()) {
                     if (var12.czg || !(var12.cze <= 1.0E-6)) {
                        double var13 = this.a(var12.czc, var12.cyV, var12.czd);
                        var9.cAj.a(pr.aa(var12.cze), var13);
                        var10 = true;
                     }
                  }

                  if (!var10 && (var5.czb || var5.cyZ > 0)) {
                     var9.cAj.a(false, this.a(var5.cyU, var5.cyV, var5.cyW));
                  }
               }

               this.az(var1);
            }
         }
      }
   }

   private double a(Location var1, Location var2, Vector var3) {
      return var2 != null && var1 != null && var3 != null ? pr.a(var1.getX(), var1.getZ(), var2.getX(), var2.getZ(), var3.getX(), var3.getZ()) : 0.0;
   }

   private void j(oR var1) {
      if (var1 != null) {
         for (Long var3 : new ArrayList<>(var1.czX)) {
            this.az(var3);
         }
      }
   }

   private void az(long var1) {
      oK var3 = this.cyp.remove(var1);
      if (var3 != null) {
         for (UUID var5 : var3.cyS) {
            this.cyq.remove(var5, var1);
         }

         for (UUID var8 : var3.cyQ) {
            this.cyr.remove(var8, var1);
         }

         oR var7 = this.cyj.get(var3.cyK);
         if (var7 != null) {
            var7.czX.remove(var1);
         }
      }
   }

   private oR ab(UUID var1) {
      Integer var2 = this.cyo.get(var1);
      oR var3 = var2 == null ? null : this.cyj.get(var2);
      if (var3 != null) {
         return var3;
      } else {
         for (oR var5 : this.cyj.values()) {
            oS var6 = var5.cAl;
            if (var6 != null && var6.cBX == pO.CHAIN && var1.equals(var6.cCA)) {
               return var5;
            }
         }

         return null;
      }
   }

   private Player ac(UUID var1) {
      if (var1 == null) {
         return null;
      } else {
         Player var2 = Bukkit.getPlayer(var1);
         if (var2 != null && Bukkit.isOwnedByCurrentRegion(var2)) {
            return var2;
         } else {
            return Bukkit.getEntity(var1) instanceof Player var4 && Bukkit.isOwnedByCurrentRegion(var4) ? var4 : null;
         }
      }
   }
}
