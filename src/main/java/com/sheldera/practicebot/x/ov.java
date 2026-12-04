package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.api.event.PracticeBotTargetChangeCause;
import io.papermc.paper.threadedregions.scheduler.ScheduledTask;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

public class ov {
   private static final float cwN = 1.0F;
   private static final float cwO = 0.8F;
   private static final float cwP = 0.4F;
   private final PracticeBotPlugin cwQ;
   private final nO cwR;
   private final qb cwS;
   private final qq cwT;
   private final qh cwU;
   private final Map<Integer, ow> cwV = new ConcurrentHashMap<>();
   private volatile boolean running;

   public ov(PracticeBotPlugin var1) {
      this.cwQ = var1;
      this.cwR = var1.Bs();
      this.cwT = new qq(var1);
      this.cwS = new qb(var1, this.cwT);
      this.cwU = new qh(var1);
   }

   public qb Db() {
      return this.cwS;
   }

   public qq Dc() {
      return this.cwT;
   }

   public qh Dd() {
      return this.cwU;
   }

   public void De() {
      this.running = true;

      for (ud var2 : this.cwQ.BE().Cp()) {
         this.ag(var2);
      }
   }

   public synchronized void ag(ud var1) {
      if (this.running && var1 != null && var1.nv() && var1.jw() instanceof Player var2) {
         int var8 = var1.mY();
         ow var4 = this.cwV.get(var8);
         if (var4 != null) {
            if (var4.cwX == var2 && var4.isActive()) {
               return;
            }

            this.cwV.remove(var8, var4);
            var4.cancel();
         }

         int var5 = Math.max(1, this.cwR.xV());
         ow var6 = new ow(var2);
         ScheduledTask var7 = this.cwQ.BD().b(var2, () -> this.a(var1, var2, var6), () -> this.a(var8, var6), 1L, var5);
         if (var7 != null) {
            var6.aOf = var7;
            this.cwV.put(var8, var6);
         }
      }
   }

   public synchronized void cr(int var1) {
      ow var2 = this.cwV.remove(var1);
      if (var2 != null) {
         var2.cancel();
      }
   }

   private synchronized void a(int var1, ow var2) {
      if (this.cwV.remove(var1, var2)) {
         var2.cancel();
      }
   }

   public boolean ah(ud var1) {
      if (var1 != null && var1.jw() instanceof Player var2) {
         ow var4 = this.cwV.get(var1.mY());
         return var4 != null && var4.cwX == var2;
      } else {
         return false;
      }
   }

   public void e(ud var1, Player var2, nM var3) {
      if (var1 != null && var2 != null && var3 != null) {
         var1.NX().cancelNavigation();
         ub var4 = var1.ah(ub.class);
         if (var4 != null && var4.getFollowing() != null) {
            var4.follow(null);
         }

         if (var3.tp() == nN.CPVP && this.cwQ.Bv() != null) {
            this.cwQ.Bv().am(var2.getUniqueId());
         } else if (var3.us() && this.cwQ.Bx() != null) {
            this.cwQ.Bx().p(var1, var2, var3);
         } else if (var3.ut() && this.cwQ.Bz() != null) {
            this.cwQ.Bz().i(var1, var2, var3);
         } else if (var3.uu() && this.cwQ.BB() != null) {
            this.cwQ.BB().s(var1, var2, var3);
         } else {
            this.cwS.j(var2, var3);
         }

         var3.wX();
         var3.cdG = false;
         var3.cdH = false;
         var3.cdV = false;
         var3.cdY = null;
         var3.cey = false;
         this.cwT.i1(var2);
         var2.setSprinting(false);
         var2.setSneaking(false);
         var2.setJumping(false);

         try {
            var2.clearActiveItem();
         } catch (Exception var6) {
         }

         Vector var5 = var2.getVelocity();
         var2.setVelocity(new Vector(0.0, var5.getY(), 0.0));
      }
   }

   public void shutdown() {
      this.running = false;

      for (ow var2 : this.cwV.values()) {
         var2.cancel();
      }

      this.cwV.clear();
   }

