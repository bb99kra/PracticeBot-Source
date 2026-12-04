package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Supplier;
import org.bukkit.Bukkit;
import org.bukkit.FluidCollisionMode;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Particle;
import org.bukkit.Registry;
import org.bukkit.Sound;
import org.bukkit.SoundCategory;
import org.bukkit.World;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.block.Block;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.EnderPearl;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.ThrownPotion;
import org.bukkit.entity.WindCharge;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.Damageable;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.BoundingBox;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.Vector;

public class tL {
   private static final double dlx = 2.95;
   private static final double dly = 3.05;
   private static final double dlz = 8.0;
   private static final double dlA = 28.0;
   private static final double dlB = 3.6;
   private static final double dlC = 12.0;
   private static final double dlD = 1.35;
   private static final double dlE = 9.0;
   private static final long dlF = 1450L;
   private static final long dlG = 500L;
   private static final int dlH = 10;
   private static final long dlI = 4200L;
   private static final long dlJ = 780L;
   private static final long dlK = 520L;
   private static final long dlL = 900L;
   private static final long dlM = 850L;
   private static final long dlN = 1400L;
   private static final long dlO = 900L;
   private static final long dlP = 250L;
   private static final long dlQ = 5000L;
   private static final long dlR = 1600L;
   private static final double dlS = 0.4;
   private static final double dlT = 4.0;
   private static final int dlU = 20;
   private static final double dlV = 5.5;
   private static final double dlW = 7.0;
   private static final double dlX = 8.0;
   private static final int dlY = 28;
   private static final int dlZ = 18;
   private static final float dma = 0.4F;
   private static final long dmb = 50L;
   private static final double dmc = 3.0;
   private static final int dmd = 0;
   private static final int dme = 1;
   private static final int dmf = 2;
   private static final int dmg = 3;
   private static final int dmh = 1;
   private static final int dmi = 2;
   private static final int dmj = 3;
   private static final long dmk = 3200L;
   private static final long dml = 550L;
   private static final double dmm = 2.35;
   private static final double dmn = 1.25;
   private static final double dmo = 0.72;
   private static final int dmp = 38;
   private static final int dmq = 0;
   private static final int dmr = 1;
   private static final int dms = 2;
   private static final int dmt = 3;
   private static final int dmu = 4;
   private static final int dmv = 5;
   private static final int dmw = 6;
   private static final int dmx = 0;
   private static final int dmy = 1;
   private static final int dmz = 2;
   private static final int dmA = 1;
   private static final int dmB = 2;
   private static final int dmC = 3;
   private static final double dmD = 6.0;
   private static final double dmE = 17.5;
   private static final double dmF = 15.0;
   private static final double dmG = 20.0;
   private static final long dmH = 16000L;
   private static final double dmI = 1.2;
   private static final long dmJ = 2800L;
   private static final long dmK = 6200L;
   private static final long dmL = 5500L;
   private static final double dmM = 20.0;
   private static final double dmN = 0.5;
   private static final double dmO = 0.55;
   private static final int dmP = 10;
   private static final int dmQ = 16;
   private static final int dmR = 24;
   private static final int dmS = 4;
   private static final double dmT = 1.0;
   private static final double dmU = 0.65;
   private static final double dmV = 0.3;
   private static final double dmW = 0.35;
   private static final int dmX = 30;
   private static final double dmY = 0.48;
   private static final double dmZ = 0.55;
   private static final double dna = 0.08;
   private static final double dnb = 0.3F;
   private static final double dnc = 1.8;
   private static final double dnd = 0.980000011920929;
   private static final double dne = 9.0;
   private static final double dnf = 24.0;
   private static final double dng = 0.16;
   private static final long dnh = 700L;
   private static final long dni = 7000L;
   private static final long dnj = 9000L;
   private static final long dnk = 450L;
   private static final double dnl = 1.15;
   private static final double dnm = 0.1;
   private static final double dnn = 0.23;
   private static final double dno = 0.6;
   private static final float dnp = 1.4F;
   private final PracticeBotPlugin dnq;

   public tL(PracticeBotPlugin var1) {
      this.dnq = var1;
   }

   public void u(Player var1, nM var2) {
      this.dnq.BE().Cn().c(var1, var2);
   }

   public void v(Player var1, nM var2) {
      if (var1 != null && var2 != null) {
         var2.cgd++;
         var2.cfF = 0;
         var2.cfE = 0L;
         var2.cfG = 0;
         var2.cfH = false;
         var2.cgh = false;
         var2.cge = false;
         var2.cfW = false;
         var2.cfX = 0L;
         var2.cgi = 0L;
         var2.cgj = 0L;
         var2.cgk = 0L;
         var2.cgl = 0L;
         var2.cfY = false;
         var2.cgc = 0L;
         var2.cfw = 0L;
         var2.cfx = 0L;
         var2.cfy = 0L;
         var2.cfz = 0L;
         var2.cfK = 0L;
         var2.cfC = 0L;
         var2.cgn = 0L;
         var2.cgo = 0.0;
         var2.cgp = 0.0;
         this.ag(var2);
         var2.cfQ = null;
         var2.cfR = null;
         this.ak(var2);
         var2.cgz = false;
         var2.cgA = 0L;
         var2.cgB = 0L;
         var2.cgC = 0L;
         var2.cgD = 0;
         var2.cgE = 0.0F;
         var2.cgF = 0.0F;
         var2.cgG = 0L;
         var2.cgH = 0L;
         var2.cgI = 0L;
         var2.cgJ = 0;
         var2.cgK = 0;
         var2.cgL = 0L;
         this.aj(var2);
         var2.cgW = 0;
         var2.cgX = 0;
         var2.cgY = null;
         var2.cgZ = null;
         var2.cha = 0;
         var2.chb = 0L;
         var2.chc = 0L;
         var2.chd = 0L;
         this.ai(var1, var2);
         this.am(var1, var2);
         this.ag(var1, var2);
         this.bJ(var1);
         var1.setFallDistance(0.0F);
      }
   }

   public void p(ud var1, Player var2, nM var3) {
      if (var1 != null && var2 != null && var3 != null) {
         this.v(var2, var3);
         this.q(var1, var2, var3);
      }
   }

