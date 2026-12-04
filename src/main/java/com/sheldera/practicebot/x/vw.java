package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import io.papermc.paper.event.entity.EntityLoadCrossbowEvent;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;
import org.bukkit.Bukkit;
import org.bukkit.FluidCollisionMode;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.Sound;
import org.bukkit.SoundCategory;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.data.Levelled;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.AbstractArrow;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.entity.AbstractArrow.PickupStatus;
import org.bukkit.event.entity.EntityShootBowEvent;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.CrossbowMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.BoundingBox;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.Vector;

public final class vw {
   private static final double dCy = 3.05;
   private static final double dCz = 4.15;
   private static final double dCA = 5.55;
   private static final double dCB = 11.5;
   private static final double dCC = 7.0;
   private static final double dCD = 18.0;
   private static final double dCE = 13.5;
   private static final double dCF = 5.2;
   private static final int dCG = 2;
   private static final double dCH = 4.5;
   private static final double dCI = 14.0;
   private static final double dCJ = 8.0;
   private static final long dCK = 1610L;
   private static final long dCL = 1200L;
   private static final long dCM = 900L;
   private static final boolean dCN = false;
   private static final long dCO = 1200L;
   private static final long dCP = 440L;
   private static final long dCQ = 360L;
   private static final long dCR = 60L;
   private static final long dCS = 220L;
   private static final long dCT = 180L;
   private static final long dCU = 1000L;
   private static final double dCV = 600000.0;
   private static final double dCW = 0.08;
   private static final double dCX = 0.04;
   private static final long dCY = 300L;
   private static final BlockFace[] dCZ = new BlockFace[]{BlockFace.NORTH, BlockFace.SOUTH, BlockFace.WEST, BlockFace.EAST};
   private final PracticeBotPlugin dDa;
   private final vW dDb;
   private final tS dDc = new tS();
   private final Map<Integer, vP> dDd = new ConcurrentHashMap<>();
   private final Map<vI, vJ> dDe = new ConcurrentHashMap<>();

   public vw(PracticeBotPlugin var1) {
      this.dDa = var1;
      this.dDb = new vW(var1);
   }

   public void ar(Player var1, nM var2) {
      this.dDa.BE().Cn().e(var1, var2);
   }

   public void as(Player var1, nM var2) {
      if (var1 != null) {
         ud var3 = uk.Oa().at(var1);
         if (var3 != null) {
            vP var4 = this.dDd.remove(var3.mY());
            this.a(var3.mY(), var4, System.currentTimeMillis(), true);
            this.dDb.cw(var3.mY());
         }

         this.bn(var1);
         this.at(var1, var2);
         this.ca(var1);
         var1.setSneaking(false);
         var1.setGravity(true);
      }
   }

   public void a(ud var1, Player var2, UUID var3, nM var4, Location var5, long var6) {
      if (var1 != null && var2 != null && var3 != null && var4 != null && var5 != null && var5.getWorld() != null) {
         vP var8 = this.dDd.get(var1.mY());
         if (var8 != null && var8.cyL != null && var8.cyL.equals(var3)) {
            var8.dDX.clear();
            var8.dEk = null;
            var8.dEl = null;
            var8.dEm.zero();
            var8.dEn = null;
            var8.dEo = 0L;
            var8.dEp = 0L;
            var8.dEq.zero();
            var8.dEr.zero();
            var8.dEs.zero();
            var8.dEt = false;
            var8.dEj = null;
            var8.dEi = 0L;
            var8.dEy = false;
            var8.dEz = var6;
            var8.dEA = vl.ah(var6, this.c(var4.vz(), true));
            var8.dEB = var6;
            if (var8.dGQ != vR.NONE) {
               this.b(var8, var6, false);
            }

            this.a(var8, var6, false);
            if (!var8.dFv) {
               this.o(var8);
            }

            this.e(var8);
            this.g(var2, var8, var6);
            this.a(var2, var8, false, var6);
            var8.dGv = 0L;
            var8.dGw = 0L;
            this.at(var2, var4);
            this.a(var1, var8, var6);
            var8.dFd = vH.STILL;
            var8.dFe = var6;
            var8.dEF = var6;
            var8.dFg = var6;
            var8.dHb = var6;
            var8.dEE = var6;
         }
      }
   }

   public void a(ud var1, Player var2, Player var3, long var4) {
      if (var1 != null && var2 != null && var3 != null && var4 > 0L) {
         vP var6 = this.dDd.get(var1.mY());
         if (var6 != null && var6.cyL != null && var6.cyL.equals(var3.getUniqueId()) && var6.aoc != null && var6.aoc.equals(var2.getWorld().getUID())) {
            var6.dFV = var4;
            var6.dFW++;
            var6.dGp++;
            var6.dGj = Math.max(var6.dGj, var4 + ThreadLocalRandom.current().nextLong(550L, 901L));
         }
      }
   }

   public void b(ud var1, Player var2, Player var3, long var4) {
      this.a(var1, var2, var3, var4, 0);
   }

   public void a(ud var1, Player var2, Player var3, long var4, int var6) {
      if (var1 != null && var2 != null && var3 != null && var4 > 0L) {
         vP var7 = this.dDd.get(var1.mY());
         if (var7 != null && var7.cyL != null && var7.cyL.equals(var3.getUniqueId()) && var7.aoc != null && var7.aoc.equals(var2.getWorld().getUID())) {
            var7.dFX = var4;
            var7.dFY = var4;
            long var8 = Math.max(350L, Math.max(0, var6) * 50L);
            var7.dGo = Math.max(var7.dGo, var4 + var8);
            nM var10 = var1.ah(nM.class);
            if (var10 != null && var10.vJ() && var10.vK()) {
               this.e(var7, var4);
            }
         }
      }
   }

   public void n(ud var1, Player var2, Player var3, nM var4, long var5) {
      if (var1 != null && var2 != null && var3 != null && var4 != null && var5 > 0L) {
         vP var7 = this.dDd.get(var1.mY());
         if (var7 != null && var7.cyL != null && var7.cyL.equals(var3.getUniqueId()) && var7.aoc != null && var7.aoc.equals(var2.getWorld().getUID())) {
            if (var4.cdG && var4.cdI > 0L && var5 - var4.cdI >= 0L && var5 - var4.cdI < Math.max(250L, this.dDa.Bs().yG())) {
               this.dDa.BF().Dc().a(var2, var4, var3.getLocation(), var5);
            }

            long var8 = var7.dFZ;
            var7.dGa = var8;
            var7.dFZ = var5;
            if (var8 > 0L) {
               long var10 = var5 - var8;
               if (var10 >= 320L && var10 <= 1100L) {
                  var7.dGb = var7.dGb * 0.62 + var10 * 0.38;
               }
            }

            var7.dGg = Math.max(var7.dGg, var5 + ThreadLocalRandom.current().nextLong(600L, 851L));
            var7.dGh = true;
            var7.dGi = Math.max(var7.dGi, var5 + 1800L);
            var7.dGj = Math.max(var7.dGj, var5 + ThreadLocalRandom.current().nextLong(700L, 1001L));
            var7.dGs = Math.max(var7.dGs, var5 + this.c(var4.vz(), true) + 420L);
            this.e(var7);
            var7.dFM = 0L;
            if (var7.dFd == vH.BAIT) {
               var7.dFe = var5;
            }

            if (var7.dFG) {
               this.g(var2, var7, var5);
            }

            if (var7.dEG == vQ.DRAW_BOW || var7.dEG == vQ.AIM_CROSSBOW) {
               this.a(var2, var4, var7);
               this.ca(var2);
            }
         }
      }
   }

   public void o(ud var1, Player var2, Player var3, nM var4, long var5) {
      if (var1 != null && var2 != null && var3 != null && var4 != null && var5 > 0L) {
         vP var7 = this.dDd.get(var1.mY());
         if (var7 != null && var7.cyL != null && var7.cyL.equals(var3.getUniqueId()) && var7.aoc != null && var7.aoc.equals(var2.getWorld().getUID())) {
            long var8 = var7.dFZ;
            var7.dGa = var8;
            var7.dFZ = var5;
            if (var8 > 0L) {
               long var10 = var5 - var8;
               if (var10 >= 320L && var10 <= 1100L) {
                  var7.dGb = var7.dGb * 0.62 + var10 * 0.38;
               }
            }

            var7.dGr = Math.max(var7.dGr, var4.cdE);
            var7.dGt = 0L;
            var7.dGu = Math.max(var7.dGu, var4.cdM);
            var7.dGs = Math.min(var7.dGs, var5);
            var7.dGg = Math.min(var7.dGg, var5);
            var7.dGh = false;
            var7.dGi = 0L;
            var7.dGj = Math.min(var7.dGj, var5);
            var7.dFM = 0L;
            this.e(var7);
            if (var7.dFG) {
               this.g(var2, var7, var5);
            }
         }
      }
   }

   public void c(ud var1, Player var2, Player var3, long var4) {
      if (var1 != null && var2 != null && var3 != null && var4 > 0L) {
         vP var6 = this.dDd.get(var1.mY());
         if (var6 != null
            && var6.cyL != null
            && var6.cyL.equals(var3.getUniqueId())
            && var6.aoc != null
            && var6.aoc.equals(var2.getWorld().getUID())
            && var4 - var6.dID <= 5000L) {
            var6.dIE = var4;
         }
      }
   }

   public void s(ud var1, Player var2, nM var3) {
      if (var1 != null && var2 != null) {
         vP var4 = this.dDd.remove(var1.mY());
         this.a(var1.mY(), var4, System.currentTimeMillis(), true);
         this.dDb.cw(var1.mY());
         this.bn(var2);
         this.at(var2, var3);
         var2.setSneaking(false);
         this.ca(var2);
         this.l(var1, var2);
      }
   }

   public void cw(int var1) {
      this.dDd.remove(var1);
      this.dDe.keySet().removeIf(var1x -> var1x.Gj() == var1);
      this.dDb.cw(var1);
   }

   public void Dh() {
      this.dDd.clear();
      this.dDe.clear();
      this.dDb.Dh();
   }

   public void p(ud var1, Player var2, Player var3, nM var4, long var5) {
      try {
         this.q(var1, var2, var3, var4, var5);
      } finally {
         this.s(var1, var2, var3, var4, var5);
         this.j(var1, var2, var4, var5);
      }
   }

   private void q(ud var1, Player var2, Player var3, nM var4, long var5) {
      if (var1 != null && var2 != null && var4 != null) {
         if (this.dDa.BC() != null && this.dDa.BC().cy(var1.mY())) {
            this.t(var1, var2, var4);
         } else if (!var4.vy()) {
            this.t(var1, var2, var4);
         } else if (!this.ap(var2, var3)) {
            this.s(var1, var2, var4);
         } else {
            this.ai(var1);
            if (var1.NX().isNavigating()) {
               var1.NX().cancelNavigation();
            }

            vP var7 = this.r(var1, var2, var3, var4, var5);
            var7.dEd = var5;
            var7.dEa.g(var3.getPing(), var5);
            this.a(var4, var7, var5);
            if (var7.dEe <= 0L) {
               var7.dEe = var7.dDY.d0(this.dJ(var4.vz()));
            }

            var7.dEf = var7.dEa.aj(var7.dEe, var5);
            this.b(var2, var4, var7);
            this.a(var2, var7);
            var2.setGravity(true);
            this.al(var2, var4, var5);
            if (var5 < var7.dGm) {
               var2.setSneaking(true);
            } else if (var7.dFN > 0L && var5 <= var7.dFO) {
               var2.setSneaking(true);
            } else {
               var7.dGm = 0L;
               this.f(var2, var7);
            }

            if (this.z0(var2) && var7.dFN > 0L) {
               this.f(var2, var7);
            }

            this.a(var7, var2, var3, var4, var5);
            this.a(var7, var2, var5);
            this.a(var7, var5);
            this.b(var7, var2, var3, var4, var5);
            this.a(var1.mY(), var7, var2, var3, var4, var5);
            this.a(var2, var4, var7, var5);
            this.e(var2, var4, var7, var5);
            if (this.bY(var2) == null || !this.ab(var1, var2, var3, var4, var7, var5)) {
               if (!this.b(var1, var2, var4, var7, var5)) {
                  if (!this.ab(var1, var2, var3, var4, var7, var5)) {
                     if (var7.dIk == vC.NONE && this.a(var2, var3, var4, var7, var5)) {
                        if (var7.dEG == vQ.DRAW_BOW || var7.dEG == vQ.LOAD_CROSSBOW || var7.dEG == vQ.AIM_CROSSBOW) {
                           if (var7.dEG == vQ.LOAD_CROSSBOW) {
                              this.b(var2, var7, var5, true);
                           } else {
                              this.a(var2, var4, var7);
                           }
                        }

                        if (var7.dEG == vQ.NONE) {
                           this.h(var2, var4, var7, var5);
                        }
                     }

                     if (var7.dEG != vQ.NONE) {
                        if (var7.dEG == vQ.EAT_GAPPLE && var7.dHo != null) {
                           var7.dHv = Math.max(var7.dHv, var5 + 700L);
                        }

                        this.c(var1, var2, var3, var4, var7, var5);
                     } else {
                        if (var7.dIk != vC.NONE) {
                           this.a(var7, var2, var3, var5);
                           if (this.j(var1, var2, var3, var4, var7, var5)) {
                              return;
                           }
                        }

                        if (!this.f(var1, var2, var3, var4, var7, var5)) {
                           if (!var7.dGW || !this.z(var1, var2, var3, var4, var7, var5)) {
                              if (!var7.dHQ || !this.p(var1, var2, var3, var4, var7, var5)) {
                                 if (!this.a(var2, var3, var7, var5) || !this.m(var1, var2, var3, var4, var7, var5)) {
                                    if (!this.ad(var1, var2, var3, var4, var7, var5)) {
                                       if (!this.n(var1, var2, var3, var4, var7, var5)) {
                                          if (!this.m(var1, var2, var3, var4, var7, var5)) {
                                             if (var7.dFa || !this.b(var1, var2, var3, var4, var7, var5)) {
                                                if (!this.ac(var1, var2, var3, var4, var7, var5)) {
                                                   this.a(var7, var2, var3, var5);
                                                   this.b(var2, var4, var7, var5);
                                                   if (!this.a(var1, var2, var3, var4, var7, var5)) {
                                                      this.e(var1, var2, var3, var4, var7, var5);
                                                      if (!this.g(var1, var2, var3, var4, var7, var5)) {
                                                         if (!this.h(var1, var2, var3, var4, var7, var5)) {
                                                            if (!this.f(var2, var3, var4, var7, var5) || !this.af(var1, var2, var3, var4, var7, var5)) {
                                                               if (!this.v(var1, var2, var3, var4, var7, var5)) {
                                                                  if (this.c(var7, var2, var3, var5)
                                                                     && var7.dGQ == vR.NONE
                                                                     && var7.dHi == vS.NONE
                                                                     && !var7.dHI
                                                                     && this.u(var1, var2, var3, var4, var7, var5)) {
                                                                     this.at(var2, var4);
                                                                     if (this.z(var1, var2, var3, var4, var7, var5)) {
                                                                        return;
                                                                     }
                                                                  }

                                                                  if (!this.i(var1, var2, var3, var4, var7, var5)) {
                                                                     double var8 = this.b(var7, var2, var3);
                                                                     if (this.a(var2, var7, var5)
                                                                        || !(var8 >= 5.2)
                                                                        || var7.dGQ != vR.NONE
                                                                        || var7.dHi != vS.NONE
                                                                        || var7.dHI
                                                                        || var7.dHo != null
                                                                        || this.f(var7, var3) != null
                                                                        || !this.e(var1, var2, var3, var4, var7, var5, var8)) {
                                                                        if (var7.dHI && var5 > var7.dHO) {
                                                                           this.a(var7, var5, true);
                                                                        }

                                                                        if (var7.dHi != vS.AIM_LAVA && this.a(var2, var3, var4, var7)) {
                                                                           this.at(var2, var4);
                                                                           if (var7.dFG) {
                                                                              this.g(var2, var7, var5);
                                                                           }

                                                                           this.b(var1, var2, var3, var4, var7, var5, false);
                                                                        } else if (!this.t(var1, var2, var3, var4, var7, var5)) {
                                                                           if (!this.h(var7, var5) || !this.z(var1, var2, var3, var4, var7, var5)) {
                                                                              if (!this.o(var1, var2, var3, var4, var7, var5)) {
                                                                                 this.r(var1, var2, var3, var4, var7, var5);
                                                                                 if (!this.p(var1, var2, var3, var4, var7, var5)) {
                                                                                    if (this.c(var2, var3, var7, var5)) {
                                                                                       this.b(var7, var5, false);
                                                                                       this.ca(var2);
                                                                                       this.b(var1, var2, var3, var4, var7, var5, true);
                                                                                    } else if (!this.z(var1, var2, var3, var4, var7, var5)) {
                                                                                       if (!this.s(var1, var2, var3, var4, var7, var5)
                                                                                          || !this.z(var1, var2, var3, var4, var7, var5)) {
                                                                                          if (!this.u(var1, var2, var3, var4, var7, var5)
                                                                                             || !this.z(var1, var2, var3, var4, var7, var5)) {
                                                                                             if (this.c(var7, var2, var3, var5)
                                                                                                && (this.f(var7, var3) == null || !this.f(var2, var3, var7))
                                                                                                && this.b(var7, var2, var3) <= 3.23) {
                                                                                                this.b(var1, var2, var3, var4, var7, var5, true);
                                                                                             } else {
                                                                                                if (var5 < var7.dIx) {
                                                                                                   boolean var10 = this.f(var7, var3) != null
                                                                                                      && this.f(var2, var3, var7);
                                                                                                   if (!var10) {
                                                                                                      this.b(var1, var2, var3, var4, var7, var5, false);
                                                                                                      return;
                                                                                                   }

                                                                                                   var7.dIx = 0L;
                                                                                                   if (this.aa(var1, var2, var3, var4, var7, var5)) {
                                                                                                      return;
                                                                                                   }
                                                                                                }

                                                                                                if (this.d(var2, var3, var4, var7, var5)) {
                                                                                                   this.p(var1, var2, var3, var4, var7, var5);
                                                                                                } else if (!this.aa(var1, var2, var3, var4, var7, var5)) {
                                                                                                   if (this.f(var7, var3) != null
                                                                                                      && var7.dEk != null
                                                                                                      && var7.dEk.Rg()
                                                                                                      && this.a(var2, var3, var7, 0) != null
                                                                                                      && !this.f(var2, var3, var7)) {
                                                                                                      this.b(var1, var2, var3, var4, var7, var5, false);
                                                                                                   } else if (!this.b(var7, var2, var3, var5)
                                                                                                      || !this.b(var1, var2, var3, var4, var7, var5, true)) {
                                                                                                      this.b(var1, var2, var3, var4, var7, var5, false);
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
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private vP r(ud var1, Player var2, Player var3, nM var4, long var5) {
      vP var7 = this.dDd.computeIfAbsent(var1.mY(), var1x -> new vP(vj.bl(var1.iE())));
      boolean var8 = var7.aoc != null && var2.getWorld().getUID().equals(var7.aoc);
      boolean var9 = var7.cyL != null && !var3.getUniqueId().equals(var7.cyL);
      if (var8 && var9 && var7.dEG == vQ.EAT_GAPPLE && !var7.dEO && var7.dIk == vC.EATING) {
         this.a(var1.mY(), var7, var5, true);
         var7.cyL = var3.getUniqueId();
         this.a(var1, var7, var5);
         var7.dDX.clear();
         var7.dEk = null;
         var7.dEl = null;
         var7.dEm.zero();
         var7.dEq.zero();
         var7.dEs.zero();
         var7.dEr.zero();
         var7.dEt = false;
         var7.dEn = null;
         var7.dEo = 0L;
         var7.dEp = 0L;
         var7.dEj = null;
         var7.dEi = 0L;
         var7.dEa.reset();
         var7.dEe = var7.dDY.d0(this.dJ(var4.vz()));
         var7.dEf = var7.dEe;
         var7.dEg = var4.vz();
         var7.dEh = var4.vA();
         var7.dFx = false;
         var7.dFy = 0L;
         var7.dFz = var5;
         var7.dFA = 0;
         var7.dFB = 0L;
         var7.dFC = 0L;
         var7.dFD = 0L;
         var7.dFE = -1;
         var7.dFF = false;
         var7.dFc = 0;
         var7.dIF = -1;
         var7.dES = 0;
         var7.dET = 0L;
         var7.dEU = false;
         this.a(var2, var7, false, var5);
         var7.dGo = 0L;
         var7.dGy = 0L;
         var7.dGz = 0L;
         var7.dGA = false;
         var7.dGB = false;
         var7.dGC = false;
         var7.dGD = 0L;
         var7.dGE = 0L;
         var7.dIB = 0L;
         var7.dIC = false;
         var7.dGK = 0L;
         var7.dGL = false;
         var7.dGM = false;
         var7.dGF = vL.NONE;
         var7.dGG = 0L;
         var7.dDx = 0.0;
         var7.dDy = 0.0;
         var7.dDz = 0.0;
         var7.dDA = 0.0;
         var7.dDB = 0.0;
         var7.dGP = 0;
         var7.dGO = 0L;
         var7.dGN = var4.vQ();
         if (var7.dGN) {
            this.a(var1.mY(), var7, var5);
         }

         var7.dDW.reset();
         return var7;
      } else {
         if (!var3.getUniqueId().equals(var7.cyL) || !var2.getWorld().getUID().equals(var7.aoc)) {
            this.a(var1.mY(), var7, var5, true);
            this.dDb.cw(var1.mY());
            this.a(var2, var4, var7);
            var7 = new vP(vj.bl(var1.iE()));
            var7.cyL = var3.getUniqueId();
            var7.aoc = var2.getWorld().getUID();
            var7.dEc = var5;
            var7.dED = var5;
            var7.dFb = var5 + var7.dDY.a(40L, 220L, var7.dDZ.nextDouble());
            var7.dEF = var5 + var7.dDY.a(120L, 360L, var7.dDZ.nextDouble());
            var7.dFg = var5 + var7.dDY.a(140L, 420L, var7.dDZ.nextDouble());
            var7.dHb = var5 + var7.dDY.a(90L, 260L, var7.dDZ.nextDouble());
            var7.dIR = var2.getHealth() + var2.getAbsorptionAmount();
            var7.dHE = Math.max(1, this.y(var2, Material.WATER_BUCKET));
            var7.dHF = Math.max(1, this.y(var2, Material.LAVA_BUCKET));
            this.a(var1, var7, var5);
            var7.dEe = var7.dDY.d0(this.dJ(var4.vz()));
            var7.dEf = var7.dEe;
            var7.dEg = var4.vz();
            var7.dEh = var4.vA();
            var7.dER = this.bj(var2) >= 0;
            var7.dEY = var7.dER;
            var7.dGN = var4.vQ();
            if (var7.dGN) {
               this.a(var1.mY(), var7, var5);
            }

            this.dDd.put(var1.mY(), var7);
         }

         return var7;
      }
   }

   private void a(nM var1, vP var2, long var3) {
      int var5 = Math.max(0, Math.min(3, var1.vz()));
      int var6 = Math.max(0, Math.min(3, var1.vA()));
      boolean var7 = var2.dEg >= 0 && var2.dEg != var5;
      boolean var8 = var2.dEh >= 0 && var2.dEh != var6;
      var2.dEg = var5;
      var2.dEh = var6;
      if (var7 || var8) {
         var2.dEF = var3;
         var2.dFg = var3;
         var2.dHb = var3;
         var2.dEE = var3;
         var2.dFe = var3;
         var2.dFh = 0L;
         var2.dEj = null;
         var2.dEi = 0L;
         if (var7) {
            var2.dEe = var2.dDY.d0(this.dJ(var5));
            var2.dEf = var2.dEa.aj(var2.dEe, var3);
            var2.dDW.reset();
            this.e(var2);
         }

         if (var8) {
            var2.dFB = 0L;
            var2.dFC = 0L;
            var2.dFE = -1;
            var2.dGj = Math.min(var2.dGj, var3);
         }
      }
   }

   private void t(ud var1, Player var2, nM var3) {
      vP var4 = this.dDd.get(var1.mY());
      if (var4 != null) {
         this.a(var2, var3, var4);
         var4.dGQ = vR.NONE;
         var4.dGR = null;
         this.a(var4, 0L, false);
         this.g(var2, var4, System.currentTimeMillis());
         var4.dFM = 0L;
         var4.dFN = 0L;
         var4.dFO = 0L;
         var4.dGv = 0L;
         var4.dGw = 0L;
         this.e(var4);
         var4.dFd = vH.STILL;
      }

      this.bn(var2);
      this.at(var2, var3);
      this.l(var1, var2);
   }

   private void a(Player var1, vP var2) {
      boolean var3 = this.bj(var1) >= 0;
      if (var3) {
         var2.dER = true;
      } else if (var2.dEG != vQ.LOAD_CROSSBOW) {
         var2.dER = false;
      }
   }

   private void l(ud var1, Player var2) {
      this.ai(var1);
      var1.NX().cancelNavigation();
      var2.setSprinting(false);
      var2.setSneaking(false);
   }

   private void a(vP var1, Player var2, Player var3, nM var4, long var5) {
      Location var7 = var3.getLocation().clone();
      Location var8 = var3.getEyeLocation().clone();
      if (!var1.dDX.isEmpty() && !var1.dDX.getLast().Rd().getWorld().equals(var7.getWorld())) {
         var1.dDX.clear();
         var1.dEk = null;
         var1.dEn = null;
         var1.dEo = 0L;
         var1.dEp = 0L;
         var1.dEj = null;
         var1.dEi = 0L;
         var1.dEl = null;
         var1.dEm.zero();
         var1.dEq.zero();
         var1.dEr.zero();
         var1.dEs.zero();
         var1.dEt = false;
         var1.dDW.reset();
      }

      boolean var9 = var5 - var4.cdE <= 550L;
      boolean var10 = (this.i(var2, var3) || this.c(var2, var3.getBoundingBox())) && (var9 || this.i(var2, var3, 82.0));
      var1.dEy = var10;
      if (var10) {
         var1.dEz = 0L;
         var1.dEA = 0L;
      } else if (var1.dEz == 0L) {
         var1.dEz = var5;
         var1.dEA = vl.ah(var5, this.c(var4.vz(), true) + 75L);
      }

      vM var11;
      if (var10) {
         ItemStack var12 = var3.getInventory().getItemInMainHand();
         ItemStack var13 = var3.getInventory().getItemInOffHand();
         Material var14 = this.an(var12);
         boolean var15 = vl.k(this.ao(var12), this.ao(var13));
         boolean var16 = var14 == Material.CROSSBOW && this.ap(var12) || this.an(var13) == Material.CROSSBOW && this.ap(var13);
         var11 = new vM(
            var5, var7, var8, var3.isSprinting(), this.cd(var3), qh.am(var3), true, var3.getFireTicks() > 0, this.bo(var3), var14, var15, var16, this.aw(var7)
         );
         var1.dEl = var11;
         if (this.a(var3.getWorld(), var3.getBoundingBox(), false) != null) {
            var1.dEm.zero();
            var1.dEq.multiply(0.25);
         } else {
            var1.dEm = var1.dEq.clone();
         }
      } else if (var1.dEl != null) {
         vM var25 = var1.dEl;
         double var27 = Math.min(12.0, Math.max(0.0, (var5 - var25.Rc()) / 50.0));
         if (this.av(var25.Rd())) {
            var27 = 0.0;
            var1.dEm.zero();
         }

         Vector var29 = var1.dEm.clone().multiply(var27);
         if (var29.length() > 4.0) {
            var29.normalize().multiply(4.0);
         }

         Location var33 = var25.Rd().clone().add(var29);
         Location var17 = var25.Re().clone().add(var29);
         boolean var18 = var5 - var25.Rc() <= 450L;
         var11 = new vM(
            var5, var33, var17, var18 && var25.Rf(), false, var25.Ga(), false, false, Material.AIR, var25.Rj(), var25.EM(), var25.Rk(), var25.Rl().clone()
         );
      } else {
         var11 = new vM(var5, var7, var8, false, false, true, false, false, Material.AIR, Material.AIR, false, false, new Vector());
         var1.dEl = var11;
      }

      var1.dDX.addLast(var11);

      while (!var1.dDX.isEmpty() && var5 - var1.dDX.getFirst().Rc() > 1200L) {
         var1.dDX.removeFirst();
      }

      long var26 = var5 - var1.dEf;
      vM var28 = var1.dDX.getFirst();

      for (vM var34 : var1.dDX) {
         if (var34.Rc() > var26) {
            break;
         }

         var28 = var34;
      }

      var1.dEk = var28;
      if (var28.Rg() && var28.Rc() > var1.dEo) {
         if (var1.dEn == null) {
            var1.dEn = var28.Rd().clone();
            var1.dEo = var28.Rc();
            var1.dEp = var28.Rc();
         } else {
            Vector var31 = var28.Rd().toVector().subtract(var1.dEn.toVector());
            boolean var35 = var31.lengthSquared() > 2.5E-5;
            if (var35) {
               double var36 = Math.max(1.0, (var28.Rc() - var1.dEo) / 50.0);
               Vector var19 = var31.multiply(1.0 / var36);
               var19.setY(Math.max(-0.7, Math.min(0.7, var19.getY())));
               double var20 = var19.clone().setY(0.0).length();
               if (var20 > 0.72) {
                  double var22 = 0.72 / var20;
                  var19.setX(var19.getX() * var22);
                  var19.setZ(var19.getZ() * var22);
               }

               if (var1.dEt) {
                  Vector var37 = var19.clone().subtract(var1.dEr).setY(0.0);
                  double var23 = var37.length();
                  if (var23 > 0.18) {
                     var37.multiply(0.18 / var23);
                  }

                  var1.dEs.multiply(0.72).add(var37.multiply(0.28));
               }

               double var38 = var1.dEa.a(0.32, var5);
               boolean var24 = var1.dEt && var1.dEr.clone().setY(0.0).lengthSquared() >= 0.0016 && var19.clone().setY(0.0).lengthSquared() >= 0.0016;
               var1.dEa.c(var28.Rc() - var1.dEo, var24);
               var1.dEr = var19.clone();
               var1.dEt = true;
               var1.dEq.multiply(1.0 - var38).add(var19.multiply(var38));
               var1.dEn = var28.Rd().clone();
               var1.dEo = var28.Rc();
               var1.dEp = var28.Rc();
            } else if (var28.Rc() - var1.dEo >= var1.dEa.g1(var5) && var28.Rc() - var1.dEp >= 50L) {
               var1.dEq.multiply(0.72);
               var1.dEr.multiply(0.58);
               var1.dEs.multiply(0.6);
               if (var1.dEq.lengthSquared() < 1.0E-5) {
                  var1.dEq.zero();
                  var1.dEr.zero();
               }

               var1.dEn = var28.Rd().clone();
               var1.dEo = var28.Rc();
               var1.dEp = var28.Rc();
            }
         }
      }

      if (ThreadLocalRandom.current().nextInt(100) < 3) {
         long var32 = var1.dDY.d0(this.dJ(var4.vz()));
         var1.dEe = Math.max(55L, var32 + ThreadLocalRandom.current().nextLong(-25L, 36L));
         var1.dEf = var1.dEa.aj(var1.dEe, var5);
      }
   }

   private void a(vP var1, Player var2, long var3) {
      double var5 = var2.getHealth() + var2.getAbsorptionAmount();
      if (var1.dIR > 0.0 && var5 + 0.05 < var1.dIR) {
         var1.cAn = var3;
         long var7 = var1.dGa > 0L ? var1.dFZ - var1.dGa : Long.MAX_VALUE;
         if (var3 - var1.dFZ <= 300L && var7 >= 280L && var7 <= 1050L) {
            var1.dGc = Math.min(6, var1.dGc + 1);
         } else {
            var1.dGc = 1;
         }

         if (var1.dGc >= 2) {
            var1.dGd = Math.max(var1.dGd, var3 + 950L);
            if (var3 >= var1.dGf) {
               long var9 = Math.round(Math.max(390.0, Math.min(850.0, var1.dGb)));
               var1.dGe = var3 + Math.max(90L, var9 - 105L);
               var1.dGf = var3 + 700L;
            }

            var1.dFe = var3;
            var1.dFi *= -1;
            if (var1.dIk == vC.NONE) {
               this.a(var1, var3, false);
               if (var1.dGQ != vR.NONE && !this.h(var1, var3)) {
                  this.b(var1, var3, false);
               }
            }
         }
      }

      if (var3 - var1.cAn > 1250L) {
         var1.dGc = 0;
      }

      var1.dIR = var5;
   }

   private void al(Player var1, nM var2, long var3) {
      if (var2.cee) {
         long var5 = var3 - var2.cef;
         Vector var7 = var1.getVelocity();
         double var8 = var7.getX() * var7.getX() + var7.getZ() * var7.getZ();
         boolean var10 = var5 <= 260L && qh.am(var1) && var8 < 0.0025 && Math.abs(var7.getY()) <= 0.05;
         boolean var11 = var5 >= 520L && qh.am(var1) && var7.getY() <= 0.05;
         if (var10 || var11 || var5 >= 1600L) {
            var2.cee = false;
            var2.cdZ = false;
            var2.cew = false;
            var2.cev = 0L;
         }
      }
   }

   private void a(vP var1, long var2) {
      boolean var4 = var1.dEk != null && var1.dEk.Rg() && var1.dEk.Ri() == Material.GOLDEN_APPLE;
      if (var4 && !var1.dIC) {
         var1.dIB = var2;
      } else if (!var4) {
         var1.dIB = 0L;
      }

      var1.dIC = var4;
   }

   private void a(int var1, vP var2, Player var3, Player var4, nM var5, long var6) {
      if (!var5.vQ()) {
         if (var2.dGN) {
            this.a(var1, var2, var6, true);
         }

         var2.dGN = false;
         this.a(var2);
      } else {
         if (!var2.dGN) {
            var2.dGN = true;
            this.a(var1, var2, var6);
         }

         if (var2.dEk != null && var2.dEk.Rg() && var2.dEk.Rc() > var2.dGK) {
            var2.dGK = var2.dEk.Rc();
            var2.dGP++;
            double var8 = this.b(var2, var3, var4);
            boolean var10 = var8 <= 5.2 && this.a(var2, var3.getLocation());
            var2.dDx = this.be(var2.dDx * 0.94 + (var10 && var2.dEk.Rf() ? 0.12 : -0.018));
            var2.dDz = this.be(var2.dDz * 0.997);
            if (var2.dEk.GN() && !var2.dGL && var8 >= 2.4 && var8 <= 4.8) {
               var2.dDy = this.be(var2.dDy * 0.9 + 0.2);
            } else {
               var2.dDy = this.be(var2.dDy * 0.994);
            }

            if (var2.dIC && !var2.dGM && var8 <= 6.5) {
               var2.dDA = this.be(var2.dDA * 0.88 + 0.22);
            } else {
               var2.dDA = this.be(var2.dDA * 0.996);
            }

            Vector var11 = var2.dEk.Rd().toVector().subtract(var3.getLocation().toVector()).setY(0.0);
            Vector var12 = var2.dEq.clone().setY(0.0);
            if (var11.lengthSquared() > 1.0E-5 && var12.lengthSquared() > 0.0025) {
               var11.normalize();
               var12.normalize();
               double var13 = Math.signum(var11.getX() * var12.getZ() - var11.getZ() * var12.getX());
               var2.dDB = Math.max(-1.0, Math.min(1.0, var2.dDB * 0.86 + var13 * 0.14));
            }

            var2.dGL = var2.dEk.GN();
            var2.dGM = var2.dIC;
            if (Math.abs(var2.dDB) >= 0.55 && var6 >= var2.dFe) {
               var2.dFi = var2.dDB >= 0.0 ? 1 : -1;
            }

            if (var6 >= var2.dGG && var6 >= var2.dGH) {
               if (var2.dDz >= 0.42) {
                  var2.dGF = vL.WATER_LOCK;
               } else if (var2.dDx >= 0.52) {
                  var2.dGF = vL.CHASE_PUNISH;
               } else if (var2.dDy >= 0.36) {
                  var2.dGF = vL.SHIELD_FEINT;
               } else if (!(var2.dDA >= 0.28) && (!(var8 <= 4.5) || var10)) {
                  var2.dGF = vL.NONE;
               } else {
                  var2.dGF = vL.DIRECT_PRESSURE;
               }

               var2.dGG = var6 + ThreadLocalRandom.current().nextLong(650L, 1201L) + var2.dEa.h1(var6);
               var2.dGH = var6 + ThreadLocalRandom.current().nextLong(450L, 851L);
            }

            this.a(var1, var2, var6, false);
         }
      }
   }

   private double be(double var1) {
      return Math.max(0.0, Math.min(1.0, var1));
   }

   private void a(vP var1) {
      var1.dGF = vL.NONE;
      var1.dGG = 0L;
      var1.dGH = 0L;
      var1.dDx = 0.0;
      var1.dDy = 0.0;
      var1.dDz = 0.0;
      var1.dDA = 0.0;
      var1.dDB = 0.0;
      var1.dGL = false;
      var1.dGM = false;
      var1.dGP = 0;
   }

   private void a(int var1, vP var2, long var3) {
      if (var2 != null && var2.cyL != null) {
         vI var5 = new vI(var1, var2.cyL);
         vJ var6 = this.dDe.get(var5);
         if (var6 != null && var6.dDD > 0 && var6.dDC > 0L) {
            long var7 = Math.max(0L, var3 - var6.dDC);
            double var9 = vl.a(1.0, var7, 600000.0, var6.dDD);
            if (var9 < 0.02) {
               this.dDe.remove(var5);
            } else {
               var2.dDx = this.be(vl.a(var6.dDx, var7, 600000.0, var6.dDD));
               var2.dDy = this.be(vl.a(var6.dDy, var7, 600000.0, var6.dDD));
               var2.dDz = this.be(vl.a(var6.dDz, var7, 600000.0, var6.dDD));
               var2.dDA = this.be(vl.a(var6.dDA, var7, 600000.0, var6.dDD));
               var2.dDB = Math.max(-1.0, Math.min(1.0, vl.a(var6.dDB, var7, 600000.0, var6.dDD)));
               var2.dGO = var3;
               var2.dGP = 0;
            }
         }
      }
   }

   private void a(int var1, vP var2, long var3, boolean var5) {
      if (var2 != null && var2.cyL != null && var2.dGP > 0) {
         if (var5 || var3 - var2.dGO >= 1000L) {
            vJ var6 = this.dDe.computeIfAbsent(new vI(var1, var2.cyL), var0 -> new vJ());
            var6.dDx = this.be(var2.dDx);
            var6.dDy = this.be(var2.dDy);
            var6.dDz = this.be(var2.dDz);
            var6.dDA = this.be(var2.dDA);
            var6.dDB = Math.max(-1.0, Math.min(1.0, var2.dDB));
            var6.dDD = Math.min(10000, var6.dDD + var2.dGP);
            var6.dDC = var3;
            var2.dGP = 0;
            var2.dGO = var3;
         }
      }
   }

   private void a(Player var1, nM var2, vP var3, long var4) {
      if (var3.dHI) {
         this.a(var3, var4, false);
      }

      if (var3.dHV > 0L) {
         this.i(var3);
      }

      if (var3.dHZ == vy.FULLBOX) {
         var3.dHZ = vy.NONE;
         var3.dIa = null;
         var3.dIb = 0L;
      }

      if (!var2.vI() && var3.dIk != vC.NONE) {
         var3.dIk = vC.NONE;
         if (var3.dEC == vE.DISENGAGE || var3.dEC == vE.HEAL) {
            this.a(var3, var3.dFa ? vE.NEUTRAL : vE.PREPARE, var4, 120L);
         }
      }

      vQ var6 = var3.dEG;

      boolean var7 = switch (var6) {
         case NONE, RANGED_RELEASE -> false;
         case LOAD_CROSSBOW, AIM_CROSSBOW -> !var2.vE();
         case DRAW_BOW -> !var2.vD();
         case EAT_GAPPLE -> !var2.vI();
      };
      if (var7) {
         if (var6 == vQ.LOAD_CROSSBOW) {
            var3.dEY = true;
         } else if (var6 == vQ.EAT_GAPPLE && var3.dEO) {
            var3.dEZ = true;
         }

         this.a(var1, var2, var3);
         if (var6 == vQ.EAT_GAPPLE || !var2.vI()) {
            var3.dIk = vC.NONE;
         }

         this.a(var3, var3.dFa ? vE.NEUTRAL : vE.PREPARE, var4, 180L);
         this.ca(var1);
      }

      if (var3.dGQ != vR.NONE && !this.a(var3.dGQ, var2)) {
         this.b(var3, var4, false);
         this.ca(var1);
      }

      if (var3.dHi != vS.NONE && (!var2.vH() || !var2.vF())) {
         this.h(var3);
      }

      if (var3.dHI) {
         boolean var8 = var3.dHG.stream().anyMatch(var0 -> var0.Rm() == vN.BLOCK);
         boolean var9 = var3.dHG.stream().anyMatch(var0 -> var0.Rm() == vN.WEB);
         boolean var10 = var3.dHG.stream().anyMatch(var0 -> var0.Rm() == vN.LAVA);
         if (!var2.vH()
            || var8 && !this.w(var1, Material.OAK_PLANKS)
            || var9 && !this.w(var1, Material.COBWEB)
            || var10 && (!var2.vF() || !this.w(var1, Material.LAVA_BUCKET))) {
            this.a(var3, var4, true);
            this.ca(var1);
         }
      }

      if ((!var2.vJ() || !var2.vK()) && var3.dFN > 0L) {
         this.f(var1, var3);
      }

      if (!var2.vJ() || !var2.vK()) {
         this.a(var1, var3, false, var4);
      }
   }

   private boolean a(vR var1, nM var2) {
      return switch (var1) {
         case NONE -> true;
         case S_HOLD_WEB, FRONT_WEB, WEB_DRAIN, HEAD_WEB, HEAD_WEB_BLOCK -> var2.vH();
         case S_HOLD_LAVA, WEB_LAVA, RE_LAVA, LAVA_BLOCK -> var2.vF();
         case DRAIN_WATER -> var2.vG();
         case WATER_DUNK -> var2.vG();
      };
   }

   private void a(vP var1, Player var2, Player var3, long var4) {
      double var6 = this.b(var1, var2, var3);
      if (!var1.dFx && var6 <= 4.15) {
         var1.dFx = true;
         var1.dFy = var4;
         var1.dFA++;
         var1.dFF = false;
         var1.dFc = 0;
         if (var1.dIk == vC.NONE) {
            this.a(var1, vE.ENTRY, var4, 420L);
         }
      } else if (var1.dFx && var6 >= 5.55 && var4 - var1.dFQ > 300L) {
         var1.dFx = false;
         var1.dFz = var4;
         var1.dFF = false;
         this.g(var2, var1, var4);
         if (var1.dIk == vC.NONE) {
            this.a(var1, vE.NEUTRAL, var4, 380L);
         }
      }
   }

   private void b(Player var1, nM var2, vP var3, long var4) {
      if (!var2.vT()) {
         var3.dFB = 0L;
         var3.dFC = 0L;
      } else {
         if (var3.dFC > 0L && var4 >= var3.dFC) {
            var3.dFC = 0L;
         }

         if (var3.dFC > var4) {
            if (this.a(var1, var3, var4)) {
               this.a(var3, vE.PRESSURE, var4, 260L);
               var3.dEF = Math.min(var3.dEF, var4 + 70L);
               var3.dFg = Math.min(var3.dFg, var4 + 80L);
               var3.dHb = Math.min(var3.dHb, var4 + 95L);
               if (var3.dFd == vH.BAIT || var3.dFd == vH.RETREAT) {
                  var3.dFe = var4;
               }
            }
         } else if (var3.dFB > 0L) {
            if (!var3.dFx || var3.dFE != var3.dFA) {
               var3.dFB = 0L;
            } else if (var4 >= var3.dFB) {
               var3.dFB = 0L;
               if (this.a(var1, var3, var4) && var3.dEk != null && var3.dEk.Rg() && !(var1.getHealth() + var1.getAbsorptionAmount() <= 8.0)) {
                  int var9 = vl.dB(var2.vA());
                  if (vl.an(var9, ThreadLocalRandom.current().nextInt(100))) {
                     var3.dFC = vl.f0(var4);
                     long var10 = ThreadLocalRandom.current().nextLong(45000L, 70001L);
                     var3.dFD = var3.dFC > Long.MAX_VALUE - var10 ? Long.MAX_VALUE : var3.dFC + var10;
                     var3.dFh = 0L;
                     var3.dGI = 0L;
                     var3.dFe = var4;
                     var3.dEF = var4;
                     var3.dFg = var4;
                     var3.dHb = var4;
                     this.e(var3);
                     this.g(var1, var3, var4);
                     this.a(var3, vE.PRESSURE, var4, 260L);
                  }
               }
            }
         } else {
            boolean var6 = this.b(var1, var3, var4);
            boolean var7 = var3.dIk != vC.NONE || var3.dEG == vQ.EAT_GAPPLE;
            boolean var8 = var3.dEk != null && var3.dEk.Rg();
            if (vl.a(true, var3.dFx, var8, var7, var6, var1.getHealth() + var1.getAbsorptionAmount(), var4, var3.dFD, var3.dFA, var3.dFE)) {
               var3.dFE = var3.dFA;
               var3.dFB = var4 + ThreadLocalRandom.current().nextLong(850L, 2501L);
            }
         }
      }
   }

   private boolean a(Player var1, vP var2, long var3) {
      boolean var5 = var2.dEG != vQ.NONE;
      boolean var6 = var2.dEG == vQ.LOAD_CROSSBOW || var2.dEG == vQ.AIM_CROSSBOW || var2.dEG == vQ.DRAW_BOW || var2.dEG == vQ.RANGED_RELEASE || var3 < var2.dGy;
      boolean var7 = var2.dGk > 0L || var2.dFN > 0L;
      boolean var8 = var2.dGQ != vR.NONE || var2.dHi != vS.NONE || var2.dHI || var2.dHo != null || this.h(var2, var3);
      boolean var9 = var2.dEk != null && var2.dEk.Rg();
      return vl.a(var2.dFC > var3 && var9, var2.dIk != vC.NONE, this.b(var1, var2, var3), var5, var7, var6, var8);
   }

   private boolean b(Player var1, vP var2, long var3) {
      if (var1 == null) {
         return true;
      } else {
         boolean var5 = var1.getFallDistance() >= 2.0F || !qh.am(var1) && var1.getVelocity().getY() < -0.52;
         boolean var6 = var2.dHo != null && (var2.dHr == vA.EXTINGUISH || var2.dHr == vA.WEB_ESCAPE || var2.dHr == vA.CLUTCH || var2.dHr == vA.SEPARATION);
         return var1.getFireTicks() > 0
            || this.ce(var1)
            || this.bY(var1) != null
            || var5
            || var6
            || var2.dIM
            || var2.dIP != null
            || var2.dIs > 0L
            || var3 < var2.dHx;
      }
   }

   private boolean a(ud var1, Player var2, Player var3, nM var4, vP var5, long var6) {
      if (var5.dEk != null && var5.dEk.Rg()) {
         return false;
      } else if (var5.dEG == vQ.NONE && var5.dIk == vC.NONE) {
         if (var5.dEz == 0L) {
            var5.dEz = var6;
            var5.dEA = vl.ah(var6, this.c(var4.vz(), true) + 75L);
         }

         Location var8 = this.a(var5, 0);
         Location var9 = this.b(var5, 0);
         boolean var10 = vl.a(var5.dEy, var6, var5.dEA);
         if (var5.dEy) {
            Location var16 = this.a(var2, var3, var5, var4.vz(), var6);
            if (var16 != null) {
               var5.dDW.a(var2, var16, var4.vz(), var6, vo.MELEE);
            }

            double var12 = this.h(var2.getLocation(), var3.getLocation());
            this.a(var5, vE.ENTRY, var6, 220L);
            this.a(var1, var2, var3, var4, var5, var12 < 1.75 ? vH.FLANK : vH.APPROACH, var6, 0.82);
            return true;
         } else if (!var10) {
            return true;
         } else {
            if (var9 != null) {
               var5.dDW.a(var2, var9, var4.vz(), var6, vo.MELEE);
            }

            if (var8 != null && var8.getWorld() != null && var8.getWorld().equals(var2.getWorld())) {
               double var11 = this.h(var2.getLocation(), var8);
               if (var11 > 1.05) {
                  this.a(var1, var2, var3, var4, var5, var8, false, var6, 0.92);
                  return true;
               } else {
                  if (var6 >= var5.dEB) {
                     var5.dFi *= -1;
                     var5.dEB = var6 + ThreadLocalRandom.current().nextLong(320L, 621L);
                  }

                  if (var9 != null) {
                     Vector var13 = var9.toVector().subtract(var2.getEyeLocation().toVector()).setY(0.0);
                     if (var13.lengthSquared() < 1.0E-5) {
                        var13 = var2.getEyeLocation().getDirection().setY(0.0);
                     }

                     if (var13.lengthSquared() > 1.0E-5) {
                        var13.normalize();
                        Vector var14 = new Vector(-var13.getZ(), 0.0, var13.getX()).multiply(var5.dFi * 1.35);
                        Location var15 = var2.getEyeLocation().add(var13.multiply(4.0).add(var14));
                        var5.dDW.a(var2, var15, var4.vz(), var6, vo.MELEE);
                     }
                  }

                  this.a(var5, vE.ENTRY, var6, 180L);
                  this.a(var1, var2, var3, var4, var5, vH.FLANK, var6, 0.68);
                  return true;
               }
            } else {
               this.a(var5, vE.ENTRY, var6, 180L);
               this.a(var1, var2, var3, var4, var5, vH.FLANK, var6, 0.58);
               return true;
            }
         }
      } else {
         return false;
      }
   }

   private void a(vP var1, vE var2, long var3, long var5) {
      if (var1.dEC != var2 || var3 >= var1.dEE) {
         var1.dEC = var2;
         var1.dED = var3;
         var1.dEE = var3 + var5;
      }
   }

   private Location a(vP var1, int var2) {
      if (var1.dEk == null) {
         return null;
      } else {
         Location var3 = var1.dEk.Rd().clone();
         int var4 = this.av(var1.dEk.Rd()) ? 0 : Math.max(0, var2);
         Vector var5 = var1.dEq.clone().multiply(var4);
         if (var5.length() > 4.0) {
            var5.normalize().multiply(4.0);
         }

         return var3.add(var5);
      }
   }

   private Location b(vP var1, int var2) {
      Location var3 = this.a(var1, var2);
      return var3 == null ? null : var3.add(0.0, 1.55, 0.0);
   }

   private long b(vP var1, long var2) {
      return var1 != null && var1.dEk != null ? Math.max(0L, Math.min(600L, var2 - var1.dEk.Rc())) : 0L;
   }

   private double b(vP var1) {
      if (var1 != null && var1.dEt) {
         Vector var2 = var1.dEr.clone().subtract(var1.dEq).setY(0.0);
         double var3 = Math.min(0.48, var2.length() / 0.45);
         double var5 = Math.min(0.22, var1.dEs.clone().setY(0.0).length() / 0.32);
         return this.be(0.94 - var3 - var5);
      } else {
         return 0.2;
      }
   }

   private Vector c(vP var1) {
      Vector var2 = var1.dEq.clone();
      if (var1.dEt) {
         var2.multiply(0.7).add(var1.dEr.clone().multiply(0.3));
      }

      var2.setY(Math.max(-0.7, Math.min(0.7, var2.getY())));
      double var3 = var2.clone().setY(0.0).length();
      if (var3 > 0.72) {
         double var5 = 0.72 / var3;
         var2.setX(var2.getX() * var5);
         var2.setZ(var2.getZ() * var5);
      }

      return var2;
   }

   private Vector a(vP var1, double var2, double var4) {
      if (var1 != null && var1.dEk != null && !(var2 <= 0.0) && !this.av(var1.dEk.Rd())) {
         Vector var6 = this.c(var1);
         Vector var7 = var1.dEs.clone().setY(0.0);
         Vector var8 = new Vector();
         double var9 = Math.min(24.0, var2);
         int var11 = 0;
         double var12 = var6.clone().setY(0.0).length();

         for (double var14 = Math.max(0.34, Math.min(0.78, var12 + 0.16)); var9 > 1.0E-6; var11++) {
            double var16 = Math.min(1.0, var9);
            var8.add(var6.clone().multiply(var16));
            double var18 = Math.pow(0.58, var11) * var16;
            var6.add(var7.clone().multiply(var18));
            double var20 = var6.clone().setY(0.0).length();
            if (var20 > var14) {
               double var22 = var14 / var20;
               var6.setX(var6.getX() * var22);
               var6.setZ(var6.getZ() * var22);
            }

            var9 -= var16;
         }

         if (var8.length() > var4) {
            var8.normalize().multiply(var4);
         }

         return var8;
      } else {
         return new Vector();
      }
   }

   private Location a(vP var1, Player var2, vU var3, long var4, boolean var6) {
      if (var1 != null && var1.dEk != null) {
         if (var3 == vU.MELEE && var4 == 0L && !var6 && var1.dEj != null && var1.dEi == var1.dEd) {
            return var1.dEj.clone();
         } else {
            Location var7 = var1.dEk.Rd().clone();
            long var8 = var1.dEd > 0L ? var1.dEd : var1.dEk.Rc();
            boolean var10 = var6 || this.av(var7);
            long var11 = var1.dEa.a(var3, this.b(var1, var8), var4, this.b(var1), var10, var8);

            double var13 = switch (var3) {
               case MELEE -> 1.65;
               case PROJECTILE -> 7.0;
               case COBWEB, LAVA, WATER -> 4.5;
            };
            Vector var15 = this.a(var1, var11 / 50.0, var13);
            if (!(var15.lengthSquared() < 1.0E-8) && var2 != null && var7.getWorld() != null) {
               int var20 = Math.max(1, (int)Math.ceil(var15.length() / 0.18));
               Location var17 = var7.clone();

               for (int var18 = 1; var18 <= var20; var18++) {
                  Location var19 = var7.clone().add(var15.clone().multiply((double)var18 / var20));
                  if (!this.as(var19)) {
                     break;
                  }

                  var17 = var19;
               }

               this.a(var1, var3, var4, var6, var17);
               return var17;
            } else {
               Location var16 = var7.add(var15);
               this.a(var1, var3, var4, var6, var16);
               return var16;
            }
         }
      } else {
         return var2 == null ? null : var2.getLocation();
      }
   }

   private void a(vP var1, vU var2, long var3, boolean var5, Location var6) {
      if (var2 == vU.MELEE && var3 == 0L && !var5 && var6 != null) {
         var1.dEi = var1.dEd;
         var1.dEj = var6.clone();
      }
   }

   private boolean as(Location var1) {
      if (var1 != null && var1.getWorld() != null) {
         double[] var2 = new double[]{-0.27, 0.27};
         double[] var3 = new double[]{0.08, 1.02, 1.72};

         for (double var7 : var2) {
            for (double var12 : var2) {
               for (double var17 : var3) {
                  Block var19 = var1.clone().add(var7, var17, var12).getBlock();
                  Material var20 = var19.getType();
                  if (!var19.isPassable() && var20 != Material.COBWEB && var20 != Material.WATER && var20 != Material.LAVA) {
                     return false;
                  }
               }
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private BoundingBox b(Player var1, vP var2) {
      Location var3 = this.a(var2, var1, vU.MELEE, 0L, false);
      if (var1 != null && var3 != null) {
         Vector var4 = var3.toVector().subtract(var1.getLocation().toVector());
         return var1.getBoundingBox().clone().shift(var4);
      } else {
         return var1 == null ? new BoundingBox() : var1.getBoundingBox().clone();
      }
   }

   private Location a(Player var1, Player var2, vP var3, int var4) {
      if (var1 != null && var2 != null && var3.dEk != null && var3.dEk.Rg()) {
         BoundingBox var5 = this.b(var2, var3);
         if (var4 > 0) {
            Vector var6 = var3.dEq.clone().multiply(var4);
            if (var6.length() > 1.25) {
               var6.normalize().multiply(1.25);
            }

            var5.shift(var6);
         }

         Location var28 = var3.dDW.a(var1, var5, Math.max(0, var3.dEg), var3.dEd > 0L ? var3.dEd : System.currentTimeMillis(), false);
         Location var7 = var1.getEyeLocation();
         if (var28 != null && this.ai(var7, var28)) {
            return var28;
         } else {
            double var8 = (var5.getMinX() + var5.getMaxX()) * 0.5;
            double var10 = (var5.getMinZ() + var5.getMaxZ()) * 0.5;
            double var12 = Math.min(0.17, (var5.getMaxX() - var5.getMinX()) * 0.26);
            double var14 = Math.min(0.17, (var5.getMaxZ() - var5.getMinZ()) * 0.26);
            double[] var16 = new double[]{
               Math.min(var5.getMaxY() - 0.08, var5.getMinY() + 1.48),
               Math.min(var5.getMaxY() - 0.08, var5.getMinY() + 1.12),
               Math.min(var5.getMaxY() - 0.08, var5.getMinY() + 0.82),
               Math.min(var5.getMaxY() - 0.08, var5.getMinY() + 0.5),
               var5.getMinY() + 0.24
            };
            double[][] var17 = new double[][]{{0.0, 0.0}, {var12, 0.0}, {-var12, 0.0}, {0.0, var14}, {0.0, -var14}};

            for (double var21 : var16) {
               for (double[] var26 : var17) {
                  Location var27 = new Location(var1.getWorld(), var8 + var26[0], var21, var10 + var26[1]);
                  if (this.ai(var7, var27)) {
                     return var27;
                  }
               }
            }

            return null;
         }
      } else {
         return null;
      }
   }

   private Location b(Player var1, Player var2, vP var3, int var4) {
      Location var5 = this.a(var1, var2, var3, var4);
      return var5 != null ? var5 : this.b(var3, var4);
   }

   private Location a(Player var1, Player var2, vP var3, int var4, long var5) {
      return var1 != null && var2 != null ? var3.dDW.a(var1, var2.getBoundingBox(), var4, var5, false) : null;
   }

   private boolean b(ud var1, Player var2, Player var3, nM var4, vP var5, long var6) {
      double var8 = this.b(var5, var2, var3);
      if (!(var8 < 3.6) && var6 - var5.dEc <= 5200L) {
         this.a(var5, vE.PREPARE, var6, 350L);
         this.ai(var1);
         var1.NX().cancelNavigation();
         this.a(var1, var2, var3, var4, var5, vH.BAIT, var6, 0.65);
         if (var6 < var5.dFb) {
            return true;
         } else if (!var5.dEY && var8 >= 5.0) {
            if (var4.vE() && var4.vP() > 0 && this.k(var2, Material.CROSSBOW) && this.k(var2, Material.ARROW)) {
               this.c(var2, var4, var5, var6);
               return true;
            } else {
               var5.dEY = true;
               this.a(var5, var6, 35L, 120L);
               return true;
            }
         } else if (!var5.dEY && var8 < 5.0) {
            var5.dEY = true;
            this.a(var5, var6, 35L, 120L);
            return true;
         } else {
            if (!var5.dEZ) {
               if (var4.vI() && var2.getAbsorptionAmount() < 1.0 && this.k(var2, Material.GOLDEN_APPLE)) {
                  this.a(var1, var2, var4, var5, var6, true);
                  return true;
               }

               var5.dEZ = true;
            }

            var5.dFa = true;
            this.a(var5, vE.NEUTRAL, var6, 300L);
            this.cb(var2);
            return false;
         }
      } else {
         var5.dFa = true;
         this.a(var5, vE.NEUTRAL, var6, 250L);
         return false;
      }
   }

   private void a(vP var1, long var2, long var4, long var6) {
      var1.dFb = var2 + var1.dDY.a(var4, var6, var1.dDZ.nextDouble());
   }

   private void c(Player var1, nM var2, vP var3, long var4) {
      if (var4 < var3.dET || var3.dEU || var3.dES >= 2) {
         var3.dEY = true;
         if (!var3.dFa) {
            this.a(var3, var4, 45L, 140L);
         }
      } else if (!this.v(var1, Material.CROSSBOW)) {
         var3.dEY = true;
         if (!var3.dFa) {
            this.a(var3, var4, 45L, 140L);
         }
      } else {
         this.at(var1, var2);
         var3.dEG = vQ.LOAD_CROSSBOW;
         var3.dEH = var4;
         var3.dEJ = var4 + 50L;
         var3.dEK = var3.dEJ;
         var3.dEL = 0L;
         var3.dEN = 0;
         var3.dEM = 0L;
         var3.dFd = vH.RANGED_STRAFE;
         var3.dFe = var4 + 3200L;
         var3.dEI = var4 + 3200L;
         var3.cCp = false;
      }
   }

   private void d(Player var1, nM var2, vP var3, long var4) {
      if (this.v(var1, Material.BOW)) {
         this.at(var1, var2);
         var3.dEG = vQ.DRAW_BOW;
         var3.dEH = var4;
         var3.dEJ = var4 + 50L;
         var3.dEK = var3.dEJ;
         var3.dEL = 0L;
         var3.dEN = 0;
         var3.dEM = 0L;

         long var6 = switch (var2.vz()) {
            case 0 -> 1120L;
            case 1 -> 1030L;
            case 2 -> 960L;
            default -> 900L;
         };
         var3.dEI = var3.dEJ + var6 + var3.dDY.a(150L, 389L, var3.dDZ.nextDouble());
         this.a(var3, var2, var4);
         var3.cCp = false;
      }
   }

   private void a(ud var1, Player var2, nM var3, vP var4, long var5, boolean var7) {
      if (!this.w(var2, Material.GOLDEN_APPLE)) {
         this.a(var2, Material.GOLDEN_APPLE, 4);
      }

      if (!this.v(var2, Material.GOLDEN_APPLE)) {
         if (var7) {
            var4.dEZ = true;
         } else {
            var4.dIk = vC.CREATE_SPACE;
            var4.cBc = var5 + var4.dDY.d1(350L);
         }
      } else {
         this.at(var2, var3);
         this.a(var2, var4, false, var5);
         this.e(var4);
         this.ai(var1);
         this.b(var1, var4, var5);
         var1.NX().cancelNavigation();
         var4.dEG = vQ.EAT_GAPPLE;
         var4.dEH = var5;
         var4.dEI = var5 + 1610L;
         var4.dEJ = var5;
         var4.dEK = 0L;
         var4.dEN = 0;
         var4.dEM = 0L;
         var4.dEO = var7;
         var4.dEP = this.y(var2, Material.GOLDEN_APPLE);
         var4.dEQ = var2.getAbsorptionAmount();
         if (!var7) {
            var4.dIk = vC.EATING;
            var4.dIl = var5;
         }

         this.a(var4, var7 ? vE.PREPARE : vE.HEAL, var5, 1610L);
         var4.cCp = this.bl(var2);
      }
   }

   private void c(ud var1, Player var2, Player var3, nM var4, vP var5, long var6) {
      double var8 = this.b(var5, var2, var3);
      switch (var5.dEG) {
         case NONE:
         default:
            break;
         case LOAD_CROSSBOW:
            this.a(var1, var2, var3, var4, var5, var6, var8);
            break;
         case AIM_CROSSBOW:
            this.c(var1, var2, var3, var4, var5, var6, var8);
            break;
         case DRAW_BOW:
            this.b(var1, var2, var3, var4, var5, var6, var8);
            break;
         case RANGED_RELEASE:
            this.d(var1, var2, var3, var4, var5, var6);
            break;
         case EAT_GAPPLE:
            this.d(var1, var2, var3, var4, var5, var6, var8);
      }
   }

   private void e(Player var1, nM var2, vP var3, long var4) {
      boolean var6 = qi.g1(var1);
      var2.cfc = qi.h0(var1);
      if (var6) {
         if (var3.dEG == vQ.LOAD_CROSSBOW) {
            this.b(var1, var3, var4, true);
         } else if (var3.dEG == vQ.DRAW_BOW || var3.dEG == vQ.AIM_CROSSBOW || var3.dEG == vQ.RANGED_RELEASE) {
            this.a(var1, var2, var3, var4, false);
         } else if (var3.dEG == vQ.EAT_GAPPLE && var1.getHealth() >= 10.0) {
            this.a(var1, var2, var3);
            this.ca(var1);
         }

         if (var1.getHealth() >= 10.0 && var3.dIk != vC.NONE) {
            var3.dIk = vC.NONE;
            var3.dIl = 0L;
            var3.dIm = 0L;
            var3.cBc = Math.max(var3.cBc, var4 + 450L);
         }

         var3.dEY = true;
         if (var1.getHealth() >= 10.0) {
            var3.dEZ = true;
         }

         Material var7 = var1.getInventory().getItemInMainHand().getType();
         if (var7 == Material.BOW || var7 == Material.CROSSBOW) {
            this.ca(var1);
         }
      }
   }

   private void a(ud var1, Player var2, Player var3, nM var4, vP var5, long var6, double var8) {
      if (this.bj(var2) >= 0) {
         this.a(var2, var5, var6, true);
      } else {
         Location var10 = this.b(var2, var3, var5, 1);
         if (var10 != null) {
            var5.dDW.a(var2, var10, var4.vz(), var6, vo.MELEE);
         }

         boolean var11 = var5.dEk != null && var5.dEk.Rg() && this.a(var5, var2.getLocation()) && var5.dEq.clone().setY(0.0).lengthSquared() >= 0.01;
         vH var12 = !var11 && !(var8 < 9.0) ? vH.STILL : vH.RANGED_STRAFE;
         this.a(var1, var2, var3, var4, var5, var12, var6, 0.54);
         int var13 = this.u(var2.getInventory().getItemInMainHand());
         int var14 = this.bm(var2);
         boolean var15 = var14 >= Math.max(1, var13 - 3);
         boolean var16 = var8 < 3.15;
         boolean var17 = var8 < 4.55 && (var11 || this.c(var5, var2, var3, var6));
         if (!var16 && (!var17 || var15)) {
            if (!this.a(var2, var5, Material.CROSSBOW, var6, var13 * 50L)) {
               this.a(var2, var5, var6, false);
            } else if (this.f(var2, Material.CROSSBOW)) {
               if (this.bm(var2) >= var13) {
                  this.c(var2, var5, var6);
               } else if (var6 >= var5.dEI) {
                  this.a(var2, var5, var6, false);
               }
            }
         } else {
            this.b(var2, var5, var6, true);
            var5.dFa = true;
         }
      }
   }

   private void c(Player var1, vP var2, long var3) {
      int var5 = var1.getInventory().getHeldItemSlot();
      ItemStack var6 = var1.getInventory().getItem(var5);
      if (var6 != null && var6.getType() == Material.CROSSBOW && var6.getItemMeta() instanceof CrossbowMeta && this.k(var1, Material.ARROW)) {
         EntityLoadCrossbowEvent var7 = new EntityLoadCrossbowEvent(var1, var6, EquipmentSlot.HAND);
         Bukkit.getPluginManager().callEvent(var7);
         if (var7.isCancelled()) {
            this.a(var1, var2, var3, false);
         } else {
            int var8 = var1.getInventory().getHeldItemSlot();
            ItemStack var9 = var1.getInventory().getItem(var8);
            if (var8 == var5 && var9 != null && var9.getType() == Material.CROSSBOW && var9.getItemMeta() instanceof CrossbowMeta var10) {
               this.bn(var1);
               if (var7.shouldConsumeItem() && !this.a(var1, Material.ARROW)) {
                  this.a(var1, var2, var3, false);
               } else {
                  var10.setChargedProjectiles(List.of(new ItemStack(Material.ARROW)));
                  var9.setItemMeta(var10);
                  var1.getInventory().setItem(var8, var9);
                  this.b(var1.getLocation(), Sound.ITEM_CROSSBOW_LOADING_END, 0.65F, 1.0F);
                  this.a(var1, var2, var3, true);
               }
            } else {
               this.a(var1, var2, var3, false);
            }
         }
      } else {
         this.a(var1, var2, var3, false);
      }
   }

   private void b(ud var1, Player var2, Player var3, nM var4, vP var5, long var6, double var8) {
      Location var10 = this.a(var5, var2, 3.0, var6);
      if (var10 != null) {
         var5.dDW.a(var2, var10, var4.vz(), var6, vo.RANGED);
      }

      this.a(var1, var2, var3, var4, var5, vH.RANGED_STRAFE, var6, 0.46);
      if (var5.dEk != null && var5.dEk.Rg() && this.i(var2, var3)) {
         var5.dEM = 0L;
      } else {
         if (var5.dEM == 0L) {
            var5.dEM = var6;
         }

         if (var6 - var5.dEM > 250L) {
            this.a(var2, var4, var5, var6, false);
            return;
         }
      }

      boolean var11 = var8 < 4.8;
      boolean var12 = var8 < 6.2 && this.c(var5, var2, var3, var6) && var5.dEI - var6 > 250L;
      if (!var11 && !var12) {
         long var13 = this.bd(var4);
         if (!this.a(var2, var5, Material.BOW, var6, var13)) {
            this.a(var2, var4, var5, var6, false);
         } else if (this.f(var2, Material.BOW)) {
            double var15 = this.c(var4, var8);
            if (this.bm(var2) >= 20 && var6 >= var5.dEI && var10 != null && var5.dDW.q(var2, var10) <= var15) {
               ItemStack var17 = var2.getInventory().getItemInMainHand();
               if (var17 == null || var17.getType() != Material.BOW) {
                  this.a(var2, var4, var5, var6, false);
                  return;
               }

               ItemStack var18 = var17.clone();
               this.bn(var2);
               var5.cCp = false;
               boolean var19 = this.a(var2, var18, 3.0, true, true);
               if (var19) {
                  var5.dFc++;
                  this.d(var5, var6);
               } else {
                  this.a(var2, var4, var5, var6, false);
               }

               var5.dEX = 0L;
               var5.dEF = var6 + (var19 ? ThreadLocalRandom.current().nextLong(650L, 1250L) : ThreadLocalRandom.current().nextLong(1200L, 1800L));
            } else if (this.bm(var2) >= 20 && var6 > var5.dEI + 900L || var6 - var5.dEH > 6000L) {
               this.a(var2, var4, var5, var6, false);
            }
         }
      } else {
         this.a(var2, var4, var5, var6, true);
      }
   }

   private void c(ud var1, Player var2, Player var3, nM var4, vP var5, long var6, double var8) {
      int var10 = this.bj(var2);
      if (var10 < 0) {
         this.a(var2, var4, var5, var6, false);
         var5.dER = false;
      } else {
         var2.getInventory().setHeldItemSlot(var10);
         Location var11 = this.a(var5, var2, 3.15, var6);
         if (var11 != null) {
            var5.dDW.a(var2, var11, var4.vz(), var6, vo.RANGED);
         }

         this.a(var1, var2, var3, var4, var5, vH.RANGED_STRAFE, var6, 0.72);
         if (var5.dEk != null && var5.dEk.Rg() && this.i(var2, var3)) {
            var5.dEM = 0L;
         } else {
            if (var5.dEM == 0L) {
               var5.dEM = var6;
            }

            if (var6 - var5.dEM > 250L) {
               this.a(var2, var4, var5, var6, false);
               return;
            }
         }

         if (var8 < 4.5) {
            this.a(var2, var4, var5, var6, true);
         } else {
            if (var6 >= var5.dEI && var11 != null && var5.dDW.q(var2, var11) <= this.c(var4, var8) + 0.2) {
               if (this.i(var2, var4, var5, var6)) {
                  this.d(var5, var6);
               } else {
                  this.a(var2, var4, var5, var6, false);
               }
            } else if (var6 > var5.dEI + 650L) {
               this.a(var2, var4, var5, var6, false);
            }
         }
      }
   }

   private void d(ud var1, Player var2, Player var3, nM var4, vP var5, long var6) {
      this.a(var1, var2, var3, var4, var5, vH.RANGED_STRAFE, var6, 0.62);
      if (var6 >= var5.dEI) {
         var5.dEG = vQ.NONE;
         this.d(var5);
         this.ca(var2);
      }
   }

   private void a(Player var1, vP var2, long var3, boolean var5) {
      this.bn(var1);
      var2.cCp = false;
      var2.dER = var5 && this.bj(var1) >= 0;
      var2.dEG = vQ.NONE;
      var2.dEY = true;
      if (var2.dER) {
         var2.dES = 0;
         var2.dET = 0L;
         var2.dEU = false;
         var2.dEF = var3 + var2.dDY.a(90L, 220L, var2.dDZ.nextDouble());
      } else {
         this.c(var2, var3);
      }

      if (!var2.dFa) {
         this.a(var2, var3, 80L, 240L);
      }

      this.d(var2);
      this.ca(var1);
   }

   private void b(Player var1, vP var2, long var3, boolean var5) {
      this.bn(var1);
      var2.cCp = false;
      var2.dER = this.bj(var1) >= 0;
      var2.dEG = vQ.NONE;
      var2.dEY = true;
      this.d(var2);
      this.ca(var1);
      if (var2.dER) {
         var2.dES = 0;
         var2.dET = 0L;
         var2.dEU = false;
      } else {
         var2.dET = Math.max(var2.dET, var3 + var2.dDY.d1(ThreadLocalRandom.current().nextLong(450L, 751L)));
         var2.dEF = var3 + var2.dDY.a(120L, 240L, var2.dDZ.nextDouble());
      }

      if (!var2.dFa) {
         this.a(var2, var3, 70L, 220L);
      }

      if (var5 && !var2.dER) {
         var2.dGj = Math.max(var2.dGj, var3 + 550L);
      }
   }

   private void c(vP var1, long var2) {
      var1.dES = Math.min(2, var1.dES + 1);
      long var4 = var1.dES >= 2 ? ThreadLocalRandom.current().nextLong(4200L, 6001L) : ThreadLocalRandom.current().nextLong(1500L, 2401L);
      var1.dET = Math.max(var1.dET, var2 + var1.dDY.d1(var4));
      var1.dEF = var2 + var1.dDY.a(240L, 450L, var1.dDZ.nextDouble());
      if (var1.dES >= 2) {
         var1.dEU = true;
      }
   }

   private boolean f(Player var1, nM var2, vP var3, long var4) {
      int var6 = this.bj(var1);
      if (var6 < 0) {
         var3.dER = false;
         return false;
      } else {
         this.at(var1, var2);
         var1.getInventory().setHeldItemSlot(var6);
         var3.dEG = vQ.AIM_CROSSBOW;
         var3.dEH = var4;
         var3.dEI = var4 + var3.dDY.a(50L, 110L, var3.dDZ.nextDouble());
         var3.dEM = 0L;
         var3.cCp = false;
         var3.dEN = 0;
         return true;
      }
   }

   private void d(vP var1, long var2) {
      var1.dEG = vQ.RANGED_RELEASE;
      var1.dEH = var2;
      var1.dEI = var2 + ThreadLocalRandom.current().nextLong(100L, 161L);
      var1.dEJ = 0L;
      var1.dEK = 0L;
      var1.dEN = 0;
      var1.dEM = 0L;
      var1.cCp = false;
   }

   private boolean a(Player var1, vP var2, Material var3, long var4, long var6) {
      if (this.f(var1, var3)) {
         var2.cCp = true;
         var2.dEL = 0L;
         return true;
      } else {
         if (var2.cCp) {
            if (var2.dEL == 0L) {
               var2.dEL = var4;
            }

            if (var4 - var2.dEL <= 150L) {
               return true;
            }

            int var8 = var3 == Material.CROSSBOW ? 4 : 2;
            boolean var9 = var3 != Material.CROSSBOW || var4 <= var2.dEI - var6 - 100L;
            if (var2.dEN >= var8 || !var9) {
               return false;
            }

            var2.cCp = false;
            var2.dEL = 0L;
            var2.dEK = var4;
         }

         if (var4 >= var2.dEJ && var4 >= var2.dEK) {
            int var10 = var3 == Material.CROSSBOW ? 4 : 2;
            if (var2.dEN < var10 && this.an(var1.getInventory().getItemInMainHand()) == var3) {
               boolean var11 = this.bl(var1);
               var2.dEN++;
               var2.dEK = var4 + 125L;
               if (var11) {
                  var2.cCp = this.f(var1, var3);
                  var2.dEL = 0L;
                  if (var3 == Material.BOW) {
                     var2.dEI = Math.max(var2.dEI, var4 + var6);
                  } else if (var3 == Material.CROSSBOW && var2.dEN == 1) {
                     this.b(var1.getLocation(), Sound.ITEM_CROSSBOW_LOADING_START, 0.55F, 1.0F);
                  }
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

   private int u(ItemStack var1) {
      return Math.max(5, 25 - this.f(var1, "quick_charge") * 5);
   }

   private long bd(nM var1) {
      return switch (var1.vz()) {
         case 0 -> 1120L;
         case 1 -> 1030L;
         case 2 -> 960L;
         default -> 900L;
      } + 150L;
   }

   private double c(nM var1, double var2) {
      double var4 = Math.toDegrees(Math.atan2(0.32, Math.max(1.0, var2))) + 0.15;
      return Math.max(this.bf(var1), var4);
   }

   private void a(Player var1, nM var2, vP var3, long var4, boolean var6) {
      this.a(var1, var2, var3);
      var3.dEF = var4 + var3.dDY.d1(this.c(var2.vz(), var6) + ThreadLocalRandom.current().nextLong(180L, 351L));
      if (var6) {
         var3.dGj = Math.max(var3.dGj, var4 + 500L);
      }

      this.ca(var1);
   }

   private void d(vP var1) {
      var1.dEH = 0L;
      var1.dEI = 0L;
      var1.dEJ = 0L;
      var1.dEK = 0L;
      var1.dEL = 0L;
      var1.dEN = 0;
      var1.dEM = 0L;
      var1.cCp = false;
   }

   private void d(ud var1, Player var2, Player var3, nM var4, vP var5, long var6, double var8) {
      Location var10 = this.b(var2, var3, var5, 0);
      if (var10 != null) {
         var5.dDW.a(var2, var10, var4.vz(), var6, vo.MELEE);
      }

      if (!var5.dEO) {
         this.a(var1, var2, var3, var4, var5, vH.RETREAT, var6, 0.48);
      } else {
         this.a(var1, var2, var3, var4, var5, vH.BAIT, var6, 0.42);
      }

      if (vl.a(var5.dEO, var8, var5.dEI - var6)) {
         this.a(var2, var4, var5);
         var5.dFa = true;
         var5.dGt = var6;
         var5.dGs = var6 + 520L;
         this.ca(var2);
      } else if (var5.cCp && !this.f(var2, Material.GOLDEN_APPLE) && var6 + 80L < var5.dEI) {
         boolean var16 = this.c(var2, var5);
         this.c(var2, var5, var6, var16);
      } else {
         if (!var5.cCp && var6 - var5.dEH > 250L && var6 / 220L != (var6 - 50L) / 220L) {
            this.b(var2.getLocation(), Sound.ENTITY_GENERIC_EAT, 0.45F, 0.92F + ThreadLocalRandom.current().nextFloat() * 0.18F);
         }

         if (var6 >= var5.dEI) {
            if (var5.cCp) {
               if (this.f(var2, Material.GOLDEN_APPLE)) {
                  try {
                     var2.completeUsingActiveItem();
                  } catch (RuntimeException var13) {
                     var5.cCp = false;
                     this.bn(var2);
                     boolean var14 = this.c0(var2);
                     this.c(var2, var5, var6, var14);
                     return;
                  }
               }

               boolean var15 = this.c(var2, var5);
               this.c(var2, var5, var6, var15);
            } else {
               this.bn(var2);
               boolean var11 = this.c0(var2);
               this.c(var2, var5, var6, var11);
            }
         }
      }
   }

   private boolean c0(Player var1) {
      ItemStack var2 = new ItemStack(Material.GOLDEN_APPLE);
      PlayerItemConsumeEvent var3 = new PlayerItemConsumeEvent(var1, var2, EquipmentSlot.HAND);
      Bukkit.getPluginManager().callEvent(var3);
      if (!var3.isCancelled() && this.a(var1, Material.GOLDEN_APPLE)) {
         var1.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 100, 1, false, true, true));
         var1.addPotionEffect(new PotionEffect(PotionEffectType.ABSORPTION, 2400, 0, false, true, true));
         var1.setFoodLevel(Math.min(20, var1.getFoodLevel() + 4));
         var1.setSaturation(Math.min(20.0F, var1.getSaturation() + 9.6F));
         this.b(var1.getLocation(), Sound.ENTITY_PLAYER_BURP, 0.55F, 1.0F);
         return true;
      } else {
         return false;
      }
   }

   private boolean c(Player var1, vP var2) {
      return this.y(var1, Material.GOLDEN_APPLE) < var2.dEP || var1.getAbsorptionAmount() > var2.dEQ + 0.25;
   }

   private void c(Player var1, vP var2, long var3, boolean var5) {
      boolean var6 = var2.dEO;
      if (var6) {
         var2.dEZ = true;
      }

      var2.dEG = vQ.NONE;
      var2.dEO = false;
      var2.cCp = false;
      var2.dEP = 0;
      var2.dEQ = 0.0;
      this.d(var2);
      if (var5) {
         var2.cBb = var3;
      }

      if (!var6) {
         if (var5) {
            var2.dIk = vC.REGEN_RESET;
            var2.dIl = var3;
            var2.dIm = var3 + this.bV(var1);
            var2.cBc = 0L;
         } else {
            var2.dIk = vC.CREATE_SPACE;
            var2.dIl = var3;
            var2.cBc = var3 + var2.dDY.a(300L, 550L, var2.dDZ.nextDouble());
         }

         this.a(var2, vE.DISENGAGE, var3, var5 ? 650L : 320L);
      } else {
         boolean var7 = var5 && var1.getHealth() + var1.getAbsorptionAmount() <= 14.0;
         if (var7) {
            var2.dIk = vC.REGEN_RESET;
            var2.dIl = var3;
            var2.dIm = var3 + this.bV(var1);
            this.a(var2, vE.DISENGAGE, var3, 650L);
         } else {
            this.a(var2, vE.NEUTRAL, var3, 280L);
         }
      }

      this.ca(var1);
   }

   private long bV(Player var1) {
      double var2 = var1.getHealth();
      if (var2 <= 8.0) {
         return ThreadLocalRandom.current().nextLong(2200L, 3001L);
      } else {
         return var2 <= 12.0 ? ThreadLocalRandom.current().nextLong(1500L, 2201L) : ThreadLocalRandom.current().nextLong(850L, 1351L);
      }
   }

   private void a(Player var1, nM var2, vP var3) {
      if (var3.dEG != vQ.NONE) {
         this.bn(var1);
      }

      var3.dEG = vQ.NONE;
      this.d(var3);
      var3.dEO = false;
      var3.dEX = 0L;
      this.at(var1, var2);
   }

   private void g(Player var1, nM var2, vP var3, long var4) {
      boolean var6 = var3.dEG == vQ.EAT_GAPPLE && !var3.dEO;
      if (var3.dEG == vQ.LOAD_CROSSBOW) {
         this.b(var1, var3, var4, true);
      } else {
         this.a(var1, var2, var3);
      }

      if (var6) {
         var3.dIk = vC.CREATE_SPACE;
         var3.dIl = var4;
         var3.cBc = Math.max(var3.cBc, var4 + var3.dDY.a(250L, 450L, var3.dDZ.nextDouble()));
      }
   }

   private void e(ud var1, Player var2, Player var3, nM var4, vP var5, long var6) {
      if (var5.dGk > 0L || var5.dFN > 0L) {
         this.at(var2, var4);
      } else if (!this.a(var4, var2, var6) || var5.dEG != vQ.NONE) {
         var5.dGt = 0L;
         var5.dGu = 0L;
         this.at(var2, var4);
      } else if (var4.at(var6)) {
         this.am(var2, var4, var6);
         var5.dGt = 0L;
         var5.dGu = Math.max(var5.dGu, var4.cdM);
      } else {
         double var8 = this.b(var5, var2, var3);
         boolean var10 = var5.dEk != null && var5.dEk.Rg() && this.i(var2, var3);
         boolean var11 = this.a(var5, var8, var10, var6);
         boolean var12 = var6 < var5.dGy;
         if (var4.cdE > var5.dGr) {
            boolean var13 = var4.cdG || var4.cdH;
            var5.dGr = var4.cdE;
            boolean var14 = var6 - var5.dFZ <= 260L;
            if (var13 || var14) {
               var5.dGs = var6 + this.c(var4.vz(), true) + 380L;
               var5.dFL = Math.max(var5.dFL, var6 + Math.max(35L, this.c(var4.vz(), true) / 2L));
               if (vl.l(var12, true)) {
                  this.at(var2, var4);
               }
            }
         }

         if (var8 <= 4.25 && this.a(var2, var3, var5) && var4.vJ() && this.cc(var2) && vl.l(var12, true)) {
            var5.dGt = 0L;
            this.at(var2, var4);
         } else if (var6 < var5.dGm) {
            var5.dGt = 0L;
            var5.dGu = 0L;
            this.at(var2, var4);
         } else {
            boolean var24 = var6 - var4.cdE < 500L;
            boolean var25 = var5.dEk != null && (var5.dEk.Rj().name().endsWith("_SWORD") || var5.dEk.Rj().name().endsWith("_AXE"));
            boolean var15 = this.c(var5, var2, var3, var6);
            boolean var16 = var5.dEk != null
               && var8 <= 4.9
               && (
                  var24
                     || var10
                        && (
                           var15
                              || var5.dEk.Rf() && this.a(var5, var2.getLocation())
                              || !var5.dEk.Ga() && this.a(var5, var2.getLocation())
                              || var25 && var8 <= 3.2 && var6 - var5.dFZ <= 760L
                        )
               );
            if (var5.dGs > var6 && var8 <= 3.3 && vl.l(var12, true)) {
               this.at(var2, var4);
            } else if (var15 && var8 <= 3.23 && this.h(var2, var5, var6) && vl.l(var12, true)) {
               this.at(var2, var4);
            } else if (var4.cdG && var6 >= var5.dGu && !var11) {
               this.at(var2, var4);
               var5.dGs = var6 + ThreadLocalRandom.current().nextLong(260L, 470L);
               var5.dFL = Math.max(var5.dFL, var6 + this.c(var4.vz(), true) / 2L);
            } else if (var5.dGt <= var6) {
               if (var6 - var5.dGx >= 70L) {
                  var5.dGx = var6;
                  if (!var16 && !var11) {
                     if (var4.cdG && var6 >= var5.dGu) {
                        this.at(var2, var4);
                     }

                     if (!var16 && !var11) {
                        var5.dGt = 0L;
                     }
                  } else {
                     boolean var17 = !var4.cdG;
                     if (!var4.cdG) {
                        if (var5.dGt == 0L) {
                           long var26 = var5.dDY.d0(this.c(var4.vz(), var16));
                           if (var11) {
                              var26 += 25L;
                           }

                           var5.dGt = var6 + Math.max(35L, var26 / 2L);
                           return;
                        }

                        if (var6 < var5.dGt) {
                           return;
                        }
                     }

                     if (var17 && var5.dFd == vH.APPROACH && this.b(var2, var3, var5)) {
                        var2.setSprinting(true);
                     }

                     this.am(var2, var4, var6);
                     var5.dGt = 0L;
                     if (var17) {
                        long var18 = Math.max(
                           var5.dGu, var6 + (var16 ? ThreadLocalRandom.current().nextLong(360L, 541L) : ThreadLocalRandom.current().nextLong(420L, 751L))
                        );
                        if (var11) {
                           var18 = Math.max(var18, var5.dGy);
                        }

                        if (var16 && var5.dFZ > 0L) {
                           long var20 = Math.round(Math.max(390.0, Math.min(850.0, var5.dGb)));
                           long var22 = var5.dFZ + var20;

                           while (var22 < var6 + 250L) {
                              var22 += var20;
                           }

                           if (var22 <= var6 + 900L) {
                              var18 = Math.max(var18, var22 + 100L);
                           }
                        }

                        var5.dGu = var18;
                     }
                  }
               }
            }
         }
      }
   }

   private boolean f(ud var1, Player var2, Player var3, nM var4, vP var5, long var6) {
      if (!var4.at(var6)) {
         return false;
      } else if (this.a(var4, var2, var6) && var5.dEG == vQ.NONE) {
         this.e(var5);
         var5.dFM = 0L;
         if (var5.dFG) {
            this.g(var2, var5, var6);
         }

         var5.dGt = 0L;
         var5.dGu = Math.max(var5.dGu, var4.cdM);
         this.am(var2, var4, var6);
         this.ai(var1);
         this.b(var1, var5, var6);
         var1.NX().cancelNavigation();
         var2.setSprinting(false);
         Location var8 = this.b(var2, var3, var5, 0);
         if (var8 == null && var5.dEy) {
            var8 = this.a(var2, var3, var5, var4.vz(), var6);
         }

         if (var8 != null) {
            var5.dDW.a(var2, var8, var4.vz(), var6, vo.MELEE);
         }

         this.dDa.BF().Dc().a(var2, var4, var3.getLocation(), var6);
         return true;
      } else {
         var4.cdM = var6;
         return false;
      }
   }

   private boolean a(vP var1, double var2, boolean var4, long var5) {
      if (var1.dEk != null && var1.dEk.Rg() && var1.dEk.Rc() > var1.dGz) {
         boolean var7 = var1.dEk.Ri() == Material.BOW || var1.dEk.Ri() == Material.CROSSBOW;
         boolean var8 = var1.dEk.EM();
         boolean var9 = vl.a(true, var2, var1.dEk.Rk(), var1.dEk.Ri() == Material.CROSSBOW, var8);
         if (var1.dGz > 0L && vl.a(var1.dGA, var7, var1.dGB, var8, var1.dEk.Rc() - var1.dGz)) {
            if (var1.dGC) {
               this.a(var1, var2, var5, true);
               var1.dGy = 0L;
            } else {
               long var10 = vl.h(var2, ThreadLocalRandom.current().nextDouble());
               var1.dGy = Math.max(var1.dGy, var5 + var10);
            }
         }

         if (var9) {
            this.a(var1, var2, var5, false);
            var1.dGy = 0L;
         }

         var1.dGA = var7;
         var1.dGB = var8;
         var1.dGC = var9;
         var1.dGz = var1.dEk.Rc();
      }

      boolean var12 = var1.dEk != null && vl.a(var4, var2, var1.dEk.Rk(), var1.dEk.Ri() == Material.CROSSBOW, var1.dEk.EM());
      boolean var13 = var4
         && var1.dEk != null
         && var2 <= 18.0
         && !var12
         && (var1.dEk.Ri() == Material.BOW || var1.dEk.Ri() == Material.CROSSBOW || var1.dEk.EM());
      return var13 || var5 < var1.dGy;
   }

   private void a(vP var1, double var2, long var4, boolean var6) {
      long var7 = var2 <= 5.0
         ? ThreadLocalRandom.current().nextLong(360L, 511L)
         : (var2 <= 10.0 ? ThreadLocalRandom.current().nextLong(500L, 701L) : ThreadLocalRandom.current().nextLong(650L, 901L));
      if (var6) {
         var7 = Math.min(var7, var2 <= 5.0 ? 450L : 650L);
      }

      if (var4 >= var1.dGD) {
         if (ThreadLocalRandom.current().nextBoolean()) {
            var1.dFi *= -1;
         }

         var1.dGE = var4 + ThreadLocalRandom.current().nextLong(280L, 451L);
      } else if (!var6 && var4 >= var1.dGE) {
         var1.dFi *= -1;
         var1.dGE = var4 + ThreadLocalRandom.current().nextLong(380L, 601L);
      }

      var1.dGD = Math.max(var1.dGD, var4 + var7);
   }

   private boolean g(ud var1, Player var2, Player var3, nM var4, vP var5, long var6) {
      if (var6 < var5.dGD && var5.dEG == vQ.NONE && var5.dGQ == vR.NONE && !var5.dHI && var5.dHo == null && var5.dIk == vC.NONE) {
         this.at(var2, var4);
         Location var8 = this.b(var2, var3, var5, 0);
         if (var8 != null) {
            var5.dDW.a(var2, var8, var4.vz(), var6, vo.MELEE);
         }

         this.a(var5, vE.NEUTRAL, var6, 160L);
         this.a(var1, var2, var3, var4, var5, vH.PROJECTILE_DODGE, var6, 1.0);
         return true;
      } else {
         return false;
      }
   }

   private boolean h(ud var1, Player var2, Player var3, nM var4, vP var5, long var6) {
      if (var6 < var5.dGy && this.a(var4, var2, var6) && var5.dEG == vQ.NONE && var5.dGk <= 0L && var5.dFN <= 0L && var6 >= var5.dGm) {
         Location var8 = this.a(var2, var3, var5, 0);
         if (var8 != null) {
            var5.dDW.a(var2, var8, var4.vz(), var6, vo.MELEE);
         }

         double var9 = this.b(var5, var2, var3);
         this.a(var5, vE.NEUTRAL, var6, 160L);
         this.a(var1, var2, var3, var4, var5, var9 <= 4.25 ? vH.FLANK : vH.STRAFE, var6, 0.58);
         return true;
      } else {
         return false;
      }
   }

   private boolean i(ud var1, Player var2, Player var3, nM var4, vP var5, long var6) {
      boolean var8 = var5.dHi == vS.AIM_LAVA || var5.dHi == vS.WAIT_CAPTURE && this.a(var5, var3);
      boolean var9 = this.h(var5, var6);
      if (var8 || var9) {
         this.at(var2, var4);
         return false;
      } else if (var4.cdG && var6 < var5.dGu && this.a(var4, var2, var6)) {
         double var10 = this.b(var5, var2, var3);
         boolean var12 = this.c(var5, var2, var3, var6) || var6 - var5.dFZ <= 500L;
         if (var12 && !(var10 > 4.55)) {
            boolean var13 = var10 <= 3.23
               && (var6 < var5.dGd || this.g(var5, var6))
               && (this.h(var2, var5, var6) || this.a(var2, var3, var5) && var4.vJ() && this.cc(var2) && this.f(var5, var6));
            if (var13) {
               var5.dGu = var6;
               this.at(var2, var4);
               return false;
            } else {
               Location var14 = this.a(var2, var3, var5, 0);
               if (var14 != null) {
                  var5.dDW.a(var2, var14, var4.vz(), var6, vo.MELEE);
               }

               this.a(var5, vE.PRESSURE, var6, 220L);
               this.a(var1, var2, var3, var4, var5, var10 < 2.15 ? vH.RETREAT : vH.FLANK, var6, 0.62);
               return true;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean a(Player var1, Player var2, nM var3, vP var4, long var5) {
      if (var3.vI() && this.k(var1, Material.GOLDEN_APPLE) && this.f(var1, var4, var5) && var5 >= var4.cBc) {
         if (qi.g1(var1) && var1.getHealth() >= 10.0) {
            return false;
         } else {
            double var7 = var1.getHealth() + var1.getAbsorptionAmount();
            boolean var9 = this.e(var2, var4, var5);
            if (var9 && var7 > 8.0) {
               return false;
            } else if (!(var1.getHealth() >= 18.0) && !(var7 >= 18.0)) {
               boolean var10 = var5 - var4.cAn < 1750L;
               return var7 <= 14.0 || var7 <= 16.0 && var10;
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   private void h(Player var1, nM var2, vP var3, long var4) {
      var3.dIk = vC.CREATE_SPACE;
      var3.dIl = var4;
      this.d(var1, var3, var4);
      this.a(var3, var4, false);
      this.h(var3);
      if (var3.dGQ != vR.NONE) {
         this.b(var3, var4, false);
      }

      this.g(var1, var3, var4);
      this.a(var1, var3, false, var4);
      this.f(var1, var3);
      this.at(var1, var2);
      if (var3.dHr == vA.TRAP && var3.dHo != null) {
         var3.dHr = vA.SEPARATION;
         var3.dHu = var4;
         var3.dHv = var4 + 650L;
      }

      this.a(var3, vE.DISENGAGE, var4, 320L);
   }

   private void d(Player var1, vP var2, long var3) {
      double var5 = var1.getHealth() + var1.getAbsorptionAmount();
      boolean var7 = var5 <= 8.0;
      var2.cBc = var3 + var2.dDY.a(var7 ? 0L : 45L, var7 ? 55L : 145L, var2.dDZ.nextDouble());
   }

   private boolean j(ud var1, Player var2, Player var3, nM var4, vP var5, long var6) {
      if (!var4.vI()) {
         var5.dIk = vC.NONE;
         return false;
      } else if (var5.dIk != vC.EATING && var5.dEG == vQ.NONE && var2.getHealth() + var2.getAbsorptionAmount() > 8.0 && this.e(var3, var5, var6)) {
         return false;
      } else if (var5.dIk == vC.EATING) {
         if (var5.dEG != vQ.EAT_GAPPLE) {
            var5.dIk = vC.CREATE_SPACE;
            var5.dIl = var6;
            var5.cBc = Math.max(var5.cBc, var6 + var5.dDY.d1(250L));
         }

         return true;
      } else {
         boolean var8 = var5.dHo != null && var5.dHr != vA.TRAP;
         if ((var8 || var5.dHx > 0L) && this.ad(var1, var2, var3, var4, var5, var6)) {
            return true;
         } else if (var5.dIk != vC.REGEN_RESET) {
            if (!this.k(var2, Material.GOLDEN_APPLE)) {
               var5.dIk = vC.NONE;
               var5.dIl = 0L;
               return false;
            } else {
               this.a(var5, vE.DISENGAGE, var6, 320L);
               if (this.b(var2, var3, var4, var5, var6)) {
                  this.a(var1, var2, var4, var5, var6, false);
                  return true;
               } else if (this.a(var1, var2, var3, var4, var5, var6, false)) {
                  return true;
               } else {
                  return var5.dGQ != vR.NONE && this.z(var1, var2, var3, var4, var5, var6) ? true : this.k(var1, var2, var3, var4, var5, var6);
               }
            }
         } else if (this.k(var2, Material.GOLDEN_APPLE) && this.f(var2, var5, var6) && var2.getHealth() <= 8.0 && var2.getAbsorptionAmount() <= 0.5) {
            var5.dIk = vC.CREATE_SPACE;
            var5.dIl = var6;
            this.d(var2, var5, var6);
            this.a(var5, vE.DISENGAGE, var6, 320L);
            return this.k(var1, var2, var3, var4, var5, var6);
         } else {
            this.a(var5, vE.DISENGAGE, var6, 260L);
            if (this.a(var1, var2, var3, var4, var5, var6, true)) {
               return true;
            } else if (var6 >= var5.dIm) {
               double var14 = var2.getHealth() + var2.getAbsorptionAmount();
               boolean var11 = var14 <= 10.0 && var6 - var5.cAn < 1300L;
               long var12 = var5.cBb + 3500L;
               if (var11 && var6 < var12) {
                  var5.dIm = Math.min(var12, var6 + 350L);
                  this.a(var5, vE.DISENGAGE, var6, 300L);
                  this.ae(var1, var2, var3, var4, var5, var6);
                  return true;
               } else {
                  var5.dIk = vC.NONE;
                  var5.dIl = 0L;
                  var5.dIm = 0L;
                  this.a(var5, vE.NEUTRAL, var6, 250L);
                  return false;
               }
            } else {
               this.at(var2, var4);
               boolean var9 = this.a(var2, var3, var5) && var4.vJ() && this.cc(var2);
               boolean var10 = var9 ? this.f(var5, var6) : this.h(var2, var5, var6);
               if (this.b(var5, var2, var3) <= 3.05 && var10) {
                  return this.k(var1, var2, var3, var4, var5, var6);
               } else {
                  this.ae(var1, var2, var3, var4, var5, var6);
                  return true;
               }
            }
         }
      }
   }

   private boolean e(Player var1, vP var2, long var3) {
      return var2 != null && var2.dGk > 0L && var3 <= var2.dGl && var3 - var2.dFY <= 800L && vl.f(var3, var2.dGo, this.k0(var1));
   }

   private boolean b(Player var1, Player var2, nM var3, vP var4, long var5) {
      if (var4.dIk == vC.CREATE_SPACE && var3.vI() && this.k(var1, Material.GOLDEN_APPLE) && this.f(var1, var4, var5) && var5 >= var4.cBc) {
         if (qi.g1(var1) && var1.getHealth() >= 10.0) {
            return false;
         } else {
            double var7 = this.b(var4, var1, var2);
            if (this.bd(var1, var2) && var7 >= 3.65) {
               return true;
            } else {
               Block var9 = this.g(var4, var2);
               boolean var10 = vl.a(
                  var9 != null && var9.getY() <= Math.floor(this.a(var4, var2, 0).getY()),
                  var9 != null && this.f(var1, var2, var4),
                  var7,
                  this.a(var4, var1.getLocation())
               );
               if (var10) {
                  return true;
               } else {
                  Vector var11 = var1.getLocation().toVector().subtract(this.a(var4, var2, vU.MELEE, 0L, false).toVector()).setY(0.0);
                  double var12 = 0.0;
                  if (var11.lengthSquared() > 1.0E-5) {
                     var12 = Math.max(0.0, var4.dEq.clone().setY(0.0).dot(var11.normalize()));
                  }

                  if (vl.a(var7, 3.05, var12, 1610L)) {
                     return true;
                  } else {
                     double var14 = var1.getHealth() + var1.getAbsorptionAmount();
                     long var16 = var5 - var4.dIl;
                     boolean var18 = var5 < var4.dIn && var7 >= 3.65;
                     boolean var19 = var14 <= 8.0 && var16 >= 700L && var7 >= 4.05 && !this.c(var4, var1, var2, var5);
                     boolean var20 = var14 <= 6.0 && var16 >= 1100L && var7 >= 3.6 && var5 - var4.cAn >= 120L;
                     return var18 || var19 || var20;
                  }
               }
            }
         }
      } else {
         return false;
      }
   }

   private boolean f(Player var1, vP var2, long var3) {
      return vl.b(var3 - var2.cBb, var1.getHealth(), var1.getAbsorptionAmount());
   }

   private boolean k(ud var1, Player var2, Player var3, nM var4, vP var5, long var6) {
      double var8 = this.b(var5, var2, var3);
      boolean var10 = this.c(var5, var2, var3, var6) || var6 - var5.dFZ <= 650L;
      if (var2.getHealth() + var2.getAbsorptionAmount() > 8.0
         && !var10
         && var4.vE()
         && var5.dER
         && var5.dIF != var5.dFA
         && var6 >= var5.dEF
         && var8 >= 3.4
         && var8 <= 13.5
         && this.i(var2, var3)) {
         if (var6 >= var5.dEX) {
            this.a(var5, var4, var6);
         }

         Location var11 = this.a(var5, var2, 3.15, var6);
         if (var11 != null) {
            double var21 = var5.dDW.a(var2, var11, var4.vz(), var6, vo.RANGED);
            this.a(var1, var2, var3, var4, var5, vH.RETREAT, var6, 0.85);
            if (var21 <= this.c(var4, var8) + 0.3) {
               this.f(var2, var4, var5, var6);
            }

            return true;
         }
      }

      boolean var20 = this.a(var2, var3, var5) && var4.vJ() && this.cc(var2);
      boolean var12 = var20 ? this.f(var5, var6) : this.h(var2, var5, var6);
      if (var8 <= 3.05 && var12) {
         Location var22 = this.a(var2, var3, var5, 0);
         if (var22 != null) {
            var5.dDW.a(var2, var22, var4.vz(), var6, vo.MELEE);
         }

         this.g(var2, var5, var6);
         if (var10) {
            this.at(var2, var4);
            var5.dFM = 0L;
            if (var20) {
               this.cb(var2);
            } else {
               this.ca(var2);
            }

            this.a(var1, var2, var3, var4, var5, var8 < 1.9 ? vH.RETREAT : vH.FLANK, var6, 1.0);
            if (this.a(var2, var3, var4, var5, var6, var20, false)) {
               var5.dIn = var6 + 650L;
            }

            return true;
         } else if (var20) {
            this.cb(var2);
            this.a(var2, var3, var4, var5, var6, true, false);
            return true;
         } else {
            this.ca(var2);
            if (var5.dFM == 0L) {
               this.at(var2, var4);
               this.ai(var1);
               this.b(var1, var5, var6);
               var1.NX().cancelNavigation();
               if (this.e(var2, var3, var4, var5, var6)) {
                  var5.dFM = var6 + ThreadLocalRandom.current().nextLong(55L, 106L);
                  return true;
               } else {
                  long var23 = var4.cee ? var6 - var4.cef : Long.MAX_VALUE;
                  if (!vl.e0(var23)) {
                     this.a(var2, var3, var4, var5, var6, var20, false);
                  }

                  return true;
               }
            } else if (var6 < var5.dFM) {
               this.e(var2, var3, var4, var5, var6);
               return true;
            } else if (!this.b(var2, var3, var5)) {
               var5.dFM = 0L;
               long var14 = var4.cee ? var6 - var4.cef : Long.MAX_VALUE;
               if (!vl.e0(var14) && this.a(var2, var3, var4, var5, var6, false, false)) {
                  var5.dIn = var6 + 650L;
               }

               return true;
            } else {
               if (this.a(var2, var3, var4, var5, var6, var20, true)) {
                  var5.dIn = var6 + 650L;
               }

               var5.dFM = 0L;
               var5.dEE = var6 + 520L;
               return true;
            }
         }
      } else {
         var5.dFM = 0L;
         long var13 = var5.dFZ + Math.round(Math.max(390.0, Math.min(850.0, var5.dGb)));
         long var15 = var13 - var6;
         boolean var17 = var8 <= 3.35 && var5.dFZ > 0L && !this.h(var2, var5, var6) && this.a(var4, var2, var6) && var15 >= 250L && var15 <= 390L;
         boolean var18 = var4.cdG && var6 < var5.dGu;
         if (!var17 && !var18) {
            if (var4.cdG) {
               this.at(var2, var4);
            }

            if (var4.vH()
               && var5.dGQ == vR.NONE
               && var6 >= var5.cAC
               && var6 - var5.dHc >= 450L
               && var8 >= 2.75
               && var8 <= 4.55
               && this.w(var2, Material.COBWEB)) {
               Block var19 = this.a(var2, var5, var3, Material.COBWEB);
               if (var19 != null && !this.b(var5, vR.S_HOLD_WEB, var19, var6)) {
                  this.a(var5, vR.S_HOLD_WEB, var19, var4, var6, true);
                  return this.z(var1, var2, var3, var4, var5, var6);
               }
            }

            if (!var10
               && var4.vG()
               && var6 - var5.dHe > 900L
               && var6 >= var5.cAC
               && var8 >= 2.7
               && var8 <= 4.8
               && this.w(var2, Material.WATER_BUCKET)
               && !this.a(var1.mY(), var5)) {
               Block var24 = this.a(var5, var2, var3);
               if (var24 != null) {
                  this.a(var5, vR.WATER_DUNK, var24, var4, var6, true);
                  return this.z(var1, var2, var3, var4, var5, var6);
               }
            }

            this.ae(var1, var2, var3, var4, var5, var6);
            return true;
         } else {
            this.am(var2, var4, var6);
            if (var17) {
               var5.dGu = var13 + 80L;
            }

            this.l(var1, var2, var3, var4, var5, var6);
            return true;
         }
      }
   }

   private boolean a(ud var1, Player var2, Player var3, nM var4, vP var5, long var6, boolean var8) {
      boolean var9 = this.a(var4, var2, var6) && var5.dEG == vQ.NONE;
      double var10 = this.b(var5, var2, var3);
      boolean var12 = var5.dEk != null && var5.dEk.Rg() && this.i(var2, var3);
      boolean var13 = this.c(var5, var2, var3, var6) || var6 - var5.dFZ <= 750L;
      double var14 = var2.getHealth() + var2.getAbsorptionAmount();
      boolean var16 = vl.a(var9, var12, var13, var10, var8, var14, var6 - var5.cAn);
      if (!var16) {
         boolean var21 = var5.dGv > var6;
         var5.dGv = 0L;
         if (!var9) {
            var5.dGw = Math.max(var5.dGw, var6 + 180L);
         }

         if (var21) {
            var5.dGu = Math.min(var5.dGu, var6);
            this.at(var2, var4);
         }

         return false;
      } else if (var5.dGv > 0L && var6 >= var5.dGv) {
         var5.dGv = 0L;
         var5.dGw = var6 + var5.dDY.a(180L, 340L, var5.dDZ.nextDouble());
         var5.dGu = Math.min(var5.dGu, var6);
         this.at(var2, var4);
         this.l(var1, var2, var3, var4, var5, var6);
         return true;
      } else if (var6 < var5.dGw) {
         this.l(var1, var2, var3, var4, var5, var6);
         return true;
      } else {
         if (var5.dGv == 0L) {
            long var17 = var8 ? 850L : 620L;
            long var19 = var8 ? 1350L : 1050L;
            var5.dGv = var6 + var5.dDY.a(var17, var19, var5.dDZ.nextDouble());
         }

         this.e(var5);
         var5.dFM = 0L;
         if (var5.dFG) {
            this.g(var2, var5, var6);
         }

         var5.dGt = 0L;
         var5.dGu = Math.max(var5.dGu, var5.dGv);
         this.am(var2, var4, var6);
         this.a(var5, vE.DISENGAGE, var6, 260L);
         this.l(var1, var2, var3, var4, var5, var6);
         return true;
      }
   }

   private void l(ud var1, Player var2, Player var3, nM var4, vP var5, long var6) {
      Location var8 = this.a(var2, var3, var5, 0);
      if (var8 != null) {
         var5.dDW.a(var2, var8, var4.vz(), var6, vo.MELEE);
      }

      this.a(var1, var2, var3, var4, var5, vH.STILL, var6, 1.0);
   }

   private boolean b(vP var1, Player var2, Player var3, long var4) {
      if (var1.dIC && var1.dIB != 0L) {
         long var6 = var4 - var1.dIB;
         double var8 = this.b(var1, var2, var3);
         return var6 >= 1120L && var6 <= 1800L && var8 <= 3.35 && this.i(var2, var3);
      } else {
         return false;
      }
   }

   private boolean e(ud var1, Player var2, Player var3, nM var4, vP var5, long var6, double var8) {
      if (qi.g1(var2)) {
         return false;
      } else {
         int var10 = var4.vP();
         boolean var11 = var5.dEk != null && var5.dEk.Rg() && this.i(var2, var3);
         boolean var12 = var6 - var5.dFQ < 350L || var6 - var5.dFZ < 350L || var6 < var5.dGd || this.g(var5, var6);
         boolean var13 = var11 && this.a(var5, var2.getLocation()) && var5.dEq.clone().setY(0.0).lengthSquared() >= 0.01;
         if (var5.dEU && var6 >= var5.dET && var8 >= 9.0 && !var13 && var6 - var5.dFZ >= 2500L && var6 - var5.dFQ >= 2500L) {
            var5.dES = 0;
            var5.dET = 0L;
            var5.dEU = false;
         }

         boolean var14 = var10 > 0 && var11 && var4.vE() && var5.dER && var5.dIF != var5.dFA && var8 >= 5.2 && var8 <= 13.5;
         boolean var15 = var4.vE() && vl.d(var5.dES, var6, var5.dET);
         boolean var16 = var10 > 0
            && var11
            && var4.vD()
            && var5.dFc < this.be(var4)
            && var8 >= 7.0
            && var8 <= 18.0
            && this.w(var2, Material.BOW)
            && this.k(var2, Material.ARROW)
            && !var15;
         boolean var17 = var10 > 0
            && var4.vE()
            && !var5.dER
            && var5.dIF != var5.dFA
            && !var5.dEU
            && var5.dES < 2
            && var6 >= var5.dET
            && this.w(var2, Material.CROSSBOW)
            && this.k(var2, Material.ARROW)
            && var8 >= 7.0
            && (!var13 || var8 >= 10.0);
         boolean var18 = !var12 && (var14 || var16 || var17);
         if (var8 > 11.5 && !var18) {
            this.ag(var1, var2, var3, var4, var5, var6);
            return true;
         } else if (!var18) {
            return false;
         } else {
            this.ai(var1);
            this.b(var1, var5, var6);
            var1.NX().cancelNavigation();
            if (var6 < var5.dEF) {
               Location var22 = this.a(var5, var2, var14 ? 3.15 : 3.0, var6);
               if (var22 != null) {
                  var5.dDW.a(var2, var22, var4.vz(), var6, vo.RANGED);
               }

               this.a(var1, var2, var3, var4, var5, var13 ? vH.RETREAT : vH.RANGED_STRAFE, var6, 0.68);
               return true;
            } else if (!this.c(var5, var10)) {
               var5.dEF = var6 + var5.dDY.a(350L, 700L, var5.dDZ.nextDouble());
               this.a(var1, var2, var3, var4, var5, var13 ? vH.RETREAT : vH.BAIT, var6, 0.62);
               return true;
            } else {
               if (var14) {
                  if (var6 >= var5.dEX) {
                     this.a(var5, var4, var6);
                  }

                  Location var19 = this.a(var5, var2, 3.15, var6);
                  if (var19 != null) {
                     double var20 = var5.dDW.a(var2, var19, var4.vz(), var6, vo.RANGED);
                     this.a(var1, var2, var3, var4, var5, vH.RANGED_STRAFE, var6, 0.72);
                     if (var20 <= this.c(var4, var8) + 0.3) {
                        this.f(var2, var4, var5, var6);
                     }

                     return true;
                  }
               }

               if (var17) {
                  this.c(var2, var4, var5, var6);
                  return true;
               } else if (var16) {
                  this.d(var2, var4, var5, var6);
                  this.a(var5, vE.RANGED, var6, 700L);
                  return true;
               } else {
                  return false;
               }
            }
         }
      }
   }

   private boolean i(Player var1, nM var2, vP var3, long var4) {
      int var6 = this.bj(var1);
      if (var6 < 0) {
         var3.dER = false;
         return false;
      } else {
         this.at(var1, var2);
         var1.getInventory().setHeldItemSlot(var6);
         ItemStack var7 = var1.getInventory().getItem(var6);
         if (var7 == null) {
            var3.dER = false;
            return false;
         } else {
            ItemStack var8 = var7.clone();
            if (!this.a(var1, var8, 3.15, false, false)) {
               var3.dEF = var4 + ThreadLocalRandom.current().nextLong(1200L, 1800L);
               return false;
            } else {
               ItemStack var9 = var1.getInventory().getItem(var6);
               if (var9 != null && var9.getType() == Material.CROSSBOW && var9.getItemMeta() instanceof CrossbowMeta var10) {
                  var10.setChargedProjectiles(List.of());
                  var9.setItemMeta(var10);
                  var1.getInventory().setItem(var6, var9);
               }

               var3.dER = this.bj(var1) >= 0;
               var3.dID = var4;
               var3.dIF = var3.dFA;
               var3.dEX = 0L;
               var3.dEF = var4 + ThreadLocalRandom.current().nextLong(330L, 610L);
               var3.dGq = Math.max(2, var3.dGq);
               return true;
            }
         }
      }
   }

   private boolean a(Player var1, ItemStack var2, double var3, boolean var5, boolean var6) {
      Vector var7 = var1.getEyeLocation().getDirection().clone();
      if (var7.lengthSquared() < 1.0E-6) {
         var7 = new Vector(0.0, 0.0, 1.0);
      }

      var7.normalize().multiply(var3);
      Arrow var8 = var1.launchProjectile(Arrow.class, var7, var4 -> {
         var4.setShooter(var1);
         var4.setCritical(var5);
         var4.setPickupStatus(PickupStatus.ALLOWED);

         try {
            var4.setWeapon(var2.clone());
         } catch (Throwable var6x) {
         }

         if (var2.getType() == Material.CROSSBOW) {
            var4.setPierceLevel(this.f(var2, "piercing"));
         }
      });
      if (var8.isValid() && !var8.isDead()) {
         EntityShootBowEvent var9 = new EntityShootBowEvent(var1, var2, new ItemStack(Material.ARROW), var8, EquipmentSlot.HAND, 1.0F, var6);
         Bukkit.getPluginManager().callEvent(var9);
         if (var9.isCancelled()) {
            var8.remove();
            if (var9.getProjectile() != var8) {
               var9.getProjectile().remove();
            }

            return false;
         } else {
            Entity var10 = var9.getProjectile();
            if (var10 != var8) {
               var8.remove();
            } else if (var9.getBow() != null) {
               try {
                  var8.setWeapon(var9.getBow().clone());
               } catch (Throwable var12) {
               }
            }

            if (var6 && var9.shouldConsumeItem() && !this.a(var1, Material.ARROW)) {
               var10.remove();
               return false;
            } else {
               if (var6 && !var9.shouldConsumeItem() && var10 instanceof AbstractArrow var11) {
                  var11.setPickupStatus(PickupStatus.CREATIVE_ONLY);
               }

               var1.swingMainHand();
               this.b(
                  var1.getLocation(),
                  var2.getType() == Material.CROSSBOW ? Sound.ITEM_CROSSBOW_SHOOT : Sound.ENTITY_ARROW_SHOOT,
                  0.85F,
                  0.96F + ThreadLocalRandom.current().nextFloat() * 0.1F
               );
               return true;
            }
         }
      } else {
         var8.remove();
         return false;
      }
   }

   private Location a(vP var1, Player var2, double var3, long var5) {
      Location var7 = this.a(var1, 0);
      if (var7 == null) {
         return null;
      } else {
         Location var8 = var2.getEyeLocation();
         Location var9 = var7.clone().add(0.0, 1.15, 0.0);
         Vector var10 = var9.toVector().subtract(var8.toVector()).setY(0.0);
         if (var10.lengthSquared() > 1.0E-5) {
            var10.normalize();
            Vector var11 = new Vector(-var10.getZ(), 0.0, var10.getX());
            var9.add(var11.multiply(var1.dEV));
         }

         var9.add(0.0, var1.dEW, 0.0);
         boolean var59 = var1.dEk != null && this.av(var1.dEk.Rd());
         double var12 = var1.dEa.a(vU.PROJECTILE, this.b(var1, var5), 0L, this.b(var1), var59, var5) / 50.0;
         vt var14 = null;
         if (!var59) {
            Vector var15 = this.c(var1);
            Vector var16 = var1.dEs;
            var14 = new vt(var15.getX(), var15.getY(), var15.getZ(), var16.getX(), var16.getZ());
         }

         double[] var60 = new double[3];
         double var61 = var8.getX();
         double var18 = var8.getY();
         double var20 = var8.getZ();
         double var22 = var9.getX();
         double var24 = var9.getY();
         double var26 = var9.getZ();
         double var28 = 0.0;
         double var30 = 0.0;
         double var32 = 0.0;
         double var34 = 0.0;
         double var36 = Double.MAX_VALUE;

         for (int var38 = 0; var38 < vt.QT(); var38++) {
            double var39 = vt.dE(var38);
            if (var14 == null) {
               var60[0] = 0.0;
               var60[1] = 0.0;
               var60[2] = 0.0;
            } else {
               var14.a(var12 + var39, 7.0, var60);
            }

            double var41 = var22 + var60[0] - var61;
            double var43 = var24 + var60[1] - var18;
            double var45 = var26 + var60[2] - var20;
            double var47 = vt.dF(var38);
            if (!(var47 < 1.0E-6)) {
               double var49 = var41 / var47;
               double var51 = (var43 + vt.dG(var38)) / var47;
               double var53 = var45 / var47;
               double var55 = var49 * var49 + var51 * var51 + var53 * var53;
               double var57 = Math.abs(Math.sqrt(var55) - var3);
               if (var57 < var36) {
                  var36 = var57;
                  var28 = var49;
                  var30 = var51;
                  var32 = var53;
                  var34 = var55;
               }
            }
         }

         if (var36 != Double.MAX_VALUE && !(var34 < 1.0E-6)) {
            double var62 = 20.0 / Math.sqrt(var34);
            return var8.clone().add(var28 * var62, var30 * var62, var32 * var62);
         } else {
            return var9;
         }
      }
   }

   private void a(vP var1, nM var2, long var3) {
      int var5 = Math.max(0, Math.min(100, var2.vB()));
      boolean var6 = ThreadLocalRandom.current().nextInt(100) < var5;
      double var7;
      if (var6) {
         var7 = switch (var2.vz()) {
            case 0 -> 0.2;
            case 1 -> 0.13;
            case 2 -> 0.085;
            default -> 0.05;
         };
      } else {
         var7 = ThreadLocalRandom.current().nextDouble(0.3, 0.78);
      }

      var1.dEV = ThreadLocalRandom.current().nextDouble(-var7, var7);
      var1.dEW = ThreadLocalRandom.current().nextDouble(-var7 * 0.55, var7 * 0.55);
      var1.dEX = var3 + 1800L;
   }

   private int be(nM var1) {
      int var2 = var1.vP();
      if (var2 <= 0) {
         return 0;
      } else if (var2 <= 30) {
         return 1;
      } else if (var2 <= 65) {
         return 2;
      } else {
         return var2 <= 85 ? 3 : 4;
      }
   }

   private boolean d(Player var1, vP var2) {
      if (var2.dHp != Material.LAVA && !this.w(var1, Material.LAVA_BUCKET) && this.a(var1, Material.LAVA_BUCKET, 6)) {
         return true;
      } else if (var2.dHp != Material.WATER && !this.w(var1, Material.WATER_BUCKET) && this.a(var1, Material.WATER_BUCKET, 7)) {
         return true;
      } else if (!this.w(var1, Material.COBWEB) && this.a(var1, Material.COBWEB, 5)) {
         return true;
      } else {
         return !this.w(var1, Material.OAK_PLANKS) && this.a(var1, Material.OAK_PLANKS, 8)
            ? true
            : !this.w(var1, Material.GOLDEN_APPLE) && this.a(var1, Material.GOLDEN_APPLE, 4);
      }
   }

   private boolean a(Player var1, Material var2, int var3) {
      for (int var4 = 9; var4 < var1.getInventory().getStorageContents().length; var4++) {
         ItemStack var5 = var1.getInventory().getItem(var4);
         if (var5 != null && var5.getType() == var2 && var5.getAmount() > 0) {
            ItemStack var6 = var1.getInventory().getItem(var3);
            var1.getInventory().setItem(var3, var5);
            var1.getInventory().setItem(var4, var6);
            return true;
         }
      }

      return false;
   }

   private double bf(nM var1) {
      return switch (var1.vz()) {
         case 0 -> 4.5;
         case 1 -> 2.8;
         case 2 -> 1.45;
         default -> 0.72;
      };
   }

   private boolean a(Player var1, Player var2, nM var3, vP var4) {
      if (var3.vJ() && this.cc(var1) && this.a(var1, var2, var4)) {
         double var5 = this.b(var4, var1, var2);
         return var5 <= 4.25 && this.a(var1, var2, var4, 0) != null;
      } else {
         return false;
      }
   }

   private boolean e(Player var1, vP var2) {
      if (var1 != null && var2.dEk != null && var2.dEk.Rl() != null) {
         Vector var3 = var2.dEk.Rl().clone().setY(0.0);
         Vector var4 = var1.getLocation().toVector().subtract(var2.dEk.Rd().toVector()).setY(0.0);
         return !(var3.lengthSquared() < 1.0E-6) && !(var4.lengthSquared() < 1.0E-6) ? var3.normalize().dot(var4.normalize()) >= 0.0 : false;
      } else {
         return false;
      }
   }

   private boolean a(Player var1, Player var2, vP var3) {
      return var1 != null && var2 != null && var3 != null && var3.dEk != null && var3.dEk.Rg() && var3.dEk.GN() && this.e(var1, var3) && this.k0(var2) <= 0;
   }

   private boolean b(ud var1, Player var2, Player var3, nM var4, vP var5, long var6, boolean var8) {
      double var9 = this.b(var5, var2, var3);
      double var11 = this.be(var2, var3);
      if (var11 <= 3.05 && var9 > 3.05) {
         var9 = 3.04;
      } else if (var11 > 3.05 && var9 <= 3.05) {
         var9 = 3.0599999999999996;
      }

      if (this.af(var1, var2, var3, var4, var5, var6)) {
         return true;
      } else if (var9 > 11.5) {
         this.ag(var1, var2, var3, var4, var5, var6);
         return true;
      } else {
         this.ai(var1);
         this.b(var1, var5, var6);
         var1.NX().cancelNavigation();
         Location var13 = this.a(var2, var3, var5, var9 < 4.0 ? 0 : 1);
         double var14 = var13 == null ? 180.0 : var5.dDW.a(var2, var13, var4.vz(), var6, vo.MELEE);
         if (var5.dFP > 0L && var6 >= var5.dFP) {
            var5.dFP = 0L;
            this.ca(var2);
         }

         boolean var16 = var6 < var5.dGs;
         boolean var17 = this.a(var2, var3, var5);
         boolean var18 = var5.dEk != null && var5.dEq.clone().setY(0.0).lengthSquared() < 0.018;
         boolean var19 = this.c(var5, var2, var3, var6) || var6 < var5.dGg || var6 < var5.dGj || this.a(var2, var5, var6);
         if (var19) {
            this.a(var5, vE.PRESSURE, var6, 320L);
            if (var5.dFd == vH.BAIT) {
               var5.dFe = var6;
               var5.dFd = vH.APPROACH;
            }
         }

         if (var5.dFG) {
            if (!var19) {
               this.a(var1, var2, var3, var4, var5, var6, var9, var14);
               return true;
            }

            this.g(var2, var5, var6);
         }

         boolean var20 = this.h(var2, var5, var6);
         boolean var21 = var14 <= this.d(var4, var9);
         if (var5.dFN > 0L) {
            boolean var22 = var6 > var5.dFO;
            boolean var23 = !var17 || var9 > 3.05 || !var4.vJ() || !var4.vK();
            if (!var22 && !var23) {
               this.at(var2, var4);
               this.cb(var2);
               var20 = this.f(var5, var6);
               var2.setSneaking(true);
               this.a(var1, var2, var3, var4, var5, vH.STRAFE, var6, 0.34);
               if (var6 >= var5.dFN && var20 && var21) {
                  boolean var37 = this.a(var2, var3, var4, var5, var6, true, false);
                  var5.dFN = 0L;
                  var5.dFO = 0L;
                  if (var37) {
                     var5.dFF = true;
                     if (var5.dGk == 0L && var6 >= var5.dGm) {
                        var5.dFP = var6 + ThreadLocalRandom.current().nextLong(65L, 155L);
                        var2.setSneaking(false);
                     }
                  }

                  return true;
               }

               return true;
            }

            this.f(var2, var5);
         }

         if (var9 > 3.05) {
            boolean var33 = this.a(var2, var3, var5) && var4.vJ() && this.cc(var2);
            if (!var33 && var5.dGF == vL.SHIELD_FEINT && var4.vz() >= 2 && var9 <= 4.35 && var6 >= var5.dGJ) {
               var5.dGI = var6 + ThreadLocalRandom.current().nextLong(180L, 351L) + var5.dEa.h1(var6);
               var5.dGJ = var6 + ThreadLocalRandom.current().nextLong(1200L, 2201L);
            }

            boolean var35 = !var33 && var6 < var5.dGI;
            if (!var19 && !var33 && this.a(var5, var3, var4, var9, var6)) {
               this.a(var5, vE.NEUTRAL, var6, 300L);
               this.a(var1, var2, var3, var4, var5, vH.BAIT, var6, 1.0);
            } else {
               this.a(var5, var5.dFx ? vE.PRESSURE : vE.ENTRY, var6, 260L);
               if (!var33 && (var35 || var5.dFF || !var4.vJ())) {
                  this.ca(var2);
               } else {
                  this.cb(var2);
               }

               this.a(var1, var2, var3, var4, var5, vH.APPROACH, var6, 1.0);
            }

            return true;
         } else if (!var21) {
            this.a(var1, var2, var3, var4, var5, var9 < 1.75 ? vH.FLANK : vH.STRAFE, var6, 0.72);
            return true;
         } else {
            if (var4.cdG && var6 < var5.dGu && !var16) {
               if (var17 && var4.vJ() && this.cc(var2)) {
                  this.at(var2, var4);
               } else {
                  if (!var19 || !var20) {
                     this.a(var1, var2, var3, var4, var5, vH.STRAFE, var6, 0.52);
                     return true;
                  }

                  this.at(var2, var4);
               }
            }

            if (var8) {
               boolean var32 = var6 < var5.dGd || this.g(var5, var6) || var6 - var5.dFZ <= 700L;
               boolean var34 = var17 && var4.vJ() && this.cc(var2);
               if (var34) {
                  this.cb(var2);
                  var20 = this.f(var5, var6);
               } else {
                  this.ca(var2);
                  var20 = this.h(var2, var5, var6);
               }

               if (!var20) {
                  this.a(var1, var2, var3, var4, var5, var9 < 1.85 ? vH.RETREAT : vH.FLANK, var6, 0.94);
                  return true;
               } else if (var32) {
                  var5.dFM = 0L;
                  this.at(var2, var4);
                  this.a(var1, var2, var3, var4, var5, var9 < 1.9 ? vH.RETREAT : vH.FLANK, var6, 1.0);
                  this.a(var2, var3, var4, var5, var6, var34, false);
                  return true;
               } else if (var5.dFM == 0L) {
                  this.at(var2, var4);
                  if (this.e(var2, var3, var4, var5, var6)) {
                     var5.dFM = var6 + ThreadLocalRandom.current().nextLong(55L, 106L);
                  } else {
                     long var36 = var4.cee ? var6 - var4.cef : Long.MAX_VALUE;
                     if (!vl.e0(var36)) {
                        this.a(var2, var3, var4, var5, var6, false, false);
                     }
                  }

                  return true;
               } else if (var6 < var5.dFM) {
                  this.e(var2, var3, var4, var5, var6);
                  return true;
               } else if (!this.b(var2, var3, var5)) {
                  var5.dFM = 0L;
                  long var24 = var4.cee ? var6 - var4.cef : Long.MAX_VALUE;
                  if (!vl.e0(var24)) {
                     this.a(var2, var3, var4, var5, var6, false, false);
                  }

                  return true;
               } else {
                  this.a(var2, var3, var4, var5, var6, false, true);
                  var5.dFM = 0L;
                  return true;
               }
            } else {
               if (!var5.dFF && var4.vJ() && this.cc(var2)) {
                  this.cb(var2);
                  var20 = var17 ? this.f(var5, var6) : this.h(var2, var5, var6);
                  if (var17) {
                     if (var20) {
                        if (var4.vK() && var9 >= 2.35 && (var18 || var4.vz() >= 2) && ThreadLocalRandom.current().nextDouble() < Math.max(0.72, this.bg(var4))) {
                           this.j(var2, var4, var5, var6);
                           return true;
                        }

                        if (var4.vK()) {
                           var2.setSneaking(true);
                        }

                        boolean var31 = this.a(var2, var3, var4, var5, var6, true, false);
                        if (var31) {
                           var5.dFF = true;
                           if (var5.dGk == 0L && var6 >= var5.dGm) {
                              var5.dFP = var6 + ThreadLocalRandom.current().nextLong(65L, 155L);
                              var2.setSneaking(false);
                           }
                        }
                     }

                     return true;
                  }

                  if (var20 && !var19 && this.a(var2, var3, var6, var5)) {
                     this.a(var2, var4, var5, var6, true, false, false);
                     return true;
                  }

                  if (var20 && (var16 || var9 < 2.15)) {
                     if (this.a(var2, var3, var4, var5, var6, true, false)) {
                        var5.dFF = true;
                        var5.dFP = var6 + ThreadLocalRandom.current().nextLong(60L, 135L);
                     }

                     return true;
                  }
               }

               if (var17 && var4.vJ() && this.cc(var2)) {
                  this.cb(var2);
                  var20 = this.f(var5, var6);
                  if (var20) {
                     if (var4.vK()
                        && var9 >= 2.35
                        && (var18 || var4.vz() >= 2)
                        && ThreadLocalRandom.current().nextDouble() < Math.max(0.66, this.bg(var4) * 0.9)) {
                        this.j(var2, var4, var5, var6);
                        return true;
                     }

                     if (var4.vK()) {
                        var2.setSneaking(true);
                     }

                     if (this.a(var2, var3, var4, var5, var6, true, false) && var5.dGk == 0L && var6 >= var5.dGm) {
                        var5.dFP = var6 + ThreadLocalRandom.current().nextLong(70L, 165L);
                        var2.setSneaking(false);
                     }
                  }

                  return true;
               } else {
                  this.ca(var2);
                  var20 = this.h(var2, var5, var6);
                  if (var20 && var16) {
                     if (this.a(var2, var3, var4, var5, var6, false, false)) {
                        var5.dGs = 0L;
                     }

                     return true;
                  } else if (var20 && !var19 && this.c(var2, var3, var4, var5, var6)) {
                     this.a(var2, var4, var5, var6, false, false, false);
                     return true;
                  } else if (var20 && var9 <= 3.05) {
                     this.a(var2, var3, var4, var5, var6, false, false);
                     return true;
                  } else {
                     this.a(var1, var2, var3, var4, var5, var9 < 1.8 ? vH.FLANK : vH.STRAFE, var6, 0.82);
                     return true;
                  }
               }
            }
         }
      }
   }

   private void a(ud var1, Player var2, Player var3, nM var4, vP var5, long var6, double var8, double var10) {
      if (var6 - var5.dFK <= 700L && !(var8 > 3.5) && this.a(var2, var3, var5, 0) != null) {
         boolean var12 = var6 - var5.dFK >= 275L && qh.am(var2);
         boolean var13 = vl.bg(var8) || var6 - var5.cAn <= 325L || var6 < var5.dGg || this.c(var5, var2, var3, var6);
         if (!var12 && !var13) {
            this.a(var1, var2, var3, var4, var5, var5.dFI ? vH.RETREAT : (var8 < 1.9 ? vH.RETREAT : (var8 < 2.4 ? vH.FLANK : vH.APPROACH)), var6, 0.48);
            boolean var16 = !qh.am(var2);
            boolean var17 = var5.dFJ
               ? var16 && var2.getVelocity().getY() <= 0.11
               : var16 && var2.getVelocity().getY() < -0.035 && var2.getFallDistance() > 0.0F;
            if (var17 && this.h(var2, var5, var6) && !(var10 > this.d(var4, var8) + 1.0)) {
               if (var5.dFH) {
                  this.cb(var2);
               } else {
                  this.ca(var2);
               }

               if (this.a(var2, var3, var4, var5, var6, var5.dFH, var5.dFI)) {
                  if (var5.dFH) {
                     var5.dFF = true;
                     var5.dFP = var6 + ThreadLocalRandom.current().nextLong(55L, 135L);
                  }

                  var5.dFG = false;
                  var5.dFH = false;
                  var5.dFI = false;
                  var5.dFJ = false;
               }
            }
         } else {
            boolean var14 = var5.dFH;
            boolean var15 = var14 && this.a(var2, var3, var5);
            this.g(var2, var5, var6);
            if (var8 <= 3.05 && var10 <= this.d(var4, var8) + 1.0 && (var15 ? this.f(var5, var6) : this.h(var2, var5, var6))) {
               if (var14) {
                  this.cb(var2);
               } else {
                  this.ca(var2);
               }

               this.a(var2, var3, var4, var5, var6, var14, false);
            }
         }
      } else {
         this.g(var2, var5, var6);
      }
   }

   private void a(Player var1, nM var2, vP var3, long var4, boolean var6, boolean var7, boolean var8) {
      this.at(var1, var2);
      if (var8) {
         var3.dFn = var4;
         var1.setSprinting(true);
      } else {
         var1.setSprinting(false);
         var3.dFn = Math.max(var3.dFn, var4 + 1100L);
      }

      var3.dFG = true;
      var3.dFH = var6;
      var3.dFI = var7;
      var3.dFJ = var8;
      var3.dFK = var4;
      Vector var9 = var1.getVelocity();
      var9.setY(0.42);
      var1.setVelocity(var9);
      var3.dFm = var4;
   }

   private void g(Player var1, vP var2, long var3) {
      boolean var5 = var2.dFG;
      var2.dFG = false;
      var2.dFH = false;
      var2.dFI = false;
      var2.dFJ = false;
      var2.dFK = 0L;
      if (var5) {
         var2.dFn = Math.min(var2.dFn, var3);
         var1.setSneaking(false);
      }
   }

   private void j(Player var1, nM var2, vP var3, long var4) {
      this.at(var1, var2);
      var1.setSprinting(false);
      var1.setSneaking(true);
      var3.dFN = var4 + ThreadLocalRandom.current().nextLong(65L, 126L);
      var3.dFO = var3.dFN + ThreadLocalRandom.current().nextLong(260L, 421L);
   }

   private void e(vP var1, long var2) {
      if (var1 != null && var2 > 0L) {
         boolean var4 = var1.dGk <= 0L;
         long var5 = vl.e1(var2);
         if (var1.dGk <= 0L || var5 < var1.dGk) {
            var1.dGk = var5;
         }

         if (var4) {
            var1.dGn = 0;
         }

         var1.dGl = Math.max(var1.dGl, var2 + 1250L);
         var1.dGm = Math.max(var1.dGm, var5 + 110L);
         var1.dFP = 0L;
         var1.dGj = Math.max(var1.dGj, var2 + ThreadLocalRandom.current().nextLong(700L, 1001L));
      }
   }

   private void f(Player var1, vP var2) {
      var2.dFN = 0L;
      var2.dFO = 0L;
      var1.setSneaking(false);
   }

   private boolean a(Player var1, Player var2, vP var3, long var4) {
      return var3 != null
         && var3.dGk > 0L
         && var4 >= var3.dGk
         && var4 <= var3.dGl
         && this.ap(var1, var2)
         && var3.dEk != null
         && var3.dEk.Rg()
         && this.be(var1, var2) <= 3.05
         && this.a(var1, var2, var3, 0) != null
         && this.c(var1, var2, var3)
         && !this.e(var1, var2, var3)
         && !this.d(var1, var2, var3)
         && vl.f(var4, var3.dGo, this.k0(var2));
   }

   private boolean m(ud var1, Player var2, Player var3, nM var4, vP var5, long var6) {
      if (var5.dGk <= 0L) {
         return false;
      } else if (var4.vJ() && var4.vK() && var6 <= var5.dGl && this.ap(var2, var3)) {
         this.at(var2, var4);
         this.cb(var2);
         var2.setSneaking(var6 <= var5.dGm);
         Location var8 = this.a(var2, var3, var5, 0);
         double var9 = this.b(var5, var2, var3);
         double var11 = var8 == null ? 180.0 : var5.dDW.a(var2, var8, var4.vz(), var6, vo.MELEE);
         if (var5.dFd == vH.BAIT) {
            var5.dFe = var6;
         }

         this.a(var1, var2, var3, var4, var5, var9 < 1.85 ? vH.FLANK : vH.APPROACH, var6, var6 <= var5.dGm ? 0.52 : 0.92);
         if (var6 < var5.dGk) {
            return true;
         } else {
            boolean var13 = vl.f(var6, var5.dGo, this.k0(var3));
            if (!var13) {
               this.a(var2, var5, false, var6);
               return false;
            } else {
               int var14 = Math.max(1, var3.getMaximumNoDamageTicks() / 2);
               if (var5.dGn > 0 && var3.getNoDamageTicks() > var14 && var6 + 50L <= var5.dGl) {
                  var5.dGk = var6 + 50L;
                  return true;
               } else if (!(this.be(var2, var3) > 3.05)
                  && var5.dEk != null
                  && var5.dEk.Rg()
                  && !(var11 > this.d(var4, var9) + 1.0)
                  && this.c(var2, var3, var5)
                  && !this.e(var2, var3, var5)
                  && !this.d(var2, var3, var5)) {
                  this.b(var2, var3, var5, var6);
                  return true;
               } else if (var6 < var5.dGl) {
                  return true;
               } else {
                  this.a(var2, var5, false, var6);
                  return false;
               }
            }
         }
      } else {
         this.a(var2, var5, false, var6);
         return false;
      }
   }

   private boolean b(Player var1, Player var2, vP var3, long var4) {
      long var6 = var3.dFW;
      var1.swingMainHand();
      this.dDa.BF().Db().l(var1, var2);
      var3.dGn++;
      boolean var8 = var3.dFW > var6;
      var3.dGh = false;
      var3.dGi = 0L;
      var3.dFQ = var4;
      var3.dFz = var4;
      var3.dGq++;
      var3.dFL = Math.max(var3.dFL, this.d(var1, var4));
      var3.dGj = Math.max(var3.dGj, var4 + ThreadLocalRandom.current().nextLong(650L, 951L));
      if (!var8 && var3.dGn < 2 && var4 < var3.dGl) {
         int var9 = Math.max(1, var2.getMaximumNoDamageTicks() / 2);
         int var10 = Math.max(1, var2.getNoDamageTicks() - var9 + 1);
         long var11 = Math.max(50L, Math.min(650L, var10 * 50L));
         var3.dGk = var4 + var11;
         return false;
      } else {
         this.a(var1, var3, var8, var4);
         return var8;
      }
   }

   private void a(Player var1, vP var2, boolean var3, long var4) {
      boolean var6 = var2.dGk > 0L;
      var2.dGk = 0L;
      var2.dGl = 0L;
      var2.dGm = 0L;
      var2.dGn = 0;
      if (var6) {
         var1.setSneaking(false);
         var2.dFP = Math.max(var2.dFP, var4 + ThreadLocalRandom.current().nextLong(var3 ? 45L : 65L, var3 ? 106L : 141L));
      }
   }

   private boolean n(ud var1, Player var2, Player var3, nM var4, vP var5, long var6) {
      Location var8 = var5.dFR;
      if (var8 == null) {
         return false;
      } else if (this.ap(var2, var3) && var8.getWorld() != null && var8.getWorld().equals(var2.getWorld())) {
         double var9 = this.b(var5, var2, var3);
         double var11 = var5.dDW.a(var2, var8, var4.vz(), var6, vo.MELEE);
         this.a(var1, var2, var3, var4, var5, var9 < 1.75 ? vH.RETREAT : vH.FLANK, var6, 0.42);
         boolean var13 = var6 >= var5.dFT;
         if (var6 >= var5.dFS && (var13 || !(var11 > this.d(var4, var9) + 2.2))) {
            if (!this.c(var2, var3, var5) && !this.bf(var2, var3)) {
               var2.swingMainHand();
               var2.resetCooldown();
               var5.dFQ = var6;
               var5.dFz = var6;
               var5.dGq++;
               var5.dFL = var6 + ThreadLocalRandom.current().nextLong(65L, 121L);
               this.e(var5);
               return true;
            } else if (var5.dFU == 0) {
               this.a(var2, var3, var5, var6, true);
               return true;
            } else {
               var5.dFL = var6 + ThreadLocalRandom.current().nextLong(80L, 141L);
               this.e(var5);
               return true;
            }
         } else {
            return true;
         }
      } else {
         this.e(var5);
         return false;
      }
   }

   private void a(Player var1, Player var2, vP var3, long var4, boolean var6) {
      BoundingBox var7 = this.i(var2, var3);
      double var8 = (var7.getMinX() + var7.getMaxX()) * 0.5;
      double var10 = (var7.getMinZ() + var7.getMaxZ()) * 0.5;
      Vector var12 = new Vector(var8 - var1.getEyeLocation().getX(), 0.0, var10 - var1.getEyeLocation().getZ());
      if (var12.lengthSquared() < 1.0E-6) {
         var12 = var1.getEyeLocation().getDirection().setY(0.0);
      }

      if (var12.lengthSquared() < 1.0E-6) {
         var12 = new Vector(0.0, 0.0, 1.0);
      }

      var12.normalize();
      Vector var13 = new Vector(-var12.getZ(), 0.0, var12.getX());
      if (ThreadLocalRandom.current().nextBoolean()) {
         var13.multiply(-1.0);
      }

      double var14 = 0.5 * Math.hypot(var7.getMaxX() - var7.getMinX(), var7.getMaxZ() - var7.getMinZ());
      double var16 = var14 + ThreadLocalRandom.current().nextDouble(0.1, 0.23) + (var6 ? 0.2 : 0.0);
      double var18 = ThreadLocalRandom.current().nextDouble(0.62, 1.58);
      var3.dFR = new Location(
         var2.getWorld(), var8 + var13.getX() * var16, Math.min(var7.getMaxY() - 0.08, var7.getMinY() + var18), var10 + var13.getZ() * var16
      );
      var3.dFS = var4 + ThreadLocalRandom.current().nextLong(var6 ? 45L : 55L, var6 ? 91L : 116L);
      var3.dFT = var4 + ThreadLocalRandom.current().nextLong(var6 ? 140L : 180L, var6 ? 211L : 281L);
      var3.dFU = var6 ? 1 : 0;
      var3.dFn = Math.min(var3.dFn, var4 + 140L);
   }

   private void e(vP var1) {
      var1.dFR = null;
      var1.dFS = 0L;
      var1.dFT = 0L;
      var1.dFU = 0;
   }

   private boolean a(Player var1, Player var2, nM var3, vP var4, long var5, boolean var7, boolean var8) {
      double var9 = this.be(var1, var2);
      if (this.ap(var1, var2)
         && !(var9 > 3.05)
         && var4.dEk != null
         && var4.dEk.Rg()
         && this.c(var1, var2, var4)
         && !this.e(var1, var2, var4)
         && !this.d(var1, var2, var4)) {
         this.at(var1, var3);
         if (var8) {
            var1.setSprinting(this.b(var1, var2, var4));
         }

         boolean var11 = var7 && this.a(var1, var2, var4);
         if (!var11) {
            long var12 = vl.ao(var2.getNoDamageTicks(), var2.getMaximumNoDamageTicks());
            if (var12 > 0L) {
               var4.dFL = Math.max(var4.dFL, var5 + var12);
               return false;
            }
         }

         if (!vl.an(var3.vO(), ThreadLocalRandom.current().nextInt(100))) {
            this.a(var1, var2, var4, var5, false);
            return true;
         } else {
            if (var11 && var3.vK()) {
               var1.setSprinting(false);
               var1.setSneaking(true);
            }

            int var18 = var11 ? this.k0(var2) : -1;
            long var13 = var4.dFX;
            var1.swingMainHand();
            this.dDa.BF().Db().l(var1, var2);
            var4.dGh = false;
            var4.dGi = 0L;
            boolean var15 = false;
            if (var11) {
               int var16 = this.k0(var2);
               boolean var17 = var4.dFX > var13;
               var15 = vl.a(var17, var18, var16);
               if (var15) {
                  var4.dFY = var5;
                  if (var16 > 0) {
                     var4.dGo = Math.max(var4.dGo, var5 + var16 * 50L);
                  }

                  if (var3.vK()) {
                     this.e(var4, var5);
                  }
               } else if (var3.vK()) {
                  var4.dGk = var5 + 50L;
                  var4.dGl = var5 + 450L;
                  var4.dGm = var5 + 170L;
               }
            }

            var4.dFQ = var5;
            var4.dFz = var5;
            var4.dFL = var11 ? var5 + ThreadLocalRandom.current().nextLong(32L, 112L) : this.d(var1, var5);
            var4.dGq++;
            boolean var19 = var4.dEk != null
               && var4.dEk.Rg()
               && this.b(var4, var1, var2) <= 3.65
               && (this.a(var4, var1.getLocation()) || var5 - var4.dFZ <= 760L);
            if (!var11 && var4.dGk == 0L && var19 && this.a(var3, var1, var5)) {
               var4.dGt = var5 + ThreadLocalRandom.current().nextLong(90L, 171L);
               var4.dGu = var4.dGt + ThreadLocalRandom.current().nextLong(450L, 651L);
            } else {
               var4.dGt = 0L;
               var4.dGu = 0L;
            }

            var4.dFn = var5 + ThreadLocalRandom.current().nextLong(55L, 125L);
            var1.setSprinting(false);
            if (var7 && (!var11 || var15) && var4.dGk == 0L) {
               var4.dFP = var5 + ThreadLocalRandom.current().nextLong(65L, 165L);
            }

            return !var11 || var15;
         }
      } else {
         return false;
      }
   }

   private boolean h(Player var1, vP var2, long var3) {
      if (var3 < var2.dFL) {
         return false;
      } else {
         try {
            return var1.getCooledAttackStrength(0.0F) >= 0.91F;
         } catch (Throwable var6) {
            return var1.getAttackCooldown() >= 0.91F;
         }
      }
   }

   private long d(Player var1, long var2) {
      double var4;
      try {
         var4 = var1.getCooldownPeriod();
      } catch (Throwable var8) {
         var4 = 12.5;
      }

      long var6 = vl.i(var4, 0.91);
      return var2 > Long.MAX_VALUE - var6 ? Long.MAX_VALUE : var2 + var6;
   }

   private boolean f(vP var1, long var2) {
      return var1 != null && var2 >= var1.dFL;
   }

   private boolean a(Player var1, Player var2, long var3, vP var5) {
      if (!qh.am(var1) || var3 - var5.dFm < 330L) {
         return false;
      } else if (!qi.g1(var1) && !var1.isInsideVehicle() && !(var1.getFallDistance() > 0.0F)) {
         Location var6 = var1.getLocation().add(0.0, 2.0, 0.0);
         double var7 = this.b(var5, var1, var2);
         return !var6.getBlock().getType().isSolid() && vl.bf(var7);
      } else {
         return false;
      }
   }

   private boolean c(Player var1, Player var2, nM var3, vP var4, long var5) {
      if (!this.a(var1, var2, var5, var4)) {
         return false;
      } else if (var4.dEk != null && !var4.dEk.Ga()) {
         return false;
      } else {
         double var7 = switch (var3.vz()) {
            case 0 -> 0.34;
            case 1 -> 0.5;
            case 2 -> 0.66;
            default -> 0.78;
         };
         if (var5 - var4.cAn < 300L) {
            var7 -= 0.18;
         }

         return var4.dDZ.nextDouble() < var4.dDY.ba(var7);
      }
   }

   private boolean a(vP var1, Player var2, nM var3, double var4, long var6) {
      if (var6 < var1.dFC) {
         return false;
      } else if (var1.dFx || var4 < 3.8 || var4 > 7.2 || var1.dEk == null) {
         return false;
      } else if (var6 >= var1.dGg && var6 >= var1.dGj && !this.g(var1, var6)) {
         boolean var8 = var1.dEk.Rf() && !var1.dEk.Ga();
         if (!var8) {
            if (var6 < var1.dFe && var1.dFd == vH.BAIT) {
               return true;
            } else if (var6 < var1.dFg) {
               return false;
            } else {
               var1.dFg = var6 + var1.dDY.c1(300L + Math.round(var1.dDZ.nextDouble() * 350.0));

               double var9 = switch (var3.vA()) {
                  case 0 -> 0.58;
                  case 1 -> 0.36;
                  case 2 -> 0.17;
                  default -> 0.08;
               };
               if (var1.dGF == vL.CHASE_PUNISH) {
                  var9 = Math.min(0.78, var9 + 0.18 + var1.dDx * 0.22);
               } else if (var1.dGF == vL.DIRECT_PRESSURE) {
                  var9 *= 0.25;
               }

               return var1.dDZ.nextDouble() < var1.dDY.bb(var9);
            }
         } else if (var1.dGF == vL.CHASE_PUNISH && var4 > 4.25) {
            return var1.dDZ.nextDouble() < 0.72;
         } else {
            return var3.vA() >= 2 ? false : var4 > 4.45 && var1.dDZ.nextDouble() < (var3.vA() == 0 ? 0.48 : 0.24);
         }
      } else {
         return false;
      }
   }

   private double d(nM var1, double var2) {
      double var4 = switch (var1.vz()) {
         case 0 -> 15.0;
         case 1 -> 11.0;
         case 2 -> 8.0;
         default -> 6.0;
      };
      return var4 + Math.max(0.0, 2.2 - var2) * 2.0;
   }

   private double bg(nM var1) {
      return switch (var1.vz()) {
         case 0 -> 0.12;
         case 1 -> 0.28;
         case 2 -> 0.46;
         default -> 0.62;
      };
   }

   private boolean c(vP var1, Player var2, Player var3, long var4) {
      if (var1 != null && var2 != null && var3 != null && var1.dEk != null && var1.dEk.Rg()) {
         double var6 = this.b(var1, var2, var3);
         if (var6 > 4.25) {
            return false;
         } else {
            boolean var8 = var4 - var1.dFZ <= 700L;
            boolean var9 = this.a(var1, var2.getLocation()) && (var1.dEk.Rf() || var1.dEq.clone().setY(0.0).lengthSquared() >= 0.01);
            return var8 || this.g(var1, var4) || var9 && var6 <= 3.85;
         }
      } else {
         return false;
      }
   }

   private boolean g(vP var1, long var2) {
      if (var1.dGh && var2 > var1.dGi) {
         var1.dGh = false;
         var1.dGi = 0L;
      }

      return var1.dGh;
   }

   private boolean o(ud var1, Player var2, Player var3, nM var4, vP var5, long var6) {
      if (var6 < var5.dGd && var5.dIk == vC.NONE && var5.dEk != null && var5.dEk.Rg()) {
         Block var8 = this.f(var5, var3);
         if (var8 != null && this.f(var2, var3, var5)) {
            return false;
         } else {
            double var9 = this.b(var5, var2, var3);
            if (var5.dGQ == vR.NONE
               && var4.vH()
               && var4.vL() > 0
               && var6 >= var5.cAC
               && var6 - var5.dHc >= Math.min(500L, this.bk(var4))
               && var9 >= 1.75
               && var9 <= 3.9
               && this.w(var2, Material.COBWEB)) {
               double var11 = var4.vL() / 100.0;
               double var10000;
               if (var11 >= 1.0) {
                  var10000 = 1.0;
               } else {
                  var10000 = var11 * switch (var4.vz()) {
                     case 0 -> 0.58;
                     case 1 -> 0.7;
                     case 2 -> 0.82;
                     default -> 0.92;
                  };
               }

               double var13 = var10000;
               if (ThreadLocalRandom.current().nextDouble() < var13) {
                  Block var15 = this.a(var2, var5, var3, Material.COBWEB);
                  if (var15 != null) {
                     this.a(var5, vR.S_HOLD_WEB, var15, var4, var6, true);
                     return this.z(var1, var2, var3, var4, var5, var6);
                  }
               } else {
                  var5.cAC = var6 + ThreadLocalRandom.current().nextLong(300L, 501L);
               }
            }

            long var24 = var5.dFZ + Math.round(Math.max(390.0, Math.min(850.0, var5.dGb)));
            long var25 = var24 - var6;
            boolean var26 = this.h(var2, var5, var6);
            boolean var16 = !var26 && this.a(var4, var2, var6) && var25 >= 250L && var25 <= 390L;
            boolean var17 = !var26 && var4.cdG && var6 < var5.dGu;
            if (!var16 && !var17) {
               var5.dGt = 0L;
               this.at(var2, var4);
               if (var5.dGe > 0L
                  && var6 >= var5.dGe
                  && var6 <= var5.dGe + 140L
                  && var6 >= var5.dGf - 700L
                  && qh.am(var2)
                  && var9 <= 3.85
                  && this.bY(var2) == null) {
                  Location var18 = this.a(var2, var3, var5, 0);
                  double var19 = var18 == null ? 180.0 : var5.dDW.a(var2, var18, var4.vz(), var6, vo.MELEE);
                  this.a(var1, var2, var3, var4, var5, vH.FLANK, var6, 0.72);
                  boolean var21 = var9 <= 3.05;
                  boolean var22 = false;
                  if (var21 && var26 && var19 <= this.d(var4, var9)) {
                     this.ca(var2);
                     var22 = this.a(var2, var3, var4, var5, var6, false, false) && var5.dFR == null;
                  }

                  var5.dFM = 0L;
                  if (!vl.j(var21, var22)) {
                     var5.dGe = 0L;
                     return true;
                  } else {
                     Vector var23 = var2.getVelocity();
                     var23.setY(0.42);
                     var2.setVelocity(var23);
                     var2.setJumping(true);
                     var5.dFm = var6;
                     var5.dGe = 0L;
                     return true;
                  }
               } else {
                  if (var9 <= 3.23) {
                     this.b(var1, var2, var3, var4, var5, var6, true);
                  } else {
                     this.a(var5, vE.PRESSURE, var6, 280L);
                     this.a(var1, var2, var3, var4, var5, var9 <= 4.0 ? vH.FLANK : vH.APPROACH, var6, 1.0);
                  }

                  return true;
               }
            } else {
               this.am(var2, var4, var6);
               if (var16) {
                  var5.dGu = var24 + 90L;
               }

               this.a(var1, var2, var3, var4, var5, vH.FLANK, var6, 0.72);
               return true;
            }
         }
      } else {
         return false;
      }
   }

   private boolean c(Player var1, Player var2, vP var3, long var4) {
      if (var3.dGQ == vR.NONE || !this.c(var3, var1, var2, var4) || this.b(var3, var1, var2) > 3.23) {
         return false;
      } else if (this.h(var3, var4)) {
         return false;
      } else if (this.f(var3, var2) != null && this.f(var1, var2, var3)) {
         return false;
      } else {
         return switch (var3.dGQ) {
            case NONE -> false;
            case S_HOLD_WEB, S_HOLD_LAVA, WEB_LAVA, FRONT_WEB, WEB_DRAIN, DRAIN_WATER, RE_LAVA, LAVA_BLOCK, WATER_DUNK, HEAD_WEB, HEAD_WEB_BLOCK -> true;
         };
      }
   }

   private boolean h(vP var1, long var2) {
      if (var1 != null && var1.dGQ != vR.NONE) {
         boolean var4 = switch (var1.dGQ) {
            case NONE, LAVA_BLOCK, WATER_DUNK, HEAD_WEB, HEAD_WEB_BLOCK -> false;
            case S_HOLD_WEB, S_HOLD_LAVA, WEB_LAVA, FRONT_WEB, WEB_DRAIN, DRAIN_WATER, RE_LAVA -> true;
         };
         return vl.a(var4, var2, var1.dGV, var1.dGT, 1100L);
      } else {
         return false;
      }
   }

   private boolean d(Player var1, Player var2, nM var3, vP var4, long var5) {
      return false;
   }

   private boolean p(ud var1, Player var2, Player var3, nM var4, vP var5, long var6) {
      if (!var5.dHI) {
         return false;
      } else {
         Location var8 = this.a(var5, var3, 0);
         if (this.ap(var2, var3)
            && var6 <= var5.dHO
            && !(this.b(var5, var2, var3) > 4.45)
            && var5.dEk != null
            && this.bY(var2) == null
            && var2.getFireTicks() <= 0
            && !this.ce(var2)) {
            boolean var9 = this.g(var3, var5);
            Block var10 = this.g(var5, var3);
            boolean var11 = var10 != null && var10.getY() <= var5.dHM;
            boolean var12 = var5.dHK != null && Math.abs(var5.dHK.getY() - var8.getY()) <= 1.05;
            if (var9 && var12) {
               var5.dHW = 0L;
               Block var13 = this.c(var5, var3);
               boolean var14 = var13 != null && (var5.dEk != null && var5.dEk.Rg() || this.ai(var2.getEyeLocation(), var13.getLocation().add(0.5, 0.5, 0.5)));
               if (!var14 || !var5.dHJ && (var5.dHg == null || var6 - var5.dHh > 4200L)) {
                  boolean var23 = this.b(var5, var2, var3) <= 3.05 && !this.f(var2, var3, var5);
                  if (!var5.dHQ && var23) {
                     this.ca(var2);
                  }

                  if (!var5.dHQ && var23 && this.h(var2, var5, var6)) {
                     Location var24 = this.a(var2, var3, var5, 0);
                     if (var24 != null) {
                        double var27 = var5.dDW.a(var2, var24, var4.vz(), var6, vo.MELEE);
                        this.c(var1, var2, var4, var5, var6);
                        if (var27 <= this.d(var4, this.b(var5, var2, var3)) + 1.0) {
                           if (this.a(var2, var3, var4, var5, var6, false, false)) {
                              var5.dHP = Math.max(var5.dHP, var6 + ThreadLocalRandom.current().nextLong(65L, 126L));
                           }

                           return true;
                        }

                        if (var27 <= this.d(var4, this.b(var5, var2, var3)) + 4.0) {
                           return true;
                        }
                     }
                  }

                  while (!var5.dHG.isEmpty() && this.a(var5.dHG.peekFirst())) {
                     vO var25 = var5.dHG.peekFirst();
                     if (var25.Rm() == vN.WEB && var25.JI().getY() == var5.dHM) {
                        var5.dHJ = true;
                     }

                     if (var25.Rm() == vN.BLOCK && var25.JI().getY() == var5.dHM && !this.a(var5, var25.JI())) {
                        var5.dHX = true;
                     }

                     this.a(var5, true);
                     var5.dId = 0;
                  }

                  if (!var5.dHG.isEmpty()) {
                     vO var26 = var5.dHG.peekFirst();
                     if (var5.dHQ && (var5.dHR == null || !var5.dHR.equals(var26))) {
                        this.f(var5);
                     }

                     if ((var26.Rm() != vN.WEB || var4.vH()) && (var26.Rm() != vN.LAVA || var4.vF())) {
                        if (var26.Rm() == vN.LAVA && this.a(var1.mY(), var5)) {
                           this.a(var5, false);
                           var5.dHP = var6 + 55L;
                           this.ca(var2);
                           this.c(var1, var2, var4, var5, var6);
                           return true;
                        } else if (var26.Rm() == vN.LAVA && !this.dDb.av(var26.JI())) {
                           this.a(var5, vR.WEB_LAVA, var26.JI(), var6);
                           this.a(var5, false);
                           var5.dId = 0;
                           var5.dHP = var6 + 55L;
                           this.ca(var2);
                           this.c(var1, var2, var4, var5, var6);
                           return true;
                        } else if (var26.Rm() == vN.WEB && this.b(var5, var26.JI())) {
                           var5.dHO = Math.max(var5.dHO, var6 + 1500L);
                           var5.dIc = var6 + 250L;
                           this.c(var1, var2, var4, var5, var6);
                           return true;
                        } else if (var6 < var5.dHP) {
                           this.c(var1, var2, var4, var5, var6);
                           return true;
                        } else if (!this.a(var2, var26)) {
                           this.a(var5, var6, true);
                           this.ca(var2);
                           return false;
                        } else {
                           vX var28 = this.a(var1.mY(), var2, var26);
                           if (var28 == null) {
                              if (var26.Rm() == vN.LAVA) {
                                 this.a(var5, vR.WEB_LAVA, var26.JI(), var6);
                              }

                              this.a(var5, var6, true);
                              this.ca(var2);
                              return false;
                           } else {
                              if (!var5.dHQ) {
                                 var5.dHQ = true;
                                 var5.dHR = var26;
                                 var5.dHS = Math.min(var5.dHO, vr.ai(var6, this.bi(var4)));
                              }

                              Location var18 = var28.Ge();
                              boolean var19 = this.dDb.a(var2, var28);
                              vs var20 = vr.a(true, false, true, true, var19, var6, var5.dHS);
                              if (var20 == vs.AIM) {
                                 double var21 = var5.dDW.a(var2, var18, var4.vz(), var6, vo.UTILITY);
                                 if (var21 <= this.bq(var4) + 1.5) {
                                    var5.dDW.d(var2, var18, this.bq(var4) + 1.5);
                                 }

                                 var19 = this.dDb.a(var2, var28);
                                 var20 = vr.a(true, false, true, true, var19, var6, var5.dHS);
                              }

                              if (var20 == vs.AIM) {
                                 this.a(var1, var2, var4, var5, var26.JI(), var6);
                                 return true;
                              } else if (var20 != vs.EXECUTE) {
                                 this.a(var5, var6, true);
                                 this.ca(var2);
                                 return false;
                              } else {
                                 this.at(var2, var4);

                                 boolean var30 = switch (var26.Rm()) {
                                    case BLOCK -> this.dDb
                                       .a(var1.mY(), var2, var26.JI(), Material.OAK_PLANKS, Material.OAK_PLANKS, this.a(var5, var26.JI()) ? 60L : 360L);
                                    case WEB -> this.dDb.a(var1.mY(), var2, var26.JI(), Material.COBWEB, Material.COBWEB, 440L);
                                    case LAVA -> this.dDb.a(var1.mY(), var2, var26.JI(), Material.LAVA_BUCKET, 220L);
                                 };
                                 if (!var30) {
                                    if (var26.Rm() == vN.LAVA) {
                                       this.a(var5, vR.WEB_LAVA, var26.JI(), var6);
                                    }

                                    this.a(var5, var6, true);
                                    this.ca(var2);
                                    return false;
                                 } else {
                                    var2.swingMainHand();
                                    this.a(var5, true);
                                    var5.dId = 0;
                                    var5.dIe = 0;
                                    var5.dIf++;
                                    var5.dGq = 0;
                                    var5.dGp = 0;
                                    if (var26.Rm() == vN.WEB) {
                                       if (var26.JI().getY() == var5.dHM) {
                                          var5.dHJ = true;
                                       }

                                       var5.dHc = var6;
                                       var5.dHg = var26.JI();
                                       var5.dHh = var6;
                                       this.b(var26.JI().getLocation(), Sound.BLOCK_COBWEB_PLACE, 0.76F, 1.0F);
                                    } else if (var26.Rm() == vN.BLOCK && var26.JI().getY() == var5.dHM && !this.a(var5, var26.JI())) {
                                       var5.dHX = true;
                                    } else if (var26.Rm() == vN.LAVA) {
                                       var5.dHd = var6;
                                       this.a(
                                          var5,
                                          var26.JI(),
                                          Material.LAVA,
                                          Material.LAVA_BUCKET,
                                          vA.TRAP,
                                          var6,
                                          ThreadLocalRandom.current().nextLong(300L, 1001L)
                                       );
                                       this.b(var26.JI().getLocation(), Sound.ITEM_BUCKET_EMPTY_LAVA, 0.76F, 1.0F);
                                       if (var5.dIj) {
                                          this.g(var5);
                                       }
                                    }

                                    var5.dHP = var6 + this.bh(var4);
                                    var5.dIc = var5.dHP + 300L;
                                    var5.cAC = Math.max(var5.cAC, var5.dHP);
                                    return true;
                                 }
                              }
                           }
                        }
                     } else {
                        this.a(var5, var6, true);
                        this.ca(var2);
                        return false;
                     }
                  } else if (var6 < var5.dHP) {
                     this.c(var1, var2, var4, var5, var6);
                     return true;
                  } else {
                     if (var5.dIf > 0 && this.h(var3, var5)) {
                        this.k(var2, var4, var5, var6);
                     } else {
                        this.a(var5, var6, true);
                        this.ca(var2);
                     }

                     return true;
                  }
               } else {
                  var5.dHT = 0L;
                  this.a(var5, var13, var6);
                  boolean var15 = var5.dHo != null && var5.dHp != null && var5.dHo.getType() == var5.dHp && this.dDb.a(var1.mY(), var5.dHo);
                  int var16 = var15 ? 1 : 0;
                  if (var4.vG() && this.x(var2, Material.BUCKET) > var16) {
                     this.a(var5, var6, false);
                     this.a(var5, vR.DRAIN_WATER, var13, var4, var6, true);
                     return false;
                  } else {
                     Block var17 = this.d(var5, var3);
                     if (var17 != null && var4.vH() && this.w(var2, Material.COBWEB)) {
                        this.a(var5, var6, false);
                        this.a(var5, vR.WEB_DRAIN, var17, var4, var6, true);
                        return false;
                     } else {
                        this.a(var5, var6, false);
                        var5.dGj = Math.max(var5.dGj, var6 + 550L);
                        this.ca(var2);
                        return false;
                     }
                  }
               }
            } else {
               if (var5.dHW == 0L) {
                  var5.dHW = var6;
               }

               if (var6 - var5.dHW < 250L) {
                  this.c(var1, var2, var4, var5, var6);
                  return true;
               } else {
                  this.a(var5, var6, false);
                  var5.dHT = 0L;
                  var5.dHU = var6 + 150L;
                  if (var11) {
                     var5.dHZ = vy.FULLBOX;
                     var5.dIb = var6 + 900L;
                     this.k(var5);
                     this.a(var5, vE.PRESSURE, var6, 260L);
                     this.a(var1, var2, var3, var4, var5, this.b(var5, var2, var3) < 1.45 ? vH.RETREAT : vH.FLANK, var6, 0.78);
                     return true;
                  } else {
                     this.ca(var2);
                     return false;
                  }
               }
            }
         } else {
            this.a(var5, var6, true);
            this.ca(var2);
            return false;
         }
      }
   }

   private void k(Player var1, nM var2, vP var3, long var4) {
      if (var3.dIj) {
         var3.dIj = false;
      }

      var3.dHI = false;
      var3.dHG.clear();
      this.f(var3);
      var3.dHN = 0L;
      var3.dHO = 0L;
      var3.dHP = 0L;
      var3.dIc = 0L;
      var3.dId = 0;
      var3.dIe = 0;
      var3.dIf = 0;
      var3.dHW = 0L;
      var3.dHT = var4;
      var3.dHU = 0L;

      var3.dHV = var4 + switch (var2.vz()) {
         case 0 -> 1200L;
         case 1 -> 1500L;
         case 2 -> 1800L;
         default -> 2100L;
      };
      var3.dHZ = vy.FULLBOX;
      var3.dIb = var3.dHV;
      var3.cAC = Math.max(var3.cAC, var4 + ThreadLocalRandom.current().nextLong(450L, 851L));
      this.ca(var1);
   }

   private boolean q(ud var1, Player var2, Player var3, nM var4, vP var5, long var6) {
      this.a(var5, var6, false);
      var5.dHT = 0L;
      var5.dHU = var6 + ThreadLocalRandom.current().nextLong(150L, 301L);
      var5.dHZ = vy.FULLBOX;
      var5.dIb = var6 + 950L;
      this.k(var5);
      this.a(var5, vE.PRESSURE, var6, 300L);
      double var8 = this.b(var5, var2, var3);
      this.a(var1, var2, var3, var4, var5, var8 < 1.45 ? vH.RETREAT : (var8 > 3.35 ? vH.APPROACH : vH.FLANK), var6, 0.82);
      return true;
   }

   private void a(vP var1, long var2, boolean var4) {
      if (var1.dIj) {
         var1.dIj = false;
      }

      var1.dHI = false;
      var1.dHG.clear();
      this.f(var1);
      var1.dHH.clear();
      var1.dHJ = false;
      var1.dHK = null;
      var1.dHL = null;
      var1.dHM = 0;
      var1.dHN = 0L;
      var1.dHO = 0L;
      var1.dHP = 0L;
      var1.dIc = 0L;
      var1.dId = 0;
      var1.dIe = 0;
      var1.dIf = 0;
      var1.dHW = 0L;
      var1.dHX = false;
      var1.dHY = false;
      var1.dHV = 0L;
      var1.dHZ = vy.NONE;
      var1.dIb = 0L;
      if (var4 && var2 > 0L) {
         var1.dHU = Math.max(var1.dHU, var2 + 350L);
         var1.cAC = Math.max(var1.cAC, var2 + ThreadLocalRandom.current().nextLong(550L, 951L));
      }
   }

   private boolean a(vO var1) {
      return switch (var1.Rm()) {
         case BLOCK -> var1.JI().getType().isSolid();
         case WEB -> var1.JI().getType() == Material.COBWEB;
         case LAVA -> var1.JI().getType() == Material.LAVA;
      };
   }

   private boolean a(vP var1, Block var2) {
      return var1.dHL != null && var2 != null && var2.getY() == var1.dHM && var2.getX() == var1.dHL.Gp() && var2.getZ() == var1.dHL.Gr();
   }

   private boolean a(World var1, vP var2) {
      if (var1 != null && var2 != null && !var2.dHH.isEmpty()) {
         int[][] var3 = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

         for (int[] var7 : var3) {
            for (Block var9 : this.a(var1, var2.dHH, var2.dHM, var7[0], var7[1])) {
               if (!this.a(var2, var9) && var9.getType().isSolid()) {
                  return true;
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private boolean b(vP var1, Block var2) {
      return var2 != null && var1.dHr == vA.TRAP && var1.dHp == Material.LAVA && var1.dHo != null && var1.dHo.equals(var2) && var2.getType() == Material.LAVA;
   }

   private vO a(vP var1, boolean var2) {
      vO var3 = var1.dHG.removeFirst();
      this.f(var1);
      if (var3.Rm() == vN.LAVA && var1.dIj) {
         if (var2) {
            this.g(var1);
         } else {
            var1.dIj = false;
         }
      }

      return var3;
   }

   private boolean a(Player var1, vO var2) {
      Material var3 = switch (var2.Rm()) {
         case BLOCK -> Material.OAK_PLANKS;
         case WEB -> Material.COBWEB;
         case LAVA -> Material.LAVA_BUCKET;
      };
      return this.v(var1, var3);
   }

   private vX a(int var1, Player var2, vO var3) {
      return switch (var3.Rm()) {
         case BLOCK -> this.dDb.b(var1, var2, var3.JI(), Material.OAK_PLANKS, Material.OAK_PLANKS);
         case WEB -> this.dDb.b(var1, var2, var3.JI(), Material.COBWEB, Material.COBWEB);
         case LAVA -> this.dDb.d(var1, var2, var3.JI(), Material.LAVA_BUCKET);
      };
   }

   private void f(vP var1) {
      var1.dHQ = false;
      var1.dHR = null;
      var1.dHS = 0L;
   }

   private long bh(nM var1) {
      long var2 = switch (var1.vz()) {
         case 0 -> 165L;
         case 1 -> 130L;
         case 2 -> 95L;
         default -> 70L;
      };

      long var4 = switch (var1.vz()) {
         case 0 -> 281L;
         case 1 -> 221L;
         case 2 -> 176L;
         default -> 136L;
      };
      if (var1.vA() >= 3) {
         var2 = Math.max(55L, var2 - 15L);
         var4 = Math.max(var2 + 1L, var4 - 20L);
      }

      return ThreadLocalRandom.current().nextLong(var2, var4);
   }

   private Set<vB> d(BoundingBox var1) {
      HashSet var2 = new HashSet();
      double var3 = 1.0E-7;
      int var5 = (int)Math.floor(var1.getMinX() + var3);
      int var6 = (int)Math.floor(var1.getMaxX() - var3);
      int var7 = (int)Math.floor(var1.getMinZ() + var3);
      int var8 = (int)Math.floor(var1.getMaxZ() - var3);

      for (int var9 = var5; var9 <= var6; var9++) {
         for (int var10 = var7; var10 <= var8; var10++) {
            var2.add(new vB(var9, var10));
         }
      }

      return var2;
   }

   private boolean g(Player var1, vP var2) {
      if (var1 != null && !var2.dHH.isEmpty()) {
         for (vB var4 : this.d(this.i(var1, var2))) {
            if (var2.dHH.contains(var4)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private List<vB> a(Set<vB> var1, int var2, int var3) {
      ArrayList var4 = new ArrayList(var1);
      var4.sort(
         (var2x, var3x) -> Integer.compare(Math.abs(var2x.Gp() - var2) + Math.abs(var2x.Gr() - var3), Math.abs(var3x.Gp() - var2) + Math.abs(var3x.Gr() - var3))
      );
      return var4;
   }

   private List<Block> a(World var1, Set<vB> var2, int var3, int var4, int var5) {
      ArrayList var6 = new ArrayList();

      for (vB var8 : var2) {
         vB var9 = new vB(var8.Gp() + var4, var8.Gr() + var5);
         if (!var2.contains(var9)) {
            var6.add(var1.getBlockAt(var9.Gp(), var3, var9.Gr()));
         }
      }

      double var11 = var2.stream().mapToInt(vB::Gp).average().orElse(0.0);
      double var12 = var2.stream().mapToInt(vB::Gr).average().orElse(0.0);
      var6.sort(
         (var5x, var6x) -> Double.compare(
            this.u(var5x.getX() - var11) + this.u(var5x.getZ() - var12), this.u(var6x.getX() - var11) + this.u(var6x.getZ() - var12)
         )
      );
      return var6;
   }

   private double u(double var1) {
      return var1 * var1;
   }

   private String ap(Block var1) {
      return var1.getX() + ":" + var1.getY() + ":" + var1.getZ();
   }

   private vB a(World var1, Set<vB> var2, int var3, int var4, int var5, Player var6) {
      vB var7 = null;
      double var8 = Double.MAX_VALUE;

      for (Block var11 : this.a(var1, var2, var3, var4, var5)) {
         if (this.ai(var11.getType()) && !var11.isLiquid() && !this.ag(var11.getType()) && var11.getRelative(0, -1, 0).getType().isSolid()) {
            double var12 = var6.getLocation().getX() - (var11.getX() + 0.5);
            double var14 = var6.getLocation().getZ() - (var11.getZ() + 0.5);
            double var16 = var12 * var12 + var14 * var14;
            if (var7 == null || var16 < var8) {
               var7 = new vB(var11.getX(), var11.getZ());
               var8 = var16;
            }
         }
      }

      return var7;
   }

   private int a(World var1, Set<vB> var2, int var3, vB var4) {
      int var5 = 0;
      HashSet var6 = new HashSet();
      int[][] var7 = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

      for (int[] var11 : var7) {
         for (Block var13 : this.a(var1, var2, var3, var11[0], var11[1])) {
            if ((var13.getX() != var4.Gp() || var13.getZ() != var4.Gr()) && var6.add(this.ap(var13)) && !var13.getType().isSolid()) {
               if (!this.ai(var13.getType())) {
                  return Integer.MAX_VALUE;
               }

               var5++;
            }
         }
      }

      for (vB var16 : var2) {
         Block var17 = var1.getBlockAt(var16.Gp(), var3 + 2, var16.Gr());
         if (!var17.getType().isSolid()) {
            if (!this.ai(var17.getType())) {
               return Integer.MAX_VALUE;
            }

            var5++;
         }
      }

      Block var15 = var1.getBlockAt(var4.Gp(), var3, var4.Gr());
      if (!var15.getType().isSolid()) {
         if (!this.ai(var15.getType())) {
            return Integer.MAX_VALUE;
         }

         var5++;
      }

      return var5;
   }

   private boolean h(Player var1, vP var2) {
      if (var2.dHJ && this.f(var2, var1) != null && !var2.dHH.isEmpty()) {
         for (vB var4 : var2.dHH) {
            if (var1.getWorld().getBlockAt(var4.Gp(), var2.dHM + 1, var4.Gr()).getType() != Material.COBWEB) {
               return false;
            }
         }

         int[][] var10 = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

         for (int[] var7 : var10) {
            for (Block var9 : this.a(var1.getWorld(), var2.dHH, var2.dHM, var7[0], var7[1])) {
               if (!var9.getType().isSolid()) {
                  return false;
               }
            }
         }

         for (vB var13 : var2.dHH) {
            if (!var1.getWorld().getBlockAt(var13.Gp(), var2.dHM + 2, var13.Gr()).getType().isSolid()) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private int[] s(Vector var1) {
      return Math.abs(var1.getX()) >= Math.abs(var1.getZ()) ? new int[]{var1.getX() >= 0.0 ? 1 : -1, 0} : new int[]{0, var1.getZ() >= 0.0 ? 1 : -1};
   }

   private List<int[]> b(int[] var1, int[] var2) {
      ArrayList var3 = new ArrayList();
      this.a(var3, var1[0], var1[1]);
      this.a(var3, -var1[1], var1[0]);
      this.a(var3, var1[1], -var1[0]);
      this.a(var3, -var1[0], -var1[1]);
      this.a(var3, var2[0], var2[1]);
      return var3;
   }

   private void a(List<int[]> var1, int var2, int var3) {
      for (int[] var5 : var1) {
         if (var5[0] == var2 && var5[1] == var3) {
            return;
         }
      }

      var1.add(new int[]{var2, var3});
   }

   private void a(vP var1, Block var2, long var3) {
      boolean var5 = var1.dIg == null || !var1.dIg.equals(var2) || var3 - var1.dIh > 900L;
      var1.dIg = var2;
      var1.dIh = var3;
      var1.dIi = 0L;
      var1.dIj = false;
      if (var5) {
         var1.dDz = this.be(var1.dDz * 0.86 + 0.24);
      }
   }

   private void b(vP var1, Player var2, Player var3, nM var4, long var5) {
      boolean var7 = var1.dHJ || var1.dHg != null && var5 - var1.dHh <= 4200L;
      if (!var7) {
         if (var1.dIg != null && var5 - var1.dIh > 2400L) {
            this.g(var1);
         }
      } else {
         Block var8 = this.c(var1, var3);
         if (var8 != null) {
            boolean var10 = var1.dEk != null && var1.dEk.Rg() || this.ai(var2.getEyeLocation(), var8.getLocation().add(0.5, 0.5, 0.5));
            if (var10) {
               this.a(var1, var8, var5);
            }
         } else {
            boolean var9 = var1.dIg != null && (var1.dEk != null && var1.dEk.Rg() || this.ai(var2.getEyeLocation(), var1.dIg.getLocation().add(0.5, 0.5, 0.5)));
            if (var1.dIg != null && var5 - var1.dIh <= 2400L && var1.dIi == 0L && var9) {
               var1.dIi = var5 + this.c(var4.vz(), true);
            }
         }
      }
   }

   private void r(ud var1, Player var2, Player var3, nM var4, vP var5, long var6) {
      if (var5.dIg != null && var5.dIi != 0L && var6 >= var5.dIi && !var5.dIj && var6 >= var5.cAC) {
         if (var5.dIg.getType() == Material.WATER && this.at(var5.dIg)) {
            var5.dIi = 0L;
         } else if (var6 - var5.dIh <= 2400L && var4.vF()) {
            if (!this.a(var1.mY(), var5)) {
               if (!this.w(var2, Material.LAVA_BUCKET) && this.k(var2, Material.LAVA_BUCKET)) {
                  this.a(var2, Material.LAVA_BUCKET, 6);
               }

               if (this.w(var2, Material.LAVA_BUCKET)) {
                  Block var8 = this.a(var2, var5, var3, Material.LAVA);
                  if (var8 != null && this.c(var2, var8, 1.35)) {
                     if (var5.dHI) {
                        boolean var9 = var5.dHG.stream().anyMatch(var0 -> var0.Rm() == vN.LAVA);
                        if (!var9) {
                           var5.dHG.addFirst(new vO(vN.LAVA, var8));
                           var5.dHP = Math.min(var5.dHP, var6 + 55L);
                           var5.dHO = Math.max(var5.dHO, var6 + 900L);
                        }

                        var5.dIj = true;
                     } else if (var5.dGQ == vR.NONE) {
                        var5.dGQ = vR.RE_LAVA;
                        var5.dGR = var8;
                        var5.dGS = var6;
                        var5.dGT = var6 + 620L;
                        var5.dGV = var6;
                        var5.dIj = true;
                     }
                  }
               }
            }
         } else {
            this.g(var5);
         }
      }
   }

   private boolean a(int var1, vP var2) {
      return var2.dHo != null && var2.dHp != null && var2.dHo.getType() == var2.dHp && this.dDb.a(var1, var2.dHo);
   }

   private void g(vP var1) {
      var1.dIg = null;
      var1.dIh = 0L;
      var1.dIi = 0L;
      var1.dIj = false;
   }

   private boolean s(ud var1, Player var2, Player var3, nM var4, vP var5, long var6) {
      Block var8 = this.g(var5, var3);
      boolean var9 = var8 != null && var8.getY() <= Math.floor(this.a(var5, var3, 0).getY());
      if (var5.dGQ == vR.NONE && !var5.dHI && var6 >= var5.cAC && (var9 || var5.dHg != null && var6 - var5.dHh <= 4200L)) {
         Block var10 = this.c(var5, var3);
         if (var10 == null) {
            return false;
         } else {
            boolean var11 = var5.dEk != null && var5.dEk.Rg() || this.ai(var2.getEyeLocation(), var10.getLocation().add(0.5, 0.5, 0.5));
            if (!var11) {
               return false;
            } else {
               this.a(var5, var10, var6);
               boolean var12 = this.a(var1.mY(), var5);
               if (var4.vS() && !var12 && !this.w(var2, Material.BUCKET) && this.k(var2, Material.BUCKET)) {
                  this.a(var2, Material.BUCKET, 7);
               }

               Block var13 = this.d(var5, var3);
               boolean var14 = var13 != null && var4.vH() && this.w(var2, Material.COBWEB) && !this.b(var5, vR.WEB_DRAIN, var13, var6);
               if (var4.vG() && var6 - var5.dHf >= 150L && this.x(var2, Material.BUCKET) > (var12 ? 1 : 0) && !this.b(var5, vR.DRAIN_WATER, var10, var6)) {
                  this.a(var5, vR.DRAIN_WATER, var10, var4, var6, true);
                  return true;
               } else if (var14) {
                  this.a(var5, vR.WEB_DRAIN, var13, var4, var6, true);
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

   private boolean t(ud var1, Player var2, Player var3, nM var4, vP var5, long var6) {
      Block var8 = this.c(var5, var3);
      if (var8 == null) {
         return false;
      } else {
         boolean var9 = var5.dEk != null && var5.dEk.Rg() || this.ai(var2.getEyeLocation(), var8.getLocation().add(0.5, 0.5, 0.5));
         if (!var9) {
            return false;
         } else {
            Block var10 = this.g(var5, var3);
            boolean var11 = var10 != null && var10.getY() <= Math.floor(this.a(var5, var3, 0).getY());
            boolean var12 = var11 || var5.dHg != null && var6 - var5.dHh <= 4200L;
            if (!var12) {
               return false;
            } else {
               if (var5.dHI) {
                  this.a(var5, var6, false);
                  var5.dHT = 0L;
               }

               if (var5.dHV > 0L) {
                  this.i(var5);
                  var5.dHT = 0L;
                  var5.dHZ = vy.WEB_LAVA;
                  var5.dIb = var6 + 1200L;
               }

               boolean var13 = var5.dGQ == vR.DRAIN_WATER || var5.dGQ == vR.WEB_DRAIN;
               if (var5.dGQ != vR.NONE && !var13) {
                  this.b(var5, var6, true);
                  var5.cAC = Math.min(var5.cAC, var6);
               }

               if ((var5.dGQ == vR.DRAIN_WATER || var5.dGQ == vR.WEB_DRAIN) && this.z(var1, var2, var3, var4, var5, var6)) {
                  return true;
               } else if (var5.dGQ != vR.NONE) {
                  return true;
               } else {
                  var5.cAC = Math.min(var5.cAC, var6);
                  return this.s(var1, var2, var3, var4, var5, var6) && this.z(var1, var2, var3, var4, var5, var6);
               }
            }
         }
      }
   }

   private boolean u(ud var1, Player var2, Player var3, nM var4, vP var5, long var6) {
      boolean var8 = var6 - var5.dFV >= 25L && var6 - var5.dFV <= 340L;
      boolean var9 = var6 - var5.dFY >= 35L && var6 - var5.dFY <= 650L;
      boolean var10 = var6 - var5.dIE >= 25L && var6 - var5.dIE <= 600L;
      if (var5.dGQ != vR.NONE || var6 < var5.cAC && !var8 && !var9 && !var10 || var5.dEk == null || !var5.dEk.Rg()) {
         return false;
      } else if (var6 < var5.dHb) {
         return false;
      } else {
         double var11 = this.b(var5, var2, var3);
         if (!(var11 > 5.2) && this.i(var2, var3)) {
            var5.dHb = var6 + var5.dDY.a(85L, 164L, var5.dDZ.nextDouble());
            Block var13 = this.f(var5, var3);
            Block var14 = this.c(var5, var3);
            boolean var15 = var5.dHg != null && var6 - var5.dHh <= 4200L && var14 != null;
            boolean var16 = this.a(var5, var2.getLocation());
            boolean var17 = var16 && var5.dEk.Rf() && (!var5.dEk.Ga() || var11 <= 4.15);
            boolean var18 = this.c(var5, var2, var3, var6);
            long var19 = this.bk(var4);
            boolean var22 = var9 && !var5.dEk.GN();
            boolean var23 = var5.dIC || var5.dEk.GN();
            boolean var24 = var5.dEq.lengthSquared() >= 0.0025;
            boolean var25 = !var5.dEk.Ga() && var5.dEq.getY() < -0.025 && var11 <= 3.9 && (var8 || var17) && this.i(var5, var3);
            Block var26 = this.a(var5, var3, vU.COBWEB, 75L, false).getBlock();
            int var27 = 0;

            for (Block var29 : this.au(var26)) {
               if (var29.getType().isSolid()) {
                  var27++;
               }
            }

            boolean var49 = var27 > 0 && var11 <= 3.65 && (var8 || var5.dIC || this.c(var5, var26));
            boolean var50 = var17 || var8 || var22 || var10 || var5.dIC || var49 || var25 || var18;
            if (var5.dGp < this.bj(var4) && !var50) {
               return false;
            } else {
               boolean var30 = var13 == null
                  && var11 >= 1.9
                  && var11 <= 4.25
                  && (var17 || var8 || var22 || var23 || var49 || var25 || var18 || var4.vA() >= 2 && var24 && var11 <= 3.75 || var4.vA() >= 3 && var11 <= 3.35);

               double var31 = switch (var4.vA()) {
                  case 0 -> 0.34;
                  case 1 -> 0.54;
                  case 2 -> 0.76;
                  default -> 0.92;
               };
               double var33 = var4.vL() / 100.0;
               double var35 = var31 * (0.45 + this.g(var4, var50) * 0.55);
               if (var5.dGF == vL.CHASE_PUNISH) {
                  var35 = Math.min(0.97, var35 + 0.06 + var5.dDx * 0.1);
               } else if (var5.dGF == vL.DIRECT_PRESSURE) {
                  var35 = Math.min(0.95, var35 + 0.05);
               }

               if (var50 && var4.vz() >= 3) {
                  double var37 = switch (var4.vA()) {
                     case 0 -> 0.46;
                     case 1 -> 0.66;
                     case 2 -> 0.91;
                     default -> 0.97;
                  };
                  var35 = Math.max(var35, var37);
               }

               double var51 = var5.dDY.bc(var35 * var33);
               long var39 = !var8 && !var22 && !var25 ? var19 : Math.min(var19, 500L);
               if (var10
                  && !var15
                  && var14 == null
                  && var4.vF()
                  && this.w(var2, Material.LAVA_BUCKET)
                  && !this.a(var1.mY(), var5)
                  && var11 <= 4.5
                  && var6 - var5.dHd >= 500L) {
                  Block var41 = this.a(var2, var5, var3, Material.LAVA);
                  if (var41 != null && this.c(var2, var41, 1.45)) {
                     this.a(var5, vR.S_HOLD_LAVA, var41, var4, var6, true);
                     return true;
                  }
               }

               if (var30 && !var15 && var4.vH() && var6 - var5.dHc >= var39 && this.w(var2, Material.COBWEB)) {
                  if (var5.dDZ.nextDouble() < var51) {
                     Block var55 = this.a(var2, var5, var3, Material.COBWEB);
                     if (var55 != null) {
                        this.a(var5, vR.S_HOLD_WEB, var55, var4, var6, var17);
                        return true;
                     } else {
                        var5.cAC = Math.max(var5.cAC, var6 + ThreadLocalRandom.current().nextLong(250L, 451L));
                        return false;
                     }
                  } else {
                     var5.cAC = Math.max(var5.cAC, var6 + var5.dDY.a(450L, 800L, var5.dDZ.nextDouble()));
                     return false;
                  }
               } else if (var15) {
                  this.a(var5, var14, var6);
                  boolean var54 = var5.dHo != null && var5.dHp != null && var5.dHo.getType() == var5.dHp && this.dDb.a(var1.mY(), var5.dHo);
                  int var57 = var54 ? 1 : 0;
                  Block var58 = this.d(var5, var3);
                  if (var4.vG() && var6 - var5.dHf >= 150L && this.x(var2, Material.BUCKET) > var57 && !this.b(var5, vR.DRAIN_WATER, var14, var6)) {
                     this.a(var5, vR.DRAIN_WATER, var14, var4, var6, true);
                     return true;
                  } else if (var58 != null && var4.vH() && this.w(var2, Material.COBWEB) && !this.b(var5, vR.WEB_DRAIN, var58, var6)) {
                     this.a(var5, vR.WEB_DRAIN, var58, var4, var6, true);
                     return true;
                  } else {
                     var5.cAC = Math.max(var5.cAC, var6 + 100L);
                     return false;
                  }
               } else {
                  if (var5.dHg != null && var6 - var5.dHh > 4200L) {
                     var5.dHg = null;
                  }

                  if (var13 != null && var4.vF() && var6 - var5.dHd >= this.bl(var4) && this.w(var2, Material.LAVA_BUCKET)) {
                     Block var52 = this.as(this.g(var5, var3));
                     if (var52 != null && this.c(var2, var52, this.br(var4))) {
                        this.a(var5, vR.WEB_LAVA, var52, var4, var6, true);
                        return true;
                     }
                  }

                  boolean var53 = var17
                     || var8
                     || var22
                     || var49
                     || var25
                     || var18
                     || var4.vA() >= 2 && var24 && var11 <= 4.0
                     || var4.vA() >= 3 && var11 <= 3.55;
                  if (var53 && var4.vF() && var4.vM() > 0 && var6 - var5.dHd >= this.bm(var4) && this.w(var2, Material.LAVA_BUCKET) && !this.a(var1.mY(), var5)
                     )
                   {
                     double var42 = var4.vM() / 100.0;

                     double var44 = switch (var4.vA()) {
                        case 0 -> 0.42;
                        case 1 -> 0.62;
                        case 2 -> 0.82;
                        default -> 0.96;
                     } * var42 * (0.55 + this.g(var4, var50) * 0.45);
                     var44 = var5.dDY.bc(var44);
                     if (var5.dDZ.nextDouble() < var44) {
                        Block var46 = this.a(var2, var5, var3, Material.LAVA);
                        double var47 = var4.vA() >= 2 ? 1.25 : 1.5;
                        if (var46 != null && this.c(var2, var46, var47)) {
                           this.a(var5, vR.S_HOLD_LAVA, var46, var4, var6, true);
                           return true;
                        }
                     } else {
                        var5.cAC = Math.max(var5.cAC, var6 + var5.dDY.a(320L, 600L, var5.dDZ.nextDouble()));
                     }
                  }

                  if (var4.vH() && var6 - var5.dHc >= var19 && this.w(var2, Material.COBWEB) && var11 <= 3.15) {
                     Block var56 = this.e(var5, var3);
                     double var43 = var5.dDY.bc(this.g(var4, false) * (var4.vL() / 100.0));
                     if (var56 != null && var5.dDZ.nextDouble() < var43) {
                        this.a(var5, vR.HEAD_WEB, var56, var4, var6, false);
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

   private boolean a(ud var1, Player var2, Player var3, nM var4, vP var5, Block var6, long var7) {
      this.h(var5);
      if (var1 != null
         && var6 != null
         && var6.getType() == Material.COBWEB
         && var4.vH()
         && var4.vF()
         && var4.vM() > 0
         && var7 - var5.dHd >= this.bl(var4)
         && !this.a(var1.mY(), var5)) {
         if (!this.w(var2, Material.LAVA_BUCKET) && this.k(var2, Material.LAVA_BUCKET)) {
            this.a(var2, Material.LAVA_BUCKET, 6);
         }

         Block var9 = var6.getRelative(0, 1, 0);
         double var10 = var4.vM() / 100.0 * (0.45 + this.g(var4, true) * 0.55) * vl.dA(var4.vA());
         var10 = Math.min(1.0, var10);
         boolean var12 = this.c(var5, var2, var3, var7) || var7 < var5.dGd || var4.vA() >= 2 && var5.dEq.clone().setY(0.0).lengthSquared() >= 0.006;
         if (var12) {
            var10 = Math.min(1.0, var10 + 0.12);
         }

         var10 = var5.dDY.bc(var10);
         if (this.w(var2, Material.LAVA_BUCKET) && this.ai(var9.getType()) && this.dDb.av(var9) && !(var5.dDZ.nextDouble() >= var10)) {
            var5.dHi = vS.WAIT_CAPTURE;
            var5.dHj = var6;
            var5.dHk = var9;
            var5.dHl = var7 + ThreadLocalRandom.current().nextLong(500L, 701L) + var5.dEa.h0(var7);
            var5.dHm = 0L;
            var5.dHn = false;
            var5.dHZ = vy.NONE;
            var5.dIa = var6;
            var5.dIb = 0L;
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean b(ud var1, Player var2, Player var3, nM var4, vP var5, Block var6, long var7) {
      if (var1 != null
         && var6 != null
         && var6.getType() == Material.COBWEB
         && var4.vF()
         && var4.vM() > 0
         && var7 - var5.dHd >= this.bl(var4)
         && !this.a(var1.mY(), var5)
         && this.c(var5, var3) == null) {
         if (!this.w(var2, Material.LAVA_BUCKET) && this.k(var2, Material.LAVA_BUCKET)) {
            this.a(var2, Material.LAVA_BUCKET, 6);
         }

         Block var9 = var6.getRelative(0, 1, 0);
         double var10 = var4.vM() / 100.0 * (0.62 + this.g(var4, true) * 0.38) * vl.dA(var4.vA());
         var10 = var5.dDY.bc(Math.min(1.0, var10));
         if (this.w(var2, Material.LAVA_BUCKET) && this.ai(var9.getType()) && this.dDb.av(var9) && !(var5.dDZ.nextDouble() >= var10)) {
            var5.dHi = vS.AIM_LAVA;
            var5.dHj = var6;
            var5.dHk = var9;
            var5.dHm = var7 + this.bp(var4);
            var5.dHl = var7 + 1100L + var5.dEa.h0(var7);
            var5.dHn = false;
            var5.dHZ = vy.NONE;
            var5.dIa = var6;
            var5.dIb = 0L;
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private void h(vP var1) {
      if (var1 != null) {
         var1.dHi = vS.NONE;
         var1.dHj = null;
         var1.dHk = null;
         var1.dHl = 0L;
         var1.dHm = 0L;
         var1.dHn = false;
      }
   }

   private boolean a(vP var1, Player var2) {
      if (var1.dHi != vS.NONE && var1.dHi != vS.LAVA_PRESSURE && var1.dHj != null && var2 != null && var1.dHj.getType() == Material.COBWEB) {
         BoundingBox var3 = this.ar(var1.dHj);
         boolean var4 = this.b(this.i(var2, var1), var3) > 1.0E-6;
         boolean var5 = var1.dEy && this.b(var2.getBoundingBox(), var3) > 1.0E-6;
         Location var6 = var5 ? var2.getLocation() : this.a(var1, var2, 0);
         return (var4 || var5) && var1.dHj.getY() <= Math.floor(var6.getY());
      } else {
         return false;
      }
   }

   private boolean a(vP var1, Player var2, Block var3) {
      return var1 != null
         && var2 != null
         && var3 != null
         && var1.dEy
         && var3.getType() == Material.COBWEB
         && this.b(var2.getBoundingBox(), this.ar(var3)) > 1.0E-6;
   }

   private boolean b(vP var1, Player var2, Block var3) {
      if (var1 != null && var2 != null && var3 != null && var1.dEk != null) {
         if (var1.dEd - var1.dHc < 180L + var1.dEa.h0(var1.dEd)) {
            return false;
         } else {
            BoundingBox var4 = this.i(var2, var1);
            BoundingBox var5 = this.ar(var3);
            if (this.b(var4, var5) > 1.0E-6) {
               return false;
            } else {
               Vector var6 = var1.dEq.clone();
               if (var1.dEt) {
                  var6.multiply(0.55).add(var1.dEr.clone().multiply(0.45));
               }

               Vector var7 = var6.clone().setY(0.0);
               if (var7.lengthSquared() < 0.0064) {
                  return false;
               } else {
                  double var8 = (var4.getMinX() + var4.getMaxX()) * 0.5;
                  double var10 = (var4.getMinZ() + var4.getMaxZ()) * 0.5;
                  Vector var12 = new Vector(var8 - (var3.getX() + 0.5), 0.0, var10 - (var3.getZ() + 0.5));
                  if (!(var12.lengthSquared() < 0.64) && !(var12.dot(var7) <= 0.015)) {
                     Vector var13 = var1.dEs.clone().setY(0.0);

                     for (int var14 = 1; var14 <= 3; var14++) {
                        BoundingBox var15 = this.a(var2.getWorld(), var4, var6, var13, var14);
                        if (this.b(var15, var5) > 1.0E-6) {
                           return false;
                        }
                     }

                     return true;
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

   private boolean v(ud var1, Player var2, Player var3, nM var4, vP var5, long var6) {
      if ((var5.dHi == vS.WAIT_CAPTURE || var5.dHi == vS.AIM_LAVA) && var6 > var5.dHl) {
         this.h(var5);
      }

      Block var8 = this.f(var5, var3);
      if (var8 == null && var5.dHi == vS.WAIT_CAPTURE && this.a(var5, var3, var5.dHj)) {
         var8 = var5.dHj;
      }

      if (var8 == null) {
         if (var5.dHi == vS.WAIT_CAPTURE) {
            boolean var31 = var6 > var5.dHl
               || var5.dHj == null
               || var5.dHj.getType() != Material.COBWEB
               || !this.dDb.a(var1.mY(), var5.dHj)
               || this.b(var5, var3, var5.dHj);
            if (!var31) {
               this.b(var1, var2, var3, var4, var5, var6, false);
               return true;
            }

            this.h(var5);
         } else if (var5.dHi == vS.AIM_LAVA) {
            this.h(var5);
         }

         if (var5.dHV > 0L) {
            this.i(var5);
         }

         var5.dHZ = vy.NONE;
         var5.dIa = null;
         var5.dIb = 0L;
         this.k(var5);
         return false;
      } else {
         double var9 = this.b(var5, var2, var3);
         boolean var11 = this.f(var2, var3, var5);
         boolean var12 = !var11 && var5.dEk != null && var5.dEk.Rg() && this.a(var2, var3, var5, 0) != null;
         Block var13 = this.g(var5, var3);
         boolean var14 = var13 != null && var13.getY() <= Math.floor(this.a(var5, var3, 0).getY());
         boolean var15 = this.c(var5.dIa, var13 != null ? var13 : var8);
         if (var14 && !var15 && var5.dHi == vS.NONE) {
            this.b(var1, var2, var3, var4, var5, var13, var6);
         }

         boolean var16 = this.a(var5, var3);
         if (var16) {
            var13 = var5.dHj;
            var14 = true;
         }

         if (var16 && var5.dHi == vS.WAIT_CAPTURE) {
            var5.dHi = vS.AIM_LAVA;
            var5.dHk = var13.getRelative(0, 1, 0);
            var5.dHm = var6 + this.bp(var4);
            var5.dHl = var6 + 850L;
         }

         Block var17 = var13 != null ? var13 : var8;
         if (this.dDb.a(var1.mY(), var17)) {
            var5.dHg = var17;
            var5.dHh = var6;
         }

         boolean var18 = this.c(var5, var2, var3, var6) || var6 < var5.dGd || this.g(var5, var6);
         boolean var19 = this.a(var1.mY(), var5) && var5.dHr == vA.TRAP && this.d(var5.dHo, var13);
         boolean var20 = this.a(var1.mY(), var5);
         Block var21 = this.c(var5, var3);
         int var22 = var20 ? 1 : 0;
         boolean var23 = var21 == null
            || var4.vG() && this.x(var2, Material.BUCKET) > var22
            || var4.vH() && this.w(var2, Material.COBWEB) && this.d(var5, var3) != null;
         if (var14 && var4.vF() && !var20 && !this.w(var2, Material.LAVA_BUCKET) && this.k(var2, Material.LAVA_BUCKET)) {
            this.a(var2, Material.LAVA_BUCKET, 6);
         }

         long var24 = Math.max(0L, this.bl(var4) - (var6 - var5.dHd));
         boolean var26 = var14 && var4.vF() && var23 && (var19 || !var20 && this.w(var2, Material.LAVA_BUCKET) && (var16 || var24 <= 750L));
         if (var16) {
            var5.dIa = var17;
            var5.dHZ = vy.WEB_LAVA;
            var5.dIb = Math.max(var5.dIb, var5.dHl);
            this.k(var5);
         } else if (!var15) {
            var5.dIa = var17;
            var5.dHZ = this.a(var4, var14, var12, var26);
            var5.dIb = var6 + this.a(var5.dHZ);
            this.k(var5);
         } else {
            var5.dIa = var17;
         }

         boolean var27 = var5.dHZ == vy.WEB_LAVA && var26;
         if (!var5.dHI && var5.dHV <= 0L && var12 && var9 <= 3.23 && var18 && !var27) {
            this.a(var5, var6, false);
            if (var5.dGQ != vR.NONE) {
               this.b(var5, var6, false);
            }

            this.ca(var2);
            this.b(var1, var2, var3, var4, var5, var6, true);
            return true;
         } else {
            var5.dGt = 0L;
            this.at(var2, var4);
            if (this.t(var1, var2, var3, var4, var5, var6)) {
               return true;
            } else {
               if (var5.dGQ != vR.NONE) {
                  boolean var28 = var5.dGQ == vR.WEB_LAVA
                     || var5.dGQ == vR.DRAIN_WATER
                     || var5.dGQ == vR.WEB_DRAIN
                     || var5.dGQ == vR.RE_LAVA
                     || var5.dGQ == vR.FRONT_WEB
                     || var5.dGQ == vR.LAVA_BLOCK;
                  if (!var28) {
                     this.b(var5, var6, false);
                  } else if (this.z(var1, var2, var3, var4, var5, var6)) {
                     return true;
                  }
               }

               if (var5.dHI) {
                  var5.dHZ = vy.FULLBOX;
                  this.k(var5);
                  if (this.x(var1, var2, var3, var4, var5, var6)) {
                     return this.p(var1, var2, var3, var4, var5, var6);
                  }

                  if (this.p(var1, var2, var3, var4, var5, var6)) {
                     return true;
                  }
               }

               if (this.w(var1, var2, var3, var4, var5, var6)) {
                  return true;
               } else {
                  if (var5.dHZ == vy.FULLBOX) {
                     this.k(var5);
                     if (this.d(var2, var3, var4, var5, var6)) {
                        return this.p(var1, var2, var3, var4, var5, var6);
                     }

                     if (var6 < var5.dIb) {
                        this.a(var5, vE.PRESSURE, var6, 260L);
                        this.a(var1, var2, var3, var4, var5, var9 < 1.45 ? vH.RETREAT : (var9 > 3.35 ? vH.APPROACH : vH.FLANK), var6, 0.82);
                        return true;
                     }

                     var5.dHZ = this.f(var4, var12);
                     var5.dIb = var6 + this.a(var5.dHZ);
                  }

                  if (var5.dHZ == vy.WEB_LAVA) {
                     this.k(var5);
                     if (!var26) {
                        var5.dHZ = var12 ? vy.PUNISH : vy.BREAK_ACCESS;
                        var5.dIb = var6 + this.a(var5.dHZ);
                     } else {
                        if (this.y(var1, var2, var3, var4, var5, var6) && this.z(var1, var2, var3, var4, var5, var6)) {
                           return true;
                        }

                        if (var19) {
                           this.a(var5, vE.PRESSURE, var6, 260L);
                           if (var12) {
                              if (!var5.dHn && this.h(var2, var5, var6) && var9 <= 3.17) {
                                 var5.dHn = true;
                              }

                              this.b(var1, var2, var3, var4, var5, var6, false);
                           } else if (!this.aa(var1, var2, var3, var4, var5, var6)) {
                              this.a(var1, var2, var3, var4, var5, vH.FLANK, var6, 0.72);
                           }

                           return true;
                        }

                        if (var5.dHi == vS.AIM_LAVA && var6 < var5.dHl) {
                           if (!var12) {
                              Block var32 = var5.dHj == null ? null : var5.dHj.getRelative(0, 1, 0);
                              if (var32 != null && this.ai(var32.getType())) {
                                 Location var34 = this.b(var2, var3, var5, 0);
                                 if (var34 != null) {
                                    var5.dDW.a(var2, var34, var4.vz(), var6, vo.MELEE);
                                 }

                                 this.a(var5, vE.PRESSURE, var6, 220L);
                                 this.a(var1, var2, var3, var4, var5, var9 < 1.65 ? vH.RETREAT : vH.FLANK, var6, 0.78);
                                 return true;
                              }

                              this.h(var5);
                              var5.dHZ = vy.BREAK_ACCESS;
                              var5.dIb = var6 + this.a(var5.dHZ);
                              if (this.aa(var1, var2, var3, var4, var5, var6)) {
                                 return true;
                              }
                           }

                           this.a(var5, vE.PRESSURE, var6, 240L);
                           Location var33 = this.a(var2, var3, var5, 0);
                           double var29 = var33 == null ? 180.0 : var5.dDW.a(var2, var33, var4.vz(), var6, vo.MELEE);
                           this.a(var1, var2, var3, var4, var5, var9 < 1.45 ? vH.RETREAT : vH.FLANK, var6, 0.78);
                           if (var12 && var9 <= 3.05 && this.h(var2, var5, var6) && var29 <= this.d(var4, var9) + 1.0) {
                              this.ca(var2);
                              this.a(var2, var3, var4, var5, var6, false, false);
                           }

                           return true;
                        }

                        if (var6 < var5.dIb) {
                           if (var12) {
                              this.b(var1, var2, var3, var4, var5, var6, false);
                           } else if (!this.aa(var1, var2, var3, var4, var5, var6)) {
                              this.a(var5, vE.PRESSURE, var6, 240L);
                              this.a(var1, var2, var3, var4, var5, var9 > 3.45 ? vH.APPROACH : vH.FLANK, var6, 0.76);
                           }

                           return true;
                        }

                        this.h(var5);
                        var5.dHZ = var12 ? vy.PUNISH : vy.BREAK_ACCESS;
                     }
                  }

                  if (var5.dHZ == vy.PUNISH && var12) {
                     this.b(var1, var2, var3, var4, var5, var6, false);
                     return true;
                  } else if (var5.dHZ != vy.BREAK_ACCESS && var12) {
                     var5.dHZ = vy.PUNISH;
                     this.b(var1, var2, var3, var4, var5, var6, false);
                     return true;
                  } else {
                     var5.dHZ = vy.BREAK_ACCESS;
                     if (this.aa(var1, var2, var3, var4, var5, var6)) {
                        return true;
                     } else {
                        this.a(var5, vE.PRESSURE, var6, 220L);
                        this.a(var1, var2, var3, var4, var5, var9 > 3.7 ? vH.APPROACH : vH.FLANK, var6, 0.88);
                        return true;
                     }
                  }
               }
            }
         }
      }
   }

   private boolean c(Block var1, Block var2) {
      return var1 != null && var2 != null && var1.getWorld().equals(var2.getWorld())
         ? Math.abs(var1.getX() - var2.getX()) <= 1 && Math.abs(var1.getY() - var2.getY()) <= 1 && Math.abs(var1.getZ() - var2.getZ()) <= 1
         : false;
   }

   private vy a(nM var1, boolean var2, boolean var3, boolean var4) {
      if (var2 && var4 && this.dH(var1.vM())) {
         return vy.WEB_LAVA;
      } else {
         return var3 ? vy.PUNISH : vy.BREAK_ACCESS;
      }
   }

   private vy f(nM var1, boolean var2) {
      if (var1.vF() && this.dH(var1.vM())) {
         return vy.WEB_LAVA;
      } else {
         return var2 ? vy.PUNISH : vy.BREAK_ACCESS;
      }
   }

   private long a(vy var1) {
      return switch (var1) {
         case NONE -> 0L;
         case FULLBOX -> 1400L;
         case WEB_LAVA -> 2100L;
         case PUNISH -> 650L;
         case BREAK_ACCESS -> 900L;
      };
   }

   private boolean dH(int var1) {
      return vl.an(var1, ThreadLocalRandom.current().nextInt(100));
   }

   private boolean c(vP var1, int var2) {
      if (var2 <= 0) {
         return false;
      } else if (var2 >= 100) {
         return true;
      } else {
         double var3 = var2 / 100.0;
         return var1.dDZ.nextDouble() < var1.dDY.y(var3);
      }
   }

   private boolean w(ud var1, Player var2, Player var3, nM var4, vP var5, long var6) {
      if (var5.dHV <= 0L) {
         return false;
      } else {
         boolean var8 = this.h(var3, var5);
         if (var8 && var6 <= var5.dHV + 1500L) {
            this.k(var5);
            this.a(var5, vE.PRESSURE, var6, 300L);
            this.at(var2, var4);
            Location var9 = this.a(var2, var3, var5, 0);
            if (var9 != null && this.h(var2, var5, var6) && this.b(var5, var2, var3) <= 3.05) {
               this.ca(var2);
               double var12 = var5.dDW.a(var2, var9, var4.vz(), var6, vo.MELEE);
               this.c(var1, var2, var4, var5, var6);
               if (var12 <= this.d(var4, this.b(var5, var2, var3)) + 1.0) {
                  this.a(var2, var3, var4, var5, var6, false, false);
               }

               return true;
            } else {
               Location var10 = this.b(var2, var3, var5, 0);
               if (var10 != null) {
                  var5.dDW.a(var2, var10, var4.vz(), var6, vo.MELEE);
               }

               this.c(var1, var2, var4, var5, var6);
               return true;
            }
         } else {
            this.i(var5);
            var5.dHZ = this.f(var2, var3, var5) ? vy.BREAK_ACCESS : vy.PUNISH;
            var5.dIb = var6 + 800L;
            return false;
         }
      }
   }

   private void i(vP var1) {
      var1.dHV = 0L;
      var1.dHH.clear();
      var1.dHJ = false;
      var1.dHX = false;
      var1.dHK = null;
      var1.dHL = null;
      var1.dHM = 0;
   }

   private boolean x(ud var1, Player var2, Player var3, nM var4, vP var5, long var6) {
      if (var5.dHI) {
         var5.dHX = this.a(var3.getWorld(), var5);
      }

      if (var5.dHI
         && var5.dHX
         && var5.dHY
         && var4.vF()
         && this.w(var2, Material.LAVA_BUCKET)
         && !this.a(var1.mY(), var5)
         && this.c(var5, var3) == null
         && var6 - var5.dHd >= this.bl(var4)) {
         Block var8 = this.g(var5, var3);
         if (var8 != null && !(var8.getY() > Math.floor(this.a(var5, var3, 0).getY()))) {
            Block var9 = var8 == null ? null : this.a(var2, var8, var5, var6, this.br(var4));
            if (var9 == null) {
               return false;
            } else {
               vO var10 = var5.dHG.peekFirst();
               if (var10 != null && var10.Rm() == vN.LAVA && var10.JI().equals(var9)) {
                  return true;
               } else {
                  var5.dHG.removeIf(var0 -> var0.Rm() == vN.LAVA);
                  var5.dHG.addFirst(new vO(vN.LAVA, var9));
                  var5.dHP = Math.min(var5.dHP, var6 + this.bp(var4));
                  var5.dHO = Math.max(var5.dHO, var6 + 900L);
                  return true;
               }
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean y(ud var1, Player var2, Player var3, nM var4, vP var5, long var6) {
      Block var8 = this.g(var5, var3);
      if (this.a(var5, var3)) {
         var8 = var5.dHj;
      }

      boolean var9 = var8 != null && var8.getY() <= Math.floor(this.a(var5, var3, 0).getY());
      boolean var10 = var9 && this.a(var5, var3) && var5.dHi == vS.AIM_LAVA;
      if (var9 && var5.dGQ == vR.NONE && !var5.dHI && (var10 || var6 >= var5.cAC)) {
         if (!this.w(var2, Material.LAVA_BUCKET) && this.k(var2, Material.LAVA_BUCKET)) {
            this.a(var2, Material.LAVA_BUCKET, 6);
         }

         if (var4.vF()
            && this.w(var2, Material.LAVA_BUCKET)
            && !this.a(var1.mY(), var5)
            && (var10 || var6 - var5.dHd >= this.bl(var4))
            && this.c(var5, var3) == null) {
            double var11 = this.br(var4);
            Block var13 = this.a(var2, var8, var5, var6, var11);
            if (var13 == null) {
               var5.dGj = Math.max(var5.dGj, var6 + 500L);
               return false;
            } else {
               this.a(var5, vR.WEB_LAVA, var13, var4, var6, true);
               var5.dGS = var10 ? Math.max(var6, var5.dHm) : var6 + this.bp(var4);
               var5.dGT = var10 ? Math.max(var5.dGS + 260L, var5.dHl) : var5.dGS + 350L;
               if (var10) {
                  var5.dHk = var13;
               }

               return true;
            }
         } else {
            var5.dGj = Math.max(var5.dGj, var6 + 500L);
            return false;
         }
      } else {
         return false;
      }
   }

   private void a(vP var1, vR var2, Block var3, nM var4, long var5, boolean var7) {
      this.j(var1);
      var1.dGQ = var2;
      var1.dGR = var3;
      var1.dGS = var5 + this.c(var4.vz(), var7);
      var1.dGT = var1.dGS + 620L;
      boolean var8 = var2 == vR.S_HOLD_WEB || var2 == vR.S_HOLD_LAVA || var2 == vR.RE_LAVA;
      var1.dGU = var5 + (var8 ? 70L : 220L);
      var1.dGV = var5;
   }

   private boolean z(ud var1, Player var2, Player var3, nM var4, vP var5, long var6) {
      if (var5.dGQ == vR.NONE || var5.dGR == null) {
         return false;
      } else if (var6 <= var5.dGT && this.ap(var2, var3)) {
         vR var8 = var5.dGQ;
         Block var9 = var5.dGR;
         if (var5.dGW && (var5.dGX != var8 || var5.dGY == null || !var5.dGY.equals(var9))) {
            this.j(var5);
         }

         if (var8 == vR.WATER_DUNK && this.a(var1.mY(), var5)) {
            this.b(var5, var6, false);
            this.ca(var2);
            return false;
         } else {
            if (var8 == vR.RE_LAVA) {
               Block var10 = this.c(var5, var3);
               if (var10 != null) {
                  this.a(var5, var10, var6);
                  this.b(var5, var6, false);
                  this.ca(var2);
                  return false;
               }
            }

            if (var8 == vR.WEB_LAVA) {
               Block var17 = this.c(var5, var3);
               if (var17 != null) {
                  this.a(var5, var17, var6);
                  this.b(var5, var6, false);
                  this.ca(var2);
                  return false;
               }

               Block var11 = var5.dHi == vS.AIM_LAVA && var5.dHj != null && var5.dHj.getType() == Material.COBWEB ? var5.dHj : this.g(var5, var3);
               if (var11 == null) {
                  if (!var5.dGW && var6 - var5.dHh <= 350L) {
                     this.a(var1, var2, var3, var4, var5, vH.STRAFE, var6, 0.38);
                     return true;
                  }

                  this.b(var5, var6, false);
                  var5.dGj = Math.max(var5.dGj, var6 + 550L);
                  this.ca(var2);
                  return false;
               }

               double var12 = this.br(var4);
               boolean var14 = var9.equals(var11.getRelative(0, 1, 0)) && this.ai(var9.getType());
               if (var14) {
                  if (!this.c(var2, var9, var12)) {
                     if (var5.dGW) {
                        this.a(var5, var8, var9, var6);
                        this.b(var5, var6, false);
                        this.ca(var2);
                        return false;
                     }

                     Location var15 = this.b(var2, var3, var5, 0);
                     if (var15 != null) {
                        var5.dDW.a(var2, var15, var4.vz(), var6, vo.MELEE);
                     }

                     this.a(var1, var2, var3, var4, var5, vH.RETREAT, var6, 0.72);
                     return true;
                  }
               } else {
                  Block var31 = this.a(var2, var11, var5, var6, var12);
                  if (var31 == null) {
                     this.a(var5, var8, var9, var6);
                     this.b(var5, var6, false);
                     var5.dGj = Math.max(var5.dGj, var6 + 550L);
                     this.ca(var2);
                     return false;
                  }

                  var9 = var31;
                  var5.dGR = var31;
                  var5.dGU = var6 + 180L;
               }
            }

            if (var8 == vR.FRONT_WEB && !var5.dGW) {
               Block var18 = this.a(var2, var5, var3);
               if (var18 == null) {
                  this.b(var5, var6, false);
                  this.ca(var2);
                  return false;
               }

               var9 = var18;
               var5.dGR = var18;
            }

            if (!var5.dGW && (var8 == vR.S_HOLD_WEB || var8 == vR.S_HOLD_LAVA || var8 == vR.RE_LAVA)) {
               Material var19 = var8 == vR.S_HOLD_WEB ? Material.COBWEB : Material.LAVA;
               double var21 = var8 == vR.S_HOLD_LAVA ? (var4.vA() >= 2 ? 1.25 : 1.5) : 1.35;
               if (var6 >= var5.dGU) {
                  boolean var13 = this.ai(var9.getType()) && (var19 != Material.LAVA || this.c(var2, var9, var21));
                  Block var27 = this.a(var2, var5, var3, var19);
                  boolean var32 = var27 != null && (var19 != Material.LAVA || this.c(var2, var27, var21));
                  if (var32) {
                     if (!var27.equals(var9)) {
                        var9 = var27;
                        var5.dGR = var27;
                     }

                     var5.dGU = var6 + 70L;
                  } else if (var13) {
                     var5.dGU = var6 + 70L;
                  }
               }

               boolean var25 = !this.ai(var9.getType()) || var19 == Material.LAVA && !this.c(var2, var9, var21);
               if (var25 && var6 >= var5.dGU) {
                  Block var28 = this.a(var2, var5, var3, var19);
                  if (var28 == null || var19 == Material.LAVA && !this.c(var2, var28, var21)) {
                     this.b(var5, var6, false);
                     this.ca(var2);
                     return false;
                  }

                  var9 = var28;
                  var5.dGR = var28;
                  var5.dGU = var6 + 160L;
               }
            }

            if ((var8 == vR.S_HOLD_LAVA || var8 == vR.WEB_LAVA || var8 == vR.RE_LAVA) && this.a(var1.mY(), var5)) {
               this.b(var5, var6, true);
               this.ca(var2);
               return false;
            } else if (this.a(var8) && !this.dDb.av(var9)) {
               this.a(var5, var8, var9, var6);
               this.b(var5, var6, false);
               var5.dGj = Math.max(var5.dGj, var6 + 350L);
               this.ca(var2);
               return false;
            } else if (var5.dGW && this.a(var2, var3, var5, var8, var9)) {
               this.a(var5, var8, var9, var6);
               this.b(var5, var6, false);
               this.ca(var2);
               return false;
            } else {
               this.a(var1, var2, var3, var4, var5, var8, var6);
               if (var6 < var5.dGS) {
                  return true;
               } else if (!this.a(var2, var8)) {
                  this.a(var5, var8, var9, var6);
                  this.b(var5, var6, false);
                  this.ca(var2);
                  return false;
               } else {
                  vX var20 = this.a(var1.mY(), var2, var8, var9);
                  if (var20 == null) {
                     this.a(var5, var8, var9, var6);
                     this.b(var5, var6, false);
                     this.ca(var2);
                     return false;
                  } else {
                     if (!var5.dGW) {
                        var5.dGW = true;
                        var5.dGX = var8;
                        var5.dGY = var9;
                        var5.dGZ = Math.min(var5.dGT, vr.ai(var6, this.bi(var4)));
                        var5.dHa = var5.dEk == null ? 0L : var5.dEk.Rc();
                     }

                     Location var22 = var20.Ge();
                     boolean var23 = this.dDb.a(var2, var20);
                     vs var26 = vr.a(true, false, true, true, var23, var6, var5.dGZ);
                     if (var26 == vs.AIM) {
                        double var29 = var5.dDW.a(var2, var22, var4.vz(), var6, vo.UTILITY);
                        if (var29 <= this.bq(var4) + 1.5) {
                           var5.dDW.d(var2, var22, this.bq(var4) + 1.5);
                        }

                        var23 = this.dDb.a(var2, var20);
                        var26 = vr.a(true, false, true, true, var23, var6, var5.dGZ);
                     }

                     if (var26 == vs.AIM) {
                        return true;
                     } else if (var26 != vs.EXECUTE) {
                        this.a(var5, var8, var9, var6);
                        this.b(var5, var6, false);
                        this.ca(var2);
                        return false;
                     } else {
                        this.at(var2, var4);

                        boolean var30 = switch (var8) {
                           case NONE -> false;
                           case S_HOLD_WEB, FRONT_WEB, WEB_DRAIN, HEAD_WEB -> this.dDb.a(var1.mY(), var2, var9, Material.COBWEB, Material.COBWEB, 440L);
                           case S_HOLD_LAVA, WEB_LAVA, RE_LAVA -> this.dDb.a(var1.mY(), var2, var9, Material.LAVA_BUCKET, 220L);
                           case DRAIN_WATER -> this.dDb.a(var1.mY(), var2, var9, Material.WATER, Material.WATER_BUCKET);
                           case LAVA_BLOCK, HEAD_WEB_BLOCK -> this.dDb.a(var1.mY(), var2, var9, Material.OAK_PLANKS, Material.OAK_PLANKS, 360L);
                           case WATER_DUNK -> this.dDb.a(var1.mY(), var2, var9, Material.WATER_BUCKET, 180L);
                        };
                        if (!var30) {
                           this.a(var5, var8, var9, var6);
                           this.b(var5, var6, false);
                           if (var8 == vR.WEB_LAVA || var8 == vR.S_HOLD_LAVA) {
                              var5.dGj = Math.max(var5.dGj, var6 + 550L);
                           }

                           this.ca(var2);
                           return false;
                        } else {
                           var2.swingMainHand();
                           var5.dGq = 0;
                           var5.dGp = 0;
                           var5.cAC = var6 + this.bn(var4);
                           if (var8 == vR.DRAIN_WATER) {
                              var5.dHf = var6;
                              this.b(var9.getLocation(), Sound.ITEM_BUCKET_FILL, 0.76F, 1.0F);
                              if (!this.a(var1.mY(), var5) && var4.vF() && this.w(var2, Material.LAVA_BUCKET)) {
                                 Block var35 = this.a(var2, var5, var3, Material.LAVA);
                                 if (var35 != null) {
                                    var5.dGQ = vR.RE_LAVA;
                                    var5.dGR = var35;
                                    var5.dGS = var6 + ThreadLocalRandom.current().nextLong(75L, 166L);
                                    var5.dGT = var5.dGS + 480L;
                                    var5.dGV = var6;
                                    var5.dIj = true;
                                    return true;
                                 }
                              }

                              if (var5.dIg != null) {
                                 var5.dIi = var6 + this.c(var4.vz(), true);
                              }

                              this.b(var5, var6, true);
                              var5.dHx = var6 + ThreadLocalRandom.current().nextLong(55L, 116L);
                              return true;
                           } else {
                              if (var8 == vR.S_HOLD_WEB || var8 == vR.FRONT_WEB || var8 == vR.WEB_DRAIN || var8 == vR.HEAD_WEB) {
                                 var5.dHc = var6;
                                 if (this.b(this.i(var3, var5), this.ar(var9)) > 1.0E-6) {
                                    var5.dHg = var9;
                                    var5.dHh = var6;
                                 }

                                 if (var8 == vR.S_HOLD_WEB) {
                                    this.a(var1, var2, var3, var4, var5, var9, var6);
                                 }

                                 this.b(var9.getLocation(), Sound.BLOCK_COBWEB_PLACE, 0.75F, 1.0F);
                                 if (var8 == vR.HEAD_WEB && this.w(var2, Material.OAK_PLANKS)) {
                                    Block var34 = this.c(var5, var3, var9);
                                    if (var34 != null) {
                                       var5.dGQ = vR.HEAD_WEB_BLOCK;
                                       var5.dGR = var34;
                                       var5.dGS = var6 + ThreadLocalRandom.current().nextLong(105L, 245L);
                                       var5.dGT = var5.dGS + 420L;
                                       return true;
                                    }
                                 }
                              } else if (var8 == vR.S_HOLD_LAVA || var8 == vR.WEB_LAVA || var8 == vR.RE_LAVA) {
                                 var5.dHd = var6;
                                 this.a(var5, var9, Material.LAVA, Material.LAVA_BUCKET, vA.TRAP, var6, ThreadLocalRandom.current().nextLong(300L, 1001L));
                                 this.b(var9.getLocation(), Sound.ITEM_BUCKET_EMPTY_LAVA, 0.75F, 1.0F);
                                 if (var8 == vR.WEB_LAVA) {
                                    var5.dHi = vS.LAVA_PRESSURE;
                                    if (var5.dHj == null || var5.dHj.getType() != Material.COBWEB) {
                                       var5.dHj = this.g(var5, var3);
                                    }

                                    var5.dHk = var9;
                                    var5.dHl = var5.dHv;
                                    var5.dHn = false;
                                    this.b(var5, var6, true);
                                    this.ca(var2);
                                    return true;
                                 }

                                 if (var8 == vR.RE_LAVA && var5.dIj) {
                                    this.g(var5);
                                 }

                                 Block var33 = this.a(var2, var5, var3);
                                 if (var33 != null) {
                                    boolean var16 = this.x(var2, Material.COBWEB) <= 1 && this.w(var2, Material.OAK_PLANKS);
                                    if (var4.vH() && this.w(var2, Material.COBWEB) && !var16) {
                                       var5.dGQ = vR.FRONT_WEB;
                                       var5.dGR = var33;
                                       var5.dGV = var6;
                                    } else {
                                       if (!this.w(var2, Material.OAK_PLANKS)) {
                                          this.b(var5, var6, true);
                                          this.ca(var2);
                                          return true;
                                       }

                                       var5.dGQ = vR.LAVA_BLOCK;
                                       var5.dGR = var33;
                                    }

                                    var5.dGS = var6 + this.bo(var4);
                                    var5.dGT = var5.dGS + 520L;
                                    return true;
                                 }
                              } else if (var8 == vR.WATER_DUNK) {
                                 var5.dHe = var6;
                                 this.a(
                                    var5, var9, Material.WATER, Material.WATER_BUCKET, vA.SEPARATION, var6, ThreadLocalRandom.current().nextLong(200L, 351L)
                                 );
                                 this.b(var9.getLocation(), Sound.ITEM_BUCKET_EMPTY, 0.75F, 1.0F);
                              }

                              this.b(var5, var6, true);
                              this.ca(var2);
                              return true;
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         if (this.ap(var2, var3)) {
            this.a(var5, var5.dGQ, var5.dGR, var6);
         }

         this.b(var5, var6, false);
         return false;
      }
   }

   private void a(ud var1, Player var2, Player var3, nM var4, vP var5, vR var6, long var7) {
      if (var5.dGW || var6 == vR.DRAIN_WATER) {
         this.a(var1, var2, var3, var4, var5, vH.STILL, var7, 1.0);
      } else if (var6 != vR.S_HOLD_WEB && var6 != vR.S_HOLD_LAVA && var6 != vR.WATER_DUNK) {
         this.a(var1, var2, var3, var4, var5, vH.STRAFE, var7, 0.42);
      } else {
         double var9 = var5.dGR == null ? Double.POSITIVE_INFINITY : this.a(var2.getEyeLocation(), var5.dGR);
         boolean var11 = this.a(var6) && var5.dGR != null && !this.c(var2, var5.dGR, 1.02);
         vH var12 = var9 > 4.1 ? vH.APPROACH : (var11 ? vH.RETREAT : vH.STRAFE);
         this.a(var1, var2, var3, var4, var5, var12, var7, var12 == vH.STRAFE ? 0.36 : 0.64);
      }
   }

   private boolean a(Player var1, vR var2) {
      Material var3 = switch (var2) {
         case NONE -> null;
         case S_HOLD_WEB, FRONT_WEB, WEB_DRAIN, HEAD_WEB -> Material.COBWEB;
         case S_HOLD_LAVA, WEB_LAVA, RE_LAVA -> Material.LAVA_BUCKET;
         case DRAIN_WATER -> Material.BUCKET;
         case LAVA_BLOCK, HEAD_WEB_BLOCK -> Material.OAK_PLANKS;
         case WATER_DUNK -> Material.WATER_BUCKET;
      };
      return var3 != null && this.v(var1, var3);
   }

   private vX a(int var1, Player var2, vR var3, Block var4) {
      return switch (var3) {
         case NONE -> null;
         case S_HOLD_WEB, FRONT_WEB, WEB_DRAIN, HEAD_WEB -> this.dDb.b(var1, var2, var4, Material.COBWEB, Material.COBWEB);
         case S_HOLD_LAVA, WEB_LAVA, RE_LAVA -> this.dDb.d(var1, var2, var4, Material.LAVA_BUCKET);
         case DRAIN_WATER -> this.dDb.c(var1, var2, var4, Material.WATER, Material.WATER_BUCKET);
         case LAVA_BLOCK, HEAD_WEB_BLOCK -> this.dDb.b(var1, var2, var4, Material.OAK_PLANKS, Material.OAK_PLANKS);
         case WATER_DUNK -> this.dDb.d(var1, var2, var4, Material.WATER_BUCKET);
      };
   }

   private long bi(nM var1) {
      return switch (var1.vz()) {
         case 0 -> 420L;
         case 1 -> 360L;
         case 2 -> 320L;
         default -> 280L;
      };
   }

   private boolean a(Player var1, Player var2, vP var3, vR var4, Block var5) {
      if (var3.dEk != null && var5 != null && var3.dEk.Rc() > var3.dHa) {
         Block var6 = switch (var4) {
            case S_HOLD_WEB -> this.a(var1, var3, var2, Material.COBWEB);
            case S_HOLD_LAVA, RE_LAVA -> this.a(var1, var3, var2, Material.LAVA);
            default -> var5;
            case FRONT_WEB -> this.a(var1, var3, var2);
            case WATER_DUNK -> this.a(var3, var1, var2);
         };
         boolean var7 = var4 == vR.S_HOLD_WEB || var4 == vR.S_HOLD_LAVA || var4 == vR.RE_LAVA || var4 == vR.FRONT_WEB || var4 == vR.WATER_DUNK;
         if (!var7) {
            return false;
         } else {
            int var8 = var6 == null ? 0 : var6.getX() - var5.getX();
            int var9 = var6 == null ? 0 : var6.getY() - var5.getY();
            int var10 = var6 == null ? 0 : var6.getZ() - var5.getZ();
            if (vr.a(true, var6 != null, var8, var9, var10)) {
               return true;
            } else {
               Material var11 = var4 == vR.S_HOLD_WEB ? Material.COBWEB : (var4 != vR.S_HOLD_LAVA && var4 != vR.RE_LAVA ? null : Material.LAVA);
               return var11 != null && this.a(var3, var2, var11, var5) < 0.1;
            }
         }
      } else {
         return false;
      }
   }

   private double a(vP var1, Player var2, Material var3, Block var4) {
      if (var1 != null && var2 != null && var4 != null && var1.dEk != null) {
         BoundingBox var5 = this.i(var2, var1);
         Vector var6 = this.c(var1);
         Vector var7 = var1.dEs.clone().setY(0.0);
         int var8 = this.a(var1, var3, var1.dEd);
         int var9 = var1.dEa.g0(var1.dEd);
         int var10 = Math.max(0, var8 - 1 - var9);
         int var11 = Math.min(10, var8 + (var3 == Material.COBWEB ? 3 : 2) + var9);
         BoundingBox var12 = this.ar(var4);
         double var13 = 0.0;

         for (int var15 = var10; var15 <= var11; var15++) {
            BoundingBox var16 = this.a(var2.getWorld(), var5, var6, var7, var15);
            double var17 = this.e(var16);
            if (var17 > 1.0E-9) {
               var13 = Math.max(var13, this.b(var16, var12) / var17);
            }
         }

         return var13;
      } else {
         return 0.0;
      }
   }

   private void j(vP var1) {
      var1.dGW = false;
      var1.dGX = vR.NONE;
      var1.dGY = null;
      var1.dGZ = 0L;
      var1.dHa = 0L;
   }

   private void b(vP var1, long var2, boolean var4) {
      vR var5 = var1.dGQ;
      this.j(var1);
      var1.dGQ = vR.NONE;
      var1.dGR = null;
      var1.dGS = 0L;
      var1.dGT = 0L;
      var1.dGU = 0L;
      var1.dGV = 0L;
      if (!var4 && var5 == vR.RE_LAVA && var1.dIj) {
         var1.dIj = false;
      }

      if (!var4 && var5 == vR.WEB_LAVA) {
         this.h(var1);
      }

      if (!var4) {
         var1.cAC = Math.max(var1.cAC, var2 + ThreadLocalRandom.current().nextLong(320L, 720L));
      }
   }

   private boolean a(vR var1) {
      return var1 == vR.S_HOLD_LAVA || var1 == vR.WEB_LAVA || var1 == vR.RE_LAVA;
   }

   private void a(vP var1, vR var2, Block var3, long var4) {
      if (var2 != null && var2 != vR.NONE && var3 != null) {
         var1.dIz = var2;
         var1.dIy = var3;
         var1.dIA = var4 + ThreadLocalRandom.current().nextLong(420L, 701L);
      }
   }

   private boolean b(vP var1, vR var2, Block var3, long var4) {
      if (var4 >= var1.dIA) {
         var1.dIz = vR.NONE;
         var1.dIy = null;
         var1.dIA = 0L;
         return false;
      } else {
         return var1.dIz == var2 && var1.dIy != null && var1.dIy.equals(var3);
      }
   }

   private double g(nM var1, boolean var2) {
      double var3 = switch (var1.vz()) {
         case 0 -> 0.28;
         case 1 -> 0.5;
         case 2 -> 0.74;
         default -> 0.94;
      };
      return var2 ? var3 : var3 * 0.7;
   }

   private int bj(nM var1) {
      return switch (var1.vA()) {
         case 0 -> 3;
         case 1 -> 2;
         case 2 -> 1;
         default -> 0;
      };
   }

   private long bk(nM var1) {
      int var2 = var1.vL();
      return Math.max(450L, 2100L - var2 * 15L);
   }

   private long bl(nM var1) {
      int var2 = var1.vM();
      return Math.max(500L, 2800L - var2 * 23L);
   }

   private long bm(nM var1) {
      int var2 = var1.vM();
      return Math.max(900L, 3200L - var2 * 23L);
   }

   private long bn(nM var1) {
      return switch (var1.vA()) {
         case 0 -> ThreadLocalRandom.current().nextLong(1050L, 1751L);
         case 1 -> ThreadLocalRandom.current().nextLong(850L, 1451L);
         case 2 -> ThreadLocalRandom.current().nextLong(625L, 1151L);
         default -> ThreadLocalRandom.current().nextLong(450L, 901L);
      };
   }

   private long bo(nM var1) {
      if (var1.vz() >= 3 && var1.vA() >= 2) {
         return ThreadLocalRandom.current().nextLong(100L, 251L);
      } else {
         return var1.vz() >= 2 ? ThreadLocalRandom.current().nextLong(140L, 321L) : ThreadLocalRandom.current().nextLong(210L, 471L);
      }
   }

   private long bp(nM var1) {
      if (var1.vz() >= 3 && var1.vA() >= 2) {
         return ThreadLocalRandom.current().nextLong(100L, 251L);
      } else {
         return var1.vz() >= 2 ? ThreadLocalRandom.current().nextLong(140L, 301L) : ThreadLocalRandom.current().nextLong(210L, 421L);
      }
   }

   private double bq(nM var1) {
      return switch (var1.vz()) {
         case 0 -> 8.0;
         case 1 -> 5.8;
         case 2 -> 4.0;
         default -> 2.8;
      };
   }

   private boolean aa(ud var1, Player var2, Player var3, nM var4, vP var5, long var6) {
      Block var8 = this.a(var2, var5, var3, var6);
      double var9 = this.b(var5, var2, var3);
      if (this.f(var5, var3) == null || var9 > 4.5 || !this.f(var2, var3, var5)) {
         this.k(var5);
         return false;
      } else if (var8 == null) {
         this.k(var5);
         if (var6 >= var5.dIr) {
            var5.dFi *= -1;
            var5.dIr = var6 + ThreadLocalRandom.current().nextLong(280L, 481L);
         }

         this.a(var5, vE.PRESSURE, var6, 220L);
         this.a(var1, var2, var3, var4, var5, var9 > 3.7 ? vH.APPROACH : vH.FLANK, var6, 0.82);
         return true;
      } else {
         return this.a(var1, var2, var3, var4, var5, var8, var6, var9 > 3.7 ? vH.APPROACH : vH.STRAFE, vE.PRESSURE);
      }
   }

   private boolean a(ud var1, Player var2, Player var3, nM var4, vP var5, Block var6, long var7, vH var9, vE var10) {
      if (var5.dIo == null || !var5.dIo.equals(var6) || var5.dIo.getType() != Material.COBWEB) {
         this.k(var5);
         var5.dIo = var6;
         var5.dIs = var7 + this.c(var4.vz(), true);

         long var11 = switch (var4.vz()) {
            case 0 -> ThreadLocalRandom.current().nextLong(130L, 261L);
            case 1 -> ThreadLocalRandom.current().nextLong(80L, 181L);
            case 2 -> ThreadLocalRandom.current().nextLong(35L, 121L);
            default -> ThreadLocalRandom.current().nextLong(0L, 81L);
         };
         var5.dIt = var5.dIs + 400L + var11;
         var5.dIu = var5.dIt + 650L;
         var5.dIw = var5.dIs;
      }

      this.a(var5, var10, var7, 220L);
      this.ai(var1);
      this.b(var1, var5, var7);
      var1.NX().cancelNavigation();
      this.at(var2, var4);
      this.ca(var2);
      Location var15 = this.dDb.d(var2, var6);
      if (var15 == null && var10 == vE.RECOVER && var2.getBoundingBox().overlaps(this.ar(var6))) {
         var15 = var6.getLocation().add(0.5, 0.5, 0.5);
      }

      if (var15 == null) {
         this.a(var1, var2, var3, var4, var5, var9, var7, 1.0);
         if (var7 >= var5.dIu) {
            this.b(var5, var6, var7);
            this.k(var5);
            if (var10 == vE.PRESSURE) {
               var5.dGj = Math.max(var5.dGj, var7 + 450L);
               return false;
            }

            var5.dIL = var7 + 100L;
            this.a(var1, var2, var3, var4, var5, vH.FLANK, var7, 0.55);
         }

         return true;
      } else {
         double var12 = var5.dDW.a(var2, var15, var4.vz(), var7, vo.UTILITY);
         this.a(var1, var2, var3, var4, var5, var9, var7, 1.0);
         if (var7 < var5.dIs) {
            return true;
         } else if (var12 > this.bq(var4) + 0.8) {
            if (var7 < var5.dIu) {
               var5.dIs += 50L;
               var5.dIt += 50L;
            } else {
               if (var10 == vE.PRESSURE) {
                  this.b(var5, var6, var7);
                  this.k(var5);
                  var5.dGj = Math.max(var5.dGj, var7 + 450L);
                  return false;
               }

               this.k(var5);
               var5.dIL = var7 + 100L;
               this.a(var1, var2, var3, var4, var5, vH.FLANK, var7, 0.55);
            }

            return true;
         } else {
            float var14 = (float)Math.min(0.99, (double)(var7 - var5.dIs) / Math.max(1L, var5.dIt - var5.dIs));
            this.dDb.a(var6, var14, var2);
            if (var7 >= var5.dIw) {
               var2.swingMainHand();
               var5.dIw = var7 + ThreadLocalRandom.current().nextLong(175L, 276L);
            }

            if (var7 >= var5.dIt) {
               var2.swingMainHand();
               if (this.dDb.c(var1.mY(), var2, var6, Material.COBWEB)) {
                  this.dDb.a(var6, 0.0F, var2);
                  this.k(var5);
                  var5.cAC = var7 + ThreadLocalRandom.current().nextLong(180L, 361L);
                  if (var10 == vE.PRESSURE) {
                     var5.dIx = var7 + ThreadLocalRandom.current().nextLong(520L, 751L);
                  }
               } else {
                  var5.dIv++;
                  if (var5.dIv < 2 && var7 < var5.dIu) {
                     var5.dIs = var7 + ThreadLocalRandom.current().nextLong(100L, 201L);
                     var5.dIt = var5.dIs + 400L;
                  } else {
                     this.b(var5, var6, var7);
                     this.k(var5);
                     if (var10 == vE.PRESSURE) {
                        var5.dGj = Math.max(var5.dGj, var7 + 450L);
                        return false;
                     }

                     var5.dIL = var7 + 100L;
                     this.a(var1, var2, var3, var4, var5, vH.FLANK, var7, 0.55);
                  }
               }
            }

            return true;
         }
      }
   }

   private void k(vP var1) {
      var1.dIo = null;
      var1.dIs = 0L;
      var1.dIt = 0L;
      var1.dIu = 0L;
      var1.dIv = 0;
      var1.dIw = 0L;
   }

   private void b(vP var1, Block var2, long var3) {
      var1.dIp = var2;
      var1.dIq = var3 + ThreadLocalRandom.current().nextLong(450L, 751L);
      var1.dIr = var3 + ThreadLocalRandom.current().nextLong(260L, 421L);
      var1.dFi *= -1;
   }

   private boolean ab(ud var1, Player var2, Player var3, nM var4, vP var5, long var6) {
      vK var8 = this.bX(var2);
      boolean var9 = var2.getFireTicks() > 0 || this.ce(var2);
      if (var8 != null && var5.dFR != null) {
         this.e(var5);
      } else if (var9 && var5.dFR != null && this.a(var1, var2, var4, var5, var6) != null) {
         this.e(var5);
      }

      boolean var10 = vl.i(var5.dEG == vQ.EAT_GAPPLE, var5.dEO);
      if (!var10 || !var9 && var8 == null) {
         if (var5.dEG != vQ.NONE && (var8 != null || var9)) {
            this.g(var2, var4, var5, var6);
         }

         if ((var8 != null || var9) && var5.dGk > 0L) {
            this.a(var2, var5, false, var6);
         }

         Block var11 = var8 == null ? null : var8.Dv();
         if (var11 != null) {
            boolean var27 = var8.Ra() != null;
            if (var27 && (var5.dIP == null || !var5.dIP.equals(var8.Ra()))) {
               var5.dIP = var8.Ra();
               var5.dIQ = false;
            }

            boolean var28 = var8.Rb() > 0.08 || var5.dIM && var8.Rb() >= 0.04;
            if (var28) {
               var5.dIM = true;
            } else if (var8.Rb() < 0.04) {
               var5.dIM = false;
            }

            boolean var30 = !var27 && !var28 && var8.Rb() <= 0.08 && qh.am(var2);
            if (var30) {
               var5.dIK = 0L;
               var5.dIL = 0L;
               this.a(var5, vE.RECOVER, var6, 180L);
               if (var5.dIO == 0L) {
                  var5.dIO = var6;
               }

               var5.dIN = var11;
               if (var6 - var5.dIO < 300L) {
                  if (!this.a(var1, var2, var4, var5, var8, var6)) {
                     this.a(var1, var2, var3, var4, var5, vH.STILL, var6, 1.0);
                  }

                  return true;
               } else {
                  this.a(var5, var6, false);
                  if (var5.dGQ != vR.NONE) {
                     this.b(var5, var6, false);
                  }

                  return this.a(var1, var2, var3, var4, var5, var11, var6, vH.STILL, vE.RECOVER);
               }
            } else {
               var5.dIN = null;
               var5.dIO = 0L;
               this.at(var2, var4);
               this.a(var5, var6, false);
               if (var5.dGQ != vR.NONE) {
                  this.b(var5, var6, false);
               }

               if (var5.dEG != vQ.NONE) {
                  this.g(var2, var4, var5, var6);
               }

               if (var5.dIK == 0L) {
                  var5.dIK = var6;
                  var5.dIL = var6 + this.c(var4.vz(), var27);
               }

               this.a(var5, vE.RECOVER, var6, 350L);
               double var33 = this.b(var5, var2, var3);
               if (var27 && !var5.dIQ) {
                  var5.dIQ = true;
                  if (var33 <= 3.05 && this.c(var2, var3, var5)) {
                     this.ca(var2);
                     if (this.h(var2, var5, var6) && this.a(var2, var3, var4, var5, var6, false, true)) {
                        return true;
                     }
                  }
               }

               boolean var35 = !var27 && this.a(var2, var3, var5) && var4.vJ() && this.cc(var2);
               boolean var37 = var35 ? this.f(var5, var6) : this.h(var2, var5, var6);
               if (!var27 && var33 <= 3.05 && var37 && var6 - var5.dIK < 850L) {
                  Location var19 = this.a(var2, var3, var5, 0);
                  if (var19 != null) {
                     double var40 = var5.dDW.a(var2, var19, var4.vz(), var6, vo.MELEE);
                     if (var40 <= this.d(var4, var33) + 1.5) {
                        if (var35) {
                           this.cb(var2);
                        } else {
                           this.ca(var2);
                        }

                        if (this.a(var2, var3, var4, var5, var6, var35, true)) {
                           return true;
                        }
                     }
                  }
               }

               if (var5.dHr == vA.WEB_ESCAPE && var5.dHo != null) {
                  boolean var38 = var5.dHo.getType() == Material.WATER && this.dDb.a(var1.mY(), var5.dHo);
                  if (!var38) {
                     this.n(var5);
                  } else if (var6 - var5.dHs <= (var27 ? 300L : 550L)) {
                     if (var5.dHy != null && var5.dHy.getType() == Material.COBWEB) {
                        var5.dHt = 0L;
                     }

                     this.b(var1, var2, var5, var5.dHo, var6);
                     return true;
                  }
               }

               if (var4.vG() && var5.dHr != vA.WEB_ESCAPE && !this.w(var2, Material.WATER_BUCKET) && this.k(var2, Material.WATER_BUCKET)) {
                  this.a(var2, Material.WATER_BUCKET, 7);
               }

               boolean var39 = false;
               long var41 = var27 ? 150L : 350L;
               if (var4.vG() && var6 - var5.dHe >= 150L && this.w(var2, Material.WATER_BUCKET) && var6 >= var5.dIL && var6 - var5.dIL < var41) {
                  Block var22 = this.f(var11, var2);
                  if (var22 != null && this.v(var2, Material.WATER_BUCKET)) {
                     vX var43 = this.dDb.d(var1.mY(), var2, var22, Material.WATER_BUCKET);
                     Location var44 = var43 == null ? null : var43.Ge();
                     if (var44 == null) {
                        var5.dII = var22;
                        var5.dIJ = var6 + 260L;
                        this.ca(var2);
                     } else {
                        var39 = true;
                        double var25 = var5.dDW.a(var2, var44, var4.vz(), var6, vo.UTILITY);
                        if (var25 <= this.bq(var4) + 1.5) {
                           var5.dDW.d(var2, var44, this.bq(var4) + 1.5);
                        }

                        if (this.dDb.a(var2, var43)) {
                           if (this.dDb.a(var1.mY(), var2, var22, Material.WATER_BUCKET, 180L)) {
                              var5.dHe = var6;
                              var2.swingMainHand();
                              this.a(var5, var22, Material.WATER, Material.WATER_BUCKET, vA.WEB_ESCAPE, var6, ThreadLocalRandom.current().nextLong(50L, 101L));
                              var5.dHy = var11;
                              this.b(var22.getLocation(), Sound.ITEM_BUCKET_EMPTY, 0.75F, 1.0F);
                              this.ca(var2);
                              return true;
                           }

                           var39 = false;
                           var5.dII = var22;
                           var5.dIJ = var6 + 320L;
                           this.ca(var2);
                        }
                     }
                  }
               }

               if (var39 && var6 - var5.dIL < var41) {
                  this.a(var1, var2, var3, var4, var5, vH.STILL, var6, 1.0);
                  return true;
               } else if (var6 >= var5.dIL) {
                  return this.a(var1, var2, var3, var4, var5, var11, var6, vH.STILL, vE.RECOVER);
               } else {
                  this.a(var1, var2, var3, var4, var5, vH.STILL, var6, 1.0);
                  return true;
               }
            }
         } else {
            var5.dIM = false;
            var5.dIN = null;
            var5.dIO = 0L;
            var5.dIP = null;
            var5.dIQ = false;
            var5.dIK = 0L;
            var5.dIL = 0L;
            boolean var12 = var2.getFireTicks() > 0 || this.ce(var2);
            if (!var12) {
               var5.dIG = 0L;
               var5.dIH = 0L;
               var5.dII = null;
               var5.dIJ = 0L;
               return false;
            } else {
               if (var5.dEG != vQ.NONE) {
                  this.g(var2, var4, var5, var6);
               }

               this.a(var5, var6, false);
               if (var5.dGQ != vR.NONE) {
                  this.b(var5, var6, false);
               }

               this.g(var2, var5, var6);
               this.f(var2, var5);
               this.at(var2, var4);
               this.a(var5, vE.RECOVER, var6, 300L);
               boolean var13 = var2.getHealth() + var2.getAbsorptionAmount() <= 6.0;
               if (var5.dIG == 0L) {
                  var5.dIG = var6;
                  var5.dIH = var6 + this.c(var4.vz(), var13);
               }

               if (var5.dHr == vA.EXTINGUISH && var5.dHo != null) {
                  Block var14 = var5.dHo;
                  boolean var15 = var14.getType() == Material.WATER && this.dDb.a(var1.mY(), var14);
                  if (var15 && var6 - var5.dHs <= 700L && var6 < var5.dHv) {
                     var5.dHt = 0L;
                     this.b(var1, var2, var5, var14, var6);
                     return true;
                  }

                  if (var15) {
                     var5.dII = var14;
                     var5.dIJ = var6 + ThreadLocalRandom.current().nextLong(350L, 501L);
                     var5.dHr = vA.SEPARATION;
                     var5.dHu = var6;
                     var5.dHv = var6 + 550L;
                     if (this.ad(var1, var2, var3, var4, var5, var6)) {
                        return true;
                     }
                  }

                  this.n(var5);
               }

               if (var5.dHr == vA.SEPARATION && var5.dHo != null && var5.dII != null && var5.dHo.equals(var5.dII)) {
                  if (var6 < var5.dHv) {
                     if (this.ad(var1, var2, var3, var4, var5, var6)) {
                        return true;
                     }

                     this.n(var5);
                  }

                  this.n(var5);
               }

               if (var4.vG() && !this.w(var2, Material.WATER_BUCKET) && this.k(var2, Material.WATER_BUCKET)) {
                  this.a(var2, Material.WATER_BUCKET, 7);
               }

               boolean var29 = var4.vG() && this.w(var2, Material.WATER_BUCKET) && var6 - var5.dHe >= 100L && var6 >= var5.dIH;
               if (var29) {
                  Block var31 = this.j(var2, var5, var6);
                  if (var31 != null && this.v(var2, Material.WATER_BUCKET)) {
                     vX var16 = this.dDb.d(var1.mY(), var2, var31, Material.WATER_BUCKET);
                     Location var17 = var16 == null ? null : var16.Ge();
                     if (var17 == null) {
                        var5.dII = var31;
                        var5.dIJ = var6 + 260L;
                        this.ca(var2);
                     } else {
                        this.a(var1, var2, var3, var4, var5, vH.STILL, var6, 1.0);
                        double var18 = var5.dDW.a(var2, var17, var4.vz(), var6, vo.UTILITY);
                        if (var18 <= this.bq(var4) + 1.2) {
                           var5.dDW.d(var2, var17, this.bq(var4) + 1.2);
                        }

                        if (!this.dDb.a(var2, var16)) {
                           return true;
                        }

                        if (this.dDb.a(var1.mY(), var2, var31, Material.WATER_BUCKET, 180L)) {
                           var5.dHe = var6;
                           var2.swingMainHand();
                           this.a(var5, var31, Material.WATER, Material.WATER_BUCKET, vA.EXTINGUISH, var6, ThreadLocalRandom.current().nextLong(50L, 101L));
                           this.b(var31.getLocation(), Sound.ITEM_BUCKET_EMPTY, 0.8F, 1.0F);
                           this.ca(var2);
                           return true;
                        }

                        var5.dII = var31;
                        var5.dIJ = var6 + ThreadLocalRandom.current().nextLong(220L, 361L);
                        this.ca(var2);
                     }
                  }
               }

               double var32 = var2.getHealth() + var2.getAbsorptionAmount();
               boolean var34 = var5.dIk != vC.NONE || var32 <= 14.0 || var32 <= 16.0 && var6 - var5.cAn < 1750L;
               if (var34
                  && var4.vI()
                  && this.k(var2, Material.GOLDEN_APPLE)
                  && (var5.dIk != vC.NONE || this.f(var2, var5, var6))
                  && this.a(var1, var2, var4, var5, var6) == null) {
                  this.e(var5);
                  return false;
               } else if (var5.dFR != null && this.n(var1, var2, var3, var4, var5, var6)) {
                  return true;
               } else {
                  double var36 = this.b(var5, var2, var3);
                  Location var20 = this.a(var2, var3, var5, 0);
                  if (var6 >= var5.dIH && var36 <= 3.23 && var20 != null && var5.dEk != null && var5.dEk.Rg()) {
                     double var42 = var5.dDW.a(var2, var20, var4.vz(), var6, vo.MELEE);
                     this.a(var1, var2, var3, var4, var5, var36 < 1.85 ? vH.RETREAT : vH.STRAFE, var6, var13 ? 0.9 : 0.72);
                     boolean var23 = this.a(var2, var3, var5) && var4.vJ() && this.cc(var2);
                     boolean var24 = var23 ? this.f(var5, var6) : this.h(var2, var5, var6);
                     if (var36 <= 3.05 && var24 && var42 <= this.d(var4, var36) + 1.25) {
                        if (var23) {
                           this.cb(var2);
                        } else {
                           this.ca(var2);
                        }

                        this.a(var2, var3, var4, var5, var6, var23, true);
                     }

                     return true;
                  } else {
                     if (var6 < var5.dIH) {
                        this.a(var1, var2, var3, var4, var5, vH.STILL, var6, 1.0);
                     } else {
                        Location var21 = this.a(var2, var3, var5, 0);
                        if (var21 != null) {
                           var5.dDW.a(var2, var21, var4.vz(), var6, vo.MELEE);
                        }

                        this.a(var1, var2, var3, var4, var5, vH.STRAFE, var6, var13 ? 0.82 : 0.58);
                     }

                     return true;
                  }
               }
            }
         }
      } else {
         return false;
      }
   }

   private Block a(ud var1, Player var2, nM var3, vP var4, long var5) {
      if (var4.dHr == vA.EXTINGUISH && var4.dHo != null && var4.dHo.getType() == Material.WATER && this.dDb.a(var1.mY(), var4.dHo)) {
         return var4.dHo;
      } else {
         return var3.vG() && var5 - var4.dHe >= 100L && this.w(var2, Material.WATER_BUCKET) ? this.j(var2, var4, var5) : null;
      }
   }

   private boolean b(ud var1, Player var2, nM var3, vP var4, long var5) {
      boolean var7 = qh.am(var2);
      if (!var7 && !this.z0(var2)) {
         if (!vl.i(var4.dEG == vQ.EAT_GAPPLE, var4.dEO)
            && var3.vG()
            && !var2.getWorld().isUltraWarm()
            && var4.dHo == null
            && this.w(var2, Material.WATER_BUCKET)
            && !(var2.getFallDistance() < 1.15F)
            && !(var2.getVelocity().getY() > -0.2)) {
            vz var8 = this.v(var2, 64);
            if (var8 != null && vi.a(var2.getFallDistance(), var2.getVelocity().getY(), var8.QV(), var3.vz())) {
               if (var4.dFp == null || var4.dFp.getWorld() != var2.getWorld() || !this.aq(var4.dFp)) {
                  var4.dFp = var8.QU();
               }

               Block var9 = var4.dFp;
               double var10 = var2.getLocation().getY() - var9.getY();
               this.q(var2, var9);
               this.at(var2, var3);
               if (!this.v(var2, Material.WATER_BUCKET)) {
                  this.l(var4);
                  return false;
               } else {
                  vX var12 = this.dDb.d(var1.mY(), var2, var9, Material.WATER_BUCKET);
                  Location var13 = var12 != null ? var12.Ge() : var9.getLocation().add(0.5, 0.02, 0.5);
                  double var14 = var4.dDW.a(var2, var13, var3.vz(), var5, vo.UTILITY);
                  if (var14 <= this.bq(var3) + 2.0) {
                     var4.dDW.d(var2, var13, this.bq(var3) + 2.0);
                  }

                  if (!vi.b(var8.QV(), var10) || var12 == null || !this.dDb.a(var2, var12)) {
                     return true;
                  } else if (this.dDb.a(var1.mY(), var2, var9, Material.WATER_BUCKET, 180L)) {
                     this.a(var2, var4, false, var5);
                     this.a(var4, var5, false);
                     if (var4.dGQ != vR.NONE) {
                        this.b(var4, var5, false);
                     }

                     if (this.a(var1.mY(), var4)) {
                        this.n(var4);
                     }

                     var4.dHe = var5;
                     var2.swingMainHand();
                     this.a(var4, var9, Material.WATER, Material.WATER_BUCKET, vA.CLUTCH, var5, ThreadLocalRandom.current().nextLong(70L, 151L));
                     this.b(var9.getLocation(), Sound.ITEM_BUCKET_EMPTY, 0.8F, 1.0F);
                     this.l(var4);
                     this.o(var4);
                     this.ca(var2);
                     return true;
                  } else {
                     return true;
                  }
               }
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         this.l(var4);
         if (this.z0(var2)) {
            this.o(var4);
         }

         return false;
      }
   }

   private vz v(Player var1, int var2) {
      World var3 = var1.getWorld();
      Location var4 = var1.getLocation().clone();
      Vector var5 = var1.getVelocity().clone();
      double var6 = var4.getY();
      int var8 = var3.getMinHeight();

      for (int var9 = 1; var9 <= var2; var9++) {
         var4.add(var5);
         int var10 = var4.getBlockX();
         int var11 = var4.getBlockZ();
         if (!var3.isChunkLoaded(var10 >> 4, var11 >> 4)) {
            return null;
         }

         int var12 = (int)Math.floor(var6 - 0.02);
         int var13 = Math.max(var8, (int)Math.floor(var4.getY() - 0.02));

         for (int var14 = var12; var14 >= var13; var14--) {
            Block var15 = var3.getBlockAt(var10, var14, var11);
            if (var15.getType().isSolid() && !this.ag(var15.getType())) {
               Block var16 = var15.getRelative(BlockFace.UP);
               if (this.aq(var16)) {
                  return new vz(var16, var9);
               }

               return null;
            }
         }

         var6 = var4.getY();
         var5.setX(var5.getX() * 0.91);
         var5.setZ(var5.getZ() * 0.91);
         var5.setY((var5.getY() - 0.08) * 0.98);
      }

      return null;
   }

   private boolean aq(Block var1) {
      return var1 != null && this.ai(var1.getType()) && !var1.isLiquid() && var1.getRelative(BlockFace.UP).isPassable();
   }

   private void q(Player var1, Block var2) {
      Vector var3 = var1.getVelocity();
      Vector var4 = var2.getLocation().add(0.5, 0.0, 0.5).toVector().subtract(var1.getLocation().toVector()).setY(0.0);
      double var5 = var4.length();
      if (var5 > 1.0E-5) {
         var4.normalize().multiply(Math.min(0.18, var5 * 0.12));
      }

      var3.setX(var3.getX() * 0.88 + var4.getX() * 0.12);
      var3.setZ(var3.getZ() * 0.88 + var4.getZ() * 0.12);
      this.c(var3, 0.3);
      var1.setVelocity(var3);
      var1.setSprinting(false);
      var1.setJumping(false);
   }

   private void l(vP var1) {
      var1.dFp = null;
   }

   private void a(vP var1, Block var2, Material var3, Material var4, vA var5, long var6, long var8) {
      var1.dHo = var2;
      var1.dHp = var3;
      var1.dHq = var4;
      var1.dHr = var5;
      var1.dHs = var6;
      var1.dHt = 0L;
      var1.dHu = var6 + var8;
      var1.dHv = var5 != vA.WEB_ESCAPE && var5 != vA.EXTINGUISH ? var1.dHu + 1000L : var6 + 2200L;
      var1.dHw = 0L;
      var1.dHy = null;
   }

   private boolean ac(ud var1, Player var2, Player var3, nM var4, vP var5, long var6) {
      if (!var4.vS()
         && var5.dHo == null
         && var5.dEG == vQ.NONE
         && var5.dGQ == vR.NONE
         && !var5.dHI
         && var5.dIk == vC.NONE
         && var2.getFireTicks() <= 0
         && !this.ce(var2)
         && this.bY(var2) == null) {
         double var8 = this.b(var5, var2, var3);
         boolean var10 = var8 < 7.0 || this.c(var5, var2, var3, var6) || var6 - var5.cAn < 900L || this.g(var5, var6);
         if (var10) {
            this.m(var5);
            return false;
         } else {
            if (var5.dHz == null) {
               if (var6 < var5.dHD) {
                  return false;
               }

               var5.dHD = var6 + 450L;
               boolean var11 = var4.vG() && this.y(var2, Material.WATER_BUCKET) < var5.dHE;
               boolean var12 = var4.vF() && this.y(var2, Material.LAVA_BUCKET) < var5.dHF;
               Material var13 = null;
               if (var11) {
                  var13 = Material.WATER;
               } else if (var12) {
                  var13 = Material.LAVA;
               }

               if (var13 == null
                  || !this.w(var2, Material.BUCKET) && (!this.k(var2, Material.BUCKET) || !this.a(var2, Material.BUCKET, var13 == Material.WATER ? 7 : 6))) {
                  return false;
               }

               if (!this.v(var2, Material.BUCKET)) {
                  return false;
               }

               Block var14 = this.a(var1.mY(), var2, var13);
               if (var14 == null && var13 == Material.WATER && var12) {
                  var13 = Material.LAVA;
                  var14 = this.a(var1.mY(), var2, var13);
               }

               if (var14 == null) {
                  this.ca(var2);
                  return false;
               }

               var5.dHz = var14;
               var5.dHA = var13;
               var5.dHB = var6 + var5.dDY.d0(this.c(var4.vz(), true));
               var5.dHC = var6 + 950L;
            }

            Material var17 = var5.dHA == Material.LAVA ? Material.LAVA_BUCKET : Material.WATER_BUCKET;
            Block var18 = var5.dHz;
            if (var6 > var5.dHC || var18 == null || var18.getType() != var5.dHA || !this.at(var18)) {
               this.m(var5);
               this.ca(var2);
               return false;
            } else if (!this.w(var2, Material.BUCKET) && (!this.k(var2, Material.BUCKET) || !this.a(var2, Material.BUCKET, var5.dHA == Material.WATER ? 7 : 6))
               )
             {
               this.m(var5);
               this.ca(var2);
               return false;
            } else if (!this.v(var2, Material.BUCKET)) {
               this.m(var5);
               return false;
            } else {
               vX var19 = this.dDb.c(var1.mY(), var2, var18, var5.dHA, var17);
               if (var19 == null) {
                  this.m(var5);
                  this.ca(var2);
                  return false;
               } else {
                  this.at(var2, var4);
                  this.a(var1, var2, var3, var4, var5, vH.STILL, var6, 1.0);
                  double var20 = var5.dDW.a(var2, var19.Ge(), var4.vz(), var6, vo.UTILITY);
                  if (var6 >= var5.dHB && var20 <= this.bq(var4) + 1.0) {
                     var5.dDW.d(var2, var19.Ge(), this.bq(var4) + 1.0);
                     if (this.dDb.a(var2, var19)) {
                        var2.swingMainHand();
                        Material var16 = var5.dHA;
                        if (this.dDb.a(var1.mY(), var2, var18, var16, var17)) {
                           this.b(var18.getLocation(), var16 == Material.LAVA ? Sound.ITEM_BUCKET_FILL_LAVA : Sound.ITEM_BUCKET_FILL, 0.72F, 1.0F);
                           var5.dHx = var6 + ThreadLocalRandom.current().nextLong(70L, 131L);
                           this.m(var5);
                        } else {
                           this.m(var5);
                           this.ca(var2);
                        }
                     }
                  }

                  return true;
               }
            }
         }
      } else {
         this.m(var5);
         return false;
      }
   }

   private Block a(int var1, Player var2, Material var3) {
      Block var4 = var2.getLocation().getBlock();
      Block var5 = null;
      double var6 = Double.POSITIVE_INFINITY;
      Material var8 = var3 == Material.LAVA ? Material.LAVA_BUCKET : Material.WATER_BUCKET;

      for (int var9 = -1; var9 <= 2; var9++) {
         for (int var10 = -4; var10 <= 4; var10++) {
            for (int var11 = -4; var11 <= 4; var11++) {
               Block var12 = var4.getRelative(var10, var9, var11);
               if (var12.getType() == var3 && this.at(var12) && !this.dDb.a(var1, var12)) {
                  double var13 = this.a(var2.getEyeLocation(), var12);
                  if (!(var13 >= var6) && !(var13 > 4.5) && this.dDb.c(var1, var2, var12, var3, var8) != null) {
                     var5 = var12;
                     var6 = var13;
                  }
               }
            }
         }
      }

      return var5;
   }

   private void m(vP var1) {
      var1.dHz = null;
      var1.dHA = null;
      var1.dHB = 0L;
      var1.dHC = 0L;
   }

   private boolean ad(ud var1, Player var2, Player var3, nM var4, vP var5, long var6) {
      if (var5.dHx > 0L) {
         if (var6 < var5.dHx) {
            return true;
         }

         var5.dHx = 0L;
         this.ca(var2);
      }

      if (var5.dHo == null) {
         return false;
      } else if (var5.dIk != vC.NONE && var5.dHr == vA.TRAP) {
         return false;
      } else if (var6 >= var5.dHv) {
         this.n(var5);
         return false;
      } else {
         Block var8 = var5.dHo;
         if (var8.getType() == var5.dHp && var8.getWorld().equals(var2.getWorld()) && this.dDb.a(var1.mY(), var8)) {
            if (var5.dHr == vA.WEB_ESCAPE) {
               boolean var9 = var5.dHy != null && var5.dHy.getType() != Material.COBWEB;
               if (!var9) {
                  var5.dHt = 0L;
               } else if (var5.dHt == 0L) {
                  var5.dHt = var6;
                  var5.dHu = Math.max(var5.dHs + 100L, var6 + ThreadLocalRandom.current().nextLong(50L, 101L));
               }
            } else if (var5.dHr == vA.EXTINGUISH) {
               boolean var20 = var2.getFireTicks() <= 0 && !this.ce(var2);
               if (!var20) {
                  var5.dHt = 0L;
               } else if (var5.dHt == 0L) {
                  var5.dHt = var6;
                  var5.dHu = Math.max(var5.dHs + 100L, var6 + ThreadLocalRandom.current().nextLong(50L, 101L));
               }
            } else if (var5.dHr == vA.TRAP && var5.dEk != null && var5.dEk.Rg() && var5.dEk.Rh() && var5.dHt == 0L) {
               var5.dHt = var6;
            }

            boolean var21 = var5.dHt > 0L && (var5.dHr == vA.WEB_ESCAPE || var5.dHr == vA.EXTINGUISH);
            if (var6 < var5.dHu) {
               boolean var22 = var5.dHr == vA.TRAP && var5.dHu - var6 <= 125L;
               if ((var21 || var22) && this.w(var2, Material.BUCKET)) {
                  this.at(var2, var4);
                  if (this.v(var2, Material.BUCKET)) {
                     vX var11 = this.dDb.c(var1.mY(), var2, var8, var5.dHp, var5.dHq);
                     if (var11 != null) {
                        var5.dDW.a(var2, var11.Ge(), var4.vz(), var6, vo.UTILITY);
                        return true;
                     }

                     this.ca(var2);
                  }

                  return false;
               } else {
                  return false;
               }
            } else {
               double var10;
               boolean var10000;
               label199: {
                  label198: {
                     var10 = this.a(var2.getEyeLocation(), var8);
                     if (var5.dHr != null) {
                        switch (var5.dHr) {
                           case TRAP:
                              if (var6 >= var5.dHu) {
                                 break label198;
                              }
                              break;
                           case WEB_ESCAPE:
                              if (var5.dHy != null && var5.dHy.getType() != Material.COBWEB && var5.dHt > 0L && var6 >= var5.dHu) {
                                 break label198;
                              }
                              break;
                           case EXTINGUISH:
                              if (var2.getFireTicks() <= 0 && !this.ce(var2) && var5.dHt > 0L && var6 >= var5.dHu) {
                                 break label198;
                              }
                              break;
                           case CLUTCH:
                              if (qh.am(var2) || this.z0(var2) && var2.getFallDistance() < 1.0F && var2.getVelocity().getY() >= -0.08) {
                                 break label198;
                              }
                              break;
                           case SEPARATION:
                              break label198;
                           default:
                              throw new MatchException(null, null);
                        }
                     }

                     var10000 = false;
                     break label199;
                  }

                  var10000 = true;
               }

               boolean var12 = var10000;
               boolean var13 = var12 && var10 <= 4.5 && this.w(var2, Material.BUCKET);
               if (var13) {
                  if (!this.v(var2, Material.BUCKET)) {
                     return false;
                  } else {
                     vX var14 = this.dDb.c(var1.mY(), var2, var8, var5.dHp, var5.dHq);
                     if (var14 == null) {
                        this.ca(var2);
                        return false;
                     } else {
                        Location var15 = var14.Ge();
                        double var16 = var5.dDW.a(var2, var15, var4.vz(), var6, vo.UTILITY);
                        if (var16 <= this.bq(var4) + 1.0) {
                           var5.dDW.d(var2, var15, this.bq(var4) + 1.0);
                        }

                        if (this.dDb.a(var2, var14)) {
                           this.at(var2, var4);
                           var2.swingMainHand();
                           Material var18 = var5.dHp;
                           boolean var19 = this.dDb.a(var1.mY(), var2, var8, var5.dHp, var5.dHq);
                           if (!var19) {
                              this.n(var5);
                              this.ca(var2);
                              return false;
                           }

                           this.b(var8.getLocation(), var18 == Material.LAVA ? Sound.ITEM_BUCKET_FILL_LAVA : Sound.ITEM_BUCKET_FILL, 0.72F, 1.0F);
                           this.n(var5);
                           var5.dHx = var6 + ThreadLocalRandom.current().nextLong(55L, 116L);
                        }

                        return true;
                     }
                  }
               } else if (!var12 || var5.dHr != vA.TRAP) {
                  return false;
               } else if (!this.w(var2, Material.BUCKET)) {
                  this.n(var5);
                  this.ca(var2);
                  return false;
               } else if (this.d(var2, var3, var5, var6)) {
                  var5.dHw = var6;
                  this.b(var1, var2, var3, var4, var5, var6, true);
                  return true;
               } else {
                  this.at(var2, var4);
                  if (var10 > 4.5) {
                     this.a(var1, var2, var5, var8, var6);
                  } else {
                     this.a(var1, var2, var3, var4, var5, vH.FLANK, var6, 0.48);
                  }

                  return true;
               }
            }
         } else {
            this.n(var5);
            return false;
         }
      }
   }

   private boolean d(Player var1, Player var2, vP var3, long var4) {
      if (var3.dHr == vA.TRAP && var4 - var3.dHw >= 240L && this.c(var3, var1, var2, var4) && !(this.b(var3, var1, var2) > 3.23)) {
         Block var6 = this.f(var3, var2);
         return var6 == null || !this.f(var1, var2, var3);
      } else {
         return false;
      }
   }

   private void a(ud var1, Player var2, vP var3, Block var4, long var5) {
      this.ai(var1);
      this.b(var1, var3, var5);
      var1.NX().cancelNavigation();
      var2.setSprinting(false);
      Vector var7 = var4.getLocation().add(0.5, 0.0, 0.5).toVector().subtract(var2.getLocation().toVector()).setY(0.0);
      Vector var8 = var2.getVelocity();
      if (var7.lengthSquared() > 0.04) {
         var7.normalize().multiply(0.12);
         var8.setX(var7.getX());
         var8.setZ(var7.getZ());
         var2.setVelocity(var8);
      }
   }

   private void n(vP var1) {
      if (var1.dHi == vS.LAVA_PRESSURE) {
         this.h(var1);
      }

      var1.dHo = null;
      var1.dHp = null;
      var1.dHq = null;
      var1.dHr = null;
      var1.dHs = 0L;
      var1.dHt = 0L;
      var1.dHu = 0L;
      var1.dHv = 0L;
      var1.dHw = 0L;
      var1.dHy = null;
   }

   private void b(ud var1, Player var2, vP var3, Block var4, long var5) {
      this.ai(var1);
      this.b(var1, var3, var5);
      var1.NX().cancelNavigation();
      var2.setSprinting(false);
      var2.setJumping(false);
      Vector var7 = var2.getVelocity();
      Vector var8 = var4.getLocation().add(0.5, 0.0, 0.5).toVector().subtract(var2.getLocation().toVector()).setY(0.0);
      if (var8.lengthSquared() <= 0.3) {
         var7.setX(var7.getX() * 0.35);
         var7.setZ(var7.getZ() * 0.35);
      } else {
         var8.normalize().multiply(0.12);
         var7.setX(var8.getX());
         var7.setZ(var8.getZ());
      }

      this.c(var7, 0.12);
      var2.setVelocity(var7);
   }

   private void c(ud var1, Player var2, nM var3, vP var4, long var5) {
      long var7 = var3.cee ? var5 - var3.cef : Long.MAX_VALUE;
      if (!vl.e0(var7)) {
         this.ai(var1);
         this.b(var1, var4, var5);
         var1.NX().cancelNavigation();
         var2.setJumping(false);
         if (var4.dFN > 0L) {
            this.f(var2, var4);
         } else {
            var2.setSneaking(false);
         }

         vB var9 = var4.dHL;
         if (var9 != null && var4.dHK != null) {
            Vector var21 = new Vector(var9.Gp() + 0.5 - var2.getLocation().getX(), 0.0, var9.Gr() + 0.5 - var2.getLocation().getZ());
            double var11 = var21.length();
            Vector var13 = var2.getVelocity();
            if (var11 <= 0.24) {
               var13.setX(var13.getX() * 0.48);
               var13.setZ(var13.getZ() * 0.48);
               var2.setSprinting(false);
            } else {
               boolean var14 = this.l(var2, var21) >= 0.82;
               boolean var15 = var11 > 1.15 && var14;
               double var16 = var15 ? 0.2806 : 0.21585;
               Vector var18 = var21.normalize().multiply(var16);
               if (!this.o(var2, var18)) {
                  var18.zero();
               }

               if (qh.am(var2) && var7 >= 420L) {
                  var13.setX(var18.getX());
                  var13.setZ(var18.getZ());
               } else {
                  double var19 = var7 < 420L ? 0.1 : 0.06;
                  var13.setX(var13.getX() * (1.0 - var19) + var18.getX() * var19);
                  var13.setZ(var13.getZ() * (1.0 - var19) + var18.getZ() * var19);
                  this.c(var13, var7 < 420L ? 0.48 : 0.3);
               }

               var2.setSprinting(var15);
            }

            var2.setVelocity(var13);
         } else {
            Vector var10 = var2.getVelocity();
            var10.setX(var10.getX() * 0.58);
            var10.setZ(var10.getZ() * 0.58);
            var2.setVelocity(var10);
            var2.setSprinting(false);
         }
      }
   }

   private void a(ud var1, Player var2, nM var3, vP var4, Block var5, long var6) {
      long var8 = var3.cee ? var6 - var3.cef : Long.MAX_VALUE;
      if (!vl.e0(var8)) {
         this.ai(var1);
         this.b(var1, var4, var6);
         var1.NX().cancelNavigation();
         var2.setJumping(false);
         if (var4.dFN > 0L) {
            this.f(var2, var4);
         } else {
            var2.setSneaking(false);
         }

         if (var5 != null && var4.dHK != null) {
            Vector var10 = var4.dHK.toVector().setY(0.0);
            Vector var11 = var5.getLocation().add(0.5, 0.0, 0.5).toVector().setY(0.0);
            boolean var12 = var4.dHH.contains(new vB(var5.getX(), var5.getZ()));
            Vector var14;
            if (var12 && var4.dHL != null) {
               Vector var15 = new Vector(var4.dHL.Gp() + 0.5, 0.0, var4.dHL.Gr() + 0.5);
               Vector var25 = var15.clone().subtract(var10);
               if (var25.lengthSquared() < 1.0E-5) {
                  var25 = var2.getLocation().toVector().setY(0.0).subtract(var10);
               }

               if (var25.lengthSquared() < 1.0E-5) {
                  var25 = new Vector(1.0, 0.0, 0.0);
               }

               var14 = var15.add(var25.normalize().multiply(0.72));
            } else {
               Vector var13 = var11.clone().subtract(var10);
               if (var13.lengthSquared() < 1.0E-5) {
                  var13 = var2.getLocation().toVector().setY(0.0).subtract(var10);
               }

               if (var13.lengthSquared() < 1.0E-5) {
                  var13 = new Vector(1.0, 0.0, 0.0);
               }

               var14 = var11.clone().add(var13.normalize().multiply(0.92));
            }

            Vector var26 = var14.subtract(var2.getLocation().toVector().setY(0.0));
            Vector var16 = var2.getVelocity();
            double var17 = var26.length();
            if (var17 <= 0.3) {
               var16.setX(var16.getX() * 0.45);
               var16.setZ(var16.getZ() * 0.45);
               var2.setSprinting(false);
               var2.setVelocity(var16);
            } else {
               boolean var19 = this.l(var2, var26) >= 0.82;
               boolean var20 = var17 > 1.3 && var19;
               double var21 = var20 ? 0.2806 : 0.21585;
               Vector var23 = var26.normalize().multiply(var21);
               if (!this.o(var2, var23)) {
                  Vector var24 = new Vector(-var23.getZ(), 0.0, var23.getX()).normalize().multiply(var21 * var4.dFi);
                  var23 = this.o(var2, var24) ? var24 : new Vector();
                  var20 = false;
               }

               if (qh.am(var2) && var8 >= 420L) {
                  var16.setX(var23.getX());
                  var16.setZ(var23.getZ());
               } else {
                  var16.setX(var16.getX() * 0.88 + var23.getX() * 0.12);
                  var16.setZ(var16.getZ() * 0.88 + var23.getZ() * 0.12);
                  this.c(var16, var8 < 420L ? 0.48 : 0.3);
               }

               var2.setSprinting(var20);
               var2.setVelocity(var16);
            }
         } else {
            this.c(var1, var2, var3, var4, var6);
         }
      }
   }

   private boolean e(Player var1, Player var2, nM var3, vP var4, long var5) {
      if (qh.am(var1) && !this.z0(var1)) {
         if (this.b(var4, var1, var2) < 1.85) {
            return false;
         } else {
            long var7 = var3.cee ? var5 - var3.cef : Long.MAX_VALUE;
            if (vl.e0(var7)) {
               return false;
            } else {
               Vector var9 = this.a(var4, var2, vU.MELEE, 0L, false).toVector().subtract(var1.getLocation().toVector()).setY(0.0);
               if (var9.lengthSquared() < 1.0E-5) {
                  return false;
               } else {
                  boolean var10 = this.l(var1, var9) >= 0.82;
                  double var11 = var10 ? 0.2806 : 0.21585;
                  Vector var13 = var9.normalize().multiply(var11);
                  if (!this.o(var1, var13)) {
                     return false;
                  } else {
                     Vector var14 = var1.getVelocity();
                     if (var7 < 420L) {
                        var14.setX(var14.getX() * 0.88 + var13.getX() * 0.12);
                        var14.setZ(var14.getZ() * 0.88 + var13.getZ() * 0.12);
                        this.c(var14, 0.48);
                     } else {
                        var14.setX(var13.getX());
                        var14.setZ(var13.getZ());
                        this.c(var14, var11);
                     }

                     var1.setVelocity(var14);
                     var1.setSprinting(var10);
                     return true;
                  }
               }
            }
         }
      } else {
         return false;
      }
   }

   private double l(Player var1, Vector var2) {
      Vector var3 = var1.getEyeLocation().getDirection().setY(0.0);
      Vector var4 = var2.clone().setY(0.0);
      return !(var3.lengthSquared() < 1.0E-6) && !(var4.lengthSquared() < 1.0E-6) ? var3.normalize().dot(var4.normalize()) : -1.0;
   }

   private boolean b(Player var1, Player var2, vP var3) {
      Vector var4 = var1.getVelocity().clone().setY(0.0);
      Vector var5 = this.a(var3, var2, vU.MELEE, 0L, false).toVector().subtract(var1.getLocation().toVector()).setY(0.0);
      return !(var4.lengthSquared() < 0.0025) && !(var5.lengthSquared() < 1.0E-5)
         ? var1.isSprinting() && var4.normalize().dot(var5.normalize()) > 0.35 && this.l(var1, var5) >= 0.82
         : false;
   }

   private void ae(ud var1, Player var2, Player var3, nM var4, vP var5, long var6) {
      long var8 = var4.cee ? var6 - var4.cef : Long.MAX_VALUE;
      if (!vl.e0(var8)) {
         this.ai(var1);
         this.b(var1, var5, var6);
         var1.NX().cancelNavigation();
         if (this.z0(var2)) {
            this.a(var1, var2, var3, var4, var5, vH.RETREAT, var6);
         } else if (!var4.cdG && var6 >= var5.dGv && var6 >= var5.dGw) {
            Vector var10 = var2.getLocation().toVector().subtract(this.a(var5, var3, vU.MELEE, 0L, false).toVector()).setY(0.0);
            if (var10.lengthSquared() < 1.0E-5) {
               var10 = var2.getLocation().getDirection().setY(0.0).multiply(-1.0);
            }

            var10.normalize();
            Vector var11 = new Vector(-var10.getZ(), 0.0, var10.getX()).multiply(var5.dFi * 0.18 * var5.dDY.QN());
            Vector var12 = var10.clone().add(var11).normalize();
            Location var13 = var2.getLocation().add(var12.clone().multiply(6.0));
            tU var14 = this.dDc.a(var2, var13, var10, var5.dEb, tV.UHC, var6);
            if (!var14.NJ()) {
               Vector var24 = var2.getVelocity();
               if (qh.am(var2) && var8 >= 420L) {
                  var24.setX(var24.getX() * 0.45);
                  var24.setZ(var24.getZ() * 0.45);
                  var2.setVelocity(var24);
               }

               var2.setJumping(false);
               var2.setSprinting(false);
            } else {
               Vector var15 = var14.NK();
               Location var16 = var2.getEyeLocation().add(var15.clone().multiply(7.0));
               var5.dDW.a(var2, var16, var4.vz(), var6, vo.ESCAPE_TURN);
               Vector var17 = var2.getEyeLocation().getDirection().setY(0.0);
               boolean var18 = var17.lengthSquared() > 1.0E-5 && var17.normalize().dot(var15) >= 0.74;
               boolean var19 = var18 && vq.a(0.2806, false, var14.NN(), var14.NM());
               double var20 = var19 ? 0.2806 : 0.21585;
               if (var14.NM()) {
                  var20 = Math.min(var20, 0.19);
               }

               Vector var22 = var15.multiply(var20);
               Vector var23 = var2.getVelocity();
               if (qh.am(var2) && var8 >= 420L) {
                  var23.setX(var22.getX());
                  var23.setZ(var22.getZ());
               } else if (var8 >= 75L) {
                  var23.setX(var23.getX() * 0.88 + var22.getX() * 0.12);
                  var23.setZ(var23.getZ() * 0.88 + var22.getZ() * 0.12);
                  this.c(var23, var8 < 420L ? 0.48 : 0.3);
               }

               if (qh.am(var2) && var14.NL() && var6 - var5.dFm >= 350L) {
                  var23.setY(0.42);
                  var5.dFm = var6;
                  var2.setJumping(true);
               } else {
                  var2.setJumping(false);
               }

               var2.setVelocity(var23);
               var2.setSprinting(var19);
            }
         } else {
            this.l(var1, var2, var3, var4, var5, var6);
         }
      }
   }

   private boolean af(ud var1, Player var2, Player var3, nM var4, vP var5, long var6) {
      Location var8 = var2.getLocation();
      Location var9 = var3.getLocation();
      int var10 = var9.getBlockY() - var8.getBlockY();
      double var11 = var9.getY() - var8.getY();
      double var13 = this.h(var8, var9);
      boolean var15 = this.bW(var2);
      boolean var16 = this.g(var2, var3, var4, var5, var6);
      boolean var17 = var6 < var5.dFo;
      if (!vq.a(var10, var11, var13, var15, qh.am(var3))) {
         return false;
      } else if (this.z0(var2)) {
         this.a(var1, var2, var3, var4, var5, vH.APPROACH, var6);
         Location var20 = this.a(var2, var3, var5, 1);
         if (var20 == null) {
            var20 = var3.getEyeLocation();
         }

         var5.dDW.a(var2, var20, var4.vz(), var6, vo.MELEE);
         return true;
      } else {
         vD var18 = !var16 && !var17 ? null : this.e(var2, var3, var5, var6);
         if (var18 != null) {
            this.at(var2, var4);
            this.a(var2, var5, false, var6);
            this.f(var2, var5);
            var2.setSneaking(false);
            if (var5.dGQ != vR.NONE) {
               this.b(var5, var6, false);
            }

            if (var5.dHI && !var5.dHQ) {
               this.a(var5, var6, false);
            }

            var5.dFo = var6 + 4000L;
            this.a(var1, var2, var4, var5, var18, var15, var6);
         } else {
            tU var19 = this.dDc.a(var2, var9, var5.dEb, tV.UHC, var6);
            this.a(var1, var2, var4, var5, var19, var15, var6);
         }

         Location var21 = this.a(var2, var3, var5, 1);
         if (var21 == null) {
            var21 = var3.getEyeLocation();
         }

         var5.dDW.a(var2, var21, var4.vz(), var6, vo.MELEE);
         return true;
      }
   }

   private boolean f(Player var1, Player var2, nM var3, vP var4, long var5) {
      return var5 >= var4.dFo ? this.g(var1, var2, var3, var4, var5) : !qh.am(var1) || var2.getLocation().getY() <= var1.getLocation().getY() - 0.85;
   }

   private boolean g(Player var1, Player var2, nM var3, vP var4, long var5) {
      if (var3.vG() && !var1.getWorld().isUltraWarm() && var4.dEG == vQ.NONE && var4.dHo == null && !var4.dGW && !var4.dHQ) {
         Location var7 = var1.getLocation();
         Location var8 = var2.getLocation();
         double var9 = var8.getY() - var7.getY();
         double var11 = this.h(var7, var8);
         if (!(var9 > -3.25) && !(var11 > 10.0) && qh.am(var2)) {
            if (!this.w(var1, Material.WATER_BUCKET) && this.k(var1, Material.WATER_BUCKET)) {
               this.a(var1, Material.WATER_BUCKET, 7);
            }

            return vi.a(var9, var11, true, this.w(var1, Material.WATER_BUCKET), var4.dHo == null, qh.am(var2))
               && var1.hasLineOfSight(var2)
               && this.e(var1, var2, var4, var5) != null;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private vD e(Player var1, Player var2, vP var3, long var4) {
      if (var3.dFu == null
         || var4 >= var3.dFs
         || var3.dFr == null
         || var3.dFr.getWorld() != var2.getWorld()
         || !(this.h(var3.dFr, var2.getLocation()) <= 2.25)
         || !this.aq(var3.dFu.QW())
         || !var3.dFv && !this.at(var3.dFu.QX())) {
         if (var4 < var3.dFt) {
            return null;
         } else {
            var3.dFt = var4 + 180L + Math.floorMod(var1.getEntityId() * 31L, 121L);
            var3.dFq = null;
            var3.dFu = null;
            var3.dFv = false;
            var3.dFw = 0L;
            var3.dFr = null;
            var3.dFs = 0L;
            World var6 = var1.getWorld();
            Location var7 = var2.getLocation();
            Location var8 = var1.getLocation();
            int var9 = var7.getBlockY();
            ArrayList var10 = new ArrayList();

            for (int var11 = -1; var11 <= 1; var11++) {
               for (int var12 = -3; var12 <= 3; var12++) {
                  for (int var13 = -3; var13 <= 3; var13++) {
                     if (var12 * var12 + var13 * var13 <= 9) {
                        int var14 = var7.getBlockX() + var12;
                        int var15 = var9 + var11;
                        int var16 = var7.getBlockZ() + var13;
                        if (var6.isChunkLoaded(var14 >> 4, var16 >> 4)) {
                           Block var17 = var6.getBlockAt(var14, var15, var16);
                           if (this.aq(var17) && !(var8.getY() - var17.getY() < 3.25)) {
                              double var18 = var14 + 0.5 - var7.getX();
                              double var20 = var16 + 0.5 - var7.getZ();
                              double var22 = var14 + 0.5 - var8.getX();
                              double var24 = var16 + 0.5 - var8.getZ();
                              double var26 = (var18 * var18 + var20 * var20) * 3.0 + var22 * var22 + var24 * var24 + Math.abs(var15 - var9) * 1.5;
                              var10.add(new vF(var17, var26));
                           }
                        }
                     }
                  }
               }
            }

            var10.sort(Comparator.comparingDouble(vF::Dk));
            int var28 = 0;

            for (vF var30 : var10) {
               if (var28++ >= 20) {
                  break;
               }

               Location var31 = this.r(var1, var30.JI());
               if (var31 != null) {
                  vD var32 = this.e(var31, var30.JI());
                  if (var32 != null) {
                     var3.dFq = var30.JI();
                     var3.dFu = var32;
                     var3.dFr = var7.clone();
                     var3.dFs = var4 + 4000L;
                     return var32;
                  }
               }
            }

            return null;
         }
      } else {
         return var3.dFu;
      }
   }

   private Location r(Player var1, Block var2) {
      Location var3 = var1.getLocation();
      Vector var4 = var2.getLocation().add(0.5, 0.0, 0.5).toVector().subtract(var3.toVector()).setY(0.0);
      double var5 = var4.length();
      if (var5 < 0.75) {
         return null;
      } else {
         var4.normalize();
         double var7 = Math.min(8.5, var5 - 0.2);
         Location var9 = this.at(var3) ? var3.clone() : null;

         for (double var10 = 0.25; var10 <= var7; var10 += 0.25) {
            Location var12 = var3.clone().add(var4.clone().multiply(var10));
            var12.setY(var3.getY());
            if (!this.au(var12)) {
               return null;
            }

            if (!this.at(var12)) {
               if (var9 == null) {
                  return null;
               }

               Location var13 = var9.clone().subtract(var4.clone().multiply(0.1));
               return this.at(var13) ? var13 : var9;
            }

            var9 = var12;
         }

         return null;
      }
   }

   private boolean at(Location var1) {
      if (var1 != null && var1.getWorld() != null && this.au(var1)) {
         Block var2 = var1.clone().add(0.0, -0.12, 0.0).getBlock();
         return var2.getType().isSolid() && !this.ag(var2.getType());
      } else {
         return false;
      }
   }

   private boolean au(Location var1) {
      World var2 = var1.getWorld();
      if (var2 != null && var2.isChunkLoaded(var1.getBlockX() >> 4, var1.getBlockZ() >> 4)) {
         double[] var3 = new double[]{-0.28, 0.0, 0.28};

         for (double var7 : var3) {
            for (double var12 : var3) {
               for (double var17 : new double[]{0.05, 0.9, 1.7}) {
                  Block var19 = var1.clone().add(var7, var17, var12).getBlock();
                  Material var20 = var19.getType();
                  if (!var19.isPassable()
                     || var19.isLiquid()
                     || var20 == Material.COBWEB
                     || var20 == Material.POWDER_SNOW
                     || var20 == Material.FIRE
                     || var20 == Material.SOUL_FIRE) {
                     return false;
                  }
               }
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private vD e(Location var1, Block var2) {
      for (boolean var6 : new boolean[]{true, false}) {
         int var7 = this.a(var1.getY(), var2.getY(), var6);
         if (var7 > 0) {
            Vector var8 = var2.getLocation().add(0.5, 0.0, 0.5).toVector().subtract(var1.toVector()).setY(0.0);
            double var9 = var8.length();
            if (!(var9 < 0.05)) {
               double var11 = this.dI(var7);
               double var13 = var9 / var11;
               double var15 = var6 ? 0.36 : 0.285;
               if (!(var13 < 0.055) && !(var13 > var15)) {
                  Vector var17 = var8.normalize().multiply(var13).setY(var6 ? 0.42 : 0.0);
                  if (this.a(var1, var2, var17, var7)) {
                     return new vD(var2, var1.clone(), var17, var7, var6);
                  }
               }
            }
         }
      }

      return null;
   }

   private double dI(int var1) {
      double var2 = 1.0;
      double var4 = 0.0;

      for (int var6 = 0; var6 < var1; var6++) {
         var4 += var2;
         var2 = var2 * 0.91 * 0.6 + 0.4;
      }

      return var4;
   }

   private int a(double var1, double var3, boolean var5) {
      double var6 = var1;
      double var8 = var5 ? 0.42 : 0.0;

      for (int var10 = 1; var10 <= 64; var10++) {
         var6 += var8;
         if (var10 >= 3 && var6 <= var3 + 0.04) {
            return var10;
         }

         var8 = (var8 - 0.08) * 0.98;
      }

      return -1;
   }

   private boolean a(Location var1, Block var2, Vector var3, int var4) {
      Location var5 = var1.clone();
      Vector var6 = var3.clone();
      Vector var7 = var3.clone().setY(0.0);

      for (int var8 = 1; var8 <= var4; var8++) {
         var5.add(var6);
         if (var8 < var4 && !this.au(var5)) {
            return false;
         }

         var6.setX(var6.getX() * 0.91 * 0.6 + var7.getX() * 0.4);
         var6.setZ(var6.getZ() * 0.91 * 0.6 + var7.getZ() * 0.4);
         var6.setY((var6.getY() - 0.08) * 0.98);
      }

      return var5.getWorld() == var2.getWorld() && var5.getBlockX() == var2.getX() && var5.getBlockZ() == var2.getZ();
   }

   private void a(ud var1, Player var2, nM var3, vP var4, vD var5, boolean var6, long var7) {
      boolean var9 = qh.am(var2);
      if (!var4.dFv) {
         double var15 = this.h(var2.getLocation(), var5.QX());
         if (var15 > 0.7) {
            tU var16 = this.dDc.a(var2, var5.QX(), var4.dEb, tV.UHC, var7);
            if (!var16.NJ()) {
               this.o(var4);
               var4.dFt = Math.min(var4.dFt, var7 + 100L);
            } else {
               this.a(var1, var2, var3, var4, var16, var6, var7);
            }
         } else if (var15 > 0.14) {
            this.a(var1, var2, var4, var5.QX(), var15, var7);
         } else {
            this.a(var1, var2, var4, var5, var7);
         }
      } else if (var9 && var7 - var4.dFw <= 250L) {
         this.a(var1, var2, var4, var5, var7);
      } else if (var9) {
         this.o(var4);
      } else {
         this.ai(var1);
         this.b(var1, var4, var7);
         var1.NX().cancelNavigation();
         Vector var10 = var5.QW().getLocation().add(0.5, 0.0, 0.5).toVector().subtract(var2.getLocation().toVector()).setY(0.0);
         if (var10.lengthSquared() > 1.0E-5) {
            var10.normalize();
            Vector var11 = var2.getVelocity();
            double var12 = Math.sqrt(var5.QY().getX() * var5.QY().getX() + var5.QY().getZ() * var5.QY().getZ());
            Vector var14 = var10.multiply(var12);
            var11.setX(var11.getX() * 0.6 + var14.getX() * 0.4);
            var11.setZ(var11.getZ() * 0.6 + var14.getZ() * 0.4);
            this.c(var11, 0.36);
            var2.setVelocity(var11);
         }

         var2.setSprinting(true);
         var2.setJumping(false);
      }
   }

   private void a(ud var1, Player var2, vP var3, Location var4, double var5, long var7) {
      this.ai(var1);
      this.b(var1, var3, var7);
      var1.NX().cancelNavigation();
      Vector var9 = var4.toVector().subtract(var2.getLocation().toVector()).setY(0.0);
      if (!(var9.lengthSquared() < 1.0E-6)) {
         double var10 = Math.min(0.16, Math.max(0.055, var5 * 0.48));
         var9.normalize().multiply(var10);
         Vector var12 = var2.getVelocity();
         var12.setX(var9.getX());
         var12.setZ(var9.getZ());
         var2.setSneaking(false);
         var2.setJumping(false);
         var2.setSprinting(true);
         var2.setVelocity(var12);
      }
   }

   private void a(ud var1, Player var2, vP var3, vD var4, long var5) {
      this.ai(var1);
      this.b(var1, var3, var5);
      var1.NX().cancelNavigation();
      Vector var7 = var2.getVelocity();
      var7.setX(var4.QY().getX());
      var7.setZ(var4.QY().getZ());
      if (var4.NL()) {
         var7.setY(Math.max(0.42, var7.getY()));
      }

      var2.setSprinting(true);
      var2.setJumping(var4.NL());
      var2.setVelocity(var7);
      var3.dFv = true;
      if (var3.dFw == 0L) {
         var3.dFw = var5;
      }
   }

   private void o(vP var1) {
      var1.dFu = null;
      var1.dFq = null;
      var1.dFr = null;
      var1.dFs = 0L;
      var1.dFv = false;
      var1.dFw = 0L;
      var1.dFo = 0L;
   }

   private void a(ud var1, Player var2, nM var3, vP var4, tU var5, boolean var6, long var7) {
      long var9 = var3.cee ? var7 - var3.cef : Long.MAX_VALUE;
      if (!vl.e0(var9)) {
         this.ai(var1);
         this.b(var1, var4, var7);
         var1.NX().cancelNavigation();
         var2.setJumping(false);
         boolean var11 = qh.am(var2);
         Vector var12 = var2.getVelocity();
         if (!var5.NJ()) {
            if (var11) {
               var12.setX(var12.getX() * 0.35);
               var12.setZ(var12.getZ() * 0.35);
               var2.setVelocity(var12);
            }

            var2.setSprinting(false);
         } else {
            boolean var13 = var3.cdG;
            boolean var14 = var2.isSneaking();
            double var15 = var5.NM() ? 0.19 : (!var6 && !var5.NN() ? 0.24 : 0.205);
            if (var13) {
               var15 *= 0.2;
            }

            if (var14) {
               var15 *= 0.3;
            }

            Vector var17 = var5.NK().multiply(var15);
            if (var11 && var9 >= 420L) {
               double var20 = var5.NN() ? 0.9 : 0.82;
               var12.setX(var12.getX() * (1.0 - var20) + var17.getX() * var20);
               var12.setZ(var12.getZ() * (1.0 - var20) + var17.getZ() * var20);
            } else {
               double var18 = var9 < 420L ? 0.1 : 0.07;
               var12.setX(var12.getX() * (1.0 - var18) + var17.getX() * var18);
               var12.setZ(var12.getZ() * (1.0 - var18) + var17.getZ() * var18);
            }

            this.c(var12, var11 ? var15 : (var9 < 420L ? 0.48 : 0.3));
            if (var11 && var5.NL() && var7 - var4.dFm >= 350L) {
               var12.setY(Math.max(0.42, var12.getY()));
               var4.dFm = var7;
               var2.setJumping(true);
            }

            var2.setVelocity(var12);
            var2.setSprinting(!var13 && !var14 && vq.a(var15, var6, var5.NN(), var5.NM()));
         }
      }
   }

   private void a(ud var1, Player var2, Player var3, nM var4, vP var5, vH var6, long var7, double var9) {
      long var11 = var4.cee ? var7 - var4.cef : Long.MAX_VALUE;
      if (!vl.e0(var11)) {
         boolean var13 = this.a(var2, var5, var7);
         if (var13 && (var6 == vH.RETREAT || var6 == vH.BAIT || var6 == vH.RANGED_STRAFE)) {
            double var14 = this.b(var5, var2, var3);
            var6 = var14 < 1.75 ? vH.FLANK : vH.APPROACH;
         }

         if (var13) {
            var9 = Math.max(0.92, var9);
         }

         this.ai(var1);
         this.b(var1, var5, var7);
         var1.NX().cancelNavigation();
         if (this.z0(var2)) {
            this.a(var1, var2, var3, var4, var5, var6, var7);
         } else {
            var2.setJumping(false);
            boolean var50 = var5.dEG == vQ.LOAD_CROSSBOW && (var6 == vH.RANGED_STRAFE || var6 == vH.RETREAT || var6 == vH.STILL)
               || var6 == vH.PROJECTILE_DODGE
               || var5.dHi == vS.AIM_LAVA
               || this.h(var5, var7)
               || var5.dGk > 0L
               || var13;
            if ((
                  var50
                     || var7 >= var5.dFe
                     || var5.dFd == vH.STILL
                     || var6 == vH.STILL
                     || var6 == vH.RETREAT
                     || var6 == vH.APPROACH && var4.vA() >= 2 && var5.dFd == vH.BAIT
               )
               && (var5.dFd != var6 || var7 >= var5.dFe)) {
               if (var7 >= var5.dFk && var5.dDZ.nextDouble() < var5.dDY.bd(0.27)) {
                  var5.dFi *= -1;
               } else if (var5.dFi != var5.dDY.QL() && var7 >= var5.dFk && var5.dDZ.nextDouble() < var5.dDY.bd(0.18)) {
                  var5.dFi = var5.dDY.QL();
               }

               var5.dFd = var6;
               var5.dFe = var7 + var5.dDY.c1(vl.c(var4.vz(), var5.dDZ.nextDouble()));
            }

            vH var15 = !var50 && var6 != vH.RETREAT && var6 != vH.STILL && (var6 != vH.APPROACH || var4.vA() < 2) ? var5.dFd : var6;
            Location var16 = this.a(var5, var3, vU.MELEE, 0L, false);
            if (var16 == null) {
               var16 = var3.getLocation();
            }

            Vector var17 = var16.toVector().subtract(var2.getLocation().toVector()).setY(0.0);
            if (var17.lengthSquared() < 1.0E-5) {
               var17 = var2.getLocation().getDirection().setY(0.0);
            }

            var17.normalize();
            Vector var18 = var2.getEyeLocation().getDirection().setY(0.0);
            if (var18.lengthSquared() < 1.0E-5) {
               var18 = var17.clone();
            }

            var18.normalize();
            Vector var19 = new Vector(-var18.getZ(), 0.0, var18.getX()).multiply(var5.dFi);
            double var20 = this.h(var2.getLocation(), var16);
            double var22 = var5.dFl + vl.dx(var4.vA());
            vG var24 = this.a(this.a(var15, var20 - var22), var15, var4);
            double var25 = var24.GA();
            double var27 = var24.Gw() * var5.dDY.QN() * vl.dw(var4.vz());
            boolean var29 = var24.GB();
            if (var7 < var5.dFn) {
               var29 = false;
            }

            boolean var30 = var4.cdG || var5.dEG == vQ.LOAD_CROSSBOW || var5.dEG == vQ.DRAW_BOW || var5.dEG == vQ.EAT_GAPPLE;
            boolean var31 = var2.isSneaking();
            if (var30) {
               var29 = false;
            }

            if (var31) {
               var29 = false;
            }

            Vector var32 = var18.clone().multiply(var25).add(var19.clone().multiply(var27));
            if (var32.lengthSquared() > 1.0) {
               var32.normalize();
            }

            Vector var33 = var25 < -0.25 ? var17.clone().multiply(-1.0) : null;
            if (var33 != null && var32.dot(var33) < 0.0) {
               Vector var34 = new Vector(-var17.getZ(), 0.0, var17.getX()).multiply(var5.dFi);
               var32 = var17.clone().multiply(var25).add(var34.multiply(var27));
               if (var32.lengthSquared() > 1.0) {
                  var32.normalize();
               }
            }

            double var53 = var29 ? 0.2806 : 0.21585;
            if (var30) {
               var53 *= 0.2;
            }

            if (var31) {
               var53 *= 0.3;
            }

            double var36 = Math.max(0.0, Math.min(1.0, var9));
            Vector var38 = var32.multiply(var53);
            boolean var39 = this.bW(var2);
            boolean var40 = false;
            boolean var41;
            if (var38.lengthSquared() > 1.0E-6 && (var33 != null || var39 || !this.o(var2, var38))) {
               var40 = true;
               Location var42 = var2.getLocation().add(var38.clone().setY(0.0).normalize().multiply(6.0));
               tU var43 = var33 == null ? this.dDc.a(var2, var42, var5.dEb, tV.UHC, var7) : this.dDc.a(var2, var42, var33, var5.dEb, tV.UHC, var7);
               if (var43.NJ()) {
                  if (var43.NM()) {
                     var53 = Math.min(var53, 0.19);
                  } else if (var39 || var43.NN()) {
                     var53 = Math.min(var53, 0.205);
                  }

                  var38 = var43.NK().multiply(var53);
                  var41 = var43.NL() || this.m(var2, var38);
                  if (var39 || var43.NN() || var43.NM()) {
                     var29 = false;
                  }
               } else {
                  var38.zero();
                  var41 = false;
                  var29 = false;
               }
            } else {
               var41 = this.m(var2, var38);
            }

            if (!var40 && !var41 && !this.o(var2, var38)) {
               int var54 = -var5.dFi;
               var19 = var19.multiply(-1.0);
               var32 = var18.clone().multiply(var25).add(var19.clone().multiply(var27));
               if (var32.lengthSquared() > 1.0) {
                  var32.normalize();
               }

               var38 = var32.multiply(var53);
               var41 = this.m(var2, var38);
               if (!var41 && !this.o(var2, var38)) {
                  boolean var57 = var15 == vH.RETREAT || var20 < 1.9;
                  Vector var44 = var17.clone().multiply(var57 ? -var53 : var53);
                  if (!this.m(var2, var44) && !this.o(var2, var44)) {
                     Vector var45 = new Vector(-var17.getZ(), 0.0, var17.getX());
                     Vector var46 = var45.clone().multiply(var5.dFj * var53);
                     Vector var47 = var46.clone().multiply(-1.0);
                     Vector var48 = this.m(var2, var46) || this.o(var2, var46) ? var46 : (!this.m(var2, var47) && !this.o(var2, var47) ? null : var47);
                     if (var48 != null) {
                        var38 = var48;
                        var25 = 0.0;
                        var29 = false;
                        var41 = this.m(var2, var48);
                        int var49 = var48.dot(var45) >= 0.0 ? 1 : -1;
                        var5.dFi = var49;
                        var5.dFj = var49;
                        var5.dFk = var7 + 550L;
                     } else {
                        var38.zero();
                        var29 = false;
                     }
                  } else {
                     var38 = var44;
                     var25 = var57 ? -1.0 : 1.0;
                     var29 = !var57;
                     var41 = this.m(var2, var44);
                  }
               } else {
                  var5.dFi = var54;
                  var5.dFj = var54;
                  var5.dFk = var7 + 550L;
               }
            }

            if (var20 < 1.7 + var22 && qh.am(var2)) {
               double var55 = var38.dot(var17);
               if (var55 > 0.0) {
                  var38.subtract(var17.clone().multiply(var55));
                  var29 = false;
               }
            }

            boolean var56 = qh.am(var2);
            Vector var58 = var2.getVelocity();
            if (var56 && var11 >= 420L) {
               if (var38.lengthSquared() < 1.0E-6) {
                  var58.setX(var58.getX() * 0.58);
                  var58.setZ(var58.getZ() * 0.58);
               } else {
                  double var60 = 0.72 + var36 * 0.28;
                  var58.setX(var58.getX() * (1.0 - var60) + var38.getX() * var60);
                  var58.setZ(var58.getZ() * (1.0 - var60) + var38.getZ() * var60);
               }

               if (var20 < 1.7 + var22) {
                  double var61 = var58.clone().setY(0.0).dot(var17);
                  if (var61 > 0.0) {
                     var58.subtract(var17.clone().multiply(var61));
                  }
               }

               this.c(var58, var53);
            } else {
               double var59 = var11 < 420L ? 0.1 : 0.06;
               var58.setX(var58.getX() * (1.0 - var59) + var38.getX() * var59);
               var58.setZ(var58.getZ() * (1.0 - var59) + var38.getZ() * var59);
               this.c(var58, var11 < 420L ? 0.48 : 0.3);
            }

            if (var56 && var41 && var7 - var5.dFm >= 350L) {
               var58.setY(0.42);
               var5.dFm = var7;
               var2.setJumping(true);
            }

            var2.setVelocity(var58);
            var2.setSprinting(var29 && var25 > 0.0);
         }
      }
   }

   private void a(ud var1, Player var2, Player var3, nM var4, vP var5, vH var6, long var7) {
      this.b(var1, var5, var7);
      var1.NX().cancelNavigation();
      this.ai(var1);
      var4.ceY = qi.g1(var2);
      Location var9 = var2.getLocation();
      Location var10 = this.a(var5, var3, vU.MELEE, 0L, false);
      if (var10 == null) {
         var10 = var3.getLocation();
      }

      Vector var11 = var10.toVector().subtract(var9.toVector()).setY(0.0);
      if (var11.lengthSquared() < 1.0E-5) {
         var11 = var9.getDirection().setY(0.0);
      }

      if (var11.lengthSquared() < 1.0E-5) {
         var11 = new Vector(0.0, 0.0, 1.0);
      }

      var11.normalize();
      Vector var12 = var2.getEyeLocation().getDirection().setY(0.0);
      if (var12.lengthSquared() < 1.0E-5) {
         var12 = var11.clone();
      }

      var12.normalize();
      Vector var13 = new Vector(-var12.getZ(), 0.0, var12.getX()).multiply(var5.dFi);
      double var14 = this.h(var9, var10);
      double var16 = var5.dFl + vl.dx(var4.vA());
      vG var18 = this.a(this.a(var6, var14 - var16), var6, var4);
      boolean var19 = var4.cdG || var5.dEG == vQ.LOAD_CROSSBOW || var5.dEG == vQ.DRAW_BOW || var5.dEG == vQ.EAT_GAPPLE;
      qi.a(var1, var2, var10, var4, new qj(var18.GA(), var18.Gw(), var18.GB()), var5.dFi, var5.dDY.QN() * vl.dw(var4.vz()), var19, var7);
      var5.dFf = var7;
   }

   private void s(ud var1, Player var2, Player var3, nM var4, long var5) {
      if (var1 != null && var2 != null && var3 != null && var4 != null && var4.vy() && this.ap(var2, var3) && qi.g1(var2)) {
         if (this.dDa.BC() == null || !this.dDa.BC().cy(var1.mY())) {
            vP var7 = this.dDd.get(var1.mY());
            if (var7 != null && var7.dFf != var5) {
               vH var8 = var7.dFd == null ? vH.APPROACH : var7.dFd;
               if (var8 == vH.STILL && var7.dEG == vQ.NONE && var3.getLocation().getY() - var2.getLocation().getY() > 0.65) {
                  var8 = vH.APPROACH;
               }

               this.a(var1, var2, var3, var4, var7, var8, var5);
            }
         }
      }
   }

   private vG a(vH var1, double var2) {
      return switch (var1) {
         case STILL -> new vG(0.0, 0.0, false);
         case APPROACH -> var2 < 1.7
            ? new vG(-0.82, 0.62, false)
            : (var2 < 2.2 ? new vG(-0.42, 0.88, false) : (var2 < 2.7 ? new vG(0.04, 0.96, false) : new vG(1.0, 0.24, true)));
         case BAIT -> var2 < 4.8 ? new vG(-1.0, 0.55, false) : (var2 > 6.3 ? new vG(1.0, 0.25, true) : new vG(0.0, 0.85, false));
         case STRAFE -> var2 > 2.75 ? new vG(0.82, 0.55, false) : (var2 < 2.15 ? new vG(-0.72, 0.7, false) : new vG(0.12, 0.92, false));
         case RETREAT, RANGED_STRAFE -> new vG(-1.0, 0.45, false);
         case FLANK -> var2 < 1.7
            ? new vG(-0.82, 0.68, false)
            : (var2 < 2.2 ? new vG(-0.46, 1.0, false) : (var2 < 2.7 ? new vG(0.02, 1.0, false) : new vG(0.34, 1.0, false)));
         case PROJECTILE_DODGE -> new vG(0.1, 1.0, false);
      };
   }

   private vG a(vG var1, vH var2, nM var3) {
      if (var2 != vH.APPROACH && var2 != vH.STRAFE && var2 != vH.FLANK) {
         return var1;
      } else {
         int var4 = var3.vA();
         double var5 = Math.max(-1.0, Math.min(1.0, var1.GA() + vl.dy(var4)));
         double var7 = Math.max(-1.0, Math.min(1.0, var1.Gw() * vl.dz(var4)));
         boolean var9 = var1.GB() || var4 >= 3 && var5 >= 0.82;
         return new vG(var5, var7, var9);
      }
   }

   private boolean m(Player var1, Vector var2) {
      if (!(var2.lengthSquared() < 1.0E-6) && qh.am(var1)) {
         if (!var1.getLocation().add(0.0, 2.0, 0.0).getBlock().isPassable()) {
            return false;
         } else {
            Location var3 = var1.getLocation().add(var2.clone().normalize().multiply(0.75));
            return var3.getBlock().getType().isSolid()
               && !var3.clone().add(0.0, 1.0, 0.0).getBlock().getType().isSolid()
               && !var3.clone().add(0.0, 2.0, 0.0).getBlock().getType().isSolid();
         }
      } else {
         return false;
      }
   }

   private boolean n(Player var1, Vector var2) {
      if (var2.lengthSquared() < 1.0E-5) {
         return true;
      } else {
         Location var3 = var1.getLocation().add(var2.clone().normalize().multiply(0.75));
         Material var4 = var3.getBlock().getType();
         Material var5 = var3.clone().add(0.0, 1.0, 0.0).getBlock().getType();
         Material var6 = var3.clone().add(0.0, -0.35, 0.0).getBlock().getType();
         if (var4.isSolid() || var5.isSolid() || this.ag(var4) || this.ag(var6)) {
            return false;
         } else if (var6.isSolid()) {
            return true;
         } else {
            Material var7 = var3.clone().add(0.0, -1.35, 0.0).getBlock().getType();
            return var7.isSolid() && !this.ag(var7);
         }
      }
   }

   private boolean o(Player var1, Vector var2) {
      if (this.n(var1, var2) && !(var2.lengthSquared() < 1.0E-5)) {
         Location var3 = var1.getLocation().add(var2.clone().normalize().multiply(0.75));
         return var3.getBlock().getType() != Material.COBWEB && var3.clone().add(0.0, 1.0, 0.0).getBlock().getType() != Material.COBWEB;
      } else {
         return var2.lengthSquared() < 1.0E-5;
      }
   }

   private boolean bW(Player var1) {
      Block var2 = var1.getLocation().getBlock();
      Block var3 = var2.getRelative(BlockFace.UP);
      int var4 = 0;

      for (BlockFace var8 : dCZ) {
         if (!var2.getRelative(var8).isPassable() || !var3.getRelative(var8).isPassable()) {
            var4++;
         }
      }

      return var4 >= 2;
   }

   private boolean ag(Material var1) {
      return var1 == Material.LAVA
         || var1 == Material.FIRE
         || var1 == Material.SOUL_FIRE
         || var1 == Material.CACTUS
         || var1 == Material.SWEET_BERRY_BUSH
         || var1 == Material.POWDER_SNOW
         || var1 == Material.MAGMA_BLOCK;
   }

   private void ag(ud var1, Player var2, Player var3, nM var4, vP var5, long var6) {
      if (this.z0(var2)) {
         this.a(var1, var2, var3, var4, var5, vH.APPROACH, var6);
         Location var13 = this.b(var2, var3, var5, 2);
         if (var13 != null) {
            var5.dDW.a(var2, var13, var4.vz(), var6, vo.MELEE);
         }
      } else {
         boolean var8 = (var5.dEk == null || var5.dEk.Rg()) && this.i(var2, var3);

         double var9 = switch (var4.vA()) {
            case 0 -> 0.86;
            case 1 -> 0.92;
            case 2 -> 0.97;
            default -> 1.0;
         };
         Location var11 = this.a(var5, var3, var8 ? 2 : 0);
         this.a(var1, var2, var3, var4, var5, var11, var8, var6, var9);
         if (var8) {
            Location var12 = this.b(var2, var3, var5, 1);
            if (var12 != null) {
               var5.dDW.a(var2, var12, var4.vz(), var6, vo.MELEE);
            }
         }
      }
   }

   private void a(ud var1, Player var2, Player var3, nM var4, vP var5, Location var6, boolean var7, long var8, double var10) {
      this.ai(var1);
      var1.NX().cancelNavigation();
      if (var6 != null && var6.getWorld() != null && var6.getWorld().equals(var2.getWorld())) {
         tU var12 = this.dDc.a(var2, var6, var5.dEb, tV.UHC, var8);
         if (var7 && var12.NI()) {
            this.i(var2, var5, var8);
            var5.dEu = true;
            this.a(var1, var2, var3, var4, var5, vH.APPROACH, var8, var10);
         } else {
            var5.dEu = false;
            this.a(var2, var4, var5, var12, var8, var10);
         }
      } else {
         this.a(var1, var2, var3, var4, var5, vH.FLANK, var8, 0.58);
      }
   }

   private void a(Player var1, nM var2, vP var3, tU var4, long var5, double var7) {
      long var9 = var2.cee ? var5 - var2.cef : Long.MAX_VALUE;
      if (!vl.e0(var9)) {
         var1.setJumping(false);
         Vector var11 = var4.NK();
         boolean var12 = var2.cdG || var3.dEG == vQ.LOAD_CROSSBOW || var3.dEG == vQ.DRAW_BOW || var3.dEG == vQ.EAT_GAPPLE;
         boolean var13 = var1.isSneaking();
         double var14 = 0.2806 * Math.max(0.82, Math.min(1.0, var7));
         if (var12) {
            var14 *= 0.2;
         }

         if (var13) {
            var14 *= 0.3;
         }

         Vector var16 = var1.getVelocity();
         boolean var17 = qh.am(var1);
         if (!var4.NJ()) {
            if (var17) {
               var16.setX(var16.getX() * 0.45);
               var16.setZ(var16.getZ() * 0.45);
               var1.setVelocity(var16);
            }

            var1.setSprinting(false);
         } else {
            Vector var18 = var11.multiply(var14);
            if (var17 && var9 >= 420L) {
               double var21 = 0.82 + Math.max(0.0, Math.min(1.0, var7)) * 0.18;
               var16.setX(var16.getX() * (1.0 - var21) + var18.getX() * var21);
               var16.setZ(var16.getZ() * (1.0 - var21) + var18.getZ() * var21);
            } else {
               double var19 = var9 < 420L ? 0.1 : 0.07;
               var16.setX(var16.getX() * (1.0 - var19) + var18.getX() * var19);
               var16.setZ(var16.getZ() * (1.0 - var19) + var18.getZ() * var19);
            }

            this.c(var16, var17 ? var14 : (var9 < 420L ? 0.48 : 0.3));
            if (var17 && var4.NL() && var5 - var3.dFm >= 350L) {
               var16.setY(Math.max(0.42, var16.getY()));
               var3.dFm = var5;
               var1.setJumping(true);
            }

            var1.setVelocity(var16);
            var1.setSprinting(!var12 && !var13);
         }
      }
   }

   private void i(Player var1, vP var2, long var3) {
      if (var3 >= var2.dEx) {
         Location var5 = var1.getLocation();
         if (var2.dEu && var2.dEv != null && var2.dEv.getWorld() != null && var2.dEv.getWorld().equals(var5.getWorld())) {
            long var6 = var3 - var2.dEw;
            double var8 = var5.getX() - var2.dEv.getX();
            double var10 = var5.getZ() - var2.dEv.getZ();
            double var12 = var8 * var8 + var10 * var10;
            if (vq.a(var6, var12, qh.am(var1))) {
               int var14 = var2.dFj == 0 ? -var2.dFi : -var2.dFj;
               if (var14 == 0) {
                  var14 = 1;
               }

               var2.dFi = var14;
               var2.dFj = var14;
               var2.dFk = var3 + 550L;
               var2.dEx = var3 + 700L;
               var2.dEv = var5;
               var2.dEw = var3;
            } else {
               if (var6 >= 700L) {
                  var2.dEv = var5;
                  var2.dEw = var3;
               }
            }
         } else {
            var2.dEv = var5;
            var2.dEw = var3;
         }
      }
   }

   private void a(ud var1, vP var2, long var3) {
      var1.NX().cancelNavigation();
      this.dDc.a(var2.dEb);
      var2.dEu = false;
      var2.dEv = null;
      var2.dEw = 0L;
      var2.dEx = 0L;
   }

   private void b(ud var1, vP var2, long var3) {
      if (var1.NX().isNavigating()) {
         var1.NX().cancelNavigation();
      }
   }

   private void ai(ud var1) {
      ub var2 = var1.ah(ub.class);
      if (var2 != null && var2.getFollowing() != null) {
         var2.follow(null);
      }
   }

   private Block a(Player var1, vP var2, Player var3, Material var4) {
      if (var1 != null && var2.dEk != null && var2.dEk.Rg()) {
         BoundingBox var5 = this.i(var3, var2);
         Vector var6 = this.c(var2);
         var6.setY(Math.max(-0.32, Math.min(0.32, var6.getY())));
         Vector var7 = var2.dEs.clone().setY(0.0);
         int var8 = this.a(var2, var4, var2.dEd);
         int var9 = var2.dEa.g0(var2.dEd);
         int var10 = Math.max(0, var8 - 1 - var9);
         int var11 = Math.min(10, var8 + (var4 == Material.COBWEB ? 3 : 2) + var9);
         ArrayList var12 = new ArrayList();
         HashSet var13 = new HashSet();

         for (int var14 = var10; var14 <= var11; var14++) {
            BoundingBox var15 = this.a(var3.getWorld(), var5, var6, var7, var14);
            int var16 = (int)Math.floor(var15.getMinY() + 0.06);
            int var17 = (int)Math.floor(var15.getMinX() + 1.0E-6);
            int var18 = (int)Math.floor(var15.getMaxX() - 1.0E-6);
            int var19 = (int)Math.floor(var15.getMinZ() + 1.0E-6);
            int var20 = (int)Math.floor(var15.getMaxZ() - 1.0E-6);

            for (int var21 = var17; var21 <= var18; var21++) {
               for (int var22 = var19; var22 <= var20; var22++) {
                  Block var23 = var3.getWorld().getBlockAt(var21, var16, var22);
                  if (var13.add(this.ap(var23))) {
                     var12.add(var23);
                  }
               }
            }
         }

         Block var32 = null;
         double var33 = Double.NEGATIVE_INFINITY;
         BoundingBox var34 = var1.getBoundingBox().clone().expand(0.035, 0.0, 0.035);

         for (Block var36 : var12) {
            if (this.ai(var36.getType()) && (var4 != Material.LAVA || this.dDb.av(var36)) && this.dDb.s(var1, var36) != null) {
               BoundingBox var37 = this.ar(var36);
               if (!var34.overlaps(var37)) {
                  double var38 = 0.0;

                  for (int var40 = var10; var40 <= var11; var40++) {
                     BoundingBox var24 = this.a(var3.getWorld(), var5, var6, var7, var40);
                     double var25 = this.e(var24);
                     if (!(var25 <= 1.0E-9)) {
                        double var27 = this.b(var24, var37) / var25;
                        int var29 = var40 - var8;

                        double var30 = switch (var29) {
                           case -1 -> 0.72;
                           case 0 -> 1.12;
                           case 1 -> 1.3;
                           case 2 -> 1.02;
                           default -> 0.68 / (1.0 + Math.max(0, Math.abs(var29) - 2) * 0.42);
                        };
                        var38 += var27 * var30;
                     }
                  }

                  if (var36.getRelative(0, -1, 0).getType().isSolid()) {
                     var38 += 0.16;
                  }

                  var38 -= this.a(var1.getEyeLocation(), var36) * 0.025;
                  if (var38 > var33) {
                     var32 = var36;
                     var33 = var38;
                  }
               }
            }
         }

         return var33 >= 0.1 ? var32 : null;
      } else {
         return null;
      }
   }

   private int a(vP var1, Material var2, long var3) {
      long var5 = var2 == Material.COBWEB ? 75L : 65L;
      long var7 = var5;
      if (var1.dGQ != vR.NONE && var1.dGS > 0L) {
         var7 = Math.max(var5, Math.max(0L, var1.dGS - var3) + 50L);
      }
      vU var9 = switch (var2) {
         case COBWEB -> vU.COBWEB;
         case WATER -> vU.WATER;
         default -> vU.LAVA;
      };
      return var1.dEa.b(var9, this.b(var1, var3), var7, this.b(var1), false, var3);
   }

   private long p(vP var1) {
      return var1 != null && var1.dGQ != vR.NONE && var1.dGS > 0L ? Math.max(50L, var1.dGS - var1.dEd + 50L) : 50L;
   }

   private BoundingBox a(World var1, BoundingBox var2, Vector var3, Vector var4, int var5) {
      double var6 = var5 <= 1 ? 0.0 : 0.04 * var5 * (var5 - 1);
      double var8 = 0.0;
      double var10 = 0.0;
      double var12 = var3.getX();
      double var14 = var3.getZ();
      double var16 = Math.sqrt(var12 * var12 + var14 * var14);
      double var18 = Math.max(0.34, Math.min(1.0, var16 + 0.16));

      for (int var20 = 0; var20 < var5; var20++) {
         var8 += var12;
         var10 += var14;
         double var21 = Math.pow(0.58, var20);
         var12 += var4.getX() * var21;
         var14 += var4.getZ() * var21;
         double var23 = Math.sqrt(var12 * var12 + var14 * var14);
         if (var23 > var18) {
            double var25 = var18 / var23;
            var12 *= var25;
            var14 *= var25;
         }
      }

      Vector var36 = new Vector(var8, var3.getY() * var5 - var6, var10);
      BoundingBox var37 = var2.clone().shift(var36);
      if (var1 != null && !(var37.getMinY() >= var2.getMinY())) {
         double var22 = Double.NEGATIVE_INFINITY;
         int var24 = (int)Math.floor(var37.getMinX() + 1.0E-6);
         int var38 = (int)Math.floor(var37.getMaxX() - 1.0E-6);
         int var26 = (int)Math.floor(var37.getMinZ() + 1.0E-6);
         int var27 = (int)Math.floor(var37.getMaxZ() - 1.0E-6);
         int var28 = (int)Math.floor(var2.getMinY() + 0.1);
         int var29 = (int)Math.floor(var37.getMinY() - 0.15);

         for (int var30 = var24; var30 <= var38; var30++) {
            for (int var31 = var26; var31 <= var27; var31++) {
               for (int var32 = var28; var32 >= var29; var32--) {
                  Block var33 = var1.getBlockAt(var30, var32, var31);
                  if (var33.getType().isSolid()) {
                     double var34 = var33.getBoundingBox().getMaxY();
                     if (var34 > var37.getMinY() - 0.02 && var34 <= var2.getMinY() + 0.1) {
                        var22 = Math.max(var22, var34);
                     }
                  }
               }
            }
         }

         if (var22 > var37.getMinY()) {
            var37.shift(0.0, var22 - var37.getMinY(), 0.0);
         }

         return var37;
      } else {
         return var37;
      }
   }

   private BoundingBox ar(Block var1) {
      return new BoundingBox(var1.getX(), var1.getY(), var1.getZ(), var1.getX() + 1.0, var1.getY() + 1.0, var1.getZ() + 1.0);
   }

   private double e(BoundingBox var1) {
      return Math.max(0.0, var1.getMaxX() - var1.getMinX()) * Math.max(0.0, var1.getMaxY() - var1.getMinY()) * Math.max(0.0, var1.getMaxZ() - var1.getMinZ());
   }

   private double b(BoundingBox var1, BoundingBox var2) {
      double var3 = Math.max(0.0, Math.min(var1.getMaxX(), var2.getMaxX()) - Math.max(var1.getMinX(), var2.getMinX()));
      double var5 = Math.max(0.0, Math.min(var1.getMaxY(), var2.getMaxY()) - Math.max(var1.getMinY(), var2.getMinY()));
      double var7 = Math.max(0.0, Math.min(var1.getMaxZ(), var2.getMaxZ()) - Math.max(var1.getMinZ(), var2.getMinZ()));
      return var3 * var5 * var7;
   }

   private Block as(Block var1) {
      if (var1 == null) {
         return null;
      } else {
         Block var2 = var1.getRelative(0, 1, 0);
         return this.ai(var2.getType()) && this.dDb.av(var2) ? var2 : null;
      }
   }

   private boolean d(Block var1, Block var2) {
      return var1 != null && var2 != null && var1.getWorld().equals(var2.getWorld())
         ? var1.getX() == var2.getX() && var1.getZ() == var2.getZ() && var1.getY() == var2.getY() + 1
         : false;
   }

   private Block a(Player var1, Block var2, vP var3, long var4, double var6) {
      if (var2 == null) {
         return null;
      } else {
         Block var8 = var2.getRelative(0, 1, 0);
         return this.ai(var8.getType())
               && this.dDb.av(var8)
               && this.c(var1, var8, var6)
               && this.dDb.s(var1, var8) != null
               && !this.b(var3, vR.WEB_LAVA, var8, var4)
            ? var8
            : null;
      }
   }

   private double br(nM var1) {
      return var1 != null && var1.vA() >= 2 ? 0.82 : 1.02;
   }

   private boolean b(vP var1, Player var2) {
      if (this.c(var1, var2) != null) {
         return true;
      } else {
         Block var3 = this.a(var1, var2, 0).getBlock();
         if (var3.getType() != Material.WATER && var3.getRelative(0, 1, 0).getType() != Material.WATER) {
            for (Block var5 : this.au(var3)) {
               if (var5.getType() == Material.WATER) {
                  return true;
               }
            }

            return false;
         } else {
            return true;
         }
      }
   }

   private Block c(vP var1, Player var2) {
      ArrayList var3 = new ArrayList();
      HashSet var4 = new HashSet();
      this.a(var3, var4, var1.dIg);
      this.a(var3, var4, var1.dHg);
      this.a(var3, var4, var1.dHj);
      this.a(var3, var4, var1.dIa);
      this.a(var3, var4, this.a(var1, var2, 0).getBlock());
      Location var5 = var1.dEk == null ? null : var1.dEk.Rd();
      if (var5 != null) {
         long var6 = var1.dEd > 0L ? var1.dEd : var1.dEk.Rc();
         int var8 = var1.dEa.b(vU.WATER, this.b(var1, var6), 0L, this.b(var1), this.av(var5), var6);
         int var9 = var1.dEa.g0(var6);

         for (int var10 = Math.max(0, var8 - var9 - 1); var10 <= Math.min(10, var8 + var9 + 1); var10++) {
            Location var11 = var5.clone().add(this.a(var1, (double)var10, 4.5));
            this.a(var3, var4, var11.getBlock());
         }
      }

      for (Block var7 : var3) {
         if (var7.getType() == Material.WATER && this.at(var7)) {
            return var7;
         }
      }

      return null;
   }

   private void a(List<Block> var1, Set<String> var2, Block var3) {
      if (var3 != null) {
         ArrayList var4 = new ArrayList();
         var4.add(var3);
         var4.add(var3.getRelative(0, 1, 0));
         var4.add(var3.getRelative(0, -1, 0));
         var4.addAll(this.au(var3));

         for (Block var6 : var4) {
            if (var2.add(this.ap(var6))) {
               var1.add(var6);
            }
         }
      }
   }

   private boolean at(Block var1) {
      return !(var1.getBlockData() instanceof Levelled var2 && var2.getLevel() != var2.getMinimumLevel());
   }

   private Block d(vP var1, Player var2) {
      Block var3 = this.a(var1, var2, vU.COBWEB, this.p(var1), false).getBlock();
      Block var4 = var3.getRelative(0, 1, 0);
      if (this.ai(var4.getType())) {
         return var4;
      } else {
         return this.ai(var3.getType()) ? var3 : null;
      }
   }

   private Block e(vP var1, Player var2) {
      Block var3 = this.a(var1, var2, vU.COBWEB, this.p(var1), false).getBlock();
      Block var4 = var3.getRelative(0, 1, 0);
      if (!this.ai(var4.getType())) {
         return null;
      } else {
         for (Block var6 : this.au(var4)) {
            if (var6.getType().isSolid()) {
               return var4;
            }
         }

         return null;
      }
   }

   private Block c(vP var1, Player var2, Block var3) {
      Vector var4 = this.h(var1, var2);
      if (var4.lengthSquared() < 1.0E-4) {
         var4 = new Vector(1.0, 0.0, 0.0);
      }

      var4.normalize();
      Block var5 = var3.getWorld().getBlockAt(var3.getX() + (int)Math.round(var4.getX()), var3.getY() - 1, var3.getZ() + (int)Math.round(var4.getZ()));
      return this.ai(var5.getType()) ? var5 : null;
   }

   private Block a(Player var1, vP var2, Player var3) {
      Vector var4 = var2.dEq.clone().setY(0.0);
      if (var4.lengthSquared() < 0.01) {
         var4 = this.h(var2, var3);
      }

      var4 = this.a(var1, var2, var3, var4);
      if (var4.lengthSquared() < 0.01) {
         return null;
      } else {
         var4.normalize();
         int var5 = Math.abs(var4.getX()) >= Math.abs(var4.getZ()) ? (var4.getX() >= 0.0 ? 1 : -1) : 0;
         int var6 = var5 == 0 ? (var4.getZ() >= 0.0 ? 1 : -1) : 0;
         Block var7 = this.a(var2, var3, vU.COBWEB, this.p(var2), false).getBlock();
         Block var8 = var7.getRelative(var5, 0, var6);
         return this.ai(var8.getType()) && var8.getRelative(0, -1, 0).getType().isSolid() && this.dDb.s(var1, var8) != null ? var8 : null;
      }
   }

   private Vector a(Player var1, vP var2, Player var3, Vector var4) {
      Vector var5 = var4 == null ? new Vector() : var4.clone().setY(0.0);
      if (Math.abs(var2.dDB) < 0.35) {
         return var5;
      } else {
         Vector var6 = this.a(var2, var3, vU.MELEE, 0L, false).toVector().subtract(var1.getLocation().toVector()).setY(0.0);
         if (var6.lengthSquared() < 1.0E-6) {
            return var5;
         } else {
            var6.normalize();
            Vector var7 = new Vector(-var6.getZ(), 0.0, var6.getX()).multiply(Math.signum(var2.dDB));
            if (var5.lengthSquared() < 0.006) {
               return var7;
            } else {
               double var8 = Math.min(0.42, 0.18 + (Math.abs(var2.dDB) - 0.35) * 0.37);
               return var5.normalize().multiply(1.0 - var8).add(var7.multiply(var8));
            }
         }
      }
   }

   private Block a(vP var1, Player var2, Player var3) {
      Vector var4 = this.a(var1, var3, vU.WATER, this.p(var1), false).toVector().subtract(var2.getLocation().toVector()).setY(0.0);
      if (var4.lengthSquared() < 0.01) {
         return null;
      } else {
         Location var5 = var2.getLocation().add(var4.normalize().multiply(1.25));
         Block var6 = var5.getBlock();
         return this.ai(var6.getType()) && var6.getRelative(0, -1, 0).getType().isSolid() ? var6 : null;
      }
   }

   private Block f(Block var1, Player var2) {
      ArrayList var3 = new ArrayList();
      var3.add(var1.getRelative(0, 1, 0));
      var3.addAll(this.au(var1));
      HashSet var4 = new HashSet();

      for (Block var6 : var3) {
         String var7 = var6.getX() + ":" + var6.getY() + ":" + var6.getZ();
         if (var4.add(var7) && this.ai(var6.getType()) && this.dDb.s(var2, var6) != null) {
            return var6;
         }
      }

      return null;
   }

   private Block j(Player var1, vP var2, long var3) {
      Block var5 = var1.getLocation().getBlock();
      ArrayList var6 = new ArrayList();
      var6.add(var5);
      var6.addAll(this.au(var5));

      for (Block var8 : var6) {
         if ((var2.dII == null || var3 >= var2.dIJ || !var2.dII.equals(var8)) && this.ai(var8.getType()) && this.dDb.s(var1, var8) != null) {
            return var8;
         }
      }

      return null;
   }

   private vK bX(Player var1) {
      if (var1 != null && var1.getWorld() != null) {
         BoundingBox var2 = var1.getBoundingBox();
         double var3 = Math.max(1.0E-6, var2.getMaxX() - var2.getMinX());
         double var5 = Math.max(1.0E-6, var2.getMaxY() - var2.getMinY());
         double var7 = Math.max(1.0E-6, var2.getMaxZ() - var2.getMinZ());
         double var9 = var3 * var5 * var7;
         double var11 = Math.max(var2.getMinY() + var5 * 0.68, var1.getEyeLocation().getY() - 0.3);
         double var13 = 1.0E-7;
         int var15 = (int)Math.floor(var2.getMinX() + var13);
         int var16 = (int)Math.floor(var2.getMaxX() - var13);
         int var17 = (int)Math.floor(var2.getMinY() + var13);
         int var18 = (int)Math.floor(var2.getMaxY() - var13);
         int var19 = (int)Math.floor(var2.getMinZ() + var13);
         int var20 = (int)Math.floor(var2.getMaxZ() - var13);
         Block var21 = null;
         double var22 = -1.0;
         Block var24 = null;
         double var25 = -1.0;
         double var27 = 0.0;
         World var29 = var1.getWorld();

         for (int var30 = var15; var30 <= var16; var30++) {
            for (int var31 = var17; var31 <= var18; var31++) {
               for (int var32 = var19; var32 <= var20; var32++) {
                  Block var33 = var29.getBlockAt(var30, var31, var32);
                  if (var33.getType() == Material.COBWEB) {
                     double var34 = Math.max(0.0, Math.min(var2.getMaxX(), var30 + 1.0) - Math.max(var2.getMinX(), (double)var30));
                     double var36 = Math.max(0.0, Math.min(var2.getMaxY(), var31 + 1.0) - Math.max(var2.getMinY(), (double)var31));
                     double var38 = Math.max(0.0, Math.min(var2.getMaxZ(), var32 + 1.0) - Math.max(var2.getMinZ(), (double)var32));
                     double var40 = var34 * var36 * var38;
                     if (!(var40 <= 1.0E-9)) {
                        var27 += var40;
                        double var42 = Math.max(0.0, Math.min(var2.getMaxY(), var31 + 1.0) - Math.max(var11, (double)var31));
                        double var44 = var34 * var42 * var38;
                        if (var44 > 1.0E-9 && (var24 == null || var44 > var25 || Math.abs(var44 - var25) < 1.0E-9 && var31 > var24.getY())) {
                           var24 = var33;
                           var25 = var44;
                        }

                        if (var21 == null || var40 > var22 || Math.abs(var40 - var22) < 1.0E-9 && var31 < var21.getY()) {
                           var21 = var33;
                           var22 = var40;
                        }
                     }
                  }
               }
            }
         }

         if (var21 == null) {
            return null;
         } else {
            if (var24 != null) {
               var21 = var24;
            }

            double var46 = Math.min(1.0, var27 / var9);
            return new vK(var21, var24, var46);
         }
      } else {
         return null;
      }
   }

   private boolean a(ud var1, Player var2, nM var3, vP var4, vK var5, long var6) {
      if (var5.Dv() == null) {
         return false;
      } else {
         double var8 = 0.0539625;
         if (var2.isSneaking()) {
            var8 *= 0.3;
         }

         if (var3 != null && var3.cdG) {
            var8 *= 0.2;
         }

         BoundingBox var10 = var2.getBoundingBox();
         Block var11 = var5.Dv();
         double[] var12 = new double[]{
            var10.getMaxX() - var11.getX(), var11.getX() + 1.0 - var10.getMinX(), var10.getMaxZ() - var11.getZ(), var11.getZ() + 1.0 - var10.getMinZ()
         };
         Vector[] var13 = new Vector[]{new Vector(-1.0, 0.0, 0.0), new Vector(1.0, 0.0, 0.0), new Vector(0.0, 0.0, -1.0), new Vector(0.0, 0.0, 1.0)};
         boolean[] var14 = new boolean[var13.length];
         Vector var15 = null;

         for (int var16 = 0; var16 < var13.length; var16++) {
            int var17 = -1;

            for (int var18 = 0; var18 < var12.length; var18++) {
               if (!var14[var18] && (var17 < 0 || var12[var18] < var12[var17])) {
                  var17 = var18;
               }
            }

            if (var17 < 0) {
               break;
            }

            var14[var17] = true;
            Vector var20 = var13[var17].clone().multiply(var8);
            if (this.n(var2, var20)) {
               var15 = var20;
               break;
            }
         }

         if (var15 == null) {
            return false;
         } else {
            this.ai(var1);
            this.b(var1, var4, var6);
            var1.NX().cancelNavigation();
            var2.setSprinting(false);
            var2.setJumping(false);
            Vector var19 = var2.getVelocity();
            var19.setX(var15.getX());
            var19.setZ(var15.getZ());
            this.c(var19, var8);
            var2.setVelocity(var19);
            return true;
         }
      }
   }

   private Block bY(Player var1) {
      vK var2 = this.bX(var1);
      return var2 == null ? null : var2.Dv();
   }

   private boolean av(Location var1) {
      return var1 != null && var1.getWorld() != null
         ? var1.getBlock().getType() == Material.COBWEB
            || var1.clone().add(0.0, 0.9, 0.0).getBlock().getType() == Material.COBWEB
            || var1.clone().add(0.0, 1.55, 0.0).getBlock().getType() == Material.COBWEB
         : false;
   }

   private Block f(vP var1, Player var2) {
      return this.a(var2.getWorld(), this.i(var2, var1), false);
   }

   private Block g(vP var1, Player var2) {
      return this.a(var2.getWorld(), this.i(var2, var1), true);
   }

   private Block a(Player var1, vP var2, Player var3, long var4) {
      if (var4 >= var2.dIq) {
         var2.dIp = null;
         var2.dIq = 0L;
      }

      Block var6 = null;
      double var7 = Double.POSITIVE_INFINITY;

      for (Block var10 : this.a(var3.getWorld(), this.i(var3, var2))) {
         if ((var2.dIp == null || !var2.dIp.equals(var10) || var4 >= var2.dIq) && this.dDb.d(var1, var10) != null) {
            double var11 = this.a(var1.getEyeLocation(), var10);
            if (var6 == null || var10.getY() < var6.getY() || var10.getY() == var6.getY() && var11 < var7) {
               var6 = var10;
               var7 = var11;
            }
         }
      }

      return var6;
   }

   private List<Block> a(World var1, BoundingBox var2) {
      ArrayList var3 = new ArrayList();
      if (var1 != null && var2 != null) {
         double var4 = 1.0E-7;
         int var6 = (int)Math.floor(var2.getMinX() + var4);
         int var7 = (int)Math.floor(var2.getMaxX() - var4);
         int var8 = (int)Math.floor(var2.getMinY() + var4);
         int var9 = (int)Math.floor(var2.getMaxY() - var4);
         int var10 = (int)Math.floor(var2.getMinZ() + var4);
         int var11 = (int)Math.floor(var2.getMaxZ() - var4);

         for (int var12 = var6; var12 <= var7; var12++) {
            for (int var13 = var8; var13 <= var9; var13++) {
               for (int var14 = var10; var14 <= var11; var14++) {
                  Block var15 = var1.getBlockAt(var12, var13, var14);
                  if (var15.getType() == Material.COBWEB && this.ar(var15).overlaps(var2)) {
                     var3.add(var15);
                  }
               }
            }
         }

         return var3;
      } else {
         return var3;
      }
   }

   private Block a(World var1, BoundingBox var2, boolean var3) {
      if (var1 != null && var2 != null) {
         double var4 = 1.0E-7;
         int var6 = (int)Math.floor(var2.getMinX() + var4);
         int var7 = (int)Math.floor(var2.getMaxX() - var4);
         int var8 = (int)Math.floor(var2.getMinY() + var4);
         int var9 = (int)Math.floor(var2.getMaxY() - var4);
         int var10 = (int)Math.floor(var2.getMinZ() + var4);
         int var11 = (int)Math.floor(var2.getMaxZ() - var4);
         Block var12 = null;
         double var13 = -1.0;

         for (int var15 = var6; var15 <= var7; var15++) {
            for (int var16 = var8; var16 <= var9; var16++) {
               for (int var17 = var10; var17 <= var11; var17++) {
                  Block var18 = var1.getBlockAt(var15, var16, var17);
                  if (var18.getType() == Material.COBWEB) {
                     double var19 = Math.max(0.0, Math.min(var2.getMaxX(), var15 + 1.0) - Math.max(var2.getMinX(), (double)var15));
                     double var21 = Math.max(0.0, Math.min(var2.getMaxY(), var16 + 1.0) - Math.max(var2.getMinY(), (double)var16));
                     double var23 = Math.max(0.0, Math.min(var2.getMaxZ(), var17 + 1.0) - Math.max(var2.getMinZ(), (double)var17));
                     double var25 = var19 * var21 * var23;
                     if (!(var25 <= 1.0E-9)) {
                        boolean var27 = var12 == null
                           || var3 && (var16 < var12.getY() || var16 == var12.getY() && var25 > var13)
                           || !var3 && (var25 > var13 || Math.abs(var25 - var13) < 1.0E-9 && var16 < var12.getY());
                        if (var27) {
                           var12 = var18;
                           var13 = var25;
                        }
                     }
                  }
               }
            }
         }

         return var12;
      } else {
         return null;
      }
   }

   private Location a(vP var1, Player var2, int var3) {
      Location var4 = this.a(var1, var3);
      return var4 != null ? var4 : var2.getLocation();
   }

   private double b(vP var1, Player var2, Player var3) {
      Location var4 = this.a(var1, var3, vU.MELEE, 0L, false);
      return this.h(var2.getLocation(), var4 != null ? var4 : var3.getLocation());
   }

   private Vector h(vP var1, Player var2) {
      if (var1.dEk != null) {
         if (var1.dEk.Rl() != null && var1.dEk.Rl().lengthSquared() > 1.0E-5) {
            return var1.dEk.Rl().clone().setY(0.0);
         } else {
            Vector var3 = var1.dEm.clone().setY(0.0);
            return var3.lengthSquared() > 1.0E-5 ? var3 : new Vector();
         }
      } else {
         return var2.getLocation().getDirection().setY(0.0);
      }
   }

   private Vector aw(Location var1) {
      if (var1 == null) {
         return new Vector();
      } else {
         double var2 = Math.toRadians(var1.getYaw());
         return new Vector(-Math.sin(var2), 0.0, Math.cos(var2));
      }
   }

   private List<Block> au(Block var1) {
      return List.of(var1.getRelative(1, 0, 0), var1.getRelative(-1, 0, 0), var1.getRelative(0, 0, 1), var1.getRelative(0, 0, -1));
   }

   private boolean c(Player var1, Block var2, double var3) {
      Location var5 = var2.getLocation().add(0.5, 0.0, 0.5);
      BoundingBox var6 = this.ar(var2);
      return this.h(var1.getLocation(), var5) >= var3 && !var1.getBoundingBox().clone().expand(0.18, 0.0, 0.18).overlaps(var6);
   }

   private boolean a(vP var1, Location var2) {
      if (var1.dEk != null && !(var1.dEq.lengthSquared() < 1.0E-4)) {
         long var3 = var1.dEd > 0L ? var1.dEd : var1.dEk.Rc();
         long var5 = var1.dEa.a(vU.MELEE, this.b(var1, var3), 0L, this.b(var1), this.av(var1.dEk.Rd()), var3);
         Location var7 = var1.dEk.Rd().clone().add(this.a(var1, var5 / 50.0, 1.65));
         Vector var8 = var2.toVector().subtract(var7.toVector()).setY(0.0);
         Vector var9 = var1.dEq.clone().setY(0.0);
         return !(var8.lengthSquared() < 1.0E-4) && !(var9.lengthSquared() < 1.0E-4) ? var8.normalize().dot(var9.normalize()) > 0.48 : false;
      } else {
         return false;
      }
   }

   private boolean i(vP var1, Player var2) {
      Location var3 = this.a(var1, var2, vU.COBWEB, 75L, false);
      if (var3 != null && var3.getWorld() != null) {
         Location var4 = var3.clone().add(0.0, 0.32, 0.0);
         RayTraceResult var5 = var3.getWorld().rayTraceBlocks(var4, new Vector(0.0, -1.0, 0.0), 1.55, FluidCollisionMode.NEVER, true);
         return var5 != null && var5.getHitBlock() != null && var5.getHitBlock().getType().isSolid();
      } else {
         return false;
      }
   }

   private boolean c(vP var1, Block var2) {
      if (var1 != null && var2 != null) {
         Vector var3 = var1.dEq.clone().setY(0.0);
         if (var3.lengthSquared() < 0.0025) {
            return false;
         } else {
            var3.normalize();

            for (Block var5 : this.au(var2)) {
               if (var5.getType().isSolid()) {
                  Vector var6 = new Vector((double)(var5.getX() - var2.getX()), 0.0, (double)(var5.getZ() - var2.getZ()));
                  if (var6.lengthSquared() > 0.0 && var3.dot(var6.normalize()) > 0.42) {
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

   private boolean ai(Material var1) {
      return var1 == Material.AIR
         || var1 == Material.CAVE_AIR
         || var1 == Material.VOID_AIR
         || var1 == Material.FIRE
         || var1 == Material.SOUL_FIRE
         || var1 == Material.TALL_GRASS
         || var1 == Material.SHORT_GRASS
         || var1 == Material.SNOW;
   }

   private void am(Player var1, nM var2, long var3) {
      if (this.a(var2, var1, var3)) {
         if (!var2.cdG) {
            var2.cdG = true;
            var2.cdI = var3;
         }

         var2.cdH = true;
         this.dDa.BF().Dc().q(var1, var2);
      }
   }

   private void at(Player var1, nM var2) {
      if (var2 != null) {
         var2.cdG = false;
         var2.cdH = false;
      }

      this.dDa.BF().Dc().i1(var1);
   }

   private void j(ud var1, Player var2, nM var3, long var4) {
      if (var1 != null && var2 != null && var3 != null) {
         vP var6 = this.dDd.get(var1.mY());
         boolean var7 = var3.cdG || this.cd(var2);
         if (!var7) {
            if (var6 != null) {
               var6.dIS = 0L;
            }
         } else {
            this.ai(var1);
            if (var6 != null) {
               this.b(var1, var6, var4);
            }

            var1.NX().cancelNavigation();
            var2.setSprinting(false);
            long var8 = var3.cdI > 0L ? Math.max(0L, var4 - var3.cdI) : Long.MAX_VALUE;
            long var10 = Math.max(250L, this.dDa.Bs().yG());
            if (var6 != null && var3.cdG && var8 < var10 && var6.dEk != null && var6.dEk.Rg()) {
               this.dDa.BF().Dc().a(var2, var3, var6.dEk.Rd(), var4);
            }

            if (var6 != null) {
               if (var6.dIS <= 0L || var6.dIS > var4) {
                  var6.dIS = var4;
               }

               long var12 = var6.dIS;
               if (var3.cdG && var3.cdI > 0L && var3.cdI <= var4) {
                  var12 = Math.min(var12, var3.cdI);
               }

               long var14 = Math.max(0L, var4 - var12);
               long var16 = var3.cee ? Math.max(0L, var4 - var3.cef) : Long.MAX_VALUE;
               boolean var18 = this.z0(var2) || this.ce(var2);
               if (vl.a(true, qh.am(var2), var18, var14, var16)) {
                  Vector var19 = var2.getVelocity();
                  double var20 = vl.aD(var2.isSneaking());
                  double var22 = var19.getX() * var19.getX() + var19.getZ() * var19.getZ();
                  if (var22 > var20 * var20) {
                     this.c(var19, var20);
                     var2.setVelocity(var19);
                  }
               }
            }
         }
      }
   }

   private boolean bZ(Player var1) {
      return this.an(var1.getInventory().getItemInOffHand()) == Material.SHIELD || this.an(var1.getInventory().getItemInMainHand()) == Material.SHIELD;
   }

   private boolean a(nM var1, Player var2, long var3) {
      return var1 != null && var1.vR() && var1.ua() && !this.dDa.BF().Dc().k(var2, var1, var3) && this.bZ(var2);
   }

   private void b(Player var1, nM var2, vP var3) {
      if (var1 != null && var2 != null && var3 != null && !var2.tU() && var2.vS()) {
         if (var3.dEG == vQ.NONE) {
            this.b(var1, Material.GOLDEN_APPLE, 4);
            this.b(var1, Material.COBWEB, 5);
            this.b(var1, Material.OAK_PLANKS, 8);
            this.a(var1, Material.GOLDEN_APPLE, 24, 4, 14);
            this.a(var1, Material.COBWEB, 32, 5, 16);
            this.a(var1, Material.OAK_PLANKS, 128, 8, 17);
            this.a(var1, Material.ARROW, 16, 9);
            if (var3.dHo == null) {
               this.b(var1, Material.LAVA_BUCKET, 6);
               this.b(var1, Material.WATER_BUCKET, 7);
               this.a(var1, Material.LAVA_BUCKET, 2, true, 6, 10);
               this.a(var1, Material.WATER_BUCKET, 4, true, 7, 11, 12, 13);
               this.b(var1, Material.LAVA_BUCKET, 6);
               this.b(var1, Material.WATER_BUCKET, 7);
            }

            this.a(var1, 1, 18);
         }
      }
   }

   private void a(Player var1, int var2, int var3) {
      int var4 = var1.getInventory().getStorageContents().length;
      int var5 = 0;

      for (int var6 = 0; var6 < var4; var6++) {
         if (this.an(var1.getInventory().getItem(var6)) == Material.BUCKET) {
            var5++;
         }
      }

      while (var5 < var2) {
         int var8 = var3 >= 0 && var3 < var4 && this.an(var1.getInventory().getItem(var3)) == Material.AIR ? var3 : -1;
         if (var8 < 0) {
            for (int var7 = 0; var7 < var4; var7++) {
               if (this.an(var1.getInventory().getItem(var7)) == Material.AIR) {
                  var8 = var7;
                  break;
               }
            }
         }

         if (var8 < 0) {
            return;
         }

         var1.getInventory().setItem(var8, new ItemStack(Material.BUCKET));
         var5++;
      }
   }

   private void b(Player var1, Material var2, int var3) {
      if (!this.w(var1, var2)) {
         if (!this.k(var1, var2) || !this.a(var1, var2, var3)) {
            Material var4 = this.an(var1.getInventory().getItem(var3));
            if (var4 == Material.AIR || var4 == Material.BUCKET) {
               var1.getInventory().setItem(var3, new ItemStack(var2));
            }
         }
      }
   }

   private void a(Player var1, Material var2, int var3, int... var4) {
      int var5 = var1.getInventory().getStorageContents().length;
      int var6 = var3;

      for (int var7 = 0; var7 < var5; var7++) {
         ItemStack var8 = var1.getInventory().getItem(var7);
         if (var8 != null && var8.getType() == var2 && var8.getAmount() > 0) {
            var6 -= var8.getAmount();
         }
      }

      if (var6 > 0) {
         for (int var12 = 0; var12 < var5 && var6 > 0; var12++) {
            ItemStack var15 = var1.getInventory().getItem(var12);
            if (var15 != null && var15.getType() == var2 && var15.getAmount() < var15.getMaxStackSize()) {
               int var9 = Math.min(var6, var15.getMaxStackSize() - var15.getAmount());
               var15.setAmount(var15.getAmount() + var9);
               var1.getInventory().setItem(var12, var15);
               var6 -= var9;
            }
         }

         for (int var10 : var4) {
            if (var6 <= 0) {
               break;
            }

            if (var10 >= 0 && var10 < var5 && this.an(var1.getInventory().getItem(var10)) == Material.AIR) {
               int var11 = Math.min(var6, var2.getMaxStackSize());
               var1.getInventory().setItem(var10, new ItemStack(var2, var11));
               var6 -= var11;
            }
         }

         for (int var14 = 0; var14 < var5 && var6 > 0; var14++) {
            if (this.an(var1.getInventory().getItem(var14)) == Material.AIR) {
               int var17 = Math.min(var6, var2.getMaxStackSize());
               var1.getInventory().setItem(var14, new ItemStack(var2, var17));
               var6 -= var17;
            }
         }
      }
   }

   private void a(Player var1, Material var2, int var3, boolean var4, int... var5) {
      int var6 = var1.getInventory().getStorageContents().length;
      int var7 = 0;

      for (int var8 = 0; var8 < var6; var8++) {
         if (this.an(var1.getInventory().getItem(var8)) == var2) {
            var7++;
         }
      }

      while (var7 < var3) {
         int var14 = -1;

         for (int var12 : var5) {
            if (var12 >= 0 && var12 < var6) {
               Material var13 = this.an(var1.getInventory().getItem(var12));
               if (var13 == Material.AIR || var4 && var13 == Material.BUCKET) {
                  var14 = var12;
                  break;
               }
            }
         }

         if (var14 < 0) {
            for (int var15 = 0; var15 < var6; var15++) {
               Material var16 = this.an(var1.getInventory().getItem(var15));
               if (var16 == Material.AIR || var4 && var16 == Material.BUCKET) {
                  var14 = var15;
                  break;
               }
            }
         }

         if (var14 < 0) {
            return;
         }

         var1.getInventory().setItem(var14, new ItemStack(var2));
         var7++;
      }
   }

   private boolean ca(Player var1) {
      return this.a(var1, var0 -> var0.name().endsWith("_SWORD"));
   }

   private boolean cb(Player var1) {
      return this.a(var1, var0 -> var0.name().endsWith("_AXE"));
   }

   private boolean v(Player var1, Material var2) {
      int var3 = this.b(var1, var1x -> var1x == var2);
      if (var3 < 0) {
         return false;
      } else {
         var1.getInventory().setHeldItemSlot(var3);
         return true;
      }
   }

   private boolean a(Player var1, Predicate<Material> var2) {
      int var3 = this.b(var1, var2);
      if (var3 < 0) {
         return false;
      } else {
         var1.getInventory().setHeldItemSlot(var3);
         return true;
      }
   }

   private int b(Player var1, Predicate<Material> var2) {
      for (int var3 = 0; var3 < 9; var3++) {
         ItemStack var4 = var1.getInventory().getItem(var3);
         if (var4 != null && !var4.getType().isAir() && var2.test(var4.getType())) {
            return var3;
         }
      }

      return -1;
   }

   private boolean w(Player var1, Material var2) {
      return this.b(var1, var1x -> var1x == var2) >= 0;
   }

   private int x(Player var1, Material var2) {
      int var3 = 0;

      for (int var4 = 0; var4 < 9; var4++) {
         ItemStack var5 = var1.getInventory().getItem(var4);
         if (var5 != null && var5.getType() == var2 && var5.getAmount() > 0) {
            var3 += var5.getAmount();
         }
      }

      return var3;
   }

   private int y(Player var1, Material var2) {
      int var3 = 0;

      for (int var4 = 0; var4 < var1.getInventory().getStorageContents().length; var4++) {
         ItemStack var5 = var1.getInventory().getItem(var4);
         if (var5 != null && var5.getType() == var2 && var5.getAmount() > 0) {
            var3 += var5.getAmount();
         }
      }

      return var3;
   }

   private boolean cc(Player var1) {
      return this.b(var1, var0 -> var0.name().endsWith("_AXE")) >= 0;
   }

   private boolean k(Player var1, Material var2) {
      for (ItemStack var6 : var1.getInventory().getContents()) {
         if (var6 != null && var6.getType() == var2 && var6.getAmount() > 0) {
            return true;
         }
      }

      return false;
   }

   private boolean a(Player var1, Material var2) {
      for (int var3 = 0; var3 < var1.getInventory().getStorageContents().length; var3++) {
         ItemStack var4 = var1.getInventory().getItem(var3);
         if (var4 != null && var4.getType() == var2 && var4.getAmount() > 0) {
            if (var4.getAmount() == 1) {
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

   private int bj(Player var1) {
      for (int var2 = 0; var2 < 9; var2++) {
         ItemStack var3 = var1.getInventory().getItem(var2);
         if (var3 != null && var3.getType() == Material.CROSSBOW && var3.getItemMeta() instanceof CrossbowMeta var4 && var4.hasChargedProjectiles()) {
            return var2;
         }
      }

      return -1;
   }

   private boolean bl(Player var1) {
      Method var2 = this.dDa.BT();
      if (var2 == null) {
         return false;
      } else {
         try {
            var2.invoke(var1, EquipmentSlot.HAND);
            Material var3 = this.an(var1.getInventory().getItemInMainHand());
            return var3 != Material.AIR;
         } catch (RuntimeException | ReflectiveOperationException var4) {
            return false;
         }
      }
   }

   private boolean f(Player var1, Material var2) {
      if (var1 != null && var2 != null) {
         try {
            return var1.isHandRaised() && this.an(var1.getActiveItem()) == var2;
         } catch (RuntimeException var4) {
            return false;
         }
      } else {
         return false;
      }
   }

   private void bn(Player var1) {
      try {
         var1.clearActiveItem();
      } catch (RuntimeException var3) {
      }
   }

   private boolean ap(Player var1, Player var2) {
      return var1 != null
         && var2 != null
         && nM.al(var2)
         && var2.getGameMode() != GameMode.SPECTATOR
         && var1.getWorld().equals(var2.getWorld())
         && !var1.getUniqueId().equals(var2.getUniqueId());
   }

   private boolean i(Player var1, Player var2) {
      if (!var1.hasLineOfSight(var2)) {
         return false;
      } else {
         Vector var3 = var2.getEyeLocation().toVector().subtract(var1.getEyeLocation().toVector());
         double var4 = var3.length();
         if (var4 < 0.1) {
            return true;
         } else {
            RayTraceResult var6 = var1.getWorld().rayTraceBlocks(var1.getEyeLocation(), var3.normalize(), var4, FluidCollisionMode.NEVER, true);
            return var6 == null || var6.getHitBlock() == null;
         }
      }
   }

   private boolean i(Player var1, Player var2, double var3) {
      Vector var5 = var1.getEyeLocation().getDirection();
      Vector var6 = var2.getEyeLocation().toVector().subtract(var1.getEyeLocation().toVector());
      if (!(var5.lengthSquared() < 1.0E-6) && !(var6.lengthSquared() < 1.0E-6)) {
         double var7 = Math.max(1.0, Math.min(179.0, var3));
         double var9 = Math.cos(Math.toRadians(var7));
         return var5.normalize().dot(var6.normalize()) >= var9;
      } else {
         return true;
      }
   }

   private boolean bd(Player var1, Player var2) {
      return !this.i(var1, var2);
   }

   private boolean j(Player var1, Player var2, double var3) {
      return var3 >= 10.0 || this.bd(var1, var2);
   }

   private boolean cd(Player var1) {
      try {
         if (var1.getCooldown(Material.SHIELD) > 0) {
            return false;
         } else if (var1.isBlocking()) {
            return true;
         } else if (!var1.isHandRaised()) {
            return false;
         } else {
            ItemStack var2 = var1.getActiveItem();
            return var2 != null && var2.getType() == Material.SHIELD;
         }
      } catch (RuntimeException var3) {
         return var1.isBlocking();
      }
   }

   private int k0(Player var1) {
      try {
         return var1 == null ? 0 : Math.max(0, var1.getCooldown(Material.SHIELD));
      } catch (RuntimeException var3) {
         return 0;
      }
   }

   private Material bo(Player var1) {
      try {
         return !var1.isHandRaised() ? Material.AIR : this.an(var1.getActiveItem());
      } catch (RuntimeException var3) {
         return Material.AIR;
      }
   }

   private Material an(ItemStack var1) {
      return var1 == null ? Material.AIR : var1.getType();
   }

   private boolean ao(ItemStack var1) {
      return var1 != null && var1.getType() == Material.CROSSBOW && var1.getItemMeta() instanceof CrossbowMeta var2 && var2.hasChargedProjectiles();
   }

   private boolean ap(ItemStack var1) {
      return var1 != null && var1.getType() == Material.CROSSBOW && this.f(var1, "piercing") > 0;
   }

   private boolean z0(Player var1) {
      return qi.g1(var1);
   }

   private boolean ce(Player var1) {
      Material var2 = var1.getLocation().getBlock().getType();
      Material var3 = var1.getLocation().add(0.0, 0.9, 0.0).getBlock().getType();
      return var2 == Material.LAVA || var3 == Material.LAVA;
   }

   private boolean j(vP var1, Player var2) {
      Location var3 = this.a(var1, var2, 0);
      Material var4 = var3.getBlock().getType();
      Material var5 = var3.clone().add(0.0, 0.9, 0.0).getBlock().getType();
      return var4 == Material.LAVA || var5 == Material.LAVA;
   }

   private long dJ(int var1) {
      return switch (Math.max(0, Math.min(3, var1))) {
         case 0 -> ThreadLocalRandom.current().nextLong(175L, 255L);
         case 1 -> ThreadLocalRandom.current().nextLong(135L, 205L);
         case 2 -> ThreadLocalRandom.current().nextLong(95L, 160L);
         default -> ThreadLocalRandom.current().nextLong(65L, 125L);
      };
   }

   private long c(int var1, boolean var2) {
      int var3 = Math.max(0, Math.min(3, var1));

      long var4 = switch (var3) {
         case 0 -> 235L;
         case 1 -> 175L;
         case 2 -> 120L;
         default -> 75L;
      };

      long var6 = switch (var3) {
         case 0 -> 440L;
         case 1 -> 330L;
         case 2 -> 245L;
         default -> 170L;
      };
      if (var2) {
         var4 = Math.max(50L, Math.round(var4 * 0.68));
         var6 = Math.max(var4 + 1L, Math.round(var6 * 0.72));
      }

      return ThreadLocalRandom.current().nextLong(var4, var6 + 1L);
   }

   private int f(ItemStack var1, String var2) {
      if (var1 != null && var2 != null) {
         Enchantment var3 = Registry.ENCHANTMENT.get(NamespacedKey.minecraft(var2));
         return var3 == null ? 0 : var1.getEnchantmentLevel(var3);
      } else {
         return 0;
      }
   }

   private double h(Location var1, Location var2) {
      if (var1 != null && var2 != null && var1.getWorld() != null && var1.getWorld().equals(var2.getWorld())) {
         double var3 = var1.getX() - var2.getX();
         double var5 = var1.getZ() - var2.getZ();
         return Math.sqrt(var3 * var3 + var5 * var5);
      } else {
         return Double.POSITIVE_INFINITY;
      }
   }

   private double a(Location var1, Block var2) {
      double var3 = Math.max((double)var2.getX(), Math.min(var1.getX(), var2.getX() + 1.0));
      double var5 = Math.max((double)var2.getY(), Math.min(var1.getY(), var2.getY() + 1.0));
      double var7 = Math.max((double)var2.getZ(), Math.min(var1.getZ(), var2.getZ() + 1.0));
      double var9 = var1.getX() - var3;
      double var11 = var1.getY() - var5;
      double var13 = var1.getZ() - var7;
      return Math.sqrt(var9 * var9 + var11 * var11 + var13 * var13);
   }

   private double be(Player var1, Player var2) {
      Location var3 = var1.getEyeLocation();
      BoundingBox var4 = var2.getBoundingBox();
      double var5 = Math.max(var4.getMinX(), Math.min(var3.getX(), var4.getMaxX()));
      double var7 = Math.max(var4.getMinY(), Math.min(var3.getY(), var4.getMaxY()));
      double var9 = Math.max(var4.getMinZ(), Math.min(var3.getZ(), var4.getMaxZ()));
      double var11 = var3.getX() - var5;
      double var13 = var3.getY() - var7;
      double var15 = var3.getZ() - var9;
      return Math.sqrt(var11 * var11 + var13 * var13 + var15 * var15);
   }

   private boolean c(Player var1, Player var2, vP var3) {
      BoundingBox var4 = this.b(var2, var3).expand(0.08);
      return this.b(var1, var4);
   }

   private boolean bf(Player var1, Player var2) {
      return var2 != null && this.b(var1, var2.getBoundingBox().clone().expand(0.08));
   }

   private boolean b(Player var1, BoundingBox var2) {
      if (var1 != null && var2 != null) {
         Vector var3 = var1.getEyeLocation().getDirection();
         return var3.lengthSquared() < 1.0E-6 ? false : var2.rayTrace(var1.getEyeLocation().toVector(), var3.normalize(), 3.25) != null;
      } else {
         return false;
      }
   }

   private boolean d(Player var1, Player var2, vP var3) {
      BoundingBox var4 = this.b(var2, var3).expand(0.04);
      Vector var5 = var1.getEyeLocation().getDirection();
      if (var5.lengthSquared() < 1.0E-6) {
         return false;
      } else {
         var5.normalize();
         RayTraceResult var6 = var4.rayTrace(var1.getEyeLocation().toVector(), var5, 3.25);
         if (var6 != null && var6.getHitPosition() != null) {
            double var7 = var6.getHitPosition().distance(var1.getEyeLocation().toVector());
            return this.a(var1.getEyeLocation(), var5, var7);
         } else {
            return false;
         }
      }
   }

   private boolean e(Player var1, Player var2, vP var3) {
      BoundingBox var4 = this.b(var2, var3).expand(0.04);
      Location var5 = var1.getEyeLocation();
      Vector var6 = var5.getDirection();
      if (var6.lengthSquared() < 1.0E-6) {
         return true;
      } else {
         var6.normalize();
         RayTraceResult var7 = var4.rayTrace(var5.toVector(), var6, 3.25);
         if (var7 != null && var7.getHitPosition() != null) {
            double var8 = var7.getHitPosition().distance(var5.toVector());
            if (var8 <= 0.06) {
               return false;
            } else {
               RayTraceResult var10 = var1.getWorld().rayTraceBlocks(var5, var6, Math.max(0.01, var8 - 0.04), FluidCollisionMode.NEVER, false);
               return var10 != null && var10.getHitBlock() != null;
            }
         } else {
            return true;
         }
      }
   }

   private boolean f(Player var1, Player var2, vP var3) {
      return !this.c(var1, this.i(var2, var3));
   }

   private boolean c(Player var1, BoundingBox var2) {
      double var3 = (var2.getMinX() + var2.getMaxX()) * 0.5;
      double var5 = (var2.getMinZ() + var2.getMaxZ()) * 0.5;
      double var7 = Math.min(0.22, (var2.getMaxX() - var2.getMinX()) * 0.32);
      double var9 = Math.min(0.22, (var2.getMaxZ() - var2.getMinZ()) * 0.32);
      double[] var11 = new double[]{
         var2.getMinY() + 0.22,
         Math.min(var2.getMaxY() - 0.08, var2.getMinY() + 0.88),
         Math.min(var2.getMaxY() - 0.04, var2.getMinY() + 1.48),
         var2.getMaxY() - 0.04
      };
      double[][] var12 = new double[][]{{0.0, 0.0}, {var7, 0.0}, {-var7, 0.0}, {0.0, var9}, {0.0, -var9}};
      Location var13 = var1.getEyeLocation();

      for (double var17 : var11) {
         for (double[] var22 : var12) {
            Location var23 = new Location(var1.getWorld(), var3 + var22[0], var17, var5 + var22[1]);
            if (this.ai(var13, var23)) {
               return true;
            }
         }
      }

      return false;
   }

   private BoundingBox i(Player var1, vP var2) {
      Location var3 = var1.getLocation();
      Location var4 = this.a(var2, var1, 0);
      Vector var5 = var4.toVector().subtract(var3.toVector());
      return var1.getBoundingBox().clone().shift(var5);
   }

   private boolean ai(Location var1, Location var2) {
      if (var2.getBlock().getType() == Material.COBWEB) {
         return false;
      } else {
         Vector var3 = var2.toVector().subtract(var1.toVector());
         double var4 = var3.length();
         if (var4 < 1.0E-6) {
            return true;
         } else {
            var3.normalize();
            RayTraceResult var6 = var1.getWorld().rayTraceBlocks(var1, var3, Math.max(0.01, var4 - 0.04), FluidCollisionMode.NEVER, false);
            if (var6 != null && var6.getHitBlock() != null) {
               return false;
            } else {
               for (double var7 = 0.08; var7 < var4; var7 += 0.08) {
                  Material var9 = var1.clone().add(var3.clone().multiply(var7)).getBlock().getType();
                  if (var9 == Material.COBWEB || var9.isOccluding()) {
                     return false;
                  }
               }

               return true;
            }
         }
      }
   }

   private boolean a(Location var1, Vector var2, double var3) {
      for (double var5 = 0.05; var5 < var3; var5 += 0.05) {
         if (var1.clone().add(var2.clone().multiply(var5)).getBlock().getType() == Material.COBWEB) {
            return true;
         }
      }

      return false;
   }

   private void c(Vector var1, double var2) {
      double var4 = var1.getX() * var1.getX() + var1.getZ() * var1.getZ();
      if (!(var4 <= var2 * var2) && !(var4 < 1.0E-8)) {
         double var6 = var2 / Math.sqrt(var4);
         var1.setX(var1.getX() * var6);
         var1.setZ(var1.getZ() * var6);
      }
   }

   private void b(Location var1, Sound var2, float var3, float var4) {
      if (var1 != null && var1.getWorld() != null) {
         var1.getWorld().playSound(var1, var2, SoundCategory.PLAYERS, var3, var4);
      }
   }
}