   private void a(ud var1, Player var2, ow var3) {
      if (this.cwQ.Bi()) {
         if (this.cwQ.Br()) {
            if (var1.nv() && var1.jw() == var2 && Bukkit.isOwnedByCurrentRegion(var2)) {
               Location var4 = var2.getLocation();
               if (var4.getWorld().isChunkLoaded(var4.getBlockX() >> 4, var4.getBlockZ() >> 4)) {
                  long var5 = System.currentTimeMillis();
                  ox var7 = this.cwQ.BG();
                  if (var7 != null) {
                     var7.c(var1, var5);
                  }

                  nM var8 = var1.ah(nM.class);
                  if (var8 != null) {
                     this.f(var1, var8);
                     var8.wB();
                     if (var8.tL()) {
                        var1.NX().cancelNavigation();
                        var2.setVelocity(var2.getVelocity().zero());
                     } else if (var8.tu()) {
                        var8.cdG = false;
                        var8.cdH = false;
                        this.cwT.i1(var2);
                        var1.NX().cancelNavigation();
                        var2.setSprinting(false);
                        var2.setJumping(false);
                        Vector var18 = var2.getVelocity();
                        var2.setVelocity(new Vector(0.0, var18.getY(), 0.0));
                     } else {
                        Player var9 = this.h(var1, var2, var8);
                        if (var8.ai(var5)) {
                           this.f(var1, var2, var8);
                        } else if (var8.uc()) {
                           this.a(var1, var2, var9, var8, var5);
                        } else if (var8.ud()) {
                           this.g(var1, var2, var8);
                        } else if (var7 != null && var7.f(var1.mY(), var5)) {
                           var8.cdG = false;
                           var8.cdH = false;
                           this.cwT.i1(var2);
                           var1.NX().cancelNavigation();
                           var2.setSprinting(false);
                           var2.setJumping(false);
                           Vector var19 = var2.getVelocity();
                           var2.setVelocity(new Vector(0.0, var19.getY(), 0.0));
                        } else {
                           boolean var10 = qh.am(var2);
                           double var11 = var2.getVelocity().getY();
                           double var13 = var4.getY();
                           var8.ceY = false;
                           if (qi.g1(var2)) {
                              boolean var15 = var8.uu() || var8.ut() || var8.tp() == nN.CPVP || var8.us();
                              boolean var16 = var8.wP() || var8.us() && var8.uv() || var8.ut() && var8.uQ() || var8.uu() && var8.vy();
                              if (var15) {
                                 qi.m(var2, var8);
                                 if (!var16) {
                                    var1.NX().cancelNavigation();
                                    ub var17 = var1.ah(ub.class);
                                    if (var17 != null && var17.getFollowing() != null) {
                                       var17.follow(null);
                                    }

                                    var2.setSprinting(false);
                                    var2.setJumping(false);
                                 }
                              } else if (!var8.tO() && !var8.tX()) {
                                 this.cwU.a(var2, null, var8, var1);
                              } else {
                                 this.cwU.a(var2, var9, var8, var1);
                              }
                           } else {
                              qi.n(var2, var8);
                           }

                           if (var10) {
                              var8.ced = var5;
                              var8.ceb = 0;
                              var8.cec = var13;
                              var8.cdZ = false;
                           } else {
                              var8.ceb++;
                              var8.cec = var13;
                           }

                           this.a(var8, var13, var10, var5);
                           if (!var8.ww() || var8.uu() || var8.ut()) {
                              var8.cdV = false;
                              var8.cdY = null;
                           } else if (var8.cdV && var5 < var8.cdW && var8.cdY != null) {
                              if (var10) {
                                 this.cwU.a(var2, var8, var1.NX());
                              }
                           } else if (var8.cdV && var5 >= var8.cdW) {
                              var8.cdV = false;
                              var8.cdY = null;
                           }

                           if (var8.cey && var5 >= var8.cez) {
                              var8.wY();
                           }

                           if ((var8.wP() || var8.tO() || var8.us() || var8.ut() || var8.uu()) && var8.af(var5)) {
                              if (!var8.tU()) {
                                 if (var8.wP() && !var8.tS()) {
                                    this.cwQ.Bv().r(var2, var8);
                                 } else if (var8.us() && this.cwQ.Bx() != null) {
                                    this.cwQ.Bx().u(var2, var8);
                                 } else if (var8.ut() && this.cwQ.Bz() != null) {
                                    this.cwQ.Bz().h(var2, var8);
                                 } else if (var8.uu() && this.cwQ.BB() != null) {
                                    this.cwQ.BB().ar(var2, var8);
                                 }
                              }

                              var8.cdG = false;
                              var8.cdH = false;
                              this.cwT.i1(var2);
                              var1.NX().cancelNavigation();
                              var2.setSprinting(false);
                           } else {
                              if (!var8.tO() && var8.wH()) {
                                 this.cwS.j(var2, var8);
                              }

                              if (!var8.us() && !var8.ut() && !var8.uu()) {
                                 this.cwT.a(var1, var2, var8, var9, var5);
                              }

                              if (var8.wP()) {
                                 if (!var8.tS() && !var8.tU()) {
                                    this.cwQ.Bv().r(var2, var8);
                                 }

                                 if (nM.al(var9)) {
                                    this.cwQ.Bv().b(var1, var2, var9, var8);
                                 } else {
                                    this.cwQ.Bv().o1(var2);
                                    var1.NX().cancelNavigation();
                                    var2.setSprinting(false);
                                 }
                              } else if (var8.us()) {
                                 if (nM.al(var9) && this.cwQ.Bx() != null) {
                                    this.cwQ.Bx().i(var1, var2, var9, var8, var5);
                                 } else if (this.cwQ.Bx() != null && var8.uv()) {
                                    this.cwQ.Bx().p(var1, var2, var8);
                                 } else {
                                    var1.NX().cancelNavigation();
                                 }
                              } else if (var8.ut()) {
                                 if (nM.al(var9) && this.cwQ.Bz() != null) {
                                    this.cwQ.Bz().c(var1, var2, var9, var8, var5);
                                 } else if (this.cwQ.Bz() != null && var8.uQ()) {
                                    this.cwQ.Bz().i(var1, var2, var8);
                                 } else {
                                    var1.NX().cancelNavigation();
                                 }
                              } else if (!var8.uu()) {
                                 if (var8.tO()) {
                                    if (!var8.ceY) {
                                       var2.setSprinting(false);
                                    }

                                    if (var8.cee) {
                                       if (var8.ceb > 40) {
                                          var8.cee = false;
                                          var8.cdZ = false;
                                          var8.ceb = 0;
                                          var2.setGravity(true);
                                       }

                                       boolean var20 = var5 - var8.cef > 500L;
                                       if (var8.cee && var20 && var11 < 0.05 && qh.am(var2)) {
                                          var8.cee = false;
                                          var8.cdZ = false;
                                          var8.ceb = 0;
                                          var2.setGravity(true);
                                       }
                                    }

                                    if (var10 && var1.NX().isNavigating() && !this.cwS.a(var2, var9, var8, var5)) {
                                       this.cwU.c(var2, var9, var8, var5);
                                    }

                                    if (nM.al(var9)) {
                                       this.cwS.d(var1, var2, var9, var8, var5);
                                       if (qi.g1(var2)) {
                                          this.cwU.a(var2, var9, var8, var1);
                                       }
                                    } else {
                                       var1.NX().cancelNavigation();
                                       ub var21 = var1.ah(ub.class);
                                       if (var21 != null && var21.getFollowing() != null) {
                                          var21.follow(null);
                                       }
                                    }
                                 } else if (var8.tX()) {
                                    this.a(var1, var2, var9, var8, var10, var5);
                                 } else {
                                    if (var8.tY()) {
                                       this.a(var1, var2, var8, var4, var10, var5);
                                    }
                                 }
                              } else {
                                 if (var8.vy() && nM.al(var9) && this.cwQ.BB() != null) {
                                    this.cwQ.BB().p(var1, var2, var9, var8, var5);
                                 } else if (this.cwQ.BB() != null && var8.vy()) {
                                    this.cwQ.BB().s(var1, var2, var8);
                                 } else {
                                    var1.NX().cancelNavigation();
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               this.a(var1.mY(), var3);
            }
         }
      }
   }

   private void f(ud var1, nM var2) {
      boolean var3 = var2.tL() || var2.tu() || var2.uc() || var2.ud();
      boolean var4 = !var3 && (var2.tO() || var2.wP() || var2.uv() || var2.uQ() || var2.vy() || var2.tX() || var2.tY() || var1.NX().isNavigating());
      if (!(var1.NW().get(cwW) instanceof Boolean var6 && var6 == var4)) {
         var1.NW().set(cwW, var4);
      }
   }

   private void a(ud var1, Player var2, Player var3, nM var4, boolean var5, long var6) {
      ub var8 = var1.ah(ub.class);
      if (!nM.am(var3)) {
         if (var8 != null && var8.getFollowing() != null) {
            var8.follow(null);
         }

         var1.NX().cancelNavigation();
         var4.wX();
         var4.cfu = false;
         var2.setGravity(true);
      } else {
         boolean var9 = var4.an(var6);
         if (!var9 && (!var4.cee || var5 || var4.ceY)) {
            if (var4.cfu || var4.cee) {
               var4.wX();
               var4.cfu = false;
               var2.setGravity(true);
            }

            if (!var4.ceY) {
               if (!this.cwU.b(var1, var2, var4, var6)) {
                  if (var8 != null && var3 != null) {
                     Entity var10 = var8.getFollowing();
                     if (var10 == null || !var10.getUniqueId().equals(var3.getUniqueId())) {
                        var8.follow(var3);
                     }
                  }

                  this.a(var1, this.a(var4, 1.0F));
                  if (var5 && var1.NX().isNavigating()) {
                     this.cwU.c(var2, var3, var4, var6);
                  }
               }
            }
         } else {
            if (var8 != null && var8.getFollowing() != null) {
               var8.follow(null);
            }

            var4.cfu = true;
            var1.NX().cancelNavigation();
         }
      }
   }

   private void a(ud var1, Player var2, nM var3, Location var4, boolean var5, long var6) {
      if (!var3.an(var6) && (!var3.cee || var5 || var3.ceY)) {
         if (var3.cee) {
            var3.wX();
            var2.setGravity(true);
         }

         if (!var3.ceY) {
            ub var8 = var1.ah(ub.class);
            if (var8 != null && var8.getFollowing() != null) {
               var8.follow(null);
            }

            uf var9 = var1.NX();
            float var10 = this.a(var3, 0.8F);
            this.a(var1, var10);
            boolean var11 = !var9.isNavigating() || var6 - var3.cfv > 5000L;
            if (var11 && var5) {
               Location var12 = this.ac(var4);
               if (var12 != null) {
                  var9.setTarget(var12);
                  var9.getDefaultParameters().distanceMargin(0.75);
                  var9.getLocalParameters().speedModifier(var10);
                  var3.cfv = var6;
               }
            }

            if (var5 && var9.isNavigating()) {
               this.cwU.c(var2, null, var3, var6);
            }
         }
      } else {
         var1.NX().cancelNavigation();
      }
   }

   private float a(nM var1, float var2) {
      return var1.cdG ? var2 * 0.4F : var2;
   }

   private void a(ud var1, float var2) {
      uf var3 = var1.NX();
      var3.getDefaultParameters().speedModifier(var2);

      try {
         var3.getLocalParameters().speedModifier(var2);
      } catch (Exception var5) {
      }
   }

   private Location ac(Location var1) {
      if (var1 != null && var1.getWorld() != null) {
         double var2 = Math.max(3.0, this.cwR.xW());
         ThreadLocalRandom var4 = ThreadLocalRandom.current();

         for (int var5 = 0; var5 < 16; var5++) {
            double var6 = var4.nextDouble(0.0, Math.PI * 2);
            double var8 = var4.nextDouble(1.75, var2 + 0.001);
            Location var10 = var1.clone().add(Math.cos(var6) * var8, 0.0, Math.sin(var6) * var8);
            Location var11 = this.d(var1, var10);
            if (var11 != null && this.e(var1, var11) > 1.44) {
               return var11;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private Location d(Location var1, Location var2) {
      if (var1 != null && var2 != null && var1.getWorld() != null) {
         int var3 = var1.getBlockY();
         int[] var4 = new int[]{0, -1, 1, -2, 2, -3, 3, -4, 4};

         for (int var8 : var4) {
            int var9 = var3 + var8;
            if (this.c(var2, var9)) {
               return new Location(var1.getWorld(), var2.getBlockX() + 0.5, var9, var2.getBlockZ() + 0.5, var1.getYaw(), var1.getPitch());
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private boolean c(Location var1, int var2) {
      if (var1 != null && var1.getWorld() != null) {
         Block var3 = var1.getWorld().getBlockAt(var1.getBlockX(), var2 - 1, var1.getBlockZ());
         Block var4 = var1.getWorld().getBlockAt(var1.getBlockX(), var2, var1.getBlockZ());
         Block var5 = var1.getWorld().getBlockAt(var1.getBlockX(), var2 + 1, var1.getBlockZ());
         return var3.getType().isSolid() && !this.m(var3.getType()) ? this.i(var4) && this.i(var5) : false;
      } else {
         return false;
      }
   }

   private boolean i(Block var1) {
      if (var1 == null) {
         return false;
      } else {
         Material var2 = var1.getType();
         return !var2.isSolid() && var2 != Material.WATER && var2 != Material.LAVA && var2 != Material.POWDER_SNOW;
      }
   }

   private boolean m(Material var1) {
      return var1 == Material.CACTUS
         || var1 == Material.MAGMA_BLOCK
         || var1 == Material.CAMPFIRE
         || var1 == Material.SOUL_CAMPFIRE
         || var1 == Material.FIRE
         || var1 == Material.SOUL_FIRE
         || var1 == Material.LAVA;
   }

   private double e(Location var1, Location var2) {
      double var3 = var1.getX() - var2.getX();
      double var5 = var1.getZ() - var2.getZ();
      return var3 * var3 + var5 * var5;
   }

   private boolean ad(Location var1) {
      Block var2 = var1.getBlock();
      Block var3 = var1.clone().add(0.0, 1.0, 0.0).getBlock();
      return var2.getType() == Material.WATER || var3.getType() == Material.WATER;
   }

   private void a(nM var1, double var2, boolean var4, long var5) {
      if (var1.ceg && !var4) {
         var1.cep++;
         double var7 = var2 - var1.cem;
         var1.cen = var7;
         if (var7 > 0.01) {
            var1.ceo = Math.max(var1.ceo, var2);
            var1.cer = true;
            var1.cek = 1;
         } else if (var1.cer && var7 < -0.01) {
            var1.ces = true;
            var1.ceq++;
            var1.cek = 2;
         }

         var1.cem = var2;
      }

      if (var1.cej && var4) {
         var1.cei = var5;
         if (var1.ceg) {
            var1.z0(true);
         } else {
            var1.cek = 0;
         }
      }

      var1.cej = !var4;
   }

   private void f(ud var1, Player var2, nM var3) {
      var3.cdV = false;
      var3.cdY = null;
      var3.cdG = false;
      var3.cdH = false;
      var1.NX().cancelNavigation();
      ub var4 = var1.ah(ub.class);
      if (var4 != null && var4.getFollowing() != null) {
         var4.follow(null);
      }

      this.cwT.i1(var2);
      var2.setGravity(true);
      var2.setSprinting(false);

      try {
         var2.clearActiveItem();
      } catch (Exception var6) {
      }

      if (var3.ty()) {
         uk.applyPlayerRotation(var2, var3.tz(), var3.tA());
      }
   }

   private void a(ud var1, Player var2, Player var3, nM var4, long var5) {
      var4.z(var2.getLocation());
      var4.cee = false;
      var4.cew = false;
      var4.cev = 0L;
      var4.cfu = false;
      var4.cdV = false;
      var4.cdY = null;
      var4.cey = false;
      var1.NX().cancelNavigation();
      ub var7 = var1.ah(ub.class);
      if (var7 != null && var7.getFollowing() != null) {
         var7.follow(null);
      }

      Location var8 = var4.wV();
      if (var8 != null && var8.getWorld() != null) {
         Location var9 = var2.getLocation();
         if (!var9.getWorld().getUID().equals(var8.getWorld().getUID()) || var9.distanceSquared(var8) > 4.0E-4) {
            var2.teleportAsync(var8.clone());
         }
      }

      var2.setGravity(false);
      var2.setSprinting(false);
      var2.setVelocity(var2.getVelocity().zero());
      var2.setFireTicks(0);
      var2.setFallDistance(0.0F);
      this.cwT.a(var1, var2, var4, var3, var5);
      if (nM.al(var3) && var3.getWorld().equals(var2.getWorld()) && var4.tN()) {
         this.b(var2, var3);
      } else if (var8 != null) {
         uk.applyPlayerRotation(var2, var8.getYaw(), var8.getPitch());
      }
   }

   private void g(ud var1, Player var2, nM var3) {
      var1.NX().cancelNavigation();
      ub var4 = var1.ah(ub.class);
      if (var4 != null && var4.getFollowing() != null) {
         var4.follow(null);
      }

      var3.wX();
      var3.cdG = false;
      var3.cdH = false;
      var3.cdV = false;
      var3.cdY = null;
      var3.cey = false;
      this.cwT.i1(var2);
      var2.setGravity(true);
      var2.setSprinting(false);
      var2.setSneaking(false);
      var2.setJumping(false);

      try {
         var2.clearActiveItem();
      } catch (Exception var6) {
      }

      Vector var5 = var2.getVelocity();
      var2.setVelocity(new Vector(0.0, var5.getY(), 0.0));
   }

   private void b(Player var1, Player var2) {
      Location var3 = var1.getEyeLocation();
      Location var4 = qd.f0(var2);
      double var5 = var4.getX() - var3.getX();
      double var7 = var4.getY() - var3.getY();
      double var9 = var4.getZ() - var3.getZ();
      double var11 = Math.sqrt(var5 * var5 + var9 * var9);
      if (var11 < 0.001) {
         var11 = 0.001;
      }

      float var13 = (float)Math.toDegrees(Math.atan2(-var5, var9));
      float var14 = (float)(-Math.toDegrees(Math.atan2(var7, var11)));
      var14 = Math.max(-90.0F, Math.min(90.0F, var14));
      uk.applyPlayerRotation(var1, var13, var14);
   }

   private Player h(ud var1, Player var2, nM var3) {
      if (!var3.tH()) {
         Player var8 = var3.tK();
         return this.c(var2, var8) ? var8 : null;
      } else {
         Player var4 = var3.tJ();
         if (this.a(var2, var4, var3.tI())) {
            return var4;
         } else {
            Player var5 = var3.tI() ? this.f(var1, var2) : this.bc(var2);
            UUID var6 = var5 != null ? var5.getUniqueId() : null;
            UUID var7 = var3.tG();
            if (!Objects.equals(var7, var6)) {
               this.cwQ.BE().a(var1, var6, var5 == null ? PracticeBotTargetChangeCause.AUTO_CLEAR : PracticeBotTargetChangeCause.AUTO_ACQUIRE);
            }

            return var5;
         }
      }
   }

   private boolean a(Player var1, Player var2, boolean var3) {
      if (!this.c(var1, var2)) {
         return false;
      } else {
         return var3 ? nM.ao(var2) : nM.an(var2);
      }
   }

   private boolean c(Player var1, Player var2) {
      return var2 != null
         && var2 != var1
         && !var2.getUniqueId().equals(var1.getUniqueId())
         && Bukkit.isOwnedByCurrentRegion(var2)
         && nM.al(var2)
         && var2.getWorld().getUID().equals(var1.getWorld().getUID());
   }

   private Player bc(Player var1) {
      Player var2 = null;
      double var3 = Double.MAX_VALUE;
      Location var5 = var1.getLocation();

      for (Player var7 : Bukkit.getOnlinePlayers()) {
         if (var7 != null
            && !var7.getUniqueId().equals(var1.getUniqueId())
            && Bukkit.isOwnedByCurrentRegion(var7)
            && var7.getWorld().getUID().equals(var1.getWorld().getUID())
            && nM.an(var7)) {
            double var8 = var7.getLocation().distanceSquared(var5);
            if (var8 < var3) {
               var3 = var8;
               var2 = var7;
            }
         }
      }

      return var2;
   }

   private Player f(ud var1, Player var2) {
      Player var3 = null;
      double var4 = Double.MAX_VALUE;
      Location var6 = var2.getLocation();

      for (ud var8 : this.cwQ.BE().Cs()) {
         if (var8 != null
            && !var8.equals(var1)
            && var8.jw() instanceof Player var9
            && var9 != var2
            && !var9.getUniqueId().equals(var2.getUniqueId())
            && Bukkit.isOwnedByCurrentRegion(var9)
            && nM.ao(var9)
            && var9.getWorld().getUID().equals(var2.getWorld().getUID())) {
            double var12 = var9.getLocation().distanceSquared(var6);
            if (var12 < var4) {
               var4 = var12;
               var3 = var9;
            }
         }
      }

      return var3;
   }
}