   public void i(ud var1, Player var2, Player var3, nM var4, long var5) {
      if (var1 != null && var2 != null && var4 != null) {
         this.p(var2, var4, var5);
         this.o(var2, var4, var5);
         this.w(var2, var4);
         this.ac(var2, var4, var5);
         if (this.dnq.By() != null && this.dnq.By().cy(var1.mY())) {
            this.q(var1, var2, var4);
         } else if (!var4.uv()) {
            this.q(var1, var2, var4);
         } else if (!this.ap(var2, var3)) {
            this.p(var1, var2, var4);
         } else {
            this.ad(var3, var4);
            boolean var7 = qi.g1(var2);
            if (var7) {
               this.j(var1, var2, var3, var4, var5);
               var4.cfc = true;
            } else {
               var4.cfc = false;
               var2.setGravity(true);
               if (!this.k(var1, var2, var3, var4, var5)) {
                  boolean var8 = this.aj(var2, var4);
                  boolean var9 = var4.cfH && var4.cfF == 3 && var5 - var4.cfC <= 1400L;
                  boolean var10 = var4.cfF == 1 && !var4.cgz && var5 - var4.cfw <= 650L;
                  boolean var11 = var4.cfH
                     || var4.cgh
                     || this.bF(var2)
                     || var4.cfF == 3
                     || var4.cfF == 5
                     || var4.cfF == 6
                     || var5 < var4.cgA
                     || var4.cge && var5 - var4.cfy <= 750L;
                  boolean var12 = var8 && var4.cgz && var11 && !var9;
                  boolean var13 = false;
                  if (var12) {
                     boolean var14 = var4.cfW;
                     var13 = this.b(var2, var4, var5, var14);
                  }

                  this.c(var2, var4, var8);
                  if (var8 && !var9) {
                     this.ad(var2, var4, var5);
                  }

                  this.a(var2, var4, var5, var8);
                  boolean var33 = this.c(var1, var2, var3, var4);
                  if (!var8 && !var33) {
                     this.ae(var2, var4, var5);
                  }

                  if (var8) {
                     var4.cgz = false;
                     var4.cfQ = null;
                     var4.cfR = null;
                     if (var4.cfH && this.bG(var2)) {
                        var4.cgh = true;
                     }

                     var4.cfI = var2.getLocation().getY();
                     var4.cfJ = var2.getLocation().getY();
                     var4.cfG = 0;
                     var4.cfW = false;
                     var4.cfX = 0L;
                     var4.cge = false;
                     if (!var9 && !var10 && var4.cfF != 2 && var4.cfF != 5) {
                        var4.cfF = 0;
                     }
                  } else {
                     var4.cgz = true;
                     if (var4.cfH && this.bF(var2)) {
                        var4.cgh = false;
                        this.af(var2, var4, var5);
                     }

                     var4.cfJ = Math.max(var4.cfJ, var2.getLocation().getY());
                  }

                  if (var13) {
                     this.ai(var1);
                     var1.NX().cancelNavigation();
                  } else {
                     this.ag(var2, var4, var5);
                     boolean var15 = this.as(var2, var3);
                     if (var15) {
                        if (var4.cgt != null) {
                           this.a(var1, var2, var4, var8);
                        }

                        if (var4.cgW != 0) {
                           this.x(var2, var4);
                        }
                     } else {
                        if (this.d(var1, var2, var3, var4, var5, var8)) {
                           return;
                        }

                        this.f(var2, var3, var4, var5, var8);
                        if (this.a(var1, var2, var3, var4, var5, var8)) {
                           return;
                        }

                        if (var5 < var4.cgc) {
                           this.ai(var1);
                           var1.NX().cancelNavigation();
                           return;
                        }

                        if (var4.uK() && this.x(var2, var4, var5)) {
                           if (var4.cfY) {
                              this.ab(var2, var4);
                           }

                           this.ai(var1);
                           var1.NX().cancelNavigation();
                           return;
                        }
                     }

                     Location var16 = var2.getLocation();
                     Location var17 = var3.getLocation();
                     double var18 = var16.distance(var17);
                     double var20 = this.h(var16, var17);
                     double var22 = var2.getVelocity().getY();
                     double var24 = var16.getY() - var17.getY();
                     boolean var26 = !this.bH(var3);
                     boolean var27 = this.h(var2, var3, var4);
                     if (!var8 && var22 > 0.12) {
                        var4.cge = false;
                     }

                     if (var4.cfY) {
                        if (!this.g(var2, var3, var4, var5, var8)) {
                           this.i(var2, var3, var4, var5);
                           return;
                        }

                        this.ab(var2, var4);
                        this.ag(var2, var4);
                     }

                     if (!var4.cgM || !this.h(var1, var2, var3, var4, var5, var8)) {
                        if (var4.cfH) {
                           this.a(var1, var2, var3, var4, var5, var8, var18);
                        }

                        boolean var28 = this.v(var2, var3, var4, var5);
                        if (var4.uI() && var28 && this.l(var2, var3, var4, var5, var8)) {
                           this.ai(var1);
                           var1.NX().cancelNavigation();
                        } else {
                           boolean var29 = var4.uI() && var28 && var5 < var4.cgI && (var4.cfF == 1 || var4.cfF == 5 || var4.cfF == 6);
                           if (!this.m(var1, var2, var3, var4, var5)) {
                              if (var4.uH() && var28 && !var29) {
                                 this.a(var2, var3, var4, var5, 450L);
                                 this.m(var1, var2, var3, var4, var5);
                              } else {
                                 if (var4.cdG && var5 - var4.cdI > 450L) {
                                    this.ai(var2, var4);
                                 }

                                 if (!var8) {
                                    if (!var33) {
                                       this.ai(var1);
                                       var1.NX().cancelNavigation();
                                       if (!var4.cfH || var4.cfF != 3) {
                                          this.b(var2, var3);
                                       }

                                       if (var5 < var4.cgl && var4.cfF == 1) {
                                          this.a(var2, var3, var4, true);
                                          this.c(var2, var3, var4, var5, var22);
                                       } else if (var4.cfF == 1 && !var4.cfH) {
                                          this.a(var2, var3, var4, false);
                                       }

                                       if (!this.b(var2, var3, var4, var5, var22)) {
                                          if (var4.cfG > 0 && var4.cfF == 1) {
                                             if (var5 <= var4.cfE) {
                                                this.a(var2, var3, var4, true);
                                             } else {
                                                var4.cfG = 0;
                                                var4.cfF = 4;
                                                var4.cfE = var5 + 700L;
                                                this.u(var2, var3, var4, var5);
                                             }
                                          } else if (!var4.cfH || !this.c(var2, var3, var4, var5, var24, var20, var22)) {
                                             if (!var4.cfH || !this.b(var2, var3, var4, var5, var24, var20, var22)) {
                                                if (var27
                                                   || !(var17.getY() > var16.getY() + 2.5) && (!var26 || !(var17.getY() > var16.getY() + 0.75))
                                                   || !this.h(var2, var3, var4, var5, true)) {
                                                   if (var4.cfH) {
                                                      if (var4.cfF == 3 && var22 > -0.25 && var5 < var4.cfE) {
                                                         double var36 = Math.max(0.0, var16.getY() - var4.cfI);
                                                         boolean var32 = var5 < var4.cgA;
                                                         if (var5 - var4.cfC < (var32 ? 550L : 650L)
                                                            || !(var36 >= (var32 ? 2.5 : 3.5))
                                                            || !this.h(var2, var3, var4, var5, true)) {
                                                            this.au(var2, var3);
                                                         }
                                                      } else if (!this.d(var2, var3, var4, var5, var24, var20)) {
                                                         if (!var26 || !(var24 < 1.35) || var27) {
                                                            boolean var35 = var4.cfF == 6 && var24 >= 0.75
                                                               || var24 >= 12.0
                                                               || var26 && var24 >= 1.35 && var20 <= 9.0
                                                               || var27 && var20 <= 9.0;
                                                            if (var35) {
                                                               this.av(var2, var3);
                                                               this.b(var2, var3, var4, var27);
                                                               if (var22 < -0.08 && !var4.cge && this.j(var2, var3, var4)) {
                                                                  if (this.w(var2, var3, var4, var5)) {
                                                                     if (!var4.uL()) {
                                                                        this.s(var2, var3, var4, var5);
                                                                     }
                                                                  } else {
                                                                     this.i(var2, var3, var4, var5, this.g(var2, var3, var4));
                                                                  }
                                                               }
                                                            } else if (!(var22 < -0.2)
                                                               || !this.d(var2, var3, var4, var5, var24)
                                                               || !this.h(var2, var3, var4, var5, true)) {
                                                               this.at(var2, var3);
                                                            }
                                                         } else if (!(var22 < -0.12) || !this.h(var2, var3, var4, var5, true)) {
                                                            this.au(var2, var3);
                                                         }
                                                      }
                                                   } else if (var22 < -0.08 && !var4.cge && this.j(var2, var3, var4)) {
                                                      if (this.w(var2, var3, var4, var5)) {
                                                         if (!var4.uL()) {
                                                            this.s(var2, var3, var4, var5);
                                                         }
                                                      } else {
                                                         boolean var34 = this.g(var2, var3, var4);
                                                         this.i(var2, var3, var4, var5, var34);
                                                      }
                                                   } else {
                                                      if (var5 > var4.cfE && !var4.cfH) {
                                                         this.u(var2, var3, var4, var5);
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }
                                 } else {
                                    if (var4.cfH || var2.isGliding() || this.bF(var2)) {
                                       if (var9) {
                                          this.a(var1, var2, var3, var4, var5, true, var18);
                                          return;
                                       }

                                       this.ad(var2, var4, var5);
                                    }

                                    this.am(var2, var4);
                                    if (this.bb(var2, var3)) {
                                       this.a(var1, var2, var3, var4, var18, var5);
                                    } else {
                                       boolean var30 = this.bc(var3, var2);
                                       boolean var31 = this.b(var4, var5);
                                       if (!var30) {
                                          var4.cgJ = 0;
                                          var4.cgK = 0;
                                          if (var10) {
                                             this.ai(var1);
                                             var1.NX().cancelNavigation();
                                             this.b(var2, var3);
                                          } else if (var4.cgh && var5 >= var4.cgH && var4.uG() && var4.uE() && this.bG(var2) && this.j(var2, var3, var4, var5)) {
                                             this.ai(var1);
                                             var1.NX().cancelNavigation();
                                          } else if (var4.uJ() && this.h(var2, var3, var4, var5)) {
                                             this.ai(var1);
                                             this.bb(var1);
                                             this.m(var2, var3, var4, var5, false);
                                          } else if (var4.cgf && this.a(var2, var3, var4, var5, var18)) {
                                             this.ai(var1);
                                             var1.NX().cancelNavigation();
                                          } else if (!var4.uG()
                                             && var4.uE()
                                             && var5 >= var4.cgH
                                             && var31
                                             && var18 >= 3.0
                                             && var18 <= 8.0
                                             && var5 - var4.cfK >= 1400L
                                             && ThreadLocalRandom.current().nextInt(100) < 18
                                             && this.m(var2, var3, var4, var5)) {
                                             var4.cfK = var5;
                                             this.ai(var1);
                                             var1.NX().cancelNavigation();
                                          } else if (var4.uG() && var4.uE() && var5 >= var4.cgH && var31 && var18 >= 3.6 && this.j(var2, var3, var4, var5)) {
                                             this.ai(var1);
                                             var1.NX().cancelNavigation();
                                          } else if (var18 <= 2.95 && this.ba(var2, var3)) {
                                             this.i(var1, var2, var3, var4, var5, var31);
                                             if (!var31) {
                                                this.b(var1, var2, var3, var4, var18, var5);
                                             } else {
                                                if (var4.uM()) {
                                                   this.n(var2, var3, var4, var5);
                                                } else {
                                                   this.j(var2, var3, var4, var5, true);
                                                }
                                             }
                                          } else if (var4.uG()
                                             && var5 >= var4.cgH
                                             && var31
                                             && var17.getY() > var16.getY() + 3.0
                                             && this.h(var2, var3, var4, var5, true)) {
                                             this.ai(var1);
                                             var1.NX().cancelNavigation();
                                          } else {
                                             this.a(var1, var2, var3, var4, var18, var5);
                                          }
                                       } else if (!var31) {
                                          this.b(var1, var2, var3, var4, var18, var5);
                                       } else {
                                          if (var4.cgJ == 0) {
                                             var4.cgJ = var4.uL() ? 1 : 2;
                                          }

                                          if (var4.cgJ == 1) {
                                             var4.cgK = 0;
                                             if (var5 >= var4.cgH && var4.uE() && var18 <= 8.0 && this.m(var2, var3, var4, var5)) {
                                                this.ai(var1);
                                                var1.NX().cancelNavigation();
                                             } else if (var5 >= var4.cgH && var4.uG() && this.j(var2, var3, var4, var5)) {
                                                this.ai(var1);
                                                var1.NX().cancelNavigation();
                                             } else {
                                                if (var18 <= 3.35) {
                                                   this.i(var1, var2, var3, var4, var5, true);
                                                   if (this.k(var2, var3, var4, var5, true)) {
                                                      this.ai(var1);
                                                      var1.NX().cancelNavigation();
                                                      return;
                                                   }
                                                }

                                                this.a(var1, var2, var3, var4, var18, var5);
                                             }
                                          } else {
                                             if (var4.cgK <= 0 && var5 >= var4.cgL) {
                                                var4.cgK = ThreadLocalRandom.current().nextInt(3, 5);
                                             }

                                             if (var5 >= var4.cgH && var4.uE() && var18 <= 8.0 && this.m(var2, var3, var4, var5)) {
                                                this.ai(var1);
                                                var1.NX().cancelNavigation();
                                             } else if (var5 >= var4.cgH && var4.uG() && this.j(var2, var3, var4, var5)) {
                                                this.ai(var1);
                                                var1.NX().cancelNavigation();
                                             } else {
                                                this.a(var1, var2, var3, var4, var18, var5);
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

   private void j(ud var1, Player var2, Player var3, nM var4, long var5) {
      if (!var4.cfc) {
         var4.cgd++;
         if (!var4.cfY) {
            this.bL(var2);
         } else if (var2.getHealth() >= 10.0) {
            this.ab(var2, var4);
         }
      }

      this.ai(var1);
      var1.NX().cancelNavigation();
      var2.setGravity(true);

      try {
         var2.setGliding(false);
      } catch (Exception var11) {
      }

      this.am(var2, var4);
      var4.cfH = false;
      var4.cgh = false;
      var4.cgc = 0L;
      var4.cgA = 0L;
      var4.cgl = 0L;
      var4.cfG = 0;
      var4.cge = false;
      var4.cfF = 0;
      var4.cfE = 0L;
      this.ag(var2, var4, var5);
      boolean var7 = this.g(var2, var3, var4, var5);
      double var8 = this.h(var2.getLocation(), var3.getLocation());
      this.e(var2, var3, var8 <= 2.95);
      if (!var7 && var8 <= 2.95 && this.ba(var2, var3) && this.b(var4, var5)) {
         this.r(var2, var3, var4, var5);
      } else if (!var7) {
         this.ag(var2, var4);
      }

      qk var10 = var7 ? qk.RETREAT : (var8 <= 2.95 ? qk.STRAFE : qk.APPROACH);
      qi.a(var1, var2, var3.getLocation(), var4, qi.a(var10, var8), var4.cdP ? 1 : -1, 1.0, var7, var5);
   }

   private boolean g(Player var1, Player var2, nM var3, long var4) {
      if (!(var1.getHealth() >= 10.0) && var3.uJ()) {
         if (var3.cfY) {
            if (var4 - var3.cfZ >= 1600L) {
               this.aa(var1, var3, var4);
               return false;
            } else {
               var1.setSprinting(false);
               if (var2 != null) {
                  this.b(var1, var2);
               }

               this.z(var1, var3, var4);
               return true;
            }
         } else if (var4 - var3.cfB >= 5000L && this.k(var1, Material.GOLDEN_APPLE)) {
            this.ai(var1, var3);
            this.bL(var1);
            if (!this.s(var1, Material.GOLDEN_APPLE)) {
               return false;
            } else {
               var1.setSprinting(false);
               var3.cfY = true;
               var3.cgb++;
               var3.cfZ = var4;
               var3.cga = 0L;
               return true;
            }
         } else {
            return false;
         }
      } else {
         if (var3.cfY) {
            this.ab(var1, var3);
            this.ag(var1, var3);
         }

         return false;
      }
   }

   public void a(Player var1, nM var2, Player var3) {
      if (var1 != null && var2 != null && var3 != null) {
         if (var2.uv()) {
            long var4 = System.currentTimeMillis();
            if (!var2.cfH && !var1.isGliding()) {
               this.m(var1, var3, var2, var4, false);
            }

            if (var2.uH()) {
               if (this.v(var1, var3, var2, var4)) {
                  this.a(var1, var3, var2, var4, 450L);
               }
            }
         }
      }
   }

   private boolean k(ud var1, Player var2, Player var3, nM var4, long var5) {
      boolean var7 = var4.an(var5);
      if (!var7) {
         return false;
      } else {
         Vector var8 = var2.getVelocity();
         boolean var9 = !this.bH(var2) || var8.getX() * var8.getX() + var8.getZ() * var8.getZ() > 0.0064 || Math.abs(var8.getY()) > 0.08;
         if (!var9) {
            var4.wX();
            return false;
         } else {
            this.ai(var1);
            this.bb(var1);
            if (!var4.cfH && !var2.isGliding()) {
               this.m(var2, var3, var4, var5, false);
            } else {
               this.b(var2, var3);
            }

            var2.setGravity(true);
            return true;
         }
      }
   }

   private void o(Player var1, nM var2, long var3) {
      if (var2 == null || !var2.tU()) {
         if (var2 != null) {
            if (var3 - var2.cfD < 250L) {
               return;
            }

            var2.cfD = var3;
         }

         ItemStack var5 = var1.getInventory().getItem(1);
         ItemStack var6 = var1.getInventory().getItem(2);
         ItemStack var7 = var1.getInventory().getItem(3);
         ItemStack var8 = var1.getInventory().getItem(5);
         ItemStack var9 = var1.getInventory().getItem(7);
         ItemStack var10 = var1.getInventory().getChestplate();
         ItemStack var11 = var1.getInventory().getItem(8);
         ItemStack var12 = var1.getInventory().getItem(9);
         ItemStack var13 = var1.getInventory().getItem(20);
         boolean var14 = var2 != null && var2.cdN > 0L;
         boolean var15 = var2 != null && var2.cfL > var3 && var1.getInventory().getItemInMainHand().getType() == Material.SHIELD;
         boolean var16 = (var5 == null || var5.getType() != Material.MACE)
            && (var6 == null || var6.getType() != Material.MACE)
            && (var7 == null || var7.getType() != Material.NETHERITE_AXE)
            && (var8 == null || var8.getType() != Material.WIND_CHARGE)
            && (var12 == null || var12.getType() != Material.SPLASH_POTION)
            && (var13 == null || var13.getType() != Material.SPLASH_POTION);
         if (var16) {
            this.u(var1, var2);
         } else {
            if (!this.ag(var5) || !this.ah(var5)) {
               var1.getInventory().setItem(1, this.dnq.BE().Cn().Ch());
            }

            if (var6 == null || var6.getType() != Material.MACE || this.e(var6, "breach") != 4 || !this.ah(var6)) {
               var1.getInventory().setItem(2, this.dnq.BE().Cn().Ci());
            }

            if (var7 == null || var7.getType() != Material.NETHERITE_AXE || this.e(var7, "sharpness") != 5 || !this.ah(var7)) {
               var1.getInventory().setItem(3, this.dnq.BE().Cn().Cg());
            }

            if (!this.k(var1, Material.ENDER_PEARL)) {
               var1.getInventory().setItem(4, new ItemStack(Material.ENDER_PEARL, 16));
            }

            if (!this.k(var1, Material.WIND_CHARGE)) {
               var1.getInventory().setItem(5, new ItemStack(Material.WIND_CHARGE, 64));
            }

            if (!this.a(var9, var10, var2) && !var2.cgf) {
               var1.getInventory().setItem(7, this.dnq.BE().Cn().B(var2.uw()));
            }

            if (!var14 && !var15 && (var11 == null || var11.getType() != Material.SHIELD)) {
               var1.getInventory().setItem(8, this.dnq.BE().Cn().e(var2));
            }
         }
      }
   }

   private boolean a(ItemStack var1, ItemStack var2, nM var3) {
      if (var1 != null && var1.getType() == Material.ELYTRA) {
         return true;
      } else {
         return var2 != null && var2.getType() == Material.ELYTRA ? true : var3 != null && var3.cgf;
      }
   }

   private boolean ag(ItemStack var1) {
      return var1 != null && var1.getType() == Material.MACE && this.e(var1, "density") == 5 && this.e(var1, "wind_burst") == 1;
   }

   private boolean ah(ItemStack var1) {
      return var1 != null && var1.hasItemMeta() && var1.getItemMeta().isUnbreakable();
   }

   private void w(Player var1, nM var2) {
      ItemStack var3 = var1.getInventory().getChestplate();
      ItemStack var4 = var2.tU() ? this.u(var1, Material.ELYTRA) : var1.getInventory().getItem(7);
      ItemStack var5 = var3 != null && var3.getType() == Material.ELYTRA ? var3 : var4;
      boolean var6 = this.ai(var5);
      var2.cgf = var6;
      if (var6) {
         var2.cgh = false;
      }

      if (var6 && var3 != null && var3.getType() == Material.ELYTRA) {
         this.am(var1, var2);
      }
   }

   private boolean ai(ItemStack var1) {
      if (var1 != null && var1.getType() == Material.ELYTRA) {
         if (!(var1.getItemMeta() instanceof Damageable var2)) {
            return false;
         } else {
            short var4 = var1.getType().getMaxDurability();
            return var4 > 0 && var2.getDamage() >= var4 - 1;
         }
      } else {
         return false;
      }
   }

   private void p(Player var1, nM var2, long var3) {
      if (var2 != null && var2.al(var3)) {
         if (var2.tU()) {
            var2.vW();
         } else {
            var1.getInventory().setItem(8, this.dnq.BE().Cn().e(var2));
            var2.bg(false);
            var2.bf(false);
            var2.cdG = false;
            var2.cdH = false;
            var2.cdK = false;
            var2.cdJ = 0L;
            var2.cdz = 0L;
            var2.vW();
            this.ag(var1, var2);
         }
      }
   }

   public boolean ae(nM var1) {
      return var1 != null && var1.us() && var1.cfF == 5;
   }

   private void q(ud var1, Player var2, nM var3) {
      this.am(var2, var3);
      this.ai(var2, var3);
      this.ag(var2, var3, System.currentTimeMillis());
      this.ai(var1);
      var1.NX().cancelNavigation();
      var2.setSprinting(false);
   }

   private boolean ap(Player var1, Player var2) {
      return var2 != null
         && Bukkit.isOwnedByCurrentRegion(var2)
         && nM.am(var2)
         && var2.getGameMode() != GameMode.SPECTATOR
         && var2.getGameMode() != GameMode.CREATIVE
         && var1.getWorld().equals(var2.getWorld());
   }

   private void f(Player var1, Player var2, nM var3, long var4, boolean var6) {
      if (var3.cgW == 0 && var4 >= var3.chd) {
         if (var3.uJ() && var1.getHealth() <= 6.0) {
            tR var8 = var6 ? this.h(var1.getLocation(), 24.0) : null;
            if (var8 != null && var8.NG() < 9.0) {
               this.a(var1, var2, var3, var4, var8);
            } else {
               if (var3.uG() && !var3.cgf && this.bG(var1) && (!var6 || this.e(var1.getLocation(), 8))) {
                  this.a(var1, var2, var3, var4, 1);
               }
            }
         } else if (!var6 && var3.uG() && !var3.cgf && this.bG(var1)) {
            boolean var7 = var3.uK() && this.aZ(var1);
            if (var7) {
               this.a(var1, var2, var3, var4, 2);
            }
         }
      }
   }

   private void a(Player var1, Player var2, nM var3, long var4, tR var6) {
      var3.cgd++;
      var3.cfF = 4;
      var3.cfE = var4 + 16000L;
      var3.cge = false;
      var3.cfG = 0;
      var3.cfW = false;
      var3.cfX = 0L;
      var3.cgh = false;
      var3.cgA = 0L;
      var3.cgW = 1;
      var3.cgX = 3;
      var3.cgY = var1.getLocation().clone();
      var3.cgZ = this.f(var1.getLocation(), var2.getLocation(), var6.NG());
      var3.cha = 2;
      var3.chb = var4;
      var3.chc = var4;
      var3.cgx = 0L;
      this.ab(var1, var3);
      this.ai(var1, var3);
      var3.cfH = false;
      this.am(var1, var3);
   }

   private void a(Player var1, Player var2, nM var3, long var4, int var6) {
      var3.cgd++;
      var3.cfF = 4;
      var3.cfE = var4 + 16000L;
      var3.cge = false;
      var3.cfG = 0;
      var3.cfW = false;
      var3.cfX = 0L;
      var3.cgh = false;
      var3.cgA = 0L;
      var3.cgW = var6;
      var3.cgX = 1;
      var3.cgY = var1.getLocation().clone();
      var3.cgZ = var6 == 1 ? this.ar(var1, var2) : this.aq(var1, var2);
      var3.cha = var6 == 1 ? 2 : 0;
      var3.chb = var4;
      var3.chc = 0L;
      this.ab(var1, var3);
      this.ai(var1, var3);
      if (!this.bF(var1)) {
         this.aj(var1, var3, var4);
      } else {
         var3.cfH = true;
         this.a(var1, var3, 0);
      }
   }

   private boolean a(ud var1, Player var2, Player var3, nM var4, long var5, boolean var7) {
      if (var4.cgW == 0) {
         return false;
      } else {
         this.ai(var1);
         var1.NX().cancelNavigation();
         this.ai(var2, var4);
         if (var5 - var4.chb > 16000L && var7) {
            this.u(var2, var4, var5);
            return true;
         } else if (var4.cgW == 1) {
            return this.b(var1, var2, var3, var4, var5, var7);
         } else if (var4.cgX != 1) {
            if (!var7) {
               var4.cgX = 1;
               return true;
            } else {
               this.am(var2, var4);
               var4.cgh = false;
               var2.setSprinting(false);
               if (this.r(var2, var4, var5)) {
                  return true;
               } else {
                  this.u(var2, var4, var5);
                  return true;
               }
            }
         } else if (var7) {
            double var8 = var4.cgY == null ? 15.0 : this.h(var4.cgY, var2.getLocation());
            boolean var10 = var5 - var4.chb > 16000L;
            if (!var10 && var8 < 15.0) {
               boolean var11 = this.bF(var2) && var5 - var4.cfC <= 1400L;
               if (var11 || this.w(var2, var4, var5)) {
                  return true;
               }

               if (!this.d(var4, var5)) {
                  return true;
               }
            }

            this.am(var2, var4);
            var4.cgh = false;
            var4.cgX = 2;
            var4.chc = var5 + 150L;
            this.ag(var2, var4);
            return true;
         } else if (!this.bF(var2) && !this.aj(var2, var4, var5)) {
            return true;
         } else {
            var4.cfH = true;
            if (!var2.isGliding()) {
               try {
                  var2.setGliding(true);
               } catch (Exception var12) {
               }
            }

            this.z(var2, var4);
            this.af(var2, var4, var5);
            return true;
         }
      }
   }

   private boolean b(ud var1, Player var2, Player var3, nM var4, long var5, boolean var7) {
      if (var4.cha <= 0) {
         this.u(var2, var4, var5);
         return true;
      } else if (var4.cgX == 3) {
         return this.c(var1, var2, var3, var4, var5, var7);
      } else if (var7) {
         tR var11 = this.h(var2.getLocation(), 24.0);
         if (var11 != null) {
            if (var11.NG() < 9.0) {
               this.b(var2, var3, var4, var5, var11);
               return this.c(var1, var2, var3, var4, var5, true);
            } else {
               this.y(var2, var4);
               return false;
            }
         } else {
            boolean var9 = var4.cfY;
            if (this.w(var2, var4, var5)) {
               if (var9) {
                  this.s(var2, Material.GOLDEN_APPLE);
               }

               return true;
            } else {
               return !this.d(var4, var5) ? true : true;
            }
         }
      } else if (!this.bF(var2) && !this.aj(var2, var4, var5)) {
         return true;
      } else {
         var4.cfH = true;
         if (!var2.isGliding()) {
            try {
               var2.setGliding(true);
            } catch (Exception var10) {
            }
         }

         this.aa(var2, var4);
         this.af(var2, var4, var5);
         double var8 = var4.cgY == null ? 15.0 : this.h(var4.cgY, var2.getLocation());
         if (var4.cgX == 1 && (var8 >= 15.0 || var5 - var4.chb > 2500L)) {
            var4.cgX = 2;
            var4.chc = var5;
         }

         if (var4.cgX == 2) {
            this.t(var2, var4, var5);
         }

         return true;
      }
   }

   private void b(Player var1, Player var2, nM var3, long var4, tR var6) {
      var3.cgd++;
      var3.cgX = 3;
      var3.cgY = var1.getLocation().clone();
      var3.cgZ = this.f(var1.getLocation(), var2.getLocation(), var6.NG());
      var3.chb = var4;
      var3.chc = var4;
      var3.cgx = 0L;
      var3.cgh = false;
      var3.cgA = 0L;
      var3.cfH = false;
      this.am(var1, var3);
   }

   private boolean c(ud var1, Player var2, Player var3, nM var4, long var5, boolean var7) {
      if (!var7) {
         this.ai(var1);
         return true;
      } else if (this.as(var2, var3)) {
         this.x(var2, var4);
         return false;
      } else {
         var4.cfH = false;
         var4.cgh = false;
         var4.cgA = 0L;
         this.am(var2, var4);
         this.ai(var2, var4);
         tR var8 = this.h(var2.getLocation(), 24.0);
         Location var9 = var4.cgZ;
         if (var8 != null && (var9 == null || var9.getWorld() != var2.getWorld() || var5 - var4.chb > 3500L)) {
            var9 = this.f(var2.getLocation(), var3.getLocation(), var8.NG());
            var4.cgY = var2.getLocation().clone();
            var4.cgZ = var9;
            var4.chb = var5;
         }

         uf var10 = var1.NX();
         this.ai(var1);
         if (var9 != null && this.h(var2.getLocation(), var9) > 1.15) {
            this.a(var10, var4.cfY);
            if (!var10.isNavigating() || var5 >= var4.cgx) {
               var10.setTarget(var9.clone());
               var4.cgx = var5 + 450L;
            }
         } else {
            var10.cancelNavigation();
         }

         this.q(var2, var4, var5);
         return true;
      }
   }

   private void q(Player var1, nM var2, long var3) {
      if (var2.cfY) {
         if (var3 - var2.cfZ >= 1600L) {
            this.aa(var1, var2, var3);
            var2.cha = Math.max(0, var2.cha - 1);
            var2.chc = var3 + 150L;
            if (var2.cha <= 0) {
               this.v(var1, var2, var3);
            }
         } else {
            var1.setSprinting(false);
            this.z(var1, var2, var3);
         }
      } else if (var3 >= var2.chc) {
         if (!this.k(var1, Material.GOLDEN_APPLE)) {
            if (var2.tU()) {
               this.v(var1, var2, var3);
               return;
            }

            var1.getInventory().setItem(6, new ItemStack(Material.GOLDEN_APPLE, 16));
         }

         this.bL(var1);
         if (!this.s(var1, Material.GOLDEN_APPLE)) {
            this.v(var1, var2, var3);
         } else {
            var1.setSprinting(false);
            var2.cfY = true;
            var2.cgb++;
            var2.cfZ = var3;
            var2.cga = 0L;
         }
      }
   }

   private boolean r(Player var1, nM var2, long var3) {
      if (!var2.uK()) {
         return false;
      } else if (var3 < var2.chc || var3 < var2.cgc) {
         return true;
      } else if (this.aZ(var1) && this.ah(var1, var2, var3)) {
         var2.chc = var3 + 550L;
         return true;
      } else {
         return false;
      }
   }

   private void s(Player var1, nM var2, long var3) {
      if (var2.cfY) {
         if (var3 - var2.cfZ >= 1600L) {
            this.aa(var1, var2, var3);
            var2.cha = Math.max(0, var2.cha - 1);
            var2.chc = var3 + 150L;
            if (var2.cha <= 0) {
               this.u(var1, var2, var3);
            }
         } else {
            this.i(var1, null, var2, var3);
         }
      } else if (var2.cha <= 0) {
         this.u(var1, var2, var3);
      } else if (var3 >= var2.chc) {
         if (!this.k(var1, Material.GOLDEN_APPLE)) {
            if (var2.tU()) {
               this.u(var1, var2, var3);
               return;
            }

            var1.getInventory().setItem(6, new ItemStack(Material.GOLDEN_APPLE, 16));
         }

         this.ai(var1, var2);
         this.bL(var1);
         if (!this.s(var1, Material.GOLDEN_APPLE)) {
            this.u(var1, var2, var3);
         } else {
            var2.cfY = true;
            var2.cgb++;
            var2.cfZ = var3;
            var2.cga = 0L;
         }
      }
   }

   private void t(Player var1, nM var2, long var3) {
      if (var2.cfY) {
         if (var3 - var2.cfZ >= 1600L) {
            this.aa(var1, var2, var3);
            var2.cha = Math.max(0, var2.cha - 1);
            var2.chc = var3 + 150L;
            if (var2.cha <= 0) {
               this.u(var1, var2, var3);
            }
         } else {
            this.z(var1, var2, var3);
         }
      } else if (var3 >= var2.chc) {
         if (!this.k(var1, Material.GOLDEN_APPLE)) {
            if (var2.tU()) {
               return;
            }

            var1.getInventory().setItem(6, new ItemStack(Material.GOLDEN_APPLE, 16));
         }

         this.ai(var1, var2);
         this.bL(var1);
         if (this.s(var1, Material.GOLDEN_APPLE)) {
            var2.cfY = true;
            var2.cgb++;
            var2.cfZ = var3;
            var2.cga = 0L;
         }
      }
   }

   private void u(Player var1, nM var2, long var3) {
      int var5 = var2.cgW;
      this.ab(var1, var2);
      var2.cgd++;
      var2.cgW = 0;
      var2.cgX = 0;
      var2.cgY = null;
      var2.cgZ = null;
      var2.cha = 0;
      var2.chb = 0L;
      var2.chc = 0L;
      var2.chd = var3 + (var5 == 1 ? 8000L : 1500L);
      var2.cfF = 0;
      var2.cfE = 0L;
      var2.cgA = var3 + 7000L;
      var2.cgh = var2.uG() && var2.uE() && !var2.cgf && this.bG(var1);
      this.ag(var1, var2);
   }

   private void v(Player var1, nM var2, long var3) {
      this.ab(var1, var2);
      var2.cgd++;
      this.af(var2);
      var2.chd = var3 + 8000L;
      var2.cgA = 0L;
      var2.cgh = false;
      var2.cfH = false;
      this.am(var1, var2);
      this.ag(var1, var2);
   }

   private void x(Player var1, nM var2) {
      this.ab(var1, var2);
      var2.cgd++;
      this.af(var2);
      var2.chd = System.currentTimeMillis() + 600L;
      var2.cgA = 0L;
      var2.cgh = false;
      var2.cfH = false;
      this.am(var1, var2);
      this.ag(var1, var2);
   }

   private void y(Player var1, nM var2) {
      this.ab(var1, var2);
      var2.cgd++;
      this.af(var2);
      var2.chd = 0L;
      var2.cgA = 0L;
      var2.cgh = false;
      var2.cfH = false;
      this.am(var1, var2);
      this.ag(var1, var2);
   }

   private void af(nM var1) {
      var1.cgW = 0;
      var1.cgX = 0;
      var1.cgY = null;
      var1.cgZ = null;
      var1.cha = 0;
      var1.chb = 0L;
      var1.chc = 0L;
      var1.cfF = 0;
      var1.cfE = 0L;
   }

   private Location aq(Player var1, Player var2) {
      Location var3 = var1.getLocation();
      Vector var4 = var3.toVector().subtract(var2.getLocation().toVector());
      var4.setY(0.0);
      if (var4.lengthSquared() < 0.04) {
         var4 = var2.getLocation().getDirection().multiply(-1.0);
         var4.setY(0.0);
      }

      if (var4.lengthSquared() < 0.04) {
         var4 = new Vector(1.0, 0.0, 0.0);
      }

      var4.normalize();
      double var5 = ThreadLocalRandom.current().nextDouble(-0.22, 0.22);
      Vector var7 = new Vector(-var4.getZ(), 0.0, var4.getX()).multiply(var5);
      Vector var8 = var4.add(var7).normalize();
      Location var9 = var3.clone().add(var8.multiply(17.5));
      Location var10 = this.f(var9, var3.getY());
      return var10 == null ? var9.add(0.0, -6.0, 0.0) : var10;
   }

   private Location ar(Player var1, Player var2) {
      Location var3 = var1.getLocation();
      Location var4 = this.aq(var1, var2);
      Vector var5 = this.af(var3, var4);
      Location var6 = var3.clone().add(var5.multiply(32.0));
      var6.setY(var3.getY() + 5.0);
      return var6;
   }

   private Location f(Location var1, double var2) {
      if (var1 != null && var1.getWorld() != null) {
         double[][] var4 = new double[][]{{0.0, 0.0}, {2.0, 0.0}, {-2.0, 0.0}, {0.0, 2.0}, {0.0, -2.0}};
         int var5 = Math.min(var1.getWorld().getMaxHeight() - 3, (int)Math.floor(var2 + 8.0));
         int var6 = Math.max(var1.getWorld().getMinHeight() + 1, (int)Math.floor(var2 - 32.0));

         for (double[] var10 : var4) {
            int var11 = (int)Math.floor(var1.getX() + var10[0]);
            int var12 = (int)Math.floor(var1.getZ() + var10[1]);

            for (int var13 = var5; var13 >= var6; var13--) {
               Block var14 = var1.getWorld().getBlockAt(var11, var13 - 1, var12);
               Block var15 = var1.getWorld().getBlockAt(var11, var13, var12);
               Block var16 = var1.getWorld().getBlockAt(var11, var13 + 1, var12);
               if (var14.getType().isSolid() && this.an(var15) && this.an(var16)) {
                  return new Location(var1.getWorld(), var11 + 0.5, var13, var12 + 0.5);
               }
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private void z(Player var1, nM var2) {
      Location var3 = var2.cgY;
      Location var4 = var2.cgZ;
      if (var3 != null && var4 != null && var1.getWorld().equals(var4.getWorld())) {
         double var5 = this.h(var3, var1.getLocation());
         if (var5 >= 20.0) {
            Location var8 = this.f(var1.getLocation(), var1.getLocation().getY());
            if (var8 != null) {
               var2.cgZ = var8;
               var4 = var8;
            }

            this.p(var1, var4.clone().add(0.0, 0.25, 0.0));
         } else if (var5 < 15.0 && this.h(var1.getLocation(), var4) > 3.0) {
            Location var7 = var4.clone();
            var7.setY(var1.getEyeLocation().getY() - 0.2);
            this.p(var1, var7);
         } else {
            this.p(var1, var4.clone().add(0.0, 0.25, 0.0));
         }
      }
   }

   private void aa(Player var1, nM var2) {
      Location var3 = var2.cgY;
      Location var4 = var2.cgZ;
      if (var3 != null && var4 != null && var1.getWorld().equals(var4.getWorld())) {
         Vector var5 = this.af(var3, var4);
         Location var6 = var1.getLocation().clone().add(var5.multiply(32.0));
         var6.setY(Math.max(var3.getY() + 2.0, var1.getEyeLocation().getY() + 0.4));
         this.o(var1, var6);
      }
   }

   private boolean w(Player var1, nM var2, long var3) {
      Location var5 = var2.cgZ;
      if (var5 != null && this.ai(var1, var2, var3) && this.e(var1.getLocation(), 8) && this.aj(var1, var2, var3)) {
         var1.setSprinting(true);
         var1.setRotation(this.ag(var1.getLocation(), var5), 82.0F);
         if (!this.a(var1, var2, var3, var1.getLocation().getDirection().multiply(0.92))) {
            this.am(var1, var2);
            return false;
         } else {
            var2.cfI = var1.getLocation().getY();
            Location var6 = var5.clone();
            var6.setY(var1.getEyeLocation().getY() + 3.5);
            this.o(var1, var6);
            this.a(var1, var2, 0);
            return true;
         }
      } else {
         return false;
      }
   }

   private boolean x(Player var1, nM var2, long var3) {
      if (!this.ak(var1, var2)) {
         return false;
      } else if (var3 - var2.cfA < 900L) {
         return false;
      } else {
         var2.cfA = var3;
         return this.aZ(var1) && this.ah(var1, var2, var3);
      }
   }

   private boolean h(Player var1, Player var2, nM var3, long var4) {
      if (!var3.uG() || var3.cgf || !this.bG(var1) && !var3.cgh && var4 >= var3.cgA) {
         if (!this.ak(var1, var3)) {
            return false;
         } else if (var2 == null || var1.getLocation().distance(var2.getLocation()) <= 4.0 || var4 < var3.cgi || var4 < var3.cgA || var3.cgh) {
            return false;
         } else if (var4 - var3.cfB < 5000L) {
            return false;
         } else {
            AttributeInstance var6 = var1.getAttribute(Attribute.MAX_HEALTH);
            double var7 = var6 == null ? 20.0 : Math.max(1.0, var6.getValue());
            if (var1.getHealth() / var7 >= 0.4) {
               return false;
            } else if (var3.uH() && this.v(var1, var2, var3, var4)) {
               return false;
            } else if (this.y(var1, var3, var4)) {
               return false;
            } else {
               this.ai(var1, var3);
               this.bL(var1);
               if (!this.s(var1, Material.GOLDEN_APPLE)) {
                  return false;
               } else {
                  var1.setSprinting(false);
                  var3.cfY = true;
                  var3.cgb++;
                  var3.cfZ = var4;
                  var3.cga = 0L;
                  return true;
               }
            }
         }
      } else {
         return false;
      }
   }

   private boolean g(Player var1, Player var2, nM var3, long var4, boolean var6) {
      return !var6 || var4 < var3.cgi || var4 < var3.cgA || var3.cgh || this.y(var1, var3, var4) || var3.uH() && this.v(var1, var2, var3, var4);
   }

   private boolean y(Player var1, nM var2, long var3) {
      if (var2 == null || !var2.uK()) {
         return false;
      } else {
         return var3 < var2.cgc ? true : this.aZ(var1);
      }
   }

   private boolean aZ(Player var1) {
      boolean var2 = !var1.hasPotionEffect(PotionEffectType.STRENGTH) || !var1.hasPotionEffect(PotionEffectType.SPEED);
      return var2 && this.e(var1, PotionEffectType.STRENGTH) && this.e(var1, PotionEffectType.SPEED);
   }

   private boolean e(Player var1, PotionEffectType var2) {
      for (ItemStack var6 : var1.getInventory().getStorageContents()) {
         if (var6 != null
            && var6.getType() == Material.SPLASH_POTION
            && var6.getAmount() > 0
            && var6.getItemMeta() instanceof PotionMeta var7
            && var7.getCustomEffects().stream().anyMatch(var1x -> var1x.getType().equals(var2))) {
            return true;
         }
      }

      return false;
   }

   private void i(Player var1, Player var2, nM var3, long var4) {
      if (!this.ak(var1, var3)) {
         this.ab(var1, var3);
         this.ag(var1, var3);
      } else if (var4 - var3.cfZ >= 1600L) {
         this.aa(var1, var3, var4);
      } else {
         var1.setSprinting(false);
         if (var2 != null) {
            this.m(var1, var2, var3, var4, false);
            this.dnq.BF().Dd().o(var1, var2);
         }

         this.z(var1, var3, var4);
      }
   }

   private void z(Player var1, nM var2, long var3) {
      if (var3 - var2.cga >= 200L) {
         this.a(var1.getLocation(), Sound.ENTITY_GENERIC_EAT, 0.8F, 1.0F + ThreadLocalRandom.current().nextFloat() * 0.2F);
         Location var5 = var1.getEyeLocation().add(var1.getLocation().getDirection().multiply(0.3));
         var1.getWorld().spawnParticle(Particle.ITEM, var5, 5, 0.1, 0.1, 0.1, 0.05, new ItemStack(Material.GOLDEN_APPLE));
         var2.cga = var3;
      }
   }

   private void aa(Player var1, nM var2, long var3) {
      this.r(var1, Material.GOLDEN_APPLE);
      var2.cfB = var3;
      pZ.bv(var1);
      var1.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 100, 1));
      var1.addPotionEffect(new PotionEffect(PotionEffectType.ABSORPTION, 2400, 0));
      this.a(var1.getLocation(), Sound.ENTITY_PLAYER_BURP, 0.8F, 1.0F);
      if (var2.cgW != 1) {
         this.ag(var1, var2);
      }

      var2.cfY = false;
      var2.cgb++;
   }

   private void ab(Player var1, nM var2) {
      var2.cfY = false;
      var2.cgb++;
      var2.cga = 0L;
   }

   private boolean as(Player var1, Player var2) {
      if (var1 != null && var2 != null && var1.getWorld() == var2.getWorld()) {
         Location var3 = var1.getLocation();
         Location var4 = var2.getLocation();
         return !(Math.abs(var3.getY() - var4.getY()) > 1.1) && !(this.h(var3, var4) > 2.95) && this.ba(var1, var2)
            ? this.h(var3, 24.0) != null && this.h(var4, 24.0) != null
            : false;
      } else {
         return false;
      }
   }

   private boolean d(ud var1, Player var2, Player var3, nM var4, long var5, boolean var7) {
      if (var4.cgt != null) {
         return this.e(var1, var2, var3, var4, var5, var7);
      } else if (var7 && !var4.cfH && !var2.isGliding() && !var4.cfY && var5 >= var4.cgc && var4.cgW == 0 && var4.cfF != 2 && var4.cfF != 5 && var4.cfF != 6) {
         Location var8 = var2.getLocation();
         Location var9 = var3.getLocation();
         double var10 = this.h(var8, var9);
         double var12 = Math.abs(var9.getY() - var8.getY());
         if (var10 <= 3.3000000000000003 && var12 <= 0.8) {
            this.ah(var4);
            return false;
         } else {
            tR var14 = this.h(var8, 24.0);
            if (var14 == null) {
               this.ah(var4);
               return false;
            } else if (var4.cgq == null || var4.cgq.getWorld() != var8.getWorld() || this.e(var4.cgq, var8) >= 0.16) {
               var4.cgq = var8.clone();
               var4.cgr = var5;
               return false;
            } else if (var4.cgr <= 0L) {
               var4.cgr = var5;
               return false;
            } else if (var5 - var4.cgr < 700L) {
               return false;
            } else {
               boolean var15 = var14.NG() >= 9.0 && var4.uG() && var4.uE() && !var4.cgf && this.bG(var2) && this.k(var2, Material.WIND_CHARGE);
               Location var16 = var15 ? this.g(var8, var9, var14.NG()) : null;
               if (var16 != null) {
                  this.a(var1, var2, var4, var16, var5, true);
                  return this.e(var1, var2, var3, var4, var5, var7);
               } else {
                  var16 = this.e(var8, var9, var14.NG());
                  if (var16 == null) {
                     var4.cgr = var5 - 700L + 350L;
                     return false;
                  } else {
                     this.a(var1, var2, var4, var16, var5, false);
                     return this.e(var1, var2, var3, var4, var5, var7);
                  }
               }
            }
         }
      } else {
         this.ah(var4);
         return false;
      }
   }

   private void a(ud var1, Player var2, nM var3, Location var4, long var5, boolean var7) {
      var3.cgd++;
      var3.cfF = 0;
      var3.cfE = 0L;
      var3.cge = false;
      var3.cfW = false;
      var3.cgh = false;
      var3.cgs = var2.getLocation().clone();
      var3.cgt = var4.clone();
      var3.cgu = var5;
      var3.cgv = var5 + (var7 ? 9000L : 7000L);
      var3.cgw = 0L;
      var3.cgx = 0L;
      var3.cgy = var7;
      this.ah(var3);
      this.ab(var2, var3);
      this.ai(var2, var3);
      this.ai(var1);
      var1.NX().cancelNavigation();
      if (!var7) {
         this.am(var2, var3);
         this.ag(var2, var3);
      }
   }

   private boolean e(ud var1, Player var2, Player var3, nM var4, long var5, boolean var7) {
      Location var8 = var4.cgt;
      if (var8 == null || var8.getWorld() == null || var2.getWorld() != var8.getWorld()) {
         this.a(var1, var2, var4, var7);
         return false;
      } else {
         return var4.cgy ? this.g(var1, var2, var3, var4, var5, var7) : this.f(var1, var2, var3, var4, var5, var7);
      }
   }

   private boolean f(ud var1, Player var2, Player var3, nM var4, long var5, boolean var7) {
      Location var8 = var2.getLocation();
      Location var9 = var4.cgt;
      boolean var10 = this.h(var8, 24.0) == null;
      boolean var11 = this.h(var8, var9) <= 1.15;
      if (!var10 && !var11) {
         if (var5 >= var4.cgv) {
            tR var12 = this.h(var8, 24.0);
            Location var13 = var12 == null ? null : this.e(var8, var3.getLocation(), var12.NG());
            if (var13 == null) {
               this.a(var1, var2, var4, var7);
               return false;
            }

            var4.cgs = var8.clone();
            var4.cgt = var13;
            var4.cgv = var5 + 7000L;
            var4.cgx = 0L;
            var9 = var13;
         }

         if (!var7) {
            this.ai(var1);
            return true;
         } else {
            var2.setGravity(true);
            var2.setSprinting(true);
            this.bI(var2);
            this.ag(var2, var4);
            uf var14 = var1.NX();
            this.ai(var1);
            if (!var14.isNavigating() || var5 >= var4.cgx) {
               this.b(var14);
               var14.setTarget(var9.clone());
               var4.cgx = var5 + 450L;
            }

            return true;
         }
      } else {
         this.a(var1, var2, var4, var7);
         return false;
      }
   }

   private boolean g(ud var1, Player var2, Player var3, nM var4, long var5, boolean var7) {
      this.ai(var1);
      var1.NX().cancelNavigation();
      Location var8 = var4.cgt;
      if (var4.cgw <= 0L) {
         if (this.ai(var2, var4, var5) && this.b(var2, var4, var8, var5)) {
            return true;
         } else if (var5 - var4.cgu <= 1400L) {
            this.n(var2, var8);
            return true;
         } else {
            this.l(var1, var2, var3, var4, var5);
            return var4.cgt != null;
         }
      } else if (var7) {
         if (var5 - var4.cgw <= 1400L) {
            this.ac(var2, var4);
            return true;
         } else {
            this.l(var1, var2, var3, var4, var5);
            return var4.cgt != null;
         }
      } else if (this.bF(var2) && !this.ai(var2.getInventory().getChestplate())) {
         var4.cfH = true;
         if (!var2.isGliding()) {
            try {
               var2.setGliding(true);
            } catch (Exception var10) {
            }
         }

         this.af(var2, var4, var5);
         this.ab(var2, var4, var5);
         return true;
      } else {
         var4.cfH = false;
         return true;
      }
   }

   private boolean b(Player var1, nM var2, Location var3, long var4) {
      if (!this.aj(var1, var2, var4)) {
         return false;
      } else {
         this.n(var1, var3);
         if (!this.a(var1, var2, var4, var1.getLocation().getDirection().multiply(0.92))) {
            this.am(var1, var2);
            return false;
         } else {
            var2.cgw = var4;
            var2.cfI = var1.getLocation().getY();
            var2.cfJ = var2.cfI;
            var2.cfH = true;
            var2.cfF = 3;
            var2.cfE = var2.cgv;
            long var6 = var2.cgd;
            this.b(var1, var2, var6, 1L);
            this.ac(var1, var2);
            this.a(var1.getLocation(), Sound.ENTITY_WIND_CHARGE_WIND_BURST, 1.0F, 0.85F);
            return true;
         }
      }
   }

   private void n(Player var1, Location var2) {
      var1.setRotation(this.ag(var1.getLocation(), var2), 82.0F);
   }

   private void ac(Player var1, nM var2) {
      Location var3 = var2.cgt;
      Location var4 = var2.cgs;
      if (var3 != null && var4 != null) {
         Location var5 = var3.clone();
         var5.setY(Math.max(var5.getY() + 3.5, var4.getY() + 4.8));
         this.o(var1, var5);
      }
   }

   private void ab(Player var1, nM var2, long var3) {
      Location var5 = var2.cgt;
      Location var6 = var2.cgs;
      if (var5 != null && var6 != null) {
         boolean var7 = this.h(var1.getLocation(), 24.0) == null;
         Location var8 = var5.clone();
         if (!var7 && var3 < var2.cgv) {
            var8.setY(Math.max(var5.getY() + 3.5, var6.getY() + 4.8));
            this.o(var1, var8);
         } else {
            double var9 = this.h(var1.getLocation(), var5);
            var8.setY(var5.getY() + (var9 > 4.0 ? 0.9 : 0.15));
            this.p(var1, var8);
         }
      }
   }

   private void l(ud var1, Player var2, Player var3, nM var4, long var5) {
      this.am(var2, var4);
      this.ag(var2, var4);
      var4.cfH = false;
      var4.cfF = 0;
      var4.cfE = 0L;
      tR var7 = this.h(var2.getLocation(), 24.0);
      Location var8 = var7 == null ? null : this.e(var2.getLocation(), var3.getLocation(), var7.NG());
      if (var8 == null) {
         this.a(var1, var2, var4, this.aj(var2, var4));
      } else {
         var4.cgs = var2.getLocation().clone();
         var4.cgt = var8;
         var4.cgu = var5;
         var4.cgv = var5 + 7000L;
         var4.cgw = 0L;
         var4.cgx = 0L;
         var4.cgy = false;
      }
   }

   private void a(ud var1, Player var2, nM var3, boolean var4) {
      var3.cgd++;
      var1.NX().cancelNavigation();
      this.ag(var3);
      if (var4) {
         this.am(var2, var3);
         this.ag(var2, var3);
         var3.cfF = 0;
         var3.cfE = 0L;
      }
   }

   private void b(uf var1) {
      var1.getDefaultParameters().pathfinderType(um.MINECRAFT);
      var1.getDefaultParameters().straightLineTargetingDistance(0.0F);
      var1.getDefaultParameters().baseSpeed(1.0F);
      var1.getDefaultParameters().distanceMargin(1.15);
      var1.getDefaultParameters().pathDistanceMargin(1.15);
      var1.getDefaultParameters().fallDistance(3);
      var1.getDefaultParameters().updatePathRate(8);
      var1.getDefaultParameters().speedModifier(1.35F);

      try {
         var1.getLocalParameters().straightLineTargetingDistance(0.0F);
         var1.getLocalParameters().distanceMargin(1.15);
         var1.getLocalParameters().pathDistanceMargin(1.15);
         var1.getLocalParameters().fallDistance(3);
         var1.getLocalParameters().updatePathRate(8);
         var1.getLocalParameters().speedModifier(1.35F);
      } catch (Exception var3) {
      }
   }

   private void a(uf var1, boolean var2) {
      float var3 = var2 ? 0.58F : 1.15F;
      var1.getDefaultParameters().pathfinderType(um.MINECRAFT);
      var1.getDefaultParameters().straightLineTargetingDistance(0.0F);
      var1.getDefaultParameters().baseSpeed(1.0F);
      var1.getDefaultParameters().distanceMargin(1.15);
      var1.getDefaultParameters().pathDistanceMargin(1.15);
      var1.getDefaultParameters().fallDistance(3);
      var1.getDefaultParameters().updatePathRate(8);
      var1.getDefaultParameters().speedModifier(var3);

      try {
         var1.getLocalParameters().straightLineTargetingDistance(0.0F);
         var1.getLocalParameters().distanceMargin(1.15);
         var1.getLocalParameters().pathDistanceMargin(1.15);
         var1.getLocalParameters().fallDistance(3);
         var1.getLocalParameters().updatePathRate(8);
         var1.getLocalParameters().speedModifier(var3);
      } catch (Exception var5) {
      }
   }

   private void ag(nM var1) {
      var1.cgq = null;
      var1.cgr = 0L;
      var1.cgs = null;
      var1.cgt = null;
      var1.cgu = 0L;
      var1.cgv = 0L;
      var1.cgw = 0L;
      var1.cgx = 0L;
      var1.cgy = false;
   }

   private void ah(nM var1) {
      var1.cgq = null;
      var1.cgr = 0L;
   }

   private boolean h(Player var1, Player var2, nM var3, long var4, boolean var6) {
      long var7 = var6 ? 1200L : this.aw(var3);
      long var9 = this.ax(var3);
      if (!var3.uF()
         || !var3.uG()
         || var3.cgf
         || var4 - var3.cfx < var7
         || var4 - var3.cfw < var9
         || var1.getCooldown(Material.ENDER_PEARL) > 0
         || var1.getCooldown(Material.WIND_CHARGE) > 0
         || var3.cfF == 5) {
         return false;
      } else if (!this.k(var1, Material.ENDER_PEARL) || !this.k(var1, Material.WIND_CHARGE) || !this.k(var1, Material.ELYTRA) || !this.k(var1, Material.MACE)) {
         return false;
      } else if (this.l(var1, Material.ENDER_PEARL) < 2 && this.l(var1, Material.WIND_CHARGE) < 2) {
         return false;
      } else {
         double var11 = this.h(var1.getLocation(), var2.getLocation());
         if ((var6 || !(var11 < 8.0) && !(var11 > 28.0)) && this.e(var1.getLocation(), var6 ? 16 : 10) && (var6 || !this.u(var2, 5))) {
            tQ var13 = this.a(var1, var2, var11, var6);
            var1.setRotation(var13.yaw(), var13.pitch());
            Vector var14 = var1.getLocation().getDirection().normalize();
            Vector var15 = var14.clone().multiply(1.55);
            if (this.a(var1.getEyeLocation(), var15, 7) && this.a(var1, var2, var14, var6) != null) {
               boolean var16 = this.aq(var3);
               long var17 = ++var3.cgd;
               EnderPearl var19 = this.h(var1, var15);
               if (var19 == null) {
                  return false;
               } else {
                  var3.cfx = var4;
                  var3.cfF = 5;
                  var3.cfE = var4 + 1800L;
                  this.dnq.BD().b(var1, () -> {
                     if (this.ap(var1, var2) && !var1.isDead() && var3.cgd == var17) {
                        var1.setRotation(var13.yaw(), var13.pitch());
                        long var9x = System.currentTimeMillis();
                        if (!this.a(var1, var3, var9x, var14.clone().multiply(2.35))) {
                           if (var19.isValid()) {
                              var19.remove();
                           }

                           var3.cfF = 4;
                           var3.cfE = System.currentTimeMillis() + 900L;
                        } else {
                           this.b(var1, var3, var17, 2L);
                        }
                     } else {
                        if (var19.isValid()) {
                           var19.remove();
                        }
                     }
                  }, 2L);
                  this.dnq
                     .BD()
                     .b(
                        var1,
                        () -> {
                           if (this.ap(var1, var2) && !var1.isDead() && var3.cfF == 5 && var3.cgd == var17) {
                              if (!var16) {
                                 if (var19.isValid()) {
                                    var19.remove();
                                 }

                                 var3.cfF = 4;
                                 var3.cfE = System.currentTimeMillis() + 900L;
                                 this.b(var1, var3, var17, 1L);
                              } else {
                                 Location var10 = this.a(var1, var2, var14, var6);
                                 if (var10 == null) {
                                    if (var19.isValid()) {
                                       var19.remove();
                                    }

                                    var3.cfF = 4;
                                    var3.cfE = System.currentTimeMillis() + 900L;
                                 } else {
                                    if (var19.isValid()) {
                                       var19.remove();
                                    }

                                    var1.teleportAsync(var10)
                                       .whenComplete(
                                          (var6xx, var7xx) -> this.dnq
                                             .BD()
                                             .c(
                                                var1,
                                                () -> {
                                                   if (var7xx == null
                                                      && Boolean.TRUE.equals(var6xx)
                                                      && var3.cgd == var17
                                                      && Bukkit.isOwnedByCurrentRegion(var2)
                                                      && this.ap(var1, var2)) {
                                                      long var8x = System.currentTimeMillis();
                                                      Location var10x = var1.getLocation().clone();
                                                      if (!this.aj(var1, var3, var8x)) {
                                                         var3.cfF = 4;
                                                         var3.cfE = var8x + 900L;
                                                      } else {
                                                         var3.cfJ = var10x.getY();
                                                         var3.cfI = Math.min(var3.cfI, var10x.getY() - 5.0);
                                                         var3.cfW = false;
                                                         var3.cfX = 0L;
                                                         var3.cge = false;
                                                         var3.cgA = 0L;
                                                         var3.cfF = 6;
                                                         var3.cfE = var8x + 5200L;
                                                         if (!this.k(var1, var2, var3, var8x)) {
                                                            this.aw(var1, var2);
                                                         }
                                                      }
                                                   } else {
                                                      var3.cfF = 4;
                                                      var3.cfE = System.currentTimeMillis() + 900L;
                                                   }
                                                }
                                             )
                                       );
                                 }
                              }
                           } else {
                              if (var19.isValid()) {
                                 var19.remove();
                              }
                           }
                        },
                        6L
                     );
                  return true;
               }
            } else {
               return false;
            }
         } else {
            return false;
         }
      }
   }

   private boolean j(Player var1, Player var2, nM var3, long var4) {
      if (var3.cgf || !var3.cgh && var4 - var3.cfC < 850L || !this.ai(var1, var3, var4) || !this.e(var1.getLocation(), 10)) {
         return false;
      } else if (!this.aj(var1, var3, var4)) {
         return false;
      } else {
         long var6 = ++var3.cgd;
         var1.setSprinting(true);
         float var8 = this.ag(var1.getLocation(), var2.getLocation());
         var1.setRotation(var8, 82.0F);
         if (!this.a(var1, var3, var4, var1.getLocation().getDirection().multiply(0.92))) {
            this.am(var1, var3);
            var3.cgh = this.bG(var1);
            return false;
         } else {
            var3.cgh = false;
            if (var3.cgA > var4) {
               var3.cgA = Math.max(var3.cgA, var4 + 7000L);
            }

            var3.cfI = var1.getLocation().getY();
            Vector var9 = this.af(var1.getLocation(), var2.getLocation());
            Vector var10 = var9.clone().multiply(0.9);
            var10.setY(0.42);
            this.j(var1, var10);
            var3.cfF = 3;
            var3.cfE = var4 + 4800L;
            this.c(var3, var4);
            this.b(var1, var3, var6, 1L);
            this.dnq.BD().b(var1, () -> {
               if (this.ap(var1, var2) && !var1.isDead() && var3.cgd == var6 && var3.cfH && this.bF(var1)) {
                  this.au(var1, var2);
                  if (!this.bH(var1)) {
                     try {
                        var1.setGliding(true);
                     } catch (Exception var7) {
                     }
                  }
               }
            }, 1L);
            this.dnq.BD().b(var1, () -> this.b(var1, var2, var3, var6, 0), 8L);
            this.a(var1.getLocation(), Sound.ENTITY_WIND_CHARGE_WIND_BURST, 1.0F, 0.85F);
            return true;
         }
      }
   }

   static int aB(boolean var0) {
      return var0 ? 20 : 50;
   }

   private boolean ai(nM var1) {
      return var1.uG() && ThreadLocalRandom.current().nextInt(100) < aB(var1.uL());
   }

   private boolean k(Player var1, Player var2, nM var3, long var4) {
      if (this.bN(var2) && this.ai(var3) && this.bF(var1)) {
         Vector var6 = r(var2.getEyeLocation().getDirection());
         int var7 = this.c(var1, var2, var6);
         if (var7 == 0) {
            return false;
         } else {
            var3.cgM = true;
            var3.cgN = var2.getUniqueId();
            var3.cgO = var7;
            var3.cgT = var6;
            var3.cgQ = var4;
            var3.cgR = 0L;
            var3.cgS = var4 + 3200L;
            var3.cgJ = 3;
            var3.cgK = 0;
            var3.cge = false;
            var3.cgU = ThreadLocalRandom.current().nextInt(100) < 38;
            var3.cgV = false;
            double var8 = d(var1.getLocation().toVector().subtract(var2.getLocation().toVector()), var6);
            var3.cgP = var8 >= 1.15 ? 2 : 1;
            Location var10 = this.a(var2, var6, var7, var3.cgP == 1);
            this.a(var1, var2, var3, var10);
            return true;
         }
      } else {
         return false;
      }
   }

   private boolean h(ud var1, Player var2, Player var3, nM var4, long var5, boolean var7) {
      if (var4.cgM && var4.cgN != null && var4.cgN.equals(var3.getUniqueId()) && var5 < var4.cgS && var4.cfF == 6 && var4.cgT != null && !qi.g1(var2)) {
         this.ai(var1);
         var1.NX().cancelNavigation();
         if (var7) {
            this.aj(var4);
            return false;
         } else if (this.bF(var2) && !this.ai(var2.getInventory().getChestplate())) {
            var4.cfH = true;
            if (!var2.isGliding()) {
               try {
                  var2.setGliding(true);
               } catch (Exception var19) {
               }
            }

            Vector var8 = r(var4.cgT);
            Vector var9 = var2.getLocation().toVector().subtract(var3.getLocation().toVector());
            double var10 = d(var9, var8);
            double var12 = var2.getLocation().distance(var3.getLocation());
            if (var4.cgP == 1) {
               Location var14 = this.a(var3, var8, var4.cgO, true);
               double var15 = this.h(var2.getLocation(), var14);
               double var17 = var2.getLocation().getY() - var3.getLocation().getY();
               if (!(var10 >= 1.15) || !(var15 <= 1.6) && !(var17 <= 4.2)) {
                  this.a(var2, var3, var4, var14);
                  return true;
               }

               var4.cgP = 2;
            }

            if (var4.cgP == 2) {
               if (var4.cgU && !var4.cgV && var10 <= 0.9 && var10 >= -0.15 && var12 <= 3.15) {
                  this.a(var2, this.dnq.BE().Cn().Ch(), false);
                  this.o(var2, var3.getEyeLocation());
                  var2.swingMainHand();
                  var4.cgV = true;
               }

               if (!(var10 <= -0.45) || !(var12 <= 2.65)) {
                  Location var21 = this.a(var3, var8, var4.cgO, false);
                  this.a(var2, var3, var4, var21);
                  return true;
               }

               var4.cgP = 3;
               var4.cgR = var5;
            }

            if (var4.cgP != 3) {
               this.aj(var4);
               return false;
            } else if (var5 - var4.cgR > 550L) {
               this.aj(var4);
               return false;
            } else {
               boolean var20 = !this.dnq.BF().Dc().a(var3, var2);
               if (var20 && var12 <= this.bD(var2) + 0.08 && var2.getVelocity().getY() < -0.08) {
                  this.b(var2, var3, var4, true);
                  this.k(var2, var3, var4);
                  double var22 = this.b(var2, var4, true);
                  if (!this.dnq.BF().Dc().a(var3, var2) && var22 >= 0.75 && this.j(var2, var3, var4)) {
                     this.aj(var4);
                     this.i(var2, var3, var4, var5, this.g(var2, var3, var4));
                     return true;
                  }
               }

               this.av(var2, var3);
               return true;
            }
         } else {
            this.aj(var4);
            return false;
         }
      } else {
         this.aj(var4);
         return false;
      }
   }

   private int c(Player var1, Player var2, Vector var3) {
      boolean var4 = this.a(var1, var2, var3, -1);
      boolean var5 = this.a(var1, var2, var3, 1);
      if (!var4 && !var5) {
         return 0;
      } else if (var4 != var5) {
         return var4 ? -1 : 1;
      } else {
         Location var6 = this.a(var2, var3, -1, true);
         Location var7 = this.a(var2, var3, 1, true);
         double var8 = var1.getLocation().distanceSquared(var6);
         double var10 = var1.getLocation().distanceSquared(var7);
         if (Math.abs(var8 - var10) > 0.25) {
            return var8 < var10 ? -1 : 1;
         } else {
            return ThreadLocalRandom.current().nextBoolean() ? -1 : 1;
         }
      }
   }

   private Location a(Player var1, Vector var2, int var3, boolean var4) {
      Location var5 = var1.getLocation().clone();
      Vector var6 = var4 ? a(var2, var3) : b(var2, var3);
      var5.add(var6);
      var5.setY(var1.getLocation().getY() + (var4 ? 2.55 : 0.2));
      return var5;
   }

   static Vector a(Vector var0, int var1) {
      Vector var2 = r(var0);
      return var2.clone().multiply(2.35).add(c(var2, var1));
   }

   static Vector b(Vector var0, int var1) {
      Vector var2 = r(var0);
      return var2.clone().multiply(-1.25).add(c(var2, var1));
   }

   private static Vector c(Vector var0, int var1) {
      return new Vector(-var0.getZ(), 0.0, var0.getX()).multiply(var1 < 0 ? -0.72 : 0.72);
   }

   static double d(Vector var0, Vector var1) {
      if (var0 == null) {
         return 0.0;
      } else {
         Vector var2 = var0.clone();
         var2.setY(0.0);
         return var2.dot(r(var1));
      }
   }

   private static Vector r(Vector var0) {
      Vector var1 = var0 == null ? new Vector(0.0, 0.0, 1.0) : var0.clone();
      var1.setY(0.0);
      if (var1.lengthSquared() < 1.0E-6) {
         var1.setZ(1.0);
      }

      return var1.normalize();
   }

   private boolean a(Player var1, Player var2, Vector var3, int var4) {
      Location var5 = this.a(var2, var3, var4, true);
      Location var6 = this.a(var2, var3, var4, false);
      if (this.ar(var5) && this.ar(var6)) {
         Location var7 = var1.getLocation().clone().add(0.0, 0.9, 0.0);
         Location var8 = var5.clone().add(0.0, 0.9, 0.0);
         Location var9 = var6.clone().add(0.0, 0.9, 0.0);
         return this.x(var7, var8) && this.x(var8, var9);
      } else {
         return false;
      }
   }

   private void a(Player var1, Player var2, nM var3, Location var4) {
      tM var5 = this.b(var3, true);
      Location var6 = var1.getLocation();
      double var7 = Math.max(0.1, var1.getEyeLocation().getY() - var6.getY());
      tP var9 = a(
         var6.toVector(),
         var1.getVelocity(),
         var6.getYaw(),
         var6.getPitch(),
         var4.toVector(),
         this.ae(var2, var3),
         var7,
         Math.max(0.4, var2.getBoundingBox().getHeight()),
         var5.Nx(),
         var5.Ny()
      );
      this.a(var1, var9, var5);
   }

   private boolean x(Location var1, Location var2) {
      Vector var3 = var2.toVector().subtract(var1.toVector());
      double var4 = var3.length();
      if (var4 < 0.1) {
         return true;
      } else {
         RayTraceResult var6 = var1.getWorld().rayTraceBlocks(var1, var3.normalize(), var4, FluidCollisionMode.NEVER, true);
         return var6 == null || var6.getHitBlock() == null;
      }
   }

   private void aj(nM var1) {
      var1.cgM = false;
      var1.cgN = null;
      var1.cgO = 0;
      var1.cgP = 0;
      var1.cgQ = 0L;
      var1.cgR = 0L;
      var1.cgS = 0L;
      var1.cgT = null;
      var1.cgU = false;
      var1.cgV = false;
      if (var1.cgJ == 3) {
         var1.cgJ = 0;
      }
   }

   private boolean a(Player var1, Player var2, nM var3, long var4, double var6) {
      if (!var3.cgf) {
         return false;
      } else if (var6 >= 8.0 && this.l(var1, var2, var3, var4)) {
         return true;
      } else {
         boolean var8 = var4 - var3.cfK >= 1400L;
         if (var8) {
            var3.cfK = var4;
         }

         return var8 && var3.uE() && var6 >= 3.0 && var6 <= 8.0 && ThreadLocalRandom.current().nextInt(100) < 28 && this.m(var1, var2, var3, var4);
      }
   }

   private boolean l(Player var1, Player var2, nM var3, long var4) {
      if (var3.uF() && var4 - var3.cfx >= this.aw(var3) && var1.getCooldown(Material.ENDER_PEARL) <= 0 && this.k(var1, Material.ENDER_PEARL)) {
         Location var6 = this.d(var2, 0.65).add(0.0, 0.35, 0.0);
         Vector var7 = var6.toVector().subtract(var1.getEyeLocation().toVector());
         double var8 = Math.sqrt(var7.getX() * var7.getX() + var7.getZ() * var7.getZ());
         if (var8 < 0.1) {
            return false;
         } else {
            Vector var10 = new Vector(var7.getX(), 0.0, var7.getZ()).normalize().multiply(Math.min(1.55, 1.0 + var8 * 0.035));
            var10.setY(Math.max(0.18, Math.min(0.72, 0.22 + var7.getY() * 0.06 + var8 * 0.012)));
            this.j(var1, var10);
            EnderPearl var11 = this.h(var1, var10);
            if (var11 == null) {
               return false;
            } else {
               var3.cfx = var4;
               var3.cfF = 4;
               var3.cfE = var4 + 1400L;
               long var12 = ++var3.cgd;
               this.b(var1, var3, var12, 2L);
               return true;
            }
         }
      } else {
         return false;
      }
   }

   private boolean m(Player var1, Player var2, nM var3, long var4) {
      if (var4 - var3.cfw >= this.av(var3) && this.k(var1, Material.WIND_CHARGE) && this.e(var1.getLocation(), 6)) {
         var1.setRotation(this.ag(var1.getLocation(), var2.getLocation()), 90.0F);
         if (!this.a(var1, var3, var4, new Vector(0.0, -0.92, 0.0))) {
            return false;
         } else {
            var3.cfJ = var1.getLocation().getY();
            var3.cge = false;
            var3.cfF = 1;
            var3.cfE = var4 + 2200L;
            this.c(var3, var4);
            return true;
         }
      } else {
         return false;
      }
   }

   private void b(Player var1, Player var2, nM var3, long var4, int var6) {
      if (this.ap(var1, var2) && !var1.isDead() && var3.cgd == var4 && var3.cfF == 3 && var3.cfH && this.bF(var1)) {
         long var7 = System.currentTimeMillis();
         if (this.aj(var1, var3)) {
            if (var6 < 22 && var7 - var3.cfC <= 1400L) {
               this.au(var1, var2);
               this.dnq.BD().b(var1, () -> this.b(var1, var2, var3, var4, var6 + 1), 1L);
            } else {
               this.am(var1, var3);
               var3.cgh = this.bG(var1);
               var3.cfF = 4;
               var3.cfE = var7 + 500L;
            }
         } else {
            if (!var1.isGliding()) {
               try {
                  var1.setGliding(true);
               } catch (Exception var13) {
               }
            }

            this.af(var1, var3, var7);
            double var9 = Math.max(0.0, var1.getLocation().getY() - var3.cfI);
            boolean var11 = var7 < var3.cgA;
            boolean var12 = var9 >= (var11 ? 3.0 : 7.0) || var9 >= (var11 ? 2.5 : 5.5) && var1.getVelocity().getY() <= 0.08 || var6 >= (var11 ? 10 : 18);
            if (!var12 || !this.h(var1, var2, var3, var7, true)) {
               if (var6 >= 40) {
                  var3.cfF = 4;
                  var3.cfE = var7 + 900L;
               } else {
                  this.au(var1, var2);
                  this.dnq.BD().b(var1, () -> this.b(var1, var2, var3, var4, var6 + 1), 3L);
               }
            }
         }
      }
   }

   private void a(ud var1, Player var2, Player var3, nM var4, long var5, boolean var7, double var8) {
      if (var7) {
         if (var4.cfF == 3 && var5 - var4.cfC <= 1400L) {
            try {
               var2.setGliding(false);
            } catch (Exception var11) {
            }

            this.ai(var1);
            var1.NX().cancelNavigation();
         } else {
            ItemStack var10 = var2.getInventory().getChestplate();
            var4.cgh = var4.uG() && var10 != null && var10.getType() == Material.ELYTRA && !this.ai(var10);
            this.am(var2, var4);
            var4.cfF = 4;
            var4.cfE = var5 + 650L;
         }
      } else {
         this.ai(var1);
         var1.NX().cancelNavigation();
         if (!this.bF(var2)) {
            try {
               var2.setGliding(false);
            } catch (Exception var12) {
            }

            var4.cfH = false;
         } else {
            if (!var2.isGliding() && !var7) {
               try {
                  var2.setGliding(true);
               } catch (Exception var13) {
               }
            }
         }
      }
   }

   private void a(Player var1, nM var2, long var3, boolean var5) {
      if (var2.cfF == 5 && var3 > var2.cfE) {
         var2.cgd++;
         var2.cfF = 4;
         var2.cfE = var3 + 500L;
         var2.cge = false;
      }

      if (!var5 && this.bF(var1) && !this.ai(var1.getInventory().getChestplate())) {
         var2.cfH = true;
      } else {
         if (!this.bF(var1) && var2.cfH) {
            var2.cfH = false;
         }
      }
   }

   private boolean b(Player var1, nM var2, long var3, boolean var5) {
      boolean var6 = var2.cge && var3 - var2.cfy >= 0L && var3 - var2.cfy <= 175L;
      if (!var6) {
         var2.cgd++;
      }

      var2.cfF = 0;
      var2.cfE = 0L;
      var2.cfG = 0;
      var2.cge = false;
      var2.cfW = false;
      var2.cfX = 0L;
      if (!var2.cgM && var2.cgJ == 2) {
         var2.cgJ = 0;
         var2.cgK = 0;
      }

      var2.cgH = var5 ? var3 + 4500L : 0L;
      var2.cgA = var5 ? 0L : var3 + 7000L;
      var2.cgh = !var5 && var2.uG() && var2.uE() && !var2.cgf && this.bG(var1);
      this.am(var1, var2);
      this.ag(var1, var2);
      var1.setFallDistance(0.0F);
      return var6;
   }

   private boolean d(Player var1, Player var2, nM var3, long var4, double var6, double var8) {
      boolean var10 = var3.cfF == 0 || var3.cfF == 4 || var3.cfF == 1 || var3.cfF == 3 && var4 >= var3.cfE || var3.cfF == 6 && var4 >= var3.cfE;
      if (!var10) {
         return false;
      } else {
         var3.cge = false;
         boolean var11 = var4 < var3.cgA;
         if (this.h(var1, var2, var3, var4, true)) {
            return true;
         } else if (var6 >= 1.0 && var8 <= 11.0) {
            var3.cfF = 6;
            var3.cfE = var4 + 2400L;
            this.av(var1, var2);
            if (var1.getVelocity().getY() < -0.08 && this.j(var1, var2, var3)) {
               if (this.w(var1, var2, var3, var4)) {
                  if (!var3.uL()) {
                     this.s(var1, var2, var3, var4);
                  }
               } else {
                  this.i(var1, var2, var3, var4, this.g(var1, var2, var3));
               }
            }

            return true;
         } else if (var1.getVelocity().getY() < -0.12) {
            this.at(var1, var2);
            return true;
         } else if (var11) {
            this.au(var1, var2);
            return true;
         } else {
            return false;
         }
      }
   }

   private void at(Player var1, Player var2) {
      Location var3 = this.b(var1, var2, 0.45, 0.35);
      var3.setY(Math.min(var3.getY(), var1.getEyeLocation().getY() - 0.75));
      this.p(var1, var3);
   }

   private void au(Player var1, Player var2) {
      Location var3 = this.b(var1, var2, 1.1, 9.0);
      this.o(var1, var3);
   }

   private void av(Player var1, Player var2) {
      nM var3 = this.bO(var1);
      tM var4 = this.b(var3, true);
      Location var5 = var1.getLocation();
      Location var6 = var2.getLocation();
      double var7 = Math.max(0.1, var1.getEyeLocation().getY() - var5.getY());
      double var9 = Math.max(0.4, var2.getBoundingBox().getHeight());
      tP var11 = a(var5.toVector(), var1.getVelocity(), var5.getYaw(), var5.getPitch(), var6.toVector(), this.ae(var2, var3), var7, var9, var4.Nx(), var4.Ny());
      this.a(var1, var11, var4);
   }

   private void aw(Player var1, Player var2) {
      Location var3 = this.c(var1, var2, 0.52);
      this.p(var1, var3);
   }

   private Location c(Player var1, Player var2, double var3) {
      double var5 = this.h(var1.getLocation(), var2.getLocation());
      double var7 = Math.max(0.08, var1.getVelocity().clone().setY(0.0).length());
      double var9 = Math.min(1.35, Math.max(var3, var5 * 0.08 / var7));
      double var11 = var5 > 4.0 ? 0.22 : (var5 > 2.0 ? 0.28 : 0.35);
      double var13 = var5 > 3.0 ? 0.56 : 0.72;
      return this.a(var1, var2, var9, var13, var11);
   }

   static tP a(Vector var0, Vector var1, float var2, float var3, Vector var4, Vector var5, double var6, double var8, float var10, float var11) {
      Vector var12 = var5 == null ? new Vector() : var5.clone();
      var12.setY(Math.max(-0.25, Math.min(0.25, var12.getY())));
      e(var12, 0.48);
      double var13 = Double.POSITIVE_INFINITY;
      double var15 = Double.POSITIVE_INFINITY;
      float var17 = var2;
      float var18 = var3;
      int var19 = 1;

      for (int var20 = 0; var20 < 5; var20++) {
         byte var21 = switch (var20) {
            case 1 -> 7;
            case 2 -> 13;
            case 3 -> 19;
            case 4 -> 26;
            default -> 0;
         };
         double var22 = var4.getX() + var12.getX() * var21;
         double var24 = var4.getZ() + var12.getZ() * var21;
         double var26 = var22 - var0.getX();
         double var28 = var24 - var0.getZ();
         float var30 = (float)Math.toDegrees(Math.atan2(-var26, var28));

         for (int var31 = 0; var31 < 12; var31++) {
            float var32 = switch (var31) {
               case 0 -> -20.0F;
               case 1 -> -10.0F;
               case 2 -> 0.0F;
               case 3 -> 10.0F;
               case 4 -> 20.0F;
               case 5 -> 30.0F;
               case 6 -> 40.0F;
               case 7 -> 50.0F;
               case 8 -> 60.0F;
               case 9 -> 70.0F;
               case 10 -> 80.0F;
               default -> 88.0F;
            };
            double var33 = var0.getX();
            double var35 = var0.getY();
            double var37 = var0.getZ();
            double var39 = var1.getX();
            double var41 = var1.getY();
            double var43 = var1.getZ();
            float var45 = var2;
            float var46 = var3;

            for (int var47 = 1; var47 <= 30; var47++) {
               var45 += f(s(var30 - var45), var10);
               float var85 = var46 + f(var32 - var46, var11);
               var46 = Math.max(-90.0F, Math.min(90.0F, var85));
               double var48 = Math.toRadians(var45);
               double var50 = Math.toRadians(var46);
               double var52 = Math.cos(var50);
               double var54 = -Math.sin(var48) * var52;
               double var56 = Math.cos(var48) * var52;
               double var58 = Math.sqrt(var54 * var54 + var56 * var56);
               double var60 = Math.sqrt(var39 * var39 + var43 * var43);
               double var62 = var52 * var52;
               var41 += 0.08 * (-1.0 + var62 * 0.75);
               if (var41 < 0.0 && var58 > 1.0E-8) {
                  double var64 = var41 * -0.1 * var62;
                  var39 += var54 * var64 / var58;
                  var41 += var64;
                  var43 += var56 * var64 / var58;
               }

               if (var46 < 0.0F && var58 > 1.0E-8) {
                  double var86 = var60 * -Math.sin(var50) * 0.04;
                  var39 += -var54 * var86 / var58;
                  var41 += var86 * 3.2;
                  var43 += -var56 * var86 / var58;
               }

               if (var58 > 1.0E-8) {
                  var39 += (var54 / var58 * var60 - var39) * 0.1;
                  var43 += (var56 / var58 * var60 - var43) * 0.1;
               }

               var39 *= 0.99F;
               var41 *= 0.98F;
               var43 *= 0.99F;
               var33 += var39;
               var35 += var41;
               var37 += var43;
               double var87 = var4.getX() + var12.getX() * var47;
               double var66 = var4.getY() + var12.getY() * var47;
               double var68 = var4.getZ() + var12.getZ() * var47;
               double var70 = var33 - var87;
               double var72 = var37 - var68;
               double var74 = Math.sqrt(var70 * var70 + var72 * var72);
               double var76 = var35 + var6;
               double var78 = Math.max(0.0, Math.max(var66 - var76, var76 - (var66 + var8)));
               double var80 = Math.abs(var74 - 0.55);
               double var82 = var80 * var80 + var78 * var78 * 1.25 + (var41 > -0.08 ? 0.2 : 0.0) + var47 * 5.0E-4;
               if (var82 < var13) {
                  var13 = var82;
                  var17 = var30;
                  var18 = var32;
                  var19 = var47;
                  var15 = Math.sqrt(var74 * var74 + var78 * var78);
               }

               if (var35 <= var66 + 0.02 && var47 > 2) {
                  break;
               }
            }
         }
      }

      return new tP(var17, var18, var19, var15);
   }

   private void a(Player var1, tP var2, tM var3) {
      Location var4 = var1.getLocation();
      float var5 = s(var2.yaw() - var4.getYaw());
      float var6 = var2.pitch() - var4.getPitch();
      float var7 = var4.getYaw() + f(var5, var3.Nx());
      float var8 = var4.getPitch() + f(var6, var3.Ny());
      var1.setRotation(var7, Math.max(-90.0F, Math.min(90.0F, var8)));
   }

   private static Vector e(Vector var0, double var1) {
      double var3 = Math.sqrt(var0.getX() * var0.getX() + var0.getZ() * var0.getZ());
      if (var3 > var1 && var3 > 1.0E-4) {
         double var5 = var1 / var3;
         var0.setX(var0.getX() * var5);
         var0.setZ(var0.getZ() * var5);
      }

      return var0;
   }

   private void ad(Player var1, nM var2) {
      if (var1 != null && var2 != null) {
         Location var3 = var1.getLocation();
         int var4 = this.bA(var1);
         if (var1.getUniqueId().equals(var2.cfS) && var2.cfT != null && var2.cfT.getWorld() == var3.getWorld() && var4 > var2.cfV) {
            int var5 = var4 - var2.cfV;
            Vector var6 = a(var2.cfT.toVector(), var3.toVector(), var5, var1.getVelocity());
            double var7 = 1.0 - Math.pow(0.28, Math.min(4, var5));
            Vector var9 = var2.cfU == null ? new Vector() : var2.cfU;
            Vector var10 = var9.clone().multiply(1.0 - var7).add(var6.clone().multiply(var7));
            var10.setY(Math.max(-0.25, Math.min(0.25, var10.getY())));
            e(var10, 0.48);
            var2.cfU = var10;
            var2.cfT = var3.clone();
            var2.cfV = var4;
         } else {
            if (!var1.getUniqueId().equals(var2.cfS) || var2.cfT == null || var2.cfT.getWorld() != var3.getWorld()) {
               var2.cfU = new Vector();
            }

            var2.cfS = var1.getUniqueId();
            var2.cfT = var3.clone();
            var2.cfV = var4;
         }
      }
   }

   private Vector ae(Player var1, nM var2) {
      this.ad(var1, var2);
      if (var2 != null && var2.cfU != null) {
         return var2.cfU.clone();
      } else {
         return var1 == null ? new Vector() : var1.getVelocity().clone();
      }
   }

   static Vector a(Vector var0, Vector var1, int var2, Vector var3) {
      if (var0 != null && var1 != null && var2 > 0) {
         Vector var4 = var1.clone().subtract(var0).multiply(1.0 / var2);
         Vector var5 = var3 == null ? new Vector() : var3.clone();
         double var6 = var4.clone().setY(0.0).length();
         double var8 = var5.clone().setY(0.0).length();
         if (var6 > 0.85 || Math.abs(var4.getY()) > 1.25) {
            var4 = var5;
         } else if (var6 < 0.015 && var8 > 0.03) {
            var4.setX(var5.getX());
            var4.setZ(var5.getZ());
         }

         if (Math.abs(var5.getY()) > Math.abs(var4.getY()) && Math.abs(var5.getY()) <= 1.25) {
            var4.setY(var5.getY());
         }

         var4.setY(Math.max(-0.25, Math.min(0.25, var4.getY())));
         return e(var4, 0.48);
      } else {
         return var3 == null ? new Vector() : var3.clone();
      }
   }

   private int bA(Player var1) {
      try {
         return Bukkit.getCurrentTick();
      } catch (Throwable var3) {
         return var1.getTicksLived();
      }
   }

   private void ak(nM var1) {
      var1.cfS = null;
      var1.cfT = null;
      var1.cfU = new Vector();
      var1.cfV = Integer.MIN_VALUE;
   }

   private Location b(Player var1, Player var2, double var3, double var5) {
      Location var7 = this.d(var2, 0.55);
      Vector var8 = var2.getLocation().toVector().subtract(var1.getLocation().toVector());
      var8.setY(0.0);
      if (var8.lengthSquared() < 0.04) {
         var8 = var2.getLocation().getDirection();
         var8.setY(0.0);
      }

      if (var8.lengthSquared() < 0.04) {
         var8 = new Vector(1.0, 0.0, 0.0);
      }

      var8.normalize();
      Vector var9 = new Vector(-var8.getZ(), 0.0, var8.getX());
      if ((var1.getUniqueId().getLeastSignificantBits() & 1L) == 0L) {
         var9.multiply(-1.0);
      }

      return var7.add(var9.multiply(Math.max(var3, 0.65))).add(0.0, var5, 0.0);
   }

   private Location a(Player var1, Player var2, double var3, double var5, double var7) {
      return this.d(var2, var3).add(this.ax(var1, var2).multiply(var7)).add(0.0, var5, 0.0);
   }

   private Vector ax(Player var1, Player var2) {
      Vector var3 = var1.getLocation().toVector().subtract(var2.getLocation().toVector());
      var3.setY(0.0);
      if (var3.lengthSquared() >= 1.0E-5) {
         return var3.normalize();
      } else {
         Vector var4 = var2.getLocation().getDirection();
         var4.setY(0.0);
         if (var4.lengthSquared() < 0.01) {
            var4 = new Vector(1.0, 0.0, 0.0);
         }

         var4.normalize();
         return new Vector(-var4.getZ(), 0.0, var4.getX()).normalize();
      }
   }

   private void i(Player var1, Player var2, nM var3, long var4, boolean var6) {
      boolean var7 = false;
      boolean var8 = this.al(var3);
      boolean var9 = !this.aj(var1, var3) || var8;
      if (!var9 || this.bC(var1)) {
         boolean var10 = var9 && this.bC(var1);
         if (var10 || var7 || var8 || var4 - var3.cfy >= this.as(var3)) {
            if (!var10 || !var3.cge) {
               this.k(var1, var2, var3);
               if (this.j(var1, var2, var3)) {
                  double var11 = this.b(var1, var3, var8);
                  double var13 = var3.cfF != 6 && !var7 ? 0.75 : 1.5;
                  if (!(var11 < var13)) {
                     if (var7) {
                        var6 = false;
                     }

                     if (!this.an(var3)) {
                        this.a(var1, var2, var3, var4, var6, var10);
                     } else {
                        this.al(var1, var3);
                        if (var10) {
                           var3.cge = true;
                        }

                        long var15 = ++var3.cgd;
                        var3.cfy = var4;
                        var3.cdA = var4;
                        this.k(var1, var2, var3);
                        boolean var19 = var6;
                        boolean var20 = !var8 && !var7;
                        if (var20) {
                           this.ag(var1, var3);
                        }

                        if (var20) {
                           this.dnq.BD().b(var1, () -> this.a(var1, var2, var3, var11, var19, var7, var15), 1L);
                        } else {
                           this.a(var1, var2, var3, var11, var19, var7, var15);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private boolean al(nM var1) {
      return var1.cfH || var1.cfF == 3 || var1.cfF == 6;
   }

   private void a(Player var1, Player var2, nM var3, double var4, boolean var6, boolean var7, long var8) {
      if (var3.cgd == var8 && this.ap(var1, var2)) {
         if (!var7 && !this.bC(var1)) {
            var3.cge = false;
            this.ag(var1, var3);
         } else {
            this.k(var1, var2, var3);
            if (!this.bF(var1) && this.f(var1, var2, this.bD(var1))) {
               this.a(var1, var2, var3, System.currentTimeMillis(), var6, var8, var4);
            } else if (!this.bF(var1) && this.j(var1, var2, var3)) {
               ItemStack var10 = var6 ? this.dnq.BE().Cn().Ci() : this.dnq.BE().Cn().Ch();
               this.a(var1, var10, var6);
               this.k(var1, var2, var3);
               var1.setFallDistance((float)Math.max((double)var1.getFallDistance(), var4));
               if (var6 && !this.ao(var3)) {
                  this.a(var1, var2, var3, var10, var8);
               } else {
                  this.a(var1, var2, var10, var4, var6, var7);
               }

               this.c(var3, System.currentTimeMillis());
               var3.cgi = 0L;
               var3.cgj = 0L;
               var3.cgk = 0L;
               var3.cgl = 0L;
               var3.cfF = var6 ? 4 : 1;
               var3.cfE = System.currentTimeMillis() + (var6 ? 900L : 1500L);
               this.b(var1, var3, var8, 1L);
               if (!var6 && var3.uN() && var3.cfG < this.ar(var3)) {
                  var3.cfG++;
                  var3.cfE = System.currentTimeMillis() + 2800L;
               } else {
                  var3.cfG = 0;
                  this.am(var1, var3);
                  this.o(var1, var2, var3, var8);
               }
            } else {
               var3.cge = false;
               this.ag(var1, var3);
               if (!this.bF(var1)) {
                  this.o(var1, var2, var3, var8);
               }
            }
         }
      }
   }

   private void a(Player var1, ItemStack var2, boolean var3) {
      ud var4 = uk.Oa().at(var1);
      nM var5 = var4 == null ? null : var4.ah(nM.class);
      if (var5 != null && var5.tU()) {
         int var7 = this.f(var1, var3);
         if (var7 >= 0) {
            var1.getInventory().setHeldItemSlot(var7);
         }
      } else {
         int var6 = var3 ? 2 : 1;
         var1.getInventory().setItem(var6, var2);
         var1.getInventory().setHeldItemSlot(var6);
         var1.getInventory().setItemInMainHand(var2);
      }
   }

   private void a(Player var1, Player var2, ItemStack var3, double var4, boolean var6, boolean var7) {
      if (var6) {
         this.ay(var1, var2);
      } else {
         double var8 = this.a(var1, var3, var4);
         if (var7) {
            this.a(var1, var2, var3, var4, var8);
         } else {
            var1.swingMainHand();
            this.b(var1, var2, var3, var4, var8);
         }
      }
   }

   private void a(Player var1, Player var2, nM var3, ItemStack var4, long var5) {
      this.a(var1, var2, var3, var4, var5, false);
   }

   private void a(Player var1, Player var2, nM var3, ItemStack var4, long var5, boolean var7) {
      this.ag(var1, var3);
      this.a(var1, var2, var3, var7, false);
      this.d(var1, var2, var7);
      if (var3.cgd == var5 && this.ap(var1, var2)) {
         this.a(var1, var4, true);
         this.a(var1, var2, var3, var7, true);
         var1.swingMainHand();
      }
   }

   private void a(Player var1, Player var2, ItemStack var3, double var4, double var6) {
      tO var8 = this.bM(var2);

      try {
         var1.swingMainHand();
         this.b(var1, var2, var3, var4, var6);
      } finally {
         this.a(var2, var8);
      }
   }

   private void b(Player var1, Player var2, ItemStack var3, double var4, double var6) {
      if (this.ap(var1, var2) && !var1.isDead()) {
         double var8 = this.bD(var1);
         if (!this.e(var1, var2, var8)) {
            this.g(var1, var2, var8);
         } else if (this.bc(var2, var1)) {
            var2.damage(var6, var1);
            this.bK(var2);
         } else {
            var2.setNoDamageTicks(0);
            var2.setLastDamage(0.0);
            var2.damage(var6, var1);
            var1.setFallDistance(0.0F);
            this.g(var2.getLocation(), var4);
            this.b(var1, var3, var4);
         }
      }
   }

   private boolean a(Player var1, Player var2, nM var3, long var4, boolean var6, long var7, double var9) {
      Entity var11 = this.h(var1, var2, this.bD(var1));
      if (var11 != null && !var11.getUniqueId().equals(var2.getUniqueId())) {
         double var12 = var3.cfF == 6 ? 1.5 : 0.75;
         if (!(var9 < var12) && this.bC(var1)) {
            long var14 = var7 > 0L ? var7 : ++var3.cgd;
            ItemStack var16 = var6 ? this.dnq.BE().Cn().Ci() : this.dnq.BE().Cn().Ch();
            this.al(var1, var3);
            this.a(var1, var16, var6);
            var1.setFallDistance((float)Math.max((double)var1.getFallDistance(), var9));
            var1.swingMainHand();
            double var17 = this.a(var1, var16, var9);
            this.a(var1, var11, var16, var9, var17);
            var3.cge = true;
            var3.cfy = var4;
            var3.cdA = var4;
            this.c(var3, var4);
            var3.cfF = var6 ? 4 : 1;
            var3.cfE = var4 + (var6 ? 900L : 1500L);
            this.b(var1, var3, var14, 1L);
            if (this.ap(var1, var2)) {
               this.o(var1, var2, var3, var14);
            }

            return true;
         } else {
            this.g(var1, var2, this.bD(var1));
            return true;
         }
      } else {
         return false;
      }
   }

   private boolean a(Player var1, Entity var2, ItemStack var3, double var4, double var6) {
      if (var2 != null && var2.isValid() && !var2.getUniqueId().equals(var1.getUniqueId())) {
         if (var2 instanceof Player var8 && this.bc(var8, var1)) {
            var8.damage(var6, var1);
            this.bK(var8);
            return false;
         } else if (var2 instanceof org.bukkit.entity.Damageable var12) {
            if (var2 instanceof LivingEntity var9) {
               var9.setNoDamageTicks(0);

               try {
                  var9.setLastDamage(0.0);
               } catch (Throwable var11) {
               }
            }

            var12.damage(var6, var1);
            var1.setFallDistance(0.0F);
            this.g(var2.getLocation(), var4);
            this.b(var1, var3, var4);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private double a(Player var1, ItemStack var2, double var3) {
      double var5 = 6.0;
      if (var1.hasPotionEffect(PotionEffectType.STRENGTH)) {
         PotionEffect var7 = var1.getPotionEffect(PotionEffectType.STRENGTH);
         if (var7 != null) {
            var5 += 3.0 * (var7.getAmplifier() + 1);
         }
      }

      if (var3 > 1.5) {
         var5 += this.ax(var3);
         int var8 = this.e(var2, "density");
         if (var8 > 0) {
            var5 += var8 * 0.5 * var3;
         }
      }

      return Math.max(1.0, var5);
   }

   private void b(Player var1, long var2) {
      if (var1 != null && nM.ak(var1)) {
         ud var4 = uk.Oa().at(var1);
         if (var4 != null && var4.o(nM.class)) {
            nM var5 = var4.ah(nM.class);
            if (var5 != null) {
               var5.cdz = Math.max(var5.cdz, var2);
               var5.cfL = 0L;
               var5.cdG = false;
               var5.cdH = false;
               var5.cdK = false;
               var5.cdJ = 0L;
               this.dnq.BF().Dc().i1(var1);
            }
         }
      }
   }

   private void b(Player var1, ItemStack var2, double var3) {
      int var5 = this.e(var2, "wind_burst");
      if (var5 > 0 && !(var3 < 1.5) && !var1.isGliding()) {
         Vector var6 = var1.getVelocity().clone();
         var6.setY(1.2 * var5);
         var1.setVelocity(var6);
         var1.setFallDistance(0.0F);
         var1.getWorld().spawnParticle(Particle.GUST_EMITTER_LARGE, var1.getLocation(), 1);
         this.a(var1.getLocation(), Sound.ENTITY_WIND_CHARGE_WIND_BURST, 1.0F, 1.0F);
      }
   }

   private double ax(double var1) {
      if (var1 <= 3.0) {
         return 4.0 * var1;
      } else {
         return var1 <= 8.0 ? 12.0 + 2.0 * (var1 - 3.0) : 22.0 + (var1 - 8.0);
      }
   }

   private int e(ItemStack var1, String var2) {
      if (var1 != null && var2 != null) {
         try {
            Enchantment var3 = Registry.ENCHANTMENT.get(NamespacedKey.minecraft(var2));
            return var3 == null ? 0 : var1.getEnchantmentLevel(var3);
         } catch (Exception var4) {
            return 0;
         }
      } else {
         return 0;
      }
   }

   private void n(Player var1, Player var2, nM var3, long var4) {
      if (var4 - var3.cfy >= this.as(var3)) {
         if (this.ba(var1, var2)) {
            var3.cfy = var4;
            var3.cdA = var4;
            this.c(var3, var4);
            long var6 = ++var3.cgd;
            this.ag(var1, var3);
            this.m(var1, var2, var3, var4, false);
            this.dnq.BD().b(var1, () -> {
               if (var3.cgd == var6 && this.ap(var1, var2) && !(this.h(var1.getLocation(), var2.getLocation()) > 2.95)) {
                  ItemStack var6x = this.dnq.BE().Cn().Ci();
                  this.a(var1, var6x, true);
                  long var7 = System.currentTimeMillis();
                  this.m(var1, var2, var3, var7, true);
                  if (this.ao(var3)) {
                     this.d(var1, var2, true);
                  } else {
                     this.a(var1, var2, var3, var6x, var6, true);
                  }

                  this.b(var1, var3, var6, 1L);
               }
            }, 2L);
         }
      }
   }

   private boolean ay(Player var1, Player var2) {
      return this.d(var1, var2, false);
   }

   private boolean d(Player var1, Player var2, boolean var3) {
      nM var4 = this.bO(var1);
      this.a(var1, var2, var4, var3, true);
      double var5 = this.bD(var1);
      if (!this.e(var1, var2, var5)) {
         this.g(var1, var2, var5);
         return false;
      } else {
         AttributeInstance var7 = var1.getAttribute(Attribute.ATTACK_SPEED);
         double var8 = var7 == null ? 0.0 : var7.getBaseValue();

         boolean var10;
         try {
            if (var7 != null) {
               var7.setBaseValue(Math.max(var8, 1024.0));
            }

            var1.swingMainHand();
            this.dnq.BF().Db().l(var1, var2);
            var10 = true;
         } finally {
            if (var7 != null) {
               var7.setBaseValue(var8);
            }
         }

         return var10;
      }
   }

   private void af(Player var1, nM var2) {
      this.b(var1, var2, var2.cgd, 2L);
   }

   private void b(Player var1, nM var2, long var3, long var5) {
      this.dnq.BD().b(var1, () -> {
         if (var1.isValid() && !var1.isDead()) {
            ItemStack var5x = var1.getInventory().getItemInMainHand();
            if (var2.cgd == var3 || this.aj(var5x)) {
               if (var5x == null || var5x.getType() != Material.SPLASH_POTION) {
                  this.ag(var1, var2);
               }
            }
         }
      }, Math.max(1L, var5));
      this.dnq.BD().b(var1, () -> {
         if (var1.isValid() && !var1.isDead()) {
            if (this.aj(var1.getInventory().getItemInMainHand())) {
               this.ag(var1, var2);
            }
         }
      }, Math.max(2L, var5 + 2L));
   }

   private void ag(Player var1, nM var2) {
      if (var2.tU()) {
         int var3 = this.j(var1, "_SWORD");
         if (var3 >= 0) {
            var1.getInventory().setHeldItemSlot(var3);
         }
      } else {
         var1.getInventory().setItem(0, this.am(var2));
         var1.getInventory().setHeldItemSlot(0);
         var1.getInventory().setItemInMainHand(this.am(var2));

         try {
            var1.updateInventory();
         } catch (Exception var4) {
         }
      }
   }

   private ItemStack am(nM var1) {
      return var1.wl() != null ? var1.wl().clone() : this.dnq.BE().Cn().Cf();
   }

   private boolean aj(ItemStack var1) {
      return var1 != null && (var1.getType() == Material.MACE || var1.getType().name().endsWith("_AXE"));
   }

   private void ac(Player var1, nM var2, long var3) {
      ItemStack var5 = var1.getInventory().getItemInMainHand();
      if (var2.cdN <= 0L || var1.getInventory().getHeldItemSlot() != 8 || var5 != null && var5.getType() != Material.AIR) {
         if (this.aj(var5) && !var2.cfY && var3 >= var2.cgc && var3 - var2.cfy >= 250L) {
            this.ag(var1, var2);
         }
      } else {
         this.ag(var1, var2);
      }
   }

   private void o(Player var1, Player var2, nM var3, long var4) {
      if (var3.uG() && var3.uF()) {
         this.dnq.BD().b(var1, () -> this.c(var1, var2, var3, var4, 8), 8L);
      }
   }

   private void c(Player var1, Player var2, nM var3, long var4, int var6) {
      if (var3.cgd == var4 && this.ap(var1, var2) && !var1.isDead() && !var3.cfY && System.currentTimeMillis() >= var3.cgc) {
         if (!this.aj(var1, var3)) {
            long var7 = System.currentTimeMillis();
            if (var7 < var3.cgG) {
               if (var6 > 0) {
                  this.dnq.BD().b(var1, () -> this.c(var1, var2, var3, var4, var6 - 1), 5L);
               }
            } else if (!this.h(var1, var2, var3, var7, true)) {
               if (var6 > 0) {
                  this.dnq.BD().b(var1, () -> this.c(var1, var2, var3, var4, var6 - 1), 5L);
               }
            }
         }
      }
   }

   private void a(Player var1, Player var2, nM var3, boolean var4) {
      Vector var5 = this.e(var1, var2, var3);
      double var6 = var4 ? 0.2 : 0.32;
      double var8 = var4 ? 0.7 : 0.72;
      Location var10 = this.d(var2, var6).add(var5.clone().multiply(0.65)).add(0.0, var8, 0.0);
      Vector var11 = var10.toVector().subtract(var1.getLocation().toVector());
      var11.setY(0.0);
      Vector var12 = var1.getVelocity();
      Vector var13 = var12.clone().setY(0.0);
      if (var11.lengthSquared() < 0.0064) {
         var12.setX(var13.getX() * 0.92);
         var12.setZ(var13.getZ() * 0.92);
      } else {
         double var14 = var4 ? Math.min(0.23, Math.max(0.14, var13.length())) : Math.min(0.2, Math.max(0.11, var13.length()));
         Vector var16 = var11.normalize().multiply(var14);
         var12.setX(var13.getX() * 0.78 + var16.getX() * 0.22);
         var12.setZ(var13.getZ() * 0.78 + var16.getZ() * 0.22);
      }

      this.g(var12, var4 ? 0.23 : 0.2);
      var1.setVelocity(var12);
      this.b(var1, var2);
   }

   private Vector e(Player var1, Player var2, nM var3) {
      if (var3.cfQ != null && var3.cfR != null && var3.cfR.equals(var2.getUniqueId())) {
         return var3.cfQ.clone();
      } else {
         Vector var4 = var1.getLocation().toVector().subtract(var2.getLocation().toVector());
         var4.setY(0.0);
         if (var4.lengthSquared() < 0.01) {
            Vector var5 = var2.getLocation().getDirection().setY(0.0);
            if (var5.lengthSquared() < 0.01) {
               var5 = new Vector(1.0, 0.0, 0.0);
            }

            var5.normalize();
            var4 = new Vector(-var5.getZ(), 0.0, var5.getX());
            if ((var1.getUniqueId().getLeastSignificantBits() & 1L) == 0L) {
               var4.multiply(-1.0);
            }
         }

         var4.normalize();
         var3.cfQ = var4.clone();
         var3.cfR = var2.getUniqueId();
         return var4;
      }
   }

   private boolean b(Player var1, Player var2, nM var3, long var4, double var6) {
      this.k(var1, var2, var3);
      if (var6 >= -0.08 || var3.cge) {
         return false;
      } else if (!this.j(var1, var2, var3)) {
         return this.a(var1, var2, var3, var4, this.g(var1, var2, var3), 0L, this.b(var1, var3, this.al(var3)));
      } else if (!this.w(var1, var2, var3, var4)) {
         boolean var8 = var4 < var3.cgl ? false : this.g(var1, var2, var3);
         this.i(var1, var2, var3, var4, var8);
         return true;
      } else if (var3.uL()) {
         return this.p(var1, var2, var3, var4);
      } else {
         this.s(var1, var2, var3, var4);
         return true;
      }
   }

   private boolean p(Player var1, Player var2, nM var3, long var4) {
      if (!this.bC(var1)) {
         return false;
      } else {
         this.k(var1, var2, var3);
         double var6 = this.b(var1, var3, this.al(var3));
         if (!(var6 < 1.5) && this.j(var1, var2, var3)) {
            this.al(var1, var3);
            if (!this.ap(var1, var3)) {
               return false;
            } else {
               long var8 = ++var3.cgd;
               var3.cge = true;
               var3.cfz = var4;
               var3.cfy = var4;
               var3.cdA = var4;
               this.k(var1, var2, var3);
               var1.setFallDistance((float)Math.max((double)var1.getFallDistance(), var6));
               if (!this.ap(var3)) {
                  this.a(var1, var2, var3, var4, var6, var8);
                  return true;
               } else if (!this.ay(var1, var2)) {
                  this.b(var1, var3, var8, 1L);
                  return true;
               } else {
                  this.c(var2, var4);
                  ItemStack var10 = this.dnq.BE().Cn().Ch();
                  this.a(var1, var10, false);
                  this.k(var1, var2, var3);
                  var1.setFallDistance((float)Math.max((double)var1.getFallDistance(), var6));
                  this.a(var1, var2, var10, var6, this.a(var1, var10, var6));
                  this.c(var3, var4);
                  var3.cgJ = 0;
                  var3.cgK = 0;
                  var3.cgi = 0L;
                  var3.cgj = 0L;
                  var3.cgk = 0L;
                  var3.cgl = 0L;
                  var3.cfF = 1;
                  var3.cfE = var4 + 1500L;
                  this.b(var1, var3, var8, 1L);
                  if (var3.uN() && var3.cfG < this.ar(var3)) {
                     var3.cfG++;
                     var3.cfE = var4 + 2800L;
                     return true;
                  } else {
                     var3.cfG = 0;
                     this.o(var1, var2, var3, var8);
                     return true;
                  }
               }
            }
         } else {
            this.b(var1, var2);
            return false;
         }
      }
   }

   private void a(Player var1, Player var2, nM var3, long var4, double var6, long var8) {
      int var10 = ThreadLocalRandom.current().nextInt(4);
      switch (var10) {
         case 0:
            this.a(var1, var2, var3, var6);
            this.a(var1, var2, var3, var8, 2L, () -> {
               if (this.bc(var2, var1)) {
                  this.q(var1, var2, var3, System.currentTimeMillis());
               }
            });
            break;
         case 1:
            this.f(var1, var2, var3);
            this.a(var1, var2, var3, var8, 1L, () -> this.a(var1, var2, var3, var6));
            this.a(var1, var2, var3, var8, 3L, () -> this.a(var1, var2, var3, var6));
            break;
         case 2:
            if (this.bc(var2, var1)) {
               this.q(var1, var2, var3, var4);
            } else {
               this.f(var1, var2, var3);
            }
            break;
         default:
            this.a(var1, var2, var3, var6);
            this.a(var1, var2, var3, var8, 2L, () -> this.f(var1, var2, var3));
      }

      var3.cgJ = 0;
      var3.cgK = 0;
      var3.cgi = 0L;
      var3.cgj = 0L;
      var3.cgk = 0L;
      var3.cgl = 0L;
      var3.cfF = 4;
      var3.cfE = var4 + 900L;
      this.c(var3, var4);
      this.b(var1, var3, var8, 5L);
   }

   private void a(Player var1, Player var2, nM var3, long var4, long var6, Runnable var8) {
      this.dnq.BD().b(var1, () -> {
         if (var3.cgd == var4 && this.ap(var1, var2) && !var1.isDead()) {
            var8.run();
         }
      }, var6);
   }

   private void a(Player var1, Player var2, nM var3, double var4) {
      ItemStack var6 = this.dnq.BE().Cn().Ch();
      this.a(var1, var6, false);
      this.b(var1, var2);
      var1.setFallDistance((float)Math.max((double)var1.getFallDistance(), var4));
      if (this.bc(var2, var1)) {
         this.ay(var1, var2);
      } else {
         var1.swingMainHand();
      }
   }

   private void q(Player var1, Player var2, nM var3, long var4) {
      if (this.ap(var1, var3)) {
         this.b(var1, var2);
         if (this.ay(var1, var2)) {
            this.c(var2, var4);
         }

         var3.cfz = var4;
      }
   }

   private void f(Player var1, Player var2, nM var3) {
      if (this.ap(var1, var3)) {
         this.b(var1, var2);
         float var4 = ThreadLocalRandom.current().nextBoolean() ? 11.0F : -11.0F;
         var1.setRotation(var1.getYaw() + var4, var1.getPitch());
         var1.swingMainHand();
      }
   }

   private void c(Player var1, long var2) {
      try {
         var1.setCooldown(Material.SHIELD, 100);
         var1.clearActiveItem();
         var1.setNoDamageTicks(0);
         var1.setLastDamage(0.0);
      } catch (Exception var5) {
      }

      this.a(var1.getLocation(), Sound.ITEM_SHIELD_BREAK, 1.0F, 1.0F);
      this.b(var1, var2 + 5000L);
   }

   private void c(Player var1, Player var2, nM var3, long var4, double var6) {
      if (!(var6 >= -0.02) && !this.aj(var1, var3) && var4 < var3.cgl && var4 >= var3.cgk) {
         this.al(var1, var3);
         this.a(var1, this.dnq.BE().Cn().Ch(), false);
         this.b(var1, var2);
         var1.swingMainHand();
         var3.cgk = var4 + 50L;
      }
   }

   private void r(Player var1, Player var2, nM var3, long var4) {
      this.j(var1, var2, var3, var4, false);
   }

   private void j(Player var1, Player var2, nM var3, long var4, boolean var6) {
      if (var4 - var3.cfy >= this.at(var3)) {
         if (this.bc(var2, var1) && var3.uL()) {
            this.k(var1, var2, var3, var4, var6);
         } else {
            this.ag(var1, var3);
            this.a(var1, var2, var3, var6, true);
            double var7 = this.bD(var1);
            if (!this.e(var1, var2, var7)) {
               this.g(var1, var2, var7);
               var3.cfy = var4;
               var3.cdA = var4;
               this.c(var3, var4);
            } else {
               this.dnq.BF().Db().l(var1, var2);
               var1.swingMainHand();
               var3.cfy = var4;
               var3.cdA = var4;
               this.c(var3, var4);
               this.a(var2.getLocation(), Sound.ENTITY_PLAYER_ATTACK_STRONG, 0.9F, 1.1F);
            }
         }
      }
   }

   private void s(Player var1, Player var2, nM var3, long var4) {
      if (var4 < var3.cgL) {
         this.b(var1, var2);
      } else {
         if (var3.cgK <= 0) {
            var3.cgK = ThreadLocalRandom.current().nextInt(3, 5);
         }

         double var6 = this.b(var1, var3, this.al(var3));
         this.al(var1, var3);
         ItemStack var8 = this.dnq.BE().Cn().Ch();
         this.a(var1, var8, false);
         this.b(var1, var2);
         double var9 = this.bD(var1);
         if (!this.e(var1, var2, var9)) {
            this.g(var1, var2, var9);
            var3.cdA = var4;
            var3.cgK--;
            var3.cgL = var4 + 50L;
         } else {
            var1.setFallDistance((float)Math.max((double)var1.getFallDistance(), var6));
            var2.setNoDamageTicks(0);
            var2.setLastDamage(0.0);
            var1.swingMainHand();
            var2.damage(3.0, var1);
            if (this.bc(var2, var1)) {
               this.bK(var2);
            }

            var1.setFallDistance((float)Math.max((double)var1.getFallDistance(), var6));
            var3.cdA = var4;
            var3.cgK--;
            if (var3.cgK > 0) {
               var3.cgL = var4 + 50L;
            } else {
               var3.cgJ = 0;
               var3.cgL = var4 + this.ag(300L, 500L);
            }
         }
      }
   }

   private boolean t(Player var1, Player var2, nM var3, long var4) {
      return this.k(var1, var2, var3, var4, false);
   }

   private boolean k(Player var1, Player var2, nM var3, long var4, boolean var6) {
      if (var4 - var3.cfz >= this.au(var3) && this.bc(var2, var1)) {
         long var7 = ++var3.cgd;
         if (!this.ap(var1, var3)) {
            return false;
         } else {
            this.a(var1, var2, var3, var6, true);
            boolean var9 = this.ap(var3);
            if (var9) {
               if (this.d(var1, var2, var6)) {
                  this.c(var2, var4);
               }
            } else {
               var1.swingMainHand();
            }

            var3.cgJ = 0;
            var3.cgK = 0;
            var3.cfz = var4;
            var3.cfy = var4;
            var3.cdA = var4;
            this.c(var3, var4);
            this.b(var1, var3, var7, 2L);
            return true;
         }
      } else {
         return false;
      }
   }

   private boolean b(Player var1, Player var2, nM var3, long var4, double var6, double var8, double var10) {
      if (nM.ak(var2) || var3.cfF == 5 || var3.cfF == 6 || this.h(var1, var2, var3) || var4 < var3.cgl || var6 >= 12.0 || var8 > 18.0) {
         var3.cgB = 0L;
         return false;
      } else if (var4 < var3.cgB) {
         this.ah(var1, var3);
         return true;
      } else if (var3.cgC == 0L) {
         var3.cgC = var4 + this.ag(2800L, 6200L);
         return false;
      } else if (var4 < var3.cgC) {
         return false;
      } else {
         var3.cgC = var4 + this.ag(2800L, 6200L);
         int var12 = Math.max(32, 52 - var3.uy() * 5);
         if (!(var6 < 2.5) && !(var10 < -0.9) && ThreadLocalRandom.current().nextInt(100) < var12) {
            var3.cgD = ThreadLocalRandom.current().nextBoolean() ? 1 : -1;
            float var13 = this.ag(var1.getLocation(), var2.getLocation());
            float var14 = (float)ThreadLocalRandom.current().nextDouble(75.0, 145.0) * var3.cgD;
            var3.cgE = var13 + var14;
            var3.cgF = (float)(-ThreadLocalRandom.current().nextDouble(14.0, 27.0));
            var3.cgB = var4 + this.ag(1400L, 2600L);
            this.ah(var1, var3);
            return true;
         } else {
            return false;
         }
      }
   }

   private void ah(Player var1, nM var2) {
      var1.setRotation(var2.cgE, var2.cgF);
   }

   private boolean c(Player var1, Player var2, nM var3, long var4, double var6, double var8, double var10) {
      nM var12 = this.bB(var2);
      if (var12 != null && !this.bH(var1) && !this.bH(var2) && var12.cfH) {
         boolean var13 = this.h(var1, var2, var3);
         if (var13 && var8 <= 9.0) {
            this.av(var1, var2);
            this.b(var1, var2, var3, true);
            if (var10 < -0.08 && !var3.cge && this.j(var1, var2, var3) && !this.w(var1, var2, var3, var4)) {
               this.i(var1, var2, var3, var4, this.g(var1, var2, var3));
            }

            return true;
         } else {
            double var14 = this.a(var1, var2, var3, var12);
            double var16 = Math.min(var1.getWorld().getMaxHeight() - 8.0, var14 + 20.0);
            boolean var18 = this.d(var1, var2, var4);
            if (var6 >= 1.35 && var8 <= 11.0) {
               this.av(var1, var2);
               if (var10 < -0.08 && !var3.cge && this.j(var1, var2, var3)) {
                  if (this.w(var1, var2, var3, var4)) {
                     if (!var3.uL()) {
                        this.s(var1, var2, var3, var4);
                     }
                  } else {
                     this.i(var1, var2, var3, var4, this.g(var1, var2, var3));
                  }
               }

               return true;
            } else if (!var18 || var1.getLocation().getY() >= var16) {
               this.az(var1, var2);
               return true;
            } else if (!(var2.getLocation().getY() > var16) && !(var1.getLocation().getY() >= var16 - 1.0)) {
               this.au(var1, var2);
               return true;
            } else {
               this.az(var1, var2);
               return true;
            }
         }
      } else {
         return false;
      }
   }

   private nM bB(Player var1) {
      if (var1 != null && nM.ak(var1)) {
         ud var2 = uk.Oa().at(var1);
         if (var2 != null && var2.o(nM.class)) {
            nM var3 = var2.ah(nM.class);
            return var3 != null && var3.us() && var3.uv() ? var3 : null;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private double a(Player var1, Player var2, nM var3, nM var4) {
      double var5 = var3.cfI > 0.0 ? var3.cfI : var1.getLocation().getY();
      double var7 = var4.cfI > 0.0 ? var4.cfI : var2.getLocation().getY();
      return Math.min(var5, var7);
   }

   private boolean d(Player var1, Player var2, long var3) {
      int var5 = var1.getUniqueId().compareTo(var2.getUniqueId());
      long var6 = var1.getUniqueId().getMostSignificantBits()
         ^ var2.getUniqueId().getMostSignificantBits()
         ^ var1.getUniqueId().getLeastSignificantBits()
         ^ var2.getUniqueId().getLeastSignificantBits();
      boolean var8 = (var3 / 5500L + (var6 & 1L) & 1L) == 0L;
      return var8 ? var5 < 0 : var5 > 0;
   }

   private void az(Player var1, Player var2) {
      Vector var3 = this.af(var1.getLocation(), var2.getLocation());
      Vector var4 = new Vector(-var3.getZ(), 0.0, var3.getX());
      if (var1.getUniqueId().compareTo(var2.getUniqueId()) < 0) {
         var4.multiply(-1.0);
      }

      double var5 = this.h(var1.getLocation(), var2.getLocation());
      double var7 = var5 > 6.0 ? 0.65 : 2.25;
      Location var9 = var2.getLocation().clone().add(var4.multiply(var7)).add(0.0, -1.75, 0.0);
      this.p(var1, var9);
   }

   private long ag(long var1, long var3) {
      return ThreadLocalRandom.current().nextLong(var1, var3 + 1L);
   }

   private void u(Player var1, Player var2, nM var3, long var4) {
      if (var4 - var3.cfK >= 800L) {
         var3.cfK = var4;
         if (!var3.uF() || !this.h(var1, var2, var3, var4, true)) {
            if (var3.cfH) {
               this.at(var1, var2);
            }
         }
      }
   }

   private boolean g(Player var1, Player var2, nM var3) {
      if (!var3.uM()) {
         return false;
      } else if (System.currentTimeMillis() < var3.cgl) {
         return false;
      } else if (var3.cfG > 0) {
         return false;
      } else if (this.i(var1, var2, var3)) {
         return ThreadLocalRandom.current().nextBoolean();
      } else {
         int var4 = 0;

         for (ItemStack var8 : var2.getInventory().getArmorContents()) {
            if (var8 != null) {
               if (var8.getType().name().startsWith("NETHERITE_")) {
                  var4 += 2;
               } else if (var8.getType().name().startsWith("DIAMOND_")) {
                  var4++;
               }
            }
         }

         double var9 = this.b(var1, var3, this.al(var3));
         return !this.bH(var2) && var9 >= 4.0 && var9 < 5.5 && ThreadLocalRandom.current().nextInt(100) < 55 ? true : var9 < 4.0 || var4 >= 6 && var9 < 5.5;
      }
   }

   private double b(Player var1, nM var2, boolean var3) {
      double var4 = Math.max(0.0, var2.cfJ - var1.getLocation().getY());
      if (var3) {
         double var6 = Math.min(var1.getVelocity().getY(), var2.cgp);
         return var6 > -0.08 ? 0.0 : Math.max((double)var1.getFallDistance(), var4);
      } else {
         return Math.max((double)var1.getFallDistance(), var4);
      }
   }

   private boolean b(Player var1, Player var2, nM var3, boolean var4) {
      if (var4 && this.bF(var1) && !(var1.getVelocity().getY() >= -0.08)) {
         double var5 = this.bD(var1);
         double var7 = this.h(var1.getLocation(), var2.getLocation());
         double var9 = var1.getEyeLocation().getY();
         double var11 = var2.getBoundingBox().getMinY();
         double var13 = var2.getBoundingBox().getMaxY();
         double var15 = Math.abs(var9 - Math.max(var11, Math.min(var13, var9)));
         if (!k(var7, var15, var5)) {
            return false;
         } else {
            double var17 = this.b(var1, var3, true);
            this.al(var1, var3);
            var1.setFallDistance((float)Math.max((double)var1.getFallDistance(), var17));
            var3.cfF = 6;
            var3.cfE = Math.max(var3.cfE, System.currentTimeMillis() + 900L);
            this.aw(var1, var2);
            return true;
         }
      } else {
         return false;
      }
   }

   static boolean k(double var0, double var2, double var4) {
      return var0 >= 0.3 && var0 <= var4 + 0.05 && var2 <= var4 + 0.15;
   }

   private boolean h(Player var1, Player var2, nM var3) {
      if (!this.bC(var1)) {
         return false;
      } else {
         double var4 = this.b(var1, var3, this.al(var3));
         double var6 = -var1.getVelocity().getY();
         return !(var4 < 1.5) || var4 >= 1.1 && var6 >= 0.42 ? this.h(var1.getLocation(), var2.getLocation()) <= this.bD(var1) + 0.8 : false;
      }
   }

   private boolean i(Player var1, Player var2, nM var3) {
      return this.h(var1, var2, var3) && !this.bH(var2) && var2.getVelocity().getY() < -0.08;
   }

   private boolean bC(Player var1) {
      return var1.getVelocity().getY() < -0.08;
   }

   private boolean j(Player var1, Player var2, nM var3) {
      double var4 = this.h(var1.getLocation(), var2.getLocation());
      double var6 = this.al(var3) ? 0.3 : 0.5;
      if (var4 < var6) {
         return false;
      } else {
         double var8 = this.bD(var1);
         if (var4 > var8 + 0.05) {
            return false;
         } else {
            double var10 = var1.getEyeLocation().getY();
            double var12 = var2.getLocation().getY();
            double var14 = var12 + 1.8;
            double var16 = Math.max(var12, Math.min(var14, var10));
            double var18 = Math.abs(var10 - var16);
            double var20 = Math.sqrt(var4 * var4 + var18 * var18);
            return var20 <= var8 + 0.15 && this.i(var1, var2) && this.d(var1, var2, var8);
         }
      }
   }

   private double bD(Player var1) {
      try {
         Attribute var2 = Registry.ATTRIBUTE.get(NamespacedKey.minecraft("entity_interaction_range"));
         AttributeInstance var3 = var1.getAttribute(var2);
         if (var3 != null) {
            return Math.max(1.0, Math.min(6.0, var3.getValue()));
         }
      } catch (Throwable var4) {
      }

      return Math.min(3.05, 3.0);
   }

   private boolean d(Player var1, Player var2, double var3) {
      return this.e(var1, var2, var3);
   }

   private boolean e(Player var1, Player var2, double var3) {
      Entity var5 = this.h(var1, var2, var3);
      return var5 != null && var5.getUniqueId().equals(var2.getUniqueId());
   }

   private boolean f(Player var1, Player var2, double var3) {
      Entity var5 = this.h(var1, var2, var3);
      return var5 != null && !var5.getUniqueId().equals(var2.getUniqueId());
   }

   private void g(Player var1, Player var2, double var3) {
      Entity var5 = this.h(var1, var2, var3);
      var1.swingMainHand();
      if (var5 != null && !var5.getUniqueId().equals(var2.getUniqueId())) {
         try {
            if (var5 instanceof Player var6) {
               this.dnq.BF().Db().l(var1, var6);
            } else {
               var1.attack(var5);
            }
         } catch (Throwable var7) {
         }
      }
   }

   private Entity h(Player var1, Player var2, double var3) {
      try {
         Location var5 = var1.getEyeLocation();
         Vector var6 = var5.getDirection();
         if (var6.lengthSquared() < 0.001) {
            return null;
         } else {
            Vector var7 = var5.toVector();
            Vector var8 = var6.normalize();
            double var9 = var3 + 0.12;
            Object var11 = null;
            double var12 = Double.MAX_VALUE;
            double var14 = this.a(var2, var7, var8, var9);
            if (var14 >= 0.0) {
               var11 = var2;
               var12 = var14;
            }

            double var16 = Math.max(2.0, var9 + 0.75);
            if (!Bukkit.isOwnedByCurrentRegion(var1.getLocation(), 1)) {
               return (Entity)var11;
            } else {
               for (Entity var19 : var1.getNearbyEntities(var16, var16, var16)) {
                  if (var19 != null
                     && Bukkit.isOwnedByCurrentRegion(var19)
                     && !var19.getUniqueId().equals(var1.getUniqueId())
                     && !var19.getUniqueId().equals(var2.getUniqueId())
                     && this.as(var19)) {
                     double var20 = this.a(var19, var7, var8, var9);
                     if (var20 >= 0.0 && var20 < var12) {
                        var11 = var19;
                        var12 = var20;
                     }
                  }
               }

               return (Entity)var11;
            }
         }
      } catch (Throwable var22) {
         return null;
      }
   }

   private double a(Entity var1, Vector var2, Vector var3, double var4) {
      try {
         RayTraceResult var6 = var1.getBoundingBox().clone().expand(0.06).rayTrace(var2, var3, var4);
         return var6 == null ? -1.0 : var6.getHitPosition().distanceSquared(var2);
      } catch (Throwable var7) {
         return -1.0;
      }
   }

   private boolean as(Entity var1) {
      if (var1 != null && var1.isValid()) {
         if (var1 instanceof Player var2 && var2.getGameMode() == GameMode.SPECTATOR) {
            return false;
         } else {
            String var3 = var1.getType().name();
            return !var3.equals("ITEM")
               && !var3.equals("EXPERIENCE_ORB")
               && !var3.equals("AREA_EFFECT_CLOUD")
               && !var3.equals("WIND_CHARGE")
               && !var3.equals("ENDER_PEARL")
               && !var3.equals("ARROW")
               && !var3.equals("SPECTRAL_ARROW")
               && !var3.equals("SNOWBALL")
               && !var3.equals("EGG")
               && !var3.equals("POTION")
               && !var3.equals("FIREWORK_ROCKET");
         }
      } else {
         return false;
      }
   }

   private boolean ba(Player var1, Player var2) {
      return this.i(var1, var2)
         || this.h(var1.getLocation(), var2.getLocation()) <= 1.35 && Math.abs(var1.getLocation().getY() - var2.getLocation().getY()) <= 2.0;
   }

   private boolean d(Player var1, Player var2, nM var3, long var4, double var6) {
      if (!var3.uF() || !var3.uG()) {
         return false;
      } else if (var6 >= 12.0) {
         return false;
      } else if (var3.cfF == 6 && var6 > 1.0 && this.h(var1.getLocation(), var2.getLocation()) <= 5.0) {
         return false;
      } else {
         if (var4 > var3.cfX) {
            var3.cfW = this.bH(var2) && ThreadLocalRandom.current().nextInt(100) < var3.uO();
            var3.cfX = var4 + 3500L;
         }

         return !var3.cfW;
      }
   }

   private boolean v(Player var1, Player var2, nM var3, long var4) {
      if (var4 - var3.cfK >= 900L && this.ap(var1, var2)) {
         double var6 = this.h(var1.getLocation(), var2.getLocation());
         return var6 <= 4.75 && var2.getLocation().getY() > var1.getLocation().getY() + 1.4 && var2.getVelocity().getY() < -0.18;
      } else {
         return false;
      }
   }

   private boolean l(Player var1, Player var2, nM var3, long var4, boolean var6) {
      if (var4 < var3.cgI) {
         return false;
      } else if (!var6
         && var1.getVelocity().getY() < -0.08
         && !var3.cge
         && this.b(var1, var3, this.al(var3)) >= 0.75
         && this.j(var1, var2, var3)
         && !this.w(var1, var2, var3, var4)) {
         this.i(var1, var2, var3, var4, false);
         var3.cgI = var4 + 1200L;
         return true;
      } else if (var6 && var3.uE() && this.m(var1, var2, var3, var4)) {
         var3.cgI = var4 + 1200L;
         var3.cgl = var4 + 2600L;
         return true;
      } else if (!var6 && var3.uF() && var3.uG() && this.h(var1, var2, var3, var4, true)) {
         var3.cgI = var4 + 1500L;
         return true;
      } else {
         return false;
      }
   }

   private void a(Player var1, Player var2, nM var3, long var4, long var6) {
      if (var3 != null && var3.cdN <= 0L) {
         if (!var3.am(var4) && var1.getCooldown(Material.SHIELD) <= 0) {
            if (var2 != null && this.ap(var1, var2)) {
               this.b(var1, var2);
            }

            int var8 = 8;
            ItemStack var9 = var1.getInventory().getItem(var8);
            if (var3.tU()) {
               var8 = this.c(var1, Material.SHIELD);
               if (var8 < 0) {
                  return;
               }

               var9 = var1.getInventory().getItem(var8);
            } else if (var9 == null || var9.getType() != Material.SHIELD) {
               var9 = this.dnq.BE().Cn().e(var3);
               var1.getInventory().setItem(var8, var9);
            }

            var1.getInventory().setHeldItemSlot(var8);
            var1.getInventory().setItemInMainHand(var9);
            var1.setSprinting(false);
            this.bE(var1);
            var3.bg(true);
            var3.cfL = var4 + var6;
            var3.cdG = true;
            var3.cdH = true;
            var3.cdI = var4;
            var3.cau = Math.max(var3.cau, var4 + var6);
            this.dnq.BF().Dc().q(var1, var3);
         }
      }
   }

   private boolean m(ud var1, Player var2, Player var3, nM var4, long var5) {
      if (var4 != null && var4.cdG && var5 < var4.cfL) {
         ItemStack var7 = var2.getInventory().getItemInMainHand();
         if (var7 != null && var7.getType() == Material.SHIELD) {
            this.ai(var1);
            var1.NX().cancelNavigation();
            var1.NX().getDefaultParameters().speedModifier(0.4F);

            try {
               var1.NX().getLocalParameters().speedModifier(0.4F);
            } catch (Exception var9) {
            }

            var2.setSprinting(false);
            this.bE(var2);
            if (var3 != null && this.ap(var2, var3)) {
               this.b(var2, var3);
            }

            this.dnq.BF().Dc().q(var2, var4);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private void bE(Player var1) {
      Vector var2 = var1.getVelocity();
      Vector var3 = var2.clone();
      var3.setY(0.0);
      double var4 = 0.09;
      if (var3.lengthSquared() > var4 * var4) {
         var3.normalize().multiply(var4);
         var1.setVelocity(new Vector(var3.getX(), var2.getY(), var3.getZ()));
      }
   }

   private void ai(Player var1, nM var2) {
      if (var2 == null) {
         try {
            var1.clearActiveItem();
         } catch (Exception var4) {
         }
      } else {
         if (var2.cdG || var2.cdH) {
            this.dnq.BF().Dc().i1(var1);
         }

         var2.cdG = false;
         var2.cdH = false;
         var2.bg(false);
         ItemStack var3 = var1.getInventory().getItemInMainHand();
         if (var3 != null && var3.getType() == Material.SHIELD) {
            this.ao(var1, var2);
         }
      }
   }

   private void c(Player var1, nM var2, boolean var3) {
      if (!this.bF(var1)) {
         try {
            if (var1.isGliding()) {
               var1.setGliding(false);
            }
         } catch (Exception var5) {
         }

         if (var2.cfH) {
            var2.cfH = false;
         }
      }
   }

   private void ad(Player var1, nM var2, long var3) {
      boolean var5 = var2.cfH || var1.isGliding() || this.bF(var1);
      if (var5 && this.bH(var1)) {
         try {
            var1.setGliding(false);
         } catch (Exception var7) {
         }

         this.an(var1, var2);
         ItemStack var6 = var1.getInventory().getChestplate();
         if (!var2.tU() && !var2.un() && (var6 == null || var6.getType() == Material.ELYTRA)) {
            var1.getInventory().setChestplate(this.dnq.BE().Cn().f(var2));
         }

         var2.cfH = false;
         var1.setFallDistance(0.0F);
         if (var2.cfF == 3 || var2.cfF == 5 || var2.cfF == 6) {
            var2.cfF = var2.cgW == 0 ? 0 : 4;
            var2.cfE = var2.cgW == 0 ? 0L : var3 + 650L;
         }
      }
   }

   private void ae(Player var1, nM var2, long var3) {
      boolean var5 = var2.cfF == 1 && var3 - var2.cfw <= 650L;
      boolean var6 = (var2.cfF == 2 || var2.cfF == 5) && var3 < var2.cfE;
      if (!var2.cfH && !var1.isGliding() && !this.bF(var1) && !var5 && !var6 && var2.cfF != 6 && !this.bH(var1)) {
         Vector var7 = var1.getVelocity();
         if (!(var7.getY() < -0.04) && !(var7.getY() > 0.12)) {
            var7.setY(-0.08);
            var1.setVelocity(var7);
         }
      }
   }

   private boolean bF(Player var1) {
      ItemStack var2 = var1.getInventory().getChestplate();
      return var2 != null && var2.getType() == Material.ELYTRA;
   }

   private boolean bG(Player var1) {
      ItemStack var2 = var1.getInventory().getChestplate();
      if (var2 != null && var2.getType() == Material.ELYTRA && !this.ai(var2)) {
         return true;
      } else {
         ud var3 = uk.Oa().at(var1);
         nM var4 = var3 == null ? null : var3.ah(nM.class);
         ItemStack var5 = var4 != null && var4.tU() ? this.u(var1, Material.ELYTRA) : var1.getInventory().getItem(7);
         return var5 != null && var5.getType() == Material.ELYTRA && !this.ai(var5);
      }
   }

   private boolean aj(Player var1, nM var2) {
      return this.bH(var1);
   }

   private boolean bH(Player var1) {
      if (var1.getVelocity().getY() > 0.08) {
         return false;
      } else {
         Location var2 = var1.getLocation();
         double[][] var3 = new double[][]{{0.0, 0.0}, {0.24, 0.24}, {0.24, -0.24}, {-0.24, 0.24}, {-0.24, -0.24}};

         for (double[] var7 : var3) {
            for (double var11 : new double[]{-0.06, -0.16}) {
               Block var13 = var2.clone().add(var7[0], var11, var7[1]).getBlock();
               if (var13.getType().isSolid()) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   private void af(Player var1, nM var2, long var3) {
      Vector var5 = var1.getVelocity();
      var2.cgn = var3;
      var2.cgo = Math.sqrt(var5.getX() * var5.getX() + var5.getZ() * var5.getZ());
      var2.cgp = var5.getY();
   }

   private boolean ak(Player var1, nM var2) {
      return this.aj(var1, var2) && !var1.isGliding() && !var2.cfH && !var2.cgh && !this.bF(var1);
   }

   private void al(Player var1, nM var2) {
      boolean var3 = this.bF(var1);
      Vector var4 = var1.getVelocity().clone();
      float var5 = var1.getFallDistance();
      if (var3) {
         this.an(var1, var2);
      }

      ItemStack var6 = var1.getInventory().getChestplate();
      if (!var2.tU() && !var2.un() && (var6 == null || var6.getType() == Material.ELYTRA)) {
         var1.getInventory().setChestplate(this.dnq.BE().Cn().f(var2));
      }

      try {
         var1.setGliding(false);
      } catch (Exception var8) {
      }

      var2.cgh = var2.uG() && !var2.cgf && this.bG(var1);
      var2.cfH = false;
      if (var3) {
         var1.setVelocity(var4);
         var1.setFallDistance(var5);
         this.a(var1.getLocation(), Sound.ITEM_ARMOR_EQUIP_NETHERITE, 0.8F, 1.0F);
      }
   }

   private void am(Player var1, nM var2) {
      this.an(var1, var2);
      if (var2.tU()) {
         var2.cfH = false;

         try {
            var1.setGliding(false);
         } catch (Exception var5) {
         }
      } else if (!var2.cfH) {
         ItemStack var8 = var1.getInventory().getChestplate();
         if (!var2.un() && (var8 == null || var8.getType() == Material.ELYTRA)) {
            try {
               var1.setGliding(false);
            } catch (Exception var6) {
            }

            var1.getInventory().setChestplate(this.dnq.BE().Cn().f(var2));
         }
      } else {
         var2.cfH = false;

         try {
            var1.setGliding(false);
         } catch (Exception var7) {
         }

         ItemStack var3 = var1.getInventory().getChestplate();
         if (!var2.un() && (var3 == null || var3.getType() == Material.ELYTRA)) {
            var1.getInventory().setChestplate(this.dnq.BE().Cn().f(var2));
         }
      }
   }

   private void an(Player var1, nM var2) {
      ItemStack var3 = var1.getInventory().getChestplate();
      if (var3 != null && var3.getType() == Material.ELYTRA) {
         if (var2.tU()) {
            int var4 = var2.cgg;
            if (var4 >= 0 && var4 < var1.getInventory().getStorageContents().length) {
               ItemStack var5 = var1.getInventory().getItem(var4);
               var1.getInventory().setItem(var4, var3);
               var1.getInventory().setChestplate(var5);
            }

            var2.cgg = -1;
         } else {
            ItemStack var6 = var1.getInventory().getItem(7);
            var1.getInventory().setItem(7, var3);
            var1.getInventory().setChestplate(var6);
         }

         var2.cgf = this.ai(var3);
      }
   }

   private void a(ud var1, Player var2, Player var3, nM var4, double var5, long var7) {
      this.ai(var2, var1.ah(nM.class));
      var2.setGravity(true);
      if (var2.isGliding()) {
         try {
            var2.setGliding(false);
         } catch (Exception var18) {
         }
      }

      var4.cfH = false;
      var2.setSprinting(true);
      this.bI(var2);
      uf var9 = var1.NX();
      this.ai(var1);
      float var10 = this.b(var4, var5);
      var9.getDefaultParameters().pathfinderType(um.MINECRAFT);
      var9.getDefaultParameters().straightLineTargetingDistance(0.0F);
      var9.getDefaultParameters().baseSpeed(1.0F);
      var9.getDefaultParameters().distanceMargin(0.5);
      var9.getDefaultParameters().pathDistanceMargin(0.5);
      var9.getDefaultParameters().fallDistance(3);
      var9.getDefaultParameters().updatePathRate(10);
      var9.getDefaultParameters().speedModifier(var10);

      try {
         var9.getLocalParameters().distanceMargin(0.5);
         var9.getLocalParameters().pathDistanceMargin(0.5);
         var9.getLocalParameters().fallDistance(3);
         var9.getLocalParameters().straightLineTargetingDistance(0.0F);
         var9.getLocalParameters().updatePathRate(10);
         var9.getLocalParameters().speedModifier(var10);
      } catch (Exception var17) {
      }

      if (!var9.isMaceGroundTarget(var3)) {
         Supplier var11 = () -> {
            if (!this.ap(var2, var3)) {
               return var2.getEyeLocation().add(var2.getLocation().getDirection());
            } else {
               Location var4x = var4.wI().b(var2, var3, System.currentTimeMillis());
               return var4x != null ? var4x : qd.f0(var3);
            }
         };
         var9.getDefaultParameters().lookAt(var11);

         try {
            var9.setMaceGroundTarget(var3);
         } finally {
            var9.getDefaultParameters().clearLookAt();
         }

         var4.cfr = var7;
      }
   }

   private void i(ud var1, Player var2, Player var3, nM var4, long var5, boolean var7) {
      this.bb(var1);
      this.m(var2, var3, var4, var5, var7);
   }

   private void bb(ud var1) {
      uf var2 = var1.NX();
      boolean var3 = var2.isNavigating();
      if (var3) {
         var2.cancelNavigation();
         var1.NZ();
      }
   }

   private void m(Player var1, Player var2, nM var3, long var4, boolean var6) {
      if (var3 == null) {
         this.b(var1, var2);
      } else {
         var3.wI().a(var1, var2, var4, var6);
      }
   }

   private void a(Player var1, Player var2, nM var3, boolean var4, boolean var5) {
      if (var4) {
         this.m(var1, var2, var3, System.currentTimeMillis(), var5);
      } else if (var5) {
         this.k(var1, var2, var3);
      } else {
         this.b(var1, var2);
      }
   }

   private boolean c(ud var1, Player var2, Player var3, nM var4) {
      return var1.NX().isNavigating() && var1.NX().isMaceGroundTarget(var3) && !var4.cfH && !var2.isGliding() && !this.bF(var2);
   }

   private boolean bb(Player var1, Player var2) {
      return this.bH(var1) && this.bH(var2) ? Math.abs(var2.getLocation().getY() - var1.getLocation().getY()) > 0.55 : false;
   }

   private void bI(Player var1) {
      this.a(var1, Attribute.MOVEMENT_SPEED, 0.23);
      this.a(var1, Attribute.STEP_HEIGHT, 0.6);
      this.a(var1, Attribute.JUMP_STRENGTH, 0.42);
   }

   private void bJ(Player var1) {
      this.a(var1, Attribute.MOVEMENT_SPEED, 0.1);
      this.a(var1, Attribute.STEP_HEIGHT, 0.6);
      this.a(var1, Attribute.JUMP_STRENGTH, 0.42);
   }

   private void a(Player var1, Attribute var2, double var3) {
      try {
         AttributeInstance var5 = var1.getAttribute(var2);
         if (var5 != null && Math.abs(var5.getBaseValue() - var3) > 1.0E-4) {
            var5.setBaseValue(var3);
         }
      } catch (Exception var6) {
      }
   }

   private void ai(ud var1) {
      ub var2 = var1.ah(ub.class);
      if (var2 != null && var2.getFollowing() != null) {
         var2.follow(null);
      }
   }

   private void ag(Player var1, nM var2, long var3) {
      if (!var2.tU()) {
         ItemStack var5 = var1.getInventory().getItemInOffHand();
         if (var5 != null && var5.getType() == Material.SHIELD) {
            if (var2.cdN <= 0L) {
               var1.getInventory().setItem(8, var5);
            }

            var1.getInventory().setItemInOffHand(null);
            var5 = null;
         }

         if (var2.wj() > 0 && !"none".equalsIgnoreCase(var2.wi())) {
            if (var5 == null || var5.getType() == Material.AIR) {
               var1.getInventory().setItemInOffHand(new ItemStack(Material.TOTEM_OF_UNDYING));
            }
         } else {
            if (var5 != null && var5.getType() == Material.TOTEM_OF_UNDYING) {
               var1.getInventory().setItemInOffHand(null);
            }
         }
      }
   }

   private void ao(Player var1, nM var2) {
      var2.cfL = 0L;
      this.ag(var1, var2);
   }

   private boolean b(nM var1, long var2) {
      return var2 >= var1.cgG;
   }

   private void c(nM var1, long var2) {
      long var4;
      long var6;
      switch (var1.uy()) {
         case 0:
            var4 = 1200L;
            var6 = 1850L;
            break;
         case 1:
            var4 = 750L;
            var6 = 1150L;
            break;
         case 2:
            var4 = 380L;
            var6 = 700L;
            break;
         default:
            var4 = 100L;
            var6 = 260L;
      }

      var1.cgG = var2 + this.ag(var4, var6);
   }

   private void b(ud var1, Player var2, Player var3, nM var4, double var5, long var7) {
      double var9 = Math.abs(var3.getLocation().getY() - var2.getLocation().getY());
      if (!(var5 > 4.25) && !(var9 > 0.55) && this.ba(var2, var3)) {
         this.ai(var1);
         this.bb(var1);
         var2.setSprinting(false);
         this.m(var2, var3, var4, var7, false);
         this.ag(var2, var4);
      } else {
         this.a(var1, var2, var3, var4, var5, var7);
      }
   }

   private boolean an(nM var1) {
      return this.dj(var1.uz());
   }

   private boolean ao(nM var1) {
      return this.dj(var1.uB());
   }

   private boolean ap(nM var1) {
      return this.dj(var1.uA());
   }

   private boolean aq(nM var1) {
      return this.dj(var1.uC());
   }

   private boolean dj(int var1) {
      return ThreadLocalRandom.current().nextInt(100) < Math.max(0, Math.min(100, var1));
   }

   private void a(Player var1, Player var2, nM var3, long var4, boolean var6, boolean var7) {
      this.al(var1, var3);
      if (var7) {
         var3.cge = true;
      }

      var3.cfG = 0;
      var3.cfy = var4;
      var3.cdA = var4;
      this.c(var3, var4);
      long var8 = ++var3.cgd;
      ItemStack var10 = var6 ? this.dnq.BE().Cn().Ci() : this.dnq.BE().Cn().Ch();
      this.a(var1, var10, var6);
      this.b(var1, var2);
      float var11 = ThreadLocalRandom.current().nextBoolean() ? 7.5F : -7.5F;
      var1.setRotation(var1.getYaw() + var11, Math.max(-90.0F, Math.min(90.0F, var1.getPitch() + 3.0F)));
      var1.swingMainHand();
      var3.cfF = 4;
      var3.cfE = var4 + 750L;
      this.b(var1, var3, var8, 1L);
      this.o(var1, var2, var3, var8);
   }

   private int ar(nM var1) {
      return switch (var1.ux()) {
         case 0 -> 0;
         case 1 -> 1;
         case 2 -> 2;
         default -> 3;
      };
   }

   private long as(nM var1) {
      return 780L;
   }

   private long at(nM var1) {
      return Math.max(410L, 520L - var1.uy() * 25L);
   }

   private long au(nM var1) {
      return Math.max(680L, 900L - var1.ux() * 35L);
   }

   private long av(nM var1) {
      return Math.max(950L, 1450L - var1.uy() * 90L - var1.ux() * 35L);
   }

   private long aw(nM var1) {
      return Math.max(2500L, 4200L - var1.uy() * 260L - var1.ux() * 120L);
   }

   private float b(nM var1, double var2) {
      return 1.4F;
   }

   private void a(Location var1, Sound var2, float var3, float var4) {
      if (var1 != null && var1.getWorld() != null && var2 != null) {
         var1.getWorld().playSound(var1, var2, SoundCategory.PLAYERS, var3, var4);
      }
   }

   private void g(Location var1, double var2) {
      Sound var4 = var2 >= 5.0 ? Sound.ITEM_MACE_SMASH_GROUND_HEAVY : (var2 > 1.5 ? Sound.ITEM_MACE_SMASH_GROUND : Sound.ITEM_MACE_SMASH_AIR);
      this.a(var1, var4, 1.0F, 1.0F);
   }

   private void bK(Player var1) {
      float var2 = 0.8F + ThreadLocalRandom.current().nextFloat() * 0.4F;
      this.a(var1.getLocation(), Sound.ITEM_SHIELD_BLOCK, 1.0F, var2);
   }

   private boolean ah(Player var1, nM var2, long var3) {
      if (!this.ak(var1, var2)) {
         return false;
      } else if (this.e(var1, PotionEffectType.STRENGTH) && this.e(var1, PotionEffectType.SPEED)) {
         ItemStack var5 = this.g(var1, PotionEffectType.STRENGTH);
         ItemStack var6 = this.g(var1, PotionEffectType.SPEED);
         if (var5 != null && var6 != null) {
            this.ai(var1, var2);
            this.bL(var1);
            int var7 = var1.getInventory().getHeldItemSlot();
            ItemStack var8 = var1.getInventory().getItemInMainHand();
            if (var8 != null && (var8.getType() == Material.MACE || var8.getType().name().endsWith("_AXE"))) {
               var8 = this.am(var2);
            }

            ItemStack var9 = var8 == null ? null : var8.clone();
            long var10 = ++var2.cgd;
            var1.getInventory().setItemInMainHand(var5.clone());
            var2.cgc = var3 + 550L;
            var1.setRotation(var1.getLocation().getYaw(), 90.0F);
            this.a(var1, var5, new Vector(0.0, -0.55, 0.0));
            this.b(var1.getLocation(), Sound.ENTITY_SPLASH_POTION_THROW);
            this.dnq.BD().b(var1, () -> {
               if (var1.isValid() && !var1.isDead() && var2.cgd == var10) {
                  var1.getInventory().setItemInMainHand(var6.clone());
                  var1.setRotation(var1.getLocation().getYaw(), 90.0F);
                  this.a(var1, var6, new Vector(0.0, -0.55, 0.0));
                  this.b(var1.getLocation(), Sound.ENTITY_SPLASH_POTION_THROW);
               }
            }, 2L);
            this.dnq.BD().b(var1, () -> {
               if (var1.isValid() && !var1.isDead() && var2.cgd == var10) {
                  this.f(var1, PotionEffectType.STRENGTH);
                  this.f(var1, PotionEffectType.SPEED);
                  ItemStack var7x = var1.getInventory().getItem(var7);
                  if (var7x != null && var7x.getType() == Material.SPLASH_POTION) {
                     var1.getInventory().setItem(var7, var9 == null ? null : var9.clone());
                     var1.getInventory().setHeldItemSlot(var7);
                  }
               }
            }, 8L);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private void f(Player var1, PotionEffectType var2) {
      var1.addPotionEffect(new PotionEffect(var2, 3600, 1, false, true), true);
   }

   private boolean r(Player var1, Material var2) {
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

   private ItemStack g(Player var1, PotionEffectType var2) {
      for (int var3 = 0; var3 < var1.getInventory().getStorageContents().length; var3++) {
         ItemStack var4 = var1.getInventory().getItem(var3);
         if (var4 != null && var4.getType() == Material.SPLASH_POTION && var4.getAmount() > 0 && var4.getItemMeta() instanceof PotionMeta var5) {
            boolean var8 = var5.getCustomEffects().stream().anyMatch(var1x -> var1x.getType().equals(var2));
            if (var8) {
               ItemStack var7 = var4.clone();
               var7.setAmount(1);
               if (var4.getAmount() <= 1) {
                  var1.getInventory().setItem(var3, null);
               } else {
                  var4.setAmount(var4.getAmount() - 1);
                  var1.getInventory().setItem(var3, var4);
               }

               return var7;
            }
         }
      }

      return null;
   }

   private void a(Player var1, ItemStack var2, Vector var3) {
      try {
         ThrownPotion var4 = var1.launchProjectile(ThrownPotion.class, var3);
         var4.setItem(var2.clone());
         var4.setSilent(true);
      } catch (Throwable var5) {
      }
   }

   private EnderPearl h(Player var1, Vector var2) {
      if (!this.s(var1, Material.ENDER_PEARL)) {
         return null;
      } else {
         try {
            EnderPearl var3 = var1.launchProjectile(EnderPearl.class, var2);
            this.r(var1, Material.ENDER_PEARL);
            var1.setCooldown(Material.ENDER_PEARL, 20);
            this.a(var1.getLocation(), Sound.ENTITY_ENDER_PEARL_THROW);
            return var3;
         } catch (Throwable var4) {
            return null;
         }
      }
   }

   private boolean a(Location var1, Vector var2, int var3) {
      if (var1 != null && var1.getWorld() != null && var2 != null && !(var2.lengthSquared() < 1.0E-6) && var3 > 0) {
         Vector var4 = var1.toVector();
         Vector var5 = var2.clone();

         for (int var6 = 0; var6 < var3; var6++) {
            Vector var7 = var4.clone().add(var5);
            Vector var8 = var7.clone().subtract(var4);
            double var9 = var8.length();
            if (var9 > 1.0E-6) {
               RayTraceResult var11 = var1.getWorld()
                  .rayTraceBlocks(var4.toLocation(var1.getWorld()), var8.clone().normalize(), var9, FluidCollisionMode.NEVER, true);
               if (var11 != null && var11.getHitBlock() != null) {
                  return false;
               }
            }

            if (!this.a(var1.getWorld(), var7, 0.16)) {
               return false;
            }

            var4 = var7;
            var5.multiply(0.99);
            var5.setY(var5.getY() - 0.03);
         }

         return true;
      } else {
         return false;
      }
   }

   private boolean a(World var1, Vector var2, double var3) {
      if (var1 != null && var2 != null && !(var2.getY() - var3 < var1.getMinHeight()) && !(var2.getY() + var3 >= var1.getMaxHeight())) {
         BoundingBox var5 = new BoundingBox(
            var2.getX() - var3, var2.getY() - var3, var2.getZ() - var3, var2.getX() + var3, var2.getY() + var3, var2.getZ() + var3
         );
         int var6 = (int)Math.floor(var5.getMinX());
         int var7 = (int)Math.floor(var5.getMaxX());
         int var8 = (int)Math.floor(var5.getMinY());
         int var9 = (int)Math.floor(var5.getMaxY());
         int var10 = (int)Math.floor(var5.getMinZ());
         int var11 = (int)Math.floor(var5.getMaxZ());

         for (int var12 = var6; var12 <= var7; var12++) {
            for (int var13 = var8; var13 <= var9; var13++) {
               for (int var14 = var10; var14 <= var11; var14++) {
                  BoundingBox var15 = this.am(var1.getBlockAt(var12, var13, var14));
                  if (var15 != null && var15.overlaps(var5)) {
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

   private long ax(nM var1) {
      return Math.max(500L, this.av(var1));
   }

   private boolean d(nM var1, long var2) {
      return var1 != null && var2 - var1.cfw >= this.ax(var1);
   }

   private boolean ai(Player var1, nM var2, long var3) {
      return this.d(var2, var3) && var1.getCooldown(Material.WIND_CHARGE) <= 0 && this.k(var1, Material.WIND_CHARGE);
   }

   private boolean a(Player var1, nM var2, long var3, Vector var5) {
      if (var2 != null && this.d(var2, var3) && var1.getCooldown(Material.WIND_CHARGE) <= 0 && this.s(var1, Material.WIND_CHARGE)) {
         boolean var6 = this.i(var1, var5);
         if (var6) {
            this.r(var1, Material.WIND_CHARGE);
            var2.cfw = var3;
            var1.setCooldown(Material.WIND_CHARGE, 10);
            this.a(var1.getLocation(), Sound.ENTITY_WIND_CHARGE_THROW);
         }

         return var6;
      } else {
         return false;
      }
   }

   private void a(Location var1, Sound var2) {
      if (var1 != null && var1.getWorld() != null && var2 != null) {
         float var3 = 0.4F / (ThreadLocalRandom.current().nextFloat() * 0.4F + 0.8F);
         var1.getWorld().playSound(var1, var2, SoundCategory.NEUTRAL, 0.5F, var3);
      }
   }

   private void b(Location var1, Sound var2) {
      if (var1 != null && var1.getWorld() != null && var2 != null) {
         float var3 = 0.4F / (ThreadLocalRandom.current().nextFloat() * 0.4F + 0.8F);
         var1.getWorld().playSound(var1, var2, SoundCategory.PLAYERS, 0.5F, var3);
      }
   }

   private void bL(Player var1) {
      try {
         var1.clearActiveItem();
      } catch (Exception var3) {
      }
   }

   private boolean s(Player var1, Material var2) {
      for (int var3 = 0; var3 <= 8; var3++) {
         ItemStack var4 = var1.getInventory().getItem(var3);
         if (var4 != null && var4.getType() == var2 && var4.getAmount() > 0) {
            var1.getInventory().setHeldItemSlot(var3);
            return true;
         }
      }

      return false;
   }

   private int c(Player var1, Material var2) {
      for (int var3 = 0; var3 < 9; var3++) {
         ItemStack var4 = var1.getInventory().getItem(var3);
         if (var4 != null && var4.getType() == var2 && var4.getAmount() > 0) {
            return var3;
         }
      }

      return -1;
   }

   private int t(Player var1, Material var2) {
      int var3 = var1.getInventory().getStorageContents().length;

      for (int var4 = 0; var4 < var3; var4++) {
         ItemStack var5 = var1.getInventory().getItem(var4);
         if (var5 != null && var5.getType() == var2 && var5.getAmount() > 0) {
            return var4;
         }
      }

      return -1;
   }

   private ItemStack u(Player var1, Material var2) {
      int var3 = this.t(var1, var2);
      return var3 < 0 ? null : var1.getInventory().getItem(var3);
   }

   private int j(Player var1, String var2) {
      for (int var3 = 0; var3 < 9; var3++) {
         ItemStack var4 = var1.getInventory().getItem(var3);
         if (var4 != null && var4.getAmount() > 0 && var4.getType().name().endsWith(var2)) {
            return var3;
         }
      }

      return -1;
   }

   private int f(Player var1, boolean var2) {
      int var3 = -1;

      for (int var4 = 0; var4 < 9; var4++) {
         ItemStack var5 = var1.getInventory().getItem(var4);
         if (var5 != null && var5.getType() == Material.MACE && var5.getAmount() > 0) {
            if (var3 < 0) {
               var3 = var4;
            }

            boolean var6 = this.e(var5, "breach") > 0;
            if (var2 == var6) {
               return var4;
            }
         }
      }

      return var3;
   }

   private boolean ap(Player var1, nM var2) {
      if (var2.tU()) {
         int var3 = this.j(var1, "_AXE");
         if (var3 < 0) {
            return false;
         } else {
            var1.getInventory().setHeldItemSlot(var3);
            return true;
         }
      } else {
         var1.getInventory().setItem(3, this.dnq.BE().Cn().Cg());
         var1.getInventory().setHeldItemSlot(3);
         return true;
      }
   }

   private boolean k(Player var1, Material var2) {
      return this.l(var1, var2) > 0;
   }

   private int l(Player var1, Material var2) {
      int var3 = 0;
      ItemStack var4 = var1.getInventory().getChestplate();
      if (var4 != null && var4.getType() == var2) {
         var3 += Math.max(1, var4.getAmount());
      }

      for (ItemStack var8 : var1.getInventory().getStorageContents()) {
         if (var8 != null && var8.getType() == var2) {
            var3 += Math.max(1, var8.getAmount());
         }
      }

      return var3;
   }

   private boolean i(Player var1, Vector var2) {
      try {
         WindCharge var3 = var1.launchProjectile(WindCharge.class, var2);
         this.dnq.BD().b(var3, () -> {
            if (var3.isValid()) {
               var3.remove();
            }
         }, 60L);
         return true;
      } catch (Throwable var4) {
         return false;
      }
   }

   private tQ a(Player var1, Player var2, double var3, boolean var5) {
      float var6 = this.ag(var1.getLocation(), var2.getLocation());
      if (var5) {
         float var9 = var3 > 3.5 ? var6 : var1.getLocation().getYaw();
         return new tQ(var9, -82.0F);
      } else {
         if (var3 > 10.0) {
            var6 += ThreadLocalRandom.current().nextBoolean() ? 3.0F : -3.0F;
         }

         float var7;
         if (var3 <= 8.0) {
            var7 = -78.0F;
         } else if (var3 <= 13.0) {
            var7 = -68.0F;
         } else {
            var7 = -62.0F;
         }

         var7 += (float)ThreadLocalRandom.current().nextDouble(-1.4, 1.4);
         return new tQ(var6, var7);
      }
   }

   private Location a(Player var1, Player var2, Vector var3, boolean var4) {
      Location var5 = var1.getLocation();
      if (var5.getWorld() != null && var5.getWorld().equals(var2.getWorld())) {
         Vector var6 = var3.clone();
         if (var6.lengthSquared() < 0.01) {
            var6 = new Vector(0.0, 1.0, 0.0);
         }

         var6.normalize();
         double var7 = this.h(var5, var2.getLocation());
         double var9 = var4 ? Math.max(3.0, Math.min(7.0, var7 * 0.35)) : Math.max(6.5, Math.min(11.0, var7 * 0.62));
         Location var11 = var5.clone().add(var6.clone().multiply(var9));
         double var12 = var2.getLocation().getY();
         double var14 = var4 ? Math.max(var5.getY() + 13.5, var12 + 14.0) : Math.max(var5.getY() + 10.0, var12 + 11.0);
         double var16 = var4 ? 20.0 : 16.0;
         var11.setY(Math.max(var11.getY(), Math.min(var5.getY() + var16, var14)));
         Location var18 = var5.clone().add(var6.clone().multiply(var9 * 0.72));
         var18.setY(var11.getY());
         Location var19 = var5.clone().add(var6.clone().multiply(var9 * 0.48));
         var19.setY(Math.max(var5.getY() + (var4 ? 13.5 : 9.5), var11.getY() - 1.0));
         Location[] var20 = new Location[]{var11, var11.clone().add(0.0, 2.0, 0.0), var18, var19};

         for (Location var24 : var20) {
            Location var25 = this.y(var5, var24);
            if (var25 != null && this.ar(var25) && this.ae(var5, var25) && !this.g(var25, var2)) {
               return var25;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private Location y(Location var1, Location var2) {
      if (var1 != null && var2 != null && var1.getWorld() != null && var2.getWorld() != null && var1.getWorld().equals(var2.getWorld())) {
         tN var3 = this.z(var1, var2);
         return var3 == null ? var2 : this.a(var1, var2, var3);
      } else {
         return null;
      }
   }

   private tN z(Location var1, Location var2) {
      tN var3 = this.aa(var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         tN var4 = this.ab(var1, var2);
         return var4 != null ? var4 : null;
      }
   }

   private tN aa(Location var1, Location var2) {
      double var3 = var1.getY() + 1.8;
      double var5 = var3 - 0.25;
      double var7 = var2.getY() + 0.45;
      if (var7 <= var5) {
         return null;
      } else {
         int var9 = (int)Math.floor(var2.getX() - 0.980000011920929);
         int var10 = (int)Math.floor(var2.getX() + 0.980000011920929);
         int var11 = Math.max(var2.getWorld().getMinHeight(), (int)Math.floor(var5) - 1);
         int var12 = Math.min(var2.getWorld().getMaxHeight() - 1, (int)Math.floor(var7) + 1);
         int var13 = (int)Math.floor(var2.getZ() - 0.980000011920929);
         int var14 = (int)Math.floor(var2.getZ() + 0.980000011920929);
         tN var15 = null;
         double var16 = Double.MAX_VALUE;

         for (int var18 = var11; var18 <= var12; var18++) {
            for (int var19 = var9; var19 <= var10; var19++) {
               for (int var20 = var13; var20 <= var14; var20++) {
                  Block var21 = var2.getWorld().getBlockAt(var19, var18, var20);
                  BoundingBox var22 = this.am(var21);
                  if (var22 != null && this.a(var22, var2) && this.a(var1, var2, var22) && var22.getMaxY() < var16) {
                     var16 = var22.getMaxY();
                     Location var23 = new Location(
                        var2.getWorld(),
                        var2.getX(),
                        Math.min(var22.getMaxY(), Math.max(var22.getMinY(), var2.getY())),
                        var2.getZ(),
                        var2.getYaw(),
                        var2.getPitch()
                     );
                     var15 = new tN(var21, var22, var23);
                  }
               }
            }
         }

         return var15;
      }
   }

   private tN ab(Location var1, Location var2) {
      Vector var3 = var1.toVector().add(new Vector(0.0, 0.9, 0.0));
      Vector var4 = var2.toVector().add(new Vector(0.0, 0.9, 0.0));
      Vector var5 = var4.clone().subtract(var3);
      double var6 = var5.length();
      if (var6 <= 1.0E-6) {
         return null;
      } else {
         RayTraceResult var8 = var1.getWorld().rayTraceBlocks(var3.toLocation(var1.getWorld()), var5.clone().normalize(), var6, FluidCollisionMode.NEVER, true);
         if (var8 != null && var8.getHitBlock() != null) {
            BoundingBox var9 = this.am(var8.getHitBlock());
            if (var9 != null && this.a(var1, var2, var9)) {
               return new tN(var8.getHitBlock(), var9, var8.getHitPosition().toLocation(var1.getWorld()));
            }
         }

         int var19 = Math.max(4, Math.min(32, (int)Math.ceil(var6 * 2.0)));
         tN var10 = null;
         double var11 = Double.MAX_VALUE;

         for (int var13 = 1; var13 <= var19; var13++) {
            double var14 = (double)var13 / var19;
            Vector var16 = var3.clone().add(var5.clone().multiply(var14));
            Location var17 = var16.toLocation(var1.getWorld());
            tN var18 = this.a(var1, var2, var17);
            if (var18 != null && var18.dny.getMaxY() < var11) {
               var11 = var18.dny.getMaxY();
               var10 = var18;
            }
         }

         return var10;
      }
   }

   private tN a(Location var1, Location var2, Location var3) {
      int var4 = (int)Math.floor(var3.getX() - 0.980000011920929);
      int var5 = (int)Math.floor(var3.getX() + 0.980000011920929);
      int var6 = Math.max(var3.getWorld().getMinHeight(), (int)Math.floor(var3.getY() - 1.25));
      int var7 = Math.min(var3.getWorld().getMaxHeight() - 1, (int)Math.floor(var3.getY() + 1.25));
      int var8 = (int)Math.floor(var3.getZ() - 0.980000011920929);
      int var9 = (int)Math.floor(var3.getZ() + 0.980000011920929);
      tN var10 = null;
      double var11 = Double.MAX_VALUE;

      for (int var13 = var6; var13 <= var7; var13++) {
         for (int var14 = var4; var14 <= var5; var14++) {
            for (int var15 = var8; var15 <= var9; var15++) {
               Block var16 = var3.getWorld().getBlockAt(var14, var13, var15);
               BoundingBox var17 = this.am(var16);
               if (var17 != null && this.a(var17, var3) && this.a(var1, var2, var17) && var17.getMaxY() < var11) {
                  var11 = var17.getMaxY();
                  var10 = new tN(var16, var17, var3.clone());
               }
            }
         }
      }

      return var10;
   }

   private boolean a(Location var1, Location var2, BoundingBox var3) {
      double var4 = var1.getY() + 1.8;
      double var6 = var2.getY();
      double var8 = var2.getY() + 1.8;
      return var3.getMaxY() >= var4 - 0.25 && var3.getMinY() <= var8 + 0.15 && var6 >= var3.getMaxY() - 0.25 && var1.getY() < var3.getMaxY() - 0.05;
   }

   private Location a(Location var1, Location var2, tN var3) {
      BoundingBox var4 = var3.dny;
      double var5 = var4.getMinY() - 1.8 - 0.06;
      Vector var7 = var1.toVector().subtract(var2.toVector());
      var7.setY(0.0);
      if (var7.lengthSquared() > 1.0E-6) {
         var7.normalize();
      }

      Vector var8 = new Vector(-var7.getZ(), 0.0, var7.getX());
      double[] var9 = new double[]{0.0, 0.35, 0.7, 1.05};
      double[] var10 = new double[]{0.0, 0.35, -0.35};
      double[] var11 = new double[]{0.0, -0.25, -0.5, -0.85, -1.2};

      for (double var15 : var9) {
         for (double var20 : var10) {
            double var22 = var2.getX() + var7.getX() * var15 + var8.getX() * var20;
            double var24 = var2.getZ() + var7.getZ() * var15 + var8.getZ() * var20;

            for (double var29 : var11) {
               Location var31 = new Location(var2.getWorld(), var22, var5 + var29, var24, var2.getYaw(), var2.getPitch());
               if (this.ar(var31)) {
                  return var31;
               }
            }
         }
      }

      return null;
   }

   private boolean a(BoundingBox var1, Location var2) {
      return var1.getMaxX() > var2.getX() - 0.980000011920929
         && var1.getMinX() < var2.getX() + 0.980000011920929
         && var1.getMaxZ() > var2.getZ() - 0.980000011920929
         && var1.getMinZ() < var2.getZ() + 0.980000011920929;
   }

   private boolean g(Location var1, Player var2) {
      return var1.getY() <= var2.getLocation().getY() + 2.0 ? false : this.u(var2, 3) && this.h(var1, var2.getLocation()) < 3.0;
   }

   private tR h(Location var1, double var2) {
      if (var1 != null && var1.getWorld() != null && !(var2 <= 1.8)) {
         double var4 = var1.getY() + 1.8;
         double var6 = Math.min((double)var1.getWorld().getMaxHeight(), var1.getY() + var2);
         int var8 = (int)Math.floor(var1.getX() - 0.3F);
         int var9 = (int)Math.floor(var1.getX() + 0.3F);
         int var10 = Math.max(var1.getWorld().getMinHeight(), (int)Math.floor(var4));
         int var11 = Math.min(var1.getWorld().getMaxHeight() - 1, (int)Math.ceil(var6));
         int var12 = (int)Math.floor(var1.getZ() - 0.3F);
         int var13 = (int)Math.floor(var1.getZ() + 0.3F);
         BoundingBox var14 = new BoundingBox(var1.getX() - 0.3F, var4, var1.getZ() - 0.3F, var1.getX() + 0.3F, var6, var1.getZ() + 0.3F);
         tR var15 = null;

         for (int var16 = var8; var16 <= var9; var16++) {
            for (int var17 = var10; var17 <= var11; var17++) {
               for (int var18 = var12; var18 <= var13; var18++) {
                  Block var19 = var1.getWorld().getBlockAt(var16, var17, var18);
                  BoundingBox var20 = this.am(var19);
                  if (var20 != null
                     && !(var20.getMaxX() <= var14.getMinX())
                     && !(var20.getMinX() >= var14.getMaxX())
                     && !(var20.getMaxZ() <= var14.getMinZ())
                     && !(var20.getMinZ() >= var14.getMaxZ())
                     && !(var20.getMaxY() <= var4 + 1.0E-4)
                     && !(var20.getMinY() >= var6)) {
                     double var21 = var20.getMinY() - var1.getY();
                     if (!(var21 < 1.7990000000000002) && (var15 == null || var21 < var15.NG())) {
                        var15 = new tR(var19, var21);
                     }
                  }
               }
            }
         }

         return var15;
      } else {
         return null;
      }
   }

   private Location e(Location var1, Location var2, double var3) {
      return this.a(var1, var3, this.ac(var1, var2));
   }

   private Location f(Location var1, Location var2, double var3) {
      Vector var5 = var1.toVector().subtract(var2.toVector()).setY(0.0);
      if (var5.lengthSquared() < 0.01) {
         var5 = this.ac(var1, var2).multiply(-1.0);
      }

      return this.a(var1, var3, var5.normalize());
   }

   private Location a(Location var1, double var2, Vector var4) {
      Location var5 = null;
      double var6 = -Double.MAX_VALUE;

      for (double var8 = 3.0; var8 <= 24.0; var8 += 2.0) {
         Location var10 = null;
         double var11 = -Double.MAX_VALUE;

         for (int var13 = 0; var13 < 16; var13++) {
            Vector var14 = this.f(var4, var13 * (Math.PI / 8));
            Location var15 = var1.clone().add(var14.clone().multiply(var8));
            Location var16 = this.c(var15, var1.getY(), 3.0, 4.0);
            if (var16 != null && this.ad(var1, var16)) {
               tR var17 = this.h(var16, 24.0);
               double var18 = var4.dot(var14);
               if (var17 == null) {
                  double var20 = var18 * 2.0 - Math.abs(var16.getY() - var1.getY()) * 0.6;
                  if (var20 > var11) {
                     var11 = var20;
                     var10 = var16;
                  }
               } else {
                  double var24 = var17.NG() - var2;
                  double var22 = var24 * 8.0 + var8 * 0.35 + var18;
                  if (var22 > var6) {
                     var6 = var22;
                     var5 = var16;
                  }
               }
            }
         }

         if (var10 != null) {
            return var10;
         }
      }

      return var5;
   }

   private Location g(Location var1, Location var2, double var3) {
      if (var3 < 9.0) {
         return null;
      } else {
         double var5 = Math.min(5.0, var3 - 1.8 - 0.55);
         if (var5 < 3.5) {
            return null;
         } else {
            Location var7 = var1.clone().add(0.0, var5, 0.0);
            if (!this.ae(var1, var7)) {
               return null;
            } else {
               Vector var8 = this.ac(var1, var2);
               Location var9 = null;
               double var10 = -Double.MAX_VALUE;

               for (double var12 = 8.0; var12 <= 24.0; var12 += 4.0) {
                  Location var14 = null;
                  double var15 = -Double.MAX_VALUE;

                  for (int var17 = 0; var17 < 16; var17++) {
                     Vector var18 = this.f(var8, var17 * (Math.PI / 8));
                     Location var19 = var1.clone().add(var18.clone().multiply(var12));
                     Location var20 = this.c(var19, var1.getY(), 5.0, 8.0);
                     if (var20 != null) {
                        Location var21 = var20.clone();
                        var21.setY(Math.max(var20.getY() + 3.2, var7.getY()));
                        if (this.ae(var7, var21)) {
                           tR var22 = this.h(var20, 24.0);
                           double var23 = var8.dot(var18);
                           if (var22 == null) {
                              double var25 = var23 * 2.0 - Math.abs(var20.getY() - var1.getY()) * 0.3;
                              if (var25 > var15) {
                                 var15 = var25;
                                 var14 = var20;
                              }
                           } else {
                              double var29 = var22.NG() - var3;
                              if (!(var29 <= 0.25)) {
                                 double var27 = var29 * 8.0 + var12 * 0.25 + var23;
                                 if (var27 > var10) {
                                    var10 = var27;
                                    var9 = var20;
                                 }
                              }
                           }
                        }
                     }
                  }

                  if (var14 != null) {
                     return var14;
                  }
               }

               return var9;
            }
         }
      }
   }

   private Vector ac(Location var1, Location var2) {
      if (var1 != null && var2 != null && var1.getWorld() == var2.getWorld()) {
         Vector var3 = var2.toVector().subtract(var1.toVector()).setY(0.0);
         if (var3.lengthSquared() > 0.01) {
            return var3.normalize();
         }
      }

      Vector var4 = var1 == null ? new Vector(1.0, 0.0, 0.0) : var1.getDirection().setY(0.0);
      return var4.lengthSquared() > 0.01 ? var4.normalize() : new Vector(1.0, 0.0, 0.0);
   }

   private Vector f(Vector var1, double var2) {
      double var4 = Math.cos(var2);
      double var6 = Math.sin(var2);
      return new Vector(var1.getX() * var4 - var1.getZ() * var6, 0.0, var1.getX() * var6 + var1.getZ() * var4).normalize();
   }

   private Location c(Location var1, double var2, double var4, double var6) {
      if (var1 != null && var1.getWorld() != null) {
         int var8 = Math.min(var1.getWorld().getMaxHeight() - 1, (int)Math.floor(var2 + var4));
         int var9 = Math.max(var1.getWorld().getMinHeight(), (int)Math.floor(var2 - var6 - 1.0));

         for (int var10 = var8; var10 >= var9; var10--) {
            Block var11 = var1.getWorld().getBlockAt(var1.getBlockX(), var10, var1.getBlockZ());
            BoundingBox var12 = this.am(var11);
            if (var12 != null
               && !(var1.getX() <= var12.getMinX() + 0.001)
               && !(var1.getX() >= var12.getMaxX() - 0.001)
               && !(var1.getZ() <= var12.getMinZ() + 0.001)
               && !(var1.getZ() >= var12.getMaxZ() - 0.001)) {
               Location var13 = new Location(var1.getWorld(), var1.getX(), var12.getMaxY(), var1.getZ(), var1.getYaw(), var1.getPitch());
               double var14 = var13.getY() - var2;
               if (!(var14 > var4 + 0.001) && !(var14 < -var6 - 0.001) && this.ar(var13)) {
                  return var13;
               }
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private boolean ad(Location var1, Location var2) {
      Vector var3 = var2.toVector().subtract(var1.toVector()).setY(0.0);
      double var4 = var3.length();
      if (var4 < 0.1) {
         return true;
      } else {
         Vector var6 = var3.normalize();
         double var7 = var1.getY();
         int var9 = Math.max(1, (int)Math.ceil(var4 / 0.55));

         for (int var10 = 1; var10 <= var9; var10++) {
            double var11 = Math.min(var4, var10 * var4 / var9);
            Location var13 = var1.clone().add(var6.clone().multiply(var11));
            Location var14 = this.c(var13, var7, 1.05, 1.55);
            if (var14 == null) {
               return false;
            }

            var7 = var14.getY();
         }

         return true;
      }
   }

   private boolean e(Location var1, int var2) {
      if (var1 != null && var1.getWorld() != null) {
         for (int var3 = 1; var3 <= var2; var3++) {
            if (!this.an(var1.clone().add(0.0, var3, 0.0).getBlock())) {
               return false;
            }
         }

         return this.ae(var1, var1.clone().add(0.0, var2, 0.0));
      } else {
         return false;
      }
   }

   private boolean u(Player var1, int var2) {
      if (var1 != null && var1.getWorld() != null) {
         Location var3 = var1.getLocation();

         for (int var4 = 2; var4 <= var2 + 1; var4++) {
            if (!this.an(var3.clone().add(0.0, var4, 0.0).getBlock())) {
               return true;
            }
         }

         return false;
      } else {
         return true;
      }
   }

   private boolean ar(Location var1) {
      if (var1 != null
         && var1.getWorld() != null
         && var1.getWorld().getWorldBorder().isInside(var1)
         && !(var1.getY() < var1.getWorld().getMinHeight())
         && !(var1.getY() + 1.8 >= var1.getWorld().getMaxHeight())) {
         BoundingBox var2 = new BoundingBox(var1.getX() - 0.3F, var1.getY(), var1.getZ() - 0.3F, var1.getX() + 0.3F, var1.getY() + 1.8, var1.getZ() + 0.3F);
         int var3 = (int)Math.floor(var2.getMinX());
         int var4 = (int)Math.floor(var2.getMaxX());
         int var5 = (int)Math.floor(var2.getMinY());
         int var6 = (int)Math.floor(var2.getMaxY());
         int var7 = (int)Math.floor(var2.getMinZ());
         int var8 = (int)Math.floor(var2.getMaxZ());

         for (int var9 = var3; var9 <= var4; var9++) {
            for (int var10 = var5; var10 <= var6; var10++) {
               for (int var11 = var7; var11 <= var8; var11++) {
                  BoundingBox var12 = this.am(var1.getWorld().getBlockAt(var9, var10, var11));
                  if (var12 != null && var12.overlaps(var2)) {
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

   private boolean ae(Location var1, Location var2) {
      if (var1 != null && var2 != null && var1.getWorld() != null && var2.getWorld() != null && var1.getWorld().equals(var2.getWorld())) {
         Vector var3 = var2.toVector().subtract(var1.toVector());
         double var4 = var3.length();
         if (var4 < 1.0E-6) {
            return this.ar(var2);
         } else {
            int var6 = Math.max(2, Math.min(160, (int)Math.ceil(var4 / 0.22)));

            for (int var7 = 0; var7 <= var6; var7++) {
               double var8 = (double)var7 / var6;
               Location var10 = var1.clone().add(var3.clone().multiply(var8));
               if (!this.ar(var10)) {
                  return false;
               }
            }

            return true;
         }
      } else {
         return false;
      }
   }

   private boolean an(Block var1) {
      return var1 == null || var1.isPassable() || var1.getType().isAir();
   }

   private BoundingBox am(Block var1) {
      if (var1 != null && !this.an(var1)) {
         try {
            BoundingBox var2 = var1.getBoundingBox();
            if (var2 != null && var2.getVolume() > 0.0) {
               return var2;
            }
         } catch (Throwable var3) {
         }

         return !var1.getType().isSolid()
            ? null
            : new BoundingBox(var1.getX(), var1.getY(), var1.getZ(), var1.getX() + 1.0, var1.getY() + 1.0, var1.getZ() + 1.0);
      } else {
         return null;
      }
   }

   private boolean aj(Player var1, nM var2, long var3) {
      ItemStack var5 = var1.getInventory().getChestplate();
      int var6 = -1;
      if (var5 == null || var5.getType() != Material.ELYTRA) {
         if (var2.tU()) {
            var6 = this.t(var1, Material.ELYTRA);
            var5 = var6 < 0 ? null : var1.getInventory().getItem(var6);
         } else {
            var6 = 7;
            var5 = var1.getInventory().getItem(7);
         }
      }

      if (var5 != null && var5.getType() == Material.ELYTRA && !this.ai(var5)) {
         if (var2.tU()) {
            if (var6 >= 0) {
               ItemStack var7 = var1.getInventory().getChestplate();
               var1.getInventory().setItem(var6, var7);
               var2.cgg = var6;
            }
         } else {
            ItemStack var8 = var1.getInventory().getChestplate();
            var1.getInventory().setItem(7, var8);
         }

         var1.getInventory().setChestplate(var5);
         var2.cfH = true;
         var2.cgf = false;
         var2.cgh = false;
         var2.cge = false;
         var2.cfC = var3;
         this.a(var1, var2, 0);
         this.a(var1.getLocation(), Sound.ITEM_ARMOR_EQUIP_ELYTRA, 0.8F, 1.0F);
         return true;
      } else {
         var2.cgf = true;
         var2.cfH = false;
         return false;
      }
   }

   private void a(Player var1, nM var2, int var3) {
      this.dnq.BD().b(var1, () -> {
         if (var1.isValid() && !var1.isDead() && var2.cfH && this.bF(var1) && !this.ai(var1.getInventory().getChestplate())) {
            if (!this.bH(var1)) {
               try {
                  var1.setGliding(true);
               } catch (Exception var5) {
               }
            } else {
               if (var3 < 14) {
                  this.a(var1, var2, var3 + 1);
               }
            }
         }
      }, 1L);
   }

   private Location d(Player var1, double var2) {
      Vector var4 = var1.getVelocity().clone();
      var4.setY(Math.max(-0.25, Math.min(0.25, var4.getY())));
      return var1.getLocation().clone().add(var4.multiply(var2));
   }

   private Vector g(Vector var1, double var2) {
      double var4 = Math.sqrt(var1.getX() * var1.getX() + var1.getZ() * var1.getZ());
      if (var4 > var2 && var4 > 1.0E-4) {
         double var6 = var2 / var4;
         var1.setX(var1.getX() * var6);
         var1.setZ(var1.getZ() * var6);
      }

      return var1;
   }

   private boolean bc(Player var1, Player var2) {
      return !this.bN(var1) ? false : this.dnq.BF().Dc().a(var1, var2);
   }

   private boolean w(Player var1, Player var2, nM var3, long var4) {
      return this.bc(var2, var1);
   }

   private tO bM(Player var1) {
      ItemStack var2 = var1.getInventory().getItemInMainHand();
      ItemStack var3 = var1.getInventory().getItemInOffHand();
      ItemStack var4 = var2 != null && var2.getType() == Material.SHIELD ? var2.clone() : null;
      ItemStack var5 = var3 != null && var3.getType() == Material.SHIELD ? var3.clone() : null;
      if (var4 != null) {
         var1.getInventory().setItemInMainHand(null);
      }

      if (var5 != null) {
         var1.getInventory().setItemInOffHand(null);
      }

      try {
         var1.clearActiveItem();
      } catch (Exception var7) {
      }

      return new tO(var4, var5);
   }

   private void a(Player var1, tO var2) {
      if (var2 != null && var1 != null) {
         if (var2.ND() != null) {
            var1.getInventory().setItemInMainHand(var2.ND());
         }

         if (var2.offHand() != null) {
            var1.getInventory().setItemInOffHand(var2.offHand());
         }
      }
   }

   private boolean bN(Player var1) {
      try {
         if (var1.getCooldown(Material.SHIELD) > 0) {
            return false;
         } else if (!var1.isHandRaised()) {
            return false;
         } else {
            ItemStack var2 = var1.getActiveItem();
            return var2 != null && var2.getType() == Material.SHIELD;
         }
      } catch (Exception var3) {
         return false;
      }
   }

   private boolean i(Player var1, Player var2) {
      try {
         return var1.hasLineOfSight(var2);
      } catch (Exception var4) {
         return true;
      }
   }

   private Vector af(Location var1, Location var2) {
      Vector var3 = var2.toVector().subtract(var1.toVector());
      var3.setY(0.0);
      return var3.lengthSquared() < 0.01 ? new Vector(1.0, 0.0, 0.0) : var3.normalize();
   }

   private double h(Location var1, Location var2) {
      double var3 = var1.getX() - var2.getX();
      double var5 = var1.getZ() - var2.getZ();
      return Math.sqrt(var3 * var3 + var5 * var5);
   }

   private double e(Location var1, Location var2) {
      double var3 = var1.getX() - var2.getX();
      double var5 = var1.getZ() - var2.getZ();
      return var3 * var3 + var5 * var5;
   }

   private void b(Player var1, Player var2) {
      this.e(var1, var2, false);
   }

   private void k(Player var1, Player var2, nM var3) {
      this.e(var1, var2, true);
   }

   private void e(Player var1, Player var2, boolean var3) {
      nM var4 = this.bO(var1);
      Location var5 = this.c(var1, var2, var4, var3);
      this.a(var1, var5, var4, var3);
   }

   private Location c(Player var1, Player var2, nM var3, boolean var4) {
      tM var5 = this.b(var3, var4);
      Location var6 = this.d(var2, var5.NB());
      double var7 = var2.getLocation().getY() + (var4 ? 0.95 : 1.05);
      if (qd.f1(var2)) {
         Location var9 = qd.f0(var2);
         double var10 = var6.getY() - var2.getLocation().getY();
         var7 = var9.getY() + var10;
      }

      double var12 = var4 ? var5.NA() : var5.Nz();
      if (var3 != null) {
         this.a(var3, var5, var12);
         var6.add(var3.cfO * 0.018, var3.cfP * 0.012, 0.0);
      } else {
         var6.add(this.f(-var12, var12) * 0.018, this.f(-var12, var12) * 0.012, 0.0);
      }

      var6.setY(var7);
      return var6;
   }

   private void a(nM var1, tM var2, double var3) {
      long var5 = System.currentTimeMillis();
      if (var5 - var1.cfN >= var2.Nw()) {
         var1.cfN = var5;
         var1.cfO = (float)this.f(-var3, var3);
         var1.cfP = (float)this.f(-var3 * 0.65, var3 * 0.65);
      }
   }

   private tM b(nM var1, boolean var2) {
      int var3 = var1 == null ? 2 : var1.ux();

      return switch (var3) {
         case 0 -> var2 ? new tM(190L, 16.0F, 12.0F, 3.4, 1.2, 0.08) : new tM(240L, 7.5F, 5.0F, 4.8, 1.8, 0.03);
         case 1 -> var2 ? new tM(135L, 24.0F, 17.0F, 2.1, 0.65, 0.14) : new tM(175L, 11.5F, 8.0F, 3.0, 1.1, 0.08);
         default -> var2 ? new tM(85L, 34.0F, 24.0F, 1.1, 0.35, 0.22) : new tM(115L, 17.0F, 12.0F, 1.7, 0.55, 0.12);
         case 3 -> var2 ? new tM(50L, 48.0F, 34.0F, 0.5, 0.16, 0.3) : new tM(70L, 25.0F, 17.0F, 0.9, 0.28, 0.18);
      };
   }

   private nM bO(Player var1) {
      if (var1 != null && nM.ak(var1)) {
         ud var2 = uk.Oa().at(var1);
         return var2 != null && var2.o(nM.class) ? var2.ah(nM.class) : null;
      } else {
         return null;
      }
   }

   private double f(double var1, double var3) {
      return ThreadLocalRandom.current().nextDouble(var1, var3);
   }

   private float ag(Location var1, Location var2) {
      Vector var3 = this.af(var1, var2);
      return (float)Math.toDegrees(Math.atan2(-var3.getX(), var3.getZ()));
   }

   private void j(Player var1, Vector var2) {
      if (var2 != null && !(var2.lengthSquared() < 0.001)) {
         Vector var3 = var2.clone().normalize();
         float var4 = (float)Math.toDegrees(Math.atan2(-var3.getX(), var3.getZ()));
         float var5 = (float)Math.toDegrees(-Math.asin(var3.getY()));
         var5 = Math.max(-90.0F, Math.min(90.0F, var5));
         var1.setRotation(var4, var5);
      }
   }

   private void o(Player var1, Location var2) {
      this.a(var1, var2, this.bO(var1), false);
   }

   private void a(Player var1, Location var2, nM var3, boolean var4) {
      Location var5 = var1.getEyeLocation();
      Vector var6 = var2.toVector().subtract(var5.toVector());
      if (!(var6.lengthSquared() < 0.001)) {
         var6.normalize();
         tM var7 = this.b(var3, var4);
         float var8 = (float)Math.toDegrees(Math.atan2(-var6.getX(), var6.getZ()));
         float var9 = (float)Math.toDegrees(-Math.asin(var6.getY()));
         double var10 = System.currentTimeMillis() * 0.004 + (var1.getUniqueId().getLeastSignificantBits() & 31L);
         double var12 = var4 ? var7.NA() : var7.Nz();
         var8 += (float)(Math.sin(var10) * var12 * 0.09);
         var9 += (float)(Math.cos(var10 * 0.7) * var12 * 0.06);
         float var14 = s(var8 - var1.getLocation().getYaw());
         float var15 = var9 - var1.getLocation().getPitch();
         float var16 = f(var14, var7.Nx());
         float var17 = f(var15, var7.Ny());
         float var18 = Math.max(-90.0F, Math.min(90.0F, var1.getLocation().getPitch() + var17));
         var1.setRotation(var1.getLocation().getYaw() + var16, var18);
      }
   }

   private static float f(float var0, float var1) {
      float var2 = Math.abs(var0);
      if (var2 <= 0.001F) {
         return 0.0F;
      } else {
         float var3 = 0.35F + Math.min(0.85F, var2 / 80.0F);
         float var4 = Math.max(0.4F, var1 * var3);
         return Math.signum(var0) * Math.min(var2, var4);
      }
   }

   private static float s(float var0) {
      var0 %= 360.0F;
      if (var0 >= 180.0F) {
         var0 -= 360.0F;
      }

      if (var0 < -180.0F) {
         var0 += 360.0F;
      }

      return var0;
   }

   private void p(Player var1, Location var2) {
      Location var3 = var1.getEyeLocation();
      Vector var4 = var2.toVector().subtract(var3.toVector());
      if (!(var4.lengthSquared() < 0.001)) {
         double var5 = var4.getX() * var4.getX() + var4.getZ() * var4.getZ();
         if (var5 < 0.04) {
            Vector var7 = var1.getLocation().getDirection().setY(0.0);
            if (var7.lengthSquared() < 0.001) {
               var7 = new Vector(1.0, 0.0, 0.0);
            }

            var2 = var2.clone().add(var7.normalize().multiply(0.2));
         }

         this.a(var1, var2, this.bO(var1), true);
      }
   }
}
