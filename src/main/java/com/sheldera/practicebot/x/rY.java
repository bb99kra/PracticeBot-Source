package com.sheldera.practicebot.x;

import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.SoundCategory;
import org.bukkit.World;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.Vector;

public final class rY {
   private static final double cUa = 3.0;
   private static final double cUb = 4.0;
   private static final long cUc = 600L;
   private static final long cUd = 400L;
   private static final long cUe = 260L;
   private static final double cUf = -0.15;
   private static final long cUg = 1200L;
   private static final long cUh = 420L;
   private static final double cUi = 4.55;
   private static final double cUj = 3.05;
   private static final long cUk = 650L;
   private static final long cUl = 500L;
   private static final long cUm = 1000L;
   private static final long cUn = 3000L;
   private static final int cUo = 100;
   private final rl cUp;
   private final ThreadLocal<sa> cUq = ThreadLocal.withInitial(sa::new);

   public rY(rl var1) {
      this.cUp = var1;
   }

   public void p(sR var1) {
      if (var1 != null) {
         this.q(var1);
         var1.dbs = false;
         var1.dbu = 0;
         var1.dbt = 0L;
         var1.daC = false;
         var1.daE = null;
         var1.daF = 0;
         var1.daG = false;
      }
   }

   public boolean r(sR var1, long var2) {
      if (var1 == null || var1.cZK == 0L) {
         return false;
      } else if (var2 >= var1.cZI) {
         this.q(var1);
         return false;
      } else {
         return true;
      }
   }

   public long a(Player var1, sR var2, qQ var3, long var4) {
      if (var2 == null) {
         return 0L;
      } else {
         long var6 = ++var2.cZJ;
         var2.cZK = var6;
         long var8 = Math.max(260L, this.c(var1, var2, var3, var4) + 180L);
         var2.cZI = var4 + var8;
         return var6;
      }
   }

   public boolean b(sR var1, long var2, long var4) {
      return var2 != 0L && this.r(var1, var4) && var1.cZK == var2;
   }

   public boolean b(Player var1, sR var2, qQ var3, long var4) {
      return this.c(var1, var2, var3, var4) <= 0L;
   }

   public long c(Player var1, sR var2, qQ var3, long var4) {
      if (var1 == null || var2 == null) {
         return Long.MAX_VALUE;
      } else if (this.e(var2, var3, var4)) {
         return 0L;
      } else if (var2.cZL > 0L && var4 - var2.cZL <= 900L && var2.cZB < var2.cZL) {
         return 0L;
      } else {
         long var6 = Math.max(0L, var4 - var2.cZB);
         return Math.max(0L, this.c(var1, var3) - var6);
      }
   }

   private boolean e(sR var1, qQ var2, long var3) {
      if (var1 == null || var1.cZy <= 0L) {
         return false;
      } else if (var1.cZH >= var1.cZy) {
         return false;
      } else {
         long var5 = var3 - var1.cZy;
         return var5 >= 0L && var5 <= this.q(var2);
      }
   }

   private long q(qQ var1) {
      long var2 = var1 == null ? 500L : Math.max(100L, var1.HW());
      long var4 = var1 == null ? 0L : Math.max(0L, var1.HQ());
      long var6 = Math.max(220L, Math.min(520L, Math.round(var2 * 0.6)));
      return Math.max(var6, Math.min(520L, var4 + 120L));
   }

   private void v(sR var1, long var2) {
      if (var1 != null && var1.cZy > 0L) {
         if (var2 - var1.cZy >= 0L && var2 - var1.cZy <= 650L) {
            var1.cZH = var1.cZy;
         }
      }
   }

   private long c(Player var1, qQ var2) {
      long var3 = var2 == null ? 0L : Math.max(0L, var2.HW());
      return Math.max(var3, this.d1(var1));
   }

   private long d1(Player var1) {
      return Math.max(50L, Math.round(1000.0 / this.e0(var1)));
   }

   private double e0(Player var1) {
      AttributeInstance var2 = var1.getAttribute(Attribute.ATTACK_SPEED);
      double var3 = var2 != null ? var2.getValue() : 4.0;
      return var3 > 0.01 ? var3 : 4.0;
   }

   public void q(sR var1) {
      if (var1 != null) {
         var1.cZK = 0L;
         var1.cZI = 0L;
      }
   }

   private void a(ud var1, Player var2, Player var3, sR var4, long var5, String var7, boolean var8, String var9) {
   }

   private void b(ud var1, Player var2, Player var3, sR var4) {
      if (var4 != null) {
         long var5 = System.currentTimeMillis();
         if (this.w(var4, var5)) {
            return;
         }

         var4.dbf = null;
         var4.dbg = 0L;
         var4.daB = false;
         var4.daJ = false;
         var4.dbC = false;
         this.cUp.o(var4);
         this.cUp.n(var4);
         this.cUp.r(var4);
      }

      Location var7 = this.cUp.p1(var3);
      if (var7 != null) {
         this.cUp.a(var1, var2, var3, var4, 4.55);
      }
   }

   private boolean ak(Player var1, Player var2) {
      if (var1 != null && var2 != null && var1.getWorld().equals(var2.getWorld())) {
         Location var3 = var1.getLocation();
         Location var4 = var2.getLocation();
         if (var3.getBlockX() == var4.getBlockX() && var3.getBlockY() == var4.getBlockY() && var3.getBlockZ() == var4.getBlockZ()) {
            Vector var5 = var4.toVector().subtract(var3.toVector());
            var5.setY(0.0);
            return var5.lengthSquared() <= 0.17639999999999997;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean a(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6, String var8) {
      if (!this.cUp.k(var4)) {
         return false;
      } else if (this.ak(var2, var3)) {
         return false;
      } else {
         boolean var9 = var5 != null && (var5.dbS || var5.dbT || var5.dci > var6 || var5.dbK > 0L && var6 - var5.dbK <= 900L);
         boolean var10 = var5 != null && this.cUp.p(var2, var3, var4, var5, var6);
         if (!var9 && !var10) {
            return false;
         } else {
            this.a(var1, var2, var3, var5, var6, var8, false, "ANCHORING_SUPPRESSED_MELEE");
            this.p(var5);
            return true;
         }
      }
   }

   private boolean b(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6, String var8) {
      sc var9 = this.cUp.k(var2, var3, var4, var5, var6);
      if (!var9.Kw()) {
         return false;
      } else {
         this.a(var1, var2, var3, var5, var6, var8, false, "SELF_DAMAGE_UNSAFE_RECOVERY");
         this.p(var5);
         return true;
      }
   }

   private boolean ar(Player var1, Player var2, qQ var3, sR var4, long var5) {
      if (var1 == null || var2 == null || var3 == null || var4 == null) {
         return false;
      } else if (this.w(var4, var5)) {
         return false;
      } else if (!this.cUp.Ip().F(var2)) {
         return false;
      } else if (this.cUp.l(var1, var2, var3, var4, var5)) {
         return false;
      } else {
         if (this.cUp.k(var3) && !this.ak(var1, var2)) {
            boolean var7 = var4.dbS || var4.dbT || var4.dci > var5 || var4.dbK > 0L && var5 - var4.dbK <= 900L;
            boolean var8 = this.cUp.p(var1, var2, var3, var4, var5);
            if (var7 || var8) {
               return false;
            }
         }

         return !this.cUp.q(var1, var2, var3, var4, var5) || this.g(var1, var2, var4);
      }
   }

   private boolean g(Player var1, Player var2, sR var3) {
      if (var1 == null || var2 == null || var3 == null) {
         return false;
      } else {
         return !var3.daJ && !var3.dbC && !var3.dbT && !var3.dbS ? var1.getLocation().distance(var2.getLocation()) <= 3.35 : false;
      }
   }

   private boolean w(sR var1, long var2) {
      return var1 != null && (var1.daB || var1.daJ || var1.dbC || var2 <= var1.deh);
   }

   public boolean a(ud var1, Player var2, Player var3, qQ var4, sR var5, nM var6, long var7) {
      if (var2 != null && var3 != null && var5 != null && var6 != null && var6.wy()) {
         if (!this.cUp.Ip().F(var3)) {
            return false;
         } else if (!var2.getWorld().equals(var3.getWorld())) {
            return false;
         } else if (!this.al(var3, var2)) {
            this.ab(var5);
            return false;
         } else if (!this.d(var5, var3, var7)) {
            return false;
         } else {
            this.x(var5, var7);
            this.cUp.a(var1, var2, var3, var5, 3.8);
            double var9 = var2.getLocation().distance(var3.getLocation());
            boolean var11 = this.cUp.Im().o(var2.getEyeLocation(), var3.getEyeLocation());
            if (!(var9 > 3.4) && var11) {
               if (var7 - var5.cZC < 650L) {
                  return true;
               } else if (!this.cUp.Ip().N(var2)) {
                  return false;
               } else {
                  this.cUp.b(var1, var2, var3, var5, 3.8);
                  var2.setSprinting(true);
                  var2.swingMainHand();
                  this.a(var3, var7);
                  var5.cZC = var7;
                  var5.cZB = var7;
                  var5.cZD = var7 + 500L;
                  this.ab(var5);
                  this.cUp.x1(var2);
                  return true;
               }
            } else {
               var2.setSprinting(true);
               this.cUp.s(var1, var2, var3, var4, var5, var7);
               return true;
            }
         }
      } else {
         return false;
      }
   }

   private boolean d(sR var1, Player var2, long var3) {
      if (var1.cZE != null && var2.getUniqueId().equals(var1.cZE) && var1.cZG > 0L) {
         return var3 >= var1.cZG;
      } else {
         var1.cZE = var2.getUniqueId();
         var1.cZF = var3;
         long var5 = Math.max(0L, 2000L);
         long var7 = 1000L + (var5 == 0L ? 0L : this.cUp.Ib().nextInt((int)var5 + 1));
         var1.cZG = var3 + var7;
         return false;
      }
   }

   private void ab(sR var1) {
      var1.cZE = null;
      var1.cZF = 0L;
      var1.cZG = 0L;
   }

   private void x(sR var1, long var2) {
      this.p(var1);
      var1.daB = false;
      var1.daJ = false;
      var1.dbC = false;
      var1.dbS = false;
      var1.dbT = false;
      var1.dbf = null;
      var1.dbg = 0L;
      var1.deh = 0L;
      var1.cZD = var2 + 500L;
      this.cUp.o(var1);
      this.cUp.n(var1);
      this.cUp.r(var1);
   }

   private boolean al(Player var1, Player var2) {
      return !this.R(var1) ? false : this.cUp.Ia().BF().Dc().a(var1, var2);
   }

   private boolean R(Player var1) {
      try {
         if (var1.getCooldown(Material.SHIELD) > 0) {
            return false;
         }
      } catch (Exception var3) {
      }

      try {
         if (!var1.isHandRaised()) {
            return false;
         } else {
            ItemStack var2 = var1.getActiveItem();
            return var2 != null && var2.getType() == Material.SHIELD;
         }
      } catch (Exception var4) {
         return false;
      }
   }

   private void a(Player var1, long var2) {
      try {
         var1.setCooldown(Material.SHIELD, 100);
         var1.clearActiveItem();
      } catch (Exception var6) {
      }

      ud var4 = uk.Oa().at(var1);
      if (var4 != null && var4.o(nM.class)) {
         nM var5 = var4.ah(nM.class);
         if (var5 != null) {
            var5.cdz = var2 + 5000L;
            var5.cdG = false;
            var5.cdH = false;
            this.cUp.Ia().BF().Dc().i1(var1);
         }
      }

      var1.getWorld().playSound(var1.getLocation(), Sound.ITEM_SHIELD_BREAK, SoundCategory.PLAYERS, 1.0F, 1.0F);
   }

   private boolean as(Player var1, Player var2, qQ var3, sR var4, long var5) {
      if (!this.ar(var1, var2, var3, var4, var5)) {
         return false;
      } else if (!this.cUp.Ip().M(var1)) {
         return false;
      } else if (!this.b(var1, var4, var3, var5)) {
         return false;
      } else {
         this.cUp.b(null, var1, var2, var4, 3.35);
         this.cUp.Ia().BF().Db().l(var1, var2);
         var1.swingMainHand();
         this.v(var4, var5);
         return true;
      }
   }

   private boolean at(Player var1, Player var2, qQ var3, sR var4, long var5) {
      if (!this.ar(var1, var2, var3, var4, var5)) {
         return false;
      } else if (!this.cUp.Ip().b(var1, Material.MACE)) {
         return false;
      } else {
         this.cUp.b(null, var1, var2, var4, 4.35);
         this.cUp.Ia().BF().Db().l(var1, var2);
         var1.swingMainHand();
         return true;
      }
   }

   private void t(Player var1, sR var2) {
      this.q(var2);
      if (var1 != null && var1.isValid() && !var1.isDead()) {
         var1.setSprinting(true);
         this.cUp.v0(var1);
      }
   }

   private void u(Player var1, sR var2) {
      this.cUp.Ia().BD().b(var1, () -> {
         if (var1 != null && var1.isValid() && !var1.isDead()) {
            if (!this.r(var2, System.currentTimeMillis())) {
               var1.setSprinting(true);
               this.cUp.v0(var1);
            }
         }
      }, 2L);
   }

   private void a(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6, boolean var8, int var9) {
      this.cUp.Ia().BD().b(var2, () -> this.b(var1, var2, var3, var4, var5, var6, var8), (long)var9);
   }

   private void b(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6, boolean var8) {
      long var9 = System.currentTimeMillis();
      if (!this.cUp.F(var3)) {
         this.t(var2, var5);
      } else if (!this.b(var5, var6, var9)) {
         this.a(var1, var2, var3, var5, var9, "pendingSwordExecution", false, "PENDING_SWORD_EXPIRED");
      } else if (!var2.isValid() || var2.isDead() || !var3.isValid() || var3.isDead()) {
         this.a(var1, var2, var3, var5, var9, "pendingSwordExecution", false, "INVALID_ENTITY");
         this.t(var2, var5);
      } else if (this.b(var1, var2, var3, var4, var5, var9, "pendingSwordExecution")) {
         this.t(var2, var5);
      } else {
         this.b(var1, var2, var3, var5);
         if (this.cUp.q(var2, var3, var4, var5, var9) && !this.g(var2, var3, var5)) {
            this.a(var1, var2, var3, var5, var9, "pendingSwordExecution", false, "MELEE_SUPPRESSED");
            this.t(var2, var5);
         } else if (!this.cUp.Im().o(var2.getEyeLocation(), var3.getEyeLocation())) {
            this.a(var1, var2, var3, var5, var9, "pendingSwordExecution", false, "NO_LOS");
            this.t(var2, var5);
         } else {
            double var11 = var2.getLocation().distance(var3.getLocation());
            if (var11 > 3.3) {
               this.a(var1, var2, var3, var5, var9, "pendingSwordExecution", false, "OUT_OF_RANGE");
               this.t(var2, var5);
            } else if (!this.cUp.Ip().M(var2)) {
               this.a(var1, var2, var3, var5, var9, "pendingSwordExecution", false, "NO_SWORD");
               this.t(var2, var5);
            } else {
               long var13 = this.c(var2, var5, var4, var9);
               if (var13 > 0L) {
                  long var15 = var9 + var13;
                  if (var15 >= var5.cZI) {
                     this.a(var1, var2, var3, var5, var9, "pendingSwordExecution", false, "ATTACK_DELAY_EXPIRED_PENDING_WINDOW");
                     this.t(var2, var5);
                  } else {
                     this.a(var1, var2, var3, var5, var9, "pendingSwordExecution", false, "WAITING_ATTACK_DELAY=" + var13 + "ms");
                     int var17 = Math.max(1, (int)Math.ceil(var13 / 50.0));
                     this.a(var1, var2, var3, var4, var5, var6, var8, var17);
                  }
               } else {
                  this.b(var1, var2, var3, var5);
                  var2.setSprinting(var8);
                  this.a(var1, var2, var3, var5, var9, "pendingSwordExecution", true, "EXECUTE_SWORD_ATTACK");
                  if (!this.as(var2, var3, var4, var5, var9)) {
                     this.a(var1, var2, var3, var5, var9, "pendingSwordExecution", false, "DIRECT_ATTACK_FAILED");
                     this.t(var2, var5);
                  } else {
                     var5.cZB = var9;
                     this.a(var5, var2, var3, var9);
                     this.q(var5);
                     this.u(var2, var5);
                  }
               }
            }
         }
      }
   }

   public boolean d(Player var1, sR var2, qQ var3, long var4) {
      if (!this.cUp.Ik().g(var3)) {
         return false;
      } else if (this.cUp.C(var1)) {
         return false;
      } else if (var1.getVelocity().getY() >= -0.15) {
         return false;
      } else {
         double var6 = this.v1(var1);
         double var8 = 0.0;
         if (var2.cZY > 0.0) {
            var8 = var2.cZY - var1.getLocation().getY();
         }

         return var6 < 2.0 && var8 < 2.0 ? false : var4 - var2.cZL < 1200L || var2.daG || var2.daC || var2.ceb > 1;
      }
   }

   public boolean f(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      if (!this.b(var1, var2, var3, var4, var5, var6, "handleManualMaceSwap") && !this.a(var1, var2, var3, var4, var5, var6, "handleManualMaceSwap")) {
         if (!this.cUp.Ik().g(var4)) {
            this.a(var1, var2, var3, var5, var6, "handleManualMaceSwap", false, "MACE_DISABLED");
            var5.dbs = false;
            this.cUp.Ip().a(var2, Material.NETHERITE_SWORD, Material.DIAMOND_SWORD);
            return false;
         } else {
            this.b(var1, var2, var3, var5);
            if (this.cUp.q(var2, var3, var4, var5, var6) && !this.g(var2, var3, var5)) {
               this.a(var1, var2, var3, var5, var6, "handleManualMaceSwap", false, "MELEE_SUPPRESSED");
               var5.dbs = false;
               this.cUp.Ip().a(var2, Material.END_CRYSTAL);
               return false;
            } else {
               double var8 = var2.getLocation().distance(var3.getLocation());
               boolean var10 = false;
               if (var6 > var5.dbt) {
                  var10 = true;
               }

               if (var5.dbu >= 2) {
                  var10 = true;
               }

               if (var8 > 5.5) {
                  var10 = true;
               }

               if (this.cUp.C(var2) && var5.dbu > 0) {
                  var10 = true;
               }

               if (var10) {
                  this.a(var1, var2, var3, var5, var6, "handleManualMaceSwap", false, "MANUAL_MACE_END");
                  var5.dbs = false;
                  var5.dbv = var6;
                  this.cUp.Ip().a(var2, Material.NETHERITE_SWORD, Material.DIAMOND_SWORD);
                  return false;
               } else {
                  this.cUp.Ip().a(var2, Material.MACE);
                  this.cUp.a(var1, var2, var3, var5, 5.5);
                  if (var8 <= 4.0 && var6 - var5.cZN >= 600L) {
                     if (this.cUp.Im().o(var2.getEyeLocation(), var3.getEyeLocation())) {
                        long var11 = System.currentTimeMillis();
                        this.a(var1, var2, var3, var5, var11, "handleManualMaceSwap.attack", true, "EXECUTE_MANUAL_MACE");
                        if (this.at(var2, var3, var4, var5, var11)) {
                           var5.cZN = var11;
                           var5.dbu++;
                        } else {
                           this.a(var1, var2, var3, var5, var11, "handleManualMaceSwap.attack", false, "DIRECT_ATTACK_FAILED");
                        }
                     } else {
                        this.a(var1, var2, var3, var5, var6, "handleManualMaceSwap.attack", false, "NO_LOS");
                     }
                  }

                  return true;
               }
            }
         }
      } else {
         var5.dbs = false;
         this.cUp.Ip().a(var2, Material.END_CRYSTAL);
         return false;
      }
   }

   public boolean b(ud var1, Player var2, Player var3, sR var4, long var5, qQ var7) {
      if (!this.cUp.Ip().F(var3)) {
         this.a(var1, var2, var3, var4, var5, "tryDtapAttack", false, "INVALID_TARGET");
         return false;
      } else if (!this.b(var1, var2, var3, var7, var4, var5, "tryDtapAttack") && !this.a(var1, var2, var3, var7, var4, var5, "tryDtapAttack")) {
         this.b(var1, var2, var3, var4);
         if (this.cUp.q(var2, var3, var7, var4, var5) && !this.g(var2, var3, var4)) {
            this.a(var1, var2, var3, var4, var5, "tryDtapAttack", false, "MELEE_SUPPRESSED");
            return false;
         } else if (this.r(var4, var5)) {
            this.a(var1, var2, var3, var4, var5, "tryDtapAttack", false, "PENDING_SWORD_ACTIVE");
            return false;
         } else {
            double var8 = var2.getLocation().distance(var3.getLocation());
            if (var8 > 3.3) {
               this.a(var1, var2, var3, var4, var5, "tryDtapAttack", false, "OUT_OF_RANGE");
               return false;
            } else if (var5 - var4.dei < 400L) {
               this.a(var1, var2, var3, var4, var5, "tryDtapAttack", false, "DTAP_COOLDOWN=" + (400L - (var5 - var4.dei)) + "ms");
               return false;
            } else if (!this.cUp.Im().o(var2.getEyeLocation(), var3.getEyeLocation())) {
               this.a(var1, var2, var3, var4, var5, "tryDtapAttack", false, "NO_LOS");
               return false;
            } else if (!this.cUp.Ip().M(var2)) {
               this.a(var1, var2, var3, var4, var5, "tryDtapAttack", false, "NO_SWORD");
               return false;
            } else if (!this.b(var2, var4, var7, var5)) {
               this.a(var1, var2, var3, var4, var5, "tryDtapAttack", false, "ATTACK_DELAY=" + this.c(var2, var4, var7, var5) + "ms");
               return false;
            } else {
               var2.setSprinting(false);
               var4.dej = false;
               var4.dek = var5;
               var4.dei = var5;
               this.b(var1, var2, var3, var4);
               long var10 = this.a(var2, var4, var7, var5);
               this.a(var1, var2, var3, var4, var5, "pendingSwordStart.dtap", true, "DTAP_PENDING_SWORD_STARTED");
               this.cUp
                  .Ia()
                  .BD()
                  .b(
                     var2,
                     () -> {
                        long var8x = System.currentTimeMillis();
                        if (!this.cUp.F(var3)) {
                           this.t(var2, var4);
                        } else if (!this.b(var4, var10, var8x)) {
                           this.a(var1, var2, var3, var4, var8x, "tryDtapAttack.phase", false, "PENDING_SWORD_EXPIRED");
                        } else if (!var2.isValid() || var2.isDead() || !var3.isValid() || var3.isDead()) {
                           this.a(var1, var2, var3, var4, var8x, "tryDtapAttack.phase", false, "INVALID_ENTITY");
                           this.t(var2, var4);
                        } else if (!this.b(var1, var2, var3, var7, var4, var8x, "tryDtapAttack.phase")
                           && !this.a(var1, var2, var3, var7, var4, var8x, "tryDtapAttack.phase")) {
                           double var10x = var2.getLocation().distance(var3.getLocation());
                           if (var10x > 3.5) {
                              this.a(var1, var2, var3, var4, var8x, "tryDtapAttack.phase", false, "OUT_OF_RANGE");
                              this.t(var2, var4);
                           } else {
                              this.b(var1, var2, var3, var4);
                              if (this.cUp.q(var2, var3, var7, var4, var8x) && !this.g(var2, var3, var4)) {
                                 this.a(var1, var2, var3, var4, var8x, "tryDtapAttack.phase", false, "MELEE_SUPPRESSED");
                                 this.t(var2, var4);
                              } else {
                                 var2.setSprinting(true);
                                 Vector var12 = var3.getLocation().toVector().subtract(var2.getLocation().toVector()).setY(0);
                                 if (var12.lengthSquared() > 0.01) {
                                    var12.normalize().multiply(0.15);
                                    Vector var13 = var2.getVelocity();
                                    var13.setX(var13.getX() + var12.getX());
                                    var13.setZ(var13.getZ() + var12.getZ());
                                    var2.setVelocity(var13);
                                 }

                                 this.a(var1, var2, var3, var7, var4, var10, true, 1);
                              }
                           }
                        } else {
                           this.t(var2, var4);
                        }
                     },
                     1L
                  );
               return true;
            }
         }
      } else {
         return false;
      }
   }

   public boolean g(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      if (!this.b(var1, var2, var3, var4, var5, var6, "tryFallingMaceAttack") && !this.a(var1, var2, var3, var4, var5, var6, "tryFallingMaceAttack")) {
         if (!this.cUp.Ik().g(var4)) {
            this.a(var1, var2, var3, var5, var6, "tryFallingMaceAttack", false, "MACE_DISABLED");
            return false;
         } else if (!this.cUp.Ip().k(var2, Material.MACE)) {
            this.a(var1, var2, var3, var5, var6, "tryFallingMaceAttack", false, "NO_MACE");
            return false;
         } else if (!this.cUp.Ip().F(var3)) {
            this.a(var1, var2, var3, var5, var6, "tryFallingMaceAttack", false, "INVALID_TARGET");
            return false;
         } else {
            this.b(var1, var2, var3, var5);
            if (this.cUp.q(var2, var3, var4, var5, var6) && !this.g(var2, var3, var5)) {
               this.a(var1, var2, var3, var5, var6, "tryFallingMaceAttack", false, "MELEE_SUPPRESSED");
               return false;
            } else if (this.cUp.C(var2)) {
               var5.dal = 0;
               var5.ddS = 0L;
               this.a(var1, var2, var3, var5, var6, "tryFallingMaceAttack", false, "BOT_ON_GROUND");
               return false;
            } else {
               double var8 = var2.getVelocity().getY();
               if (var8 > -0.08) {
                  this.a(var1, var2, var3, var5, var6, "tryFallingMaceAttack", false, "NOT_FALLING");
                  return false;
               } else {
                  double var10 = 0.0;
                  if (var5.cZY > 0.0) {
                     var10 = var5.cZY - var2.getLocation().getY();
                  }

                  double var12 = this.v1(var2);
                  if (var10 < 2.0 && var12 < 2.0) {
                     if (var2.getInventory().getItemInMainHand().getType() == Material.MACE) {
                        this.cUp.Ip().a(var2, Material.END_CRYSTAL);
                     }

                     this.a(var1, var2, var3, var5, var6, "tryFallingMaceAttack", false, "FALL_HEIGHT_TOO_LOW");
                     return false;
                  } else {
                     double var14 = var2.getLocation().distance(var3.getLocation());
                     double var16 = this.cUp.h(var2.getLocation(), var3.getLocation());
                     if (var16 > 4.5) {
                        this.a(var1, var2, var3, var5, var6, "tryFallingMaceAttack", false, "HORIZONTAL_RANGE_FAIL");
                        return false;
                     } else if (var14 > 5.5) {
                        this.a(var1, var2, var3, var5, var6, "tryFallingMaceAttack", false, "RANGE_FAIL");
                        return false;
                     } else {
                        this.b(var1, var2, var3, var5);
                        boolean var18 = true;
                        if (var10 >= 2.0) {
                           long var19 = var6 - var5.ddS;
                           if (var19 > 150L) {
                              var5.ddT = !var5.ddT;
                              var5.ddS = var6;
                           }

                           if (!(var8 < -0.5) && !(var10 > 4.0)) {
                              var18 = var5.ddT;
                           } else {
                              var18 = true;
                           }
                        }

                        if (var18) {
                           this.cUp.Ip().a(var2, Material.MACE);
                        } else {
                           this.cUp.Ip().a(var2, Material.NETHERITE_SWORD, Material.DIAMOND_SWORD);
                        }

                        if (var14 <= 4.0 && var6 - var5.cZN >= 350L) {
                           if (this.cUp.Im().o(var2.getEyeLocation(), var3.getEyeLocation())) {
                              long var22 = System.currentTimeMillis();
                              this.a(
                                 var1,
                                 var2,
                                 var3,
                                 var5,
                                 var22,
                                 var18 ? "tryFallingMaceAttack.mace" : "tryFallingMaceAttack.sword",
                                 true,
                                 var18 ? "EXECUTE_FALLING_MACE" : "EXECUTE_FALLING_SWORD"
                              );
                              boolean var21 = var18 ? this.at(var2, var3, var4, var5, var22) : this.as(var2, var3, var4, var5, var22);
                              if (var21) {
                                 var5.cZN = var22;
                                 var5.dal++;
                              } else {
                                 this.a(
                                    var1,
                                    var2,
                                    var3,
                                    var5,
                                    var22,
                                    var18 ? "tryFallingMaceAttack.mace" : "tryFallingMaceAttack.sword",
                                    false,
                                    "DIRECT_ATTACK_FAILED"
                                 );
                              }
                           } else {
                              this.a(var1, var2, var3, var5, var6, "tryFallingMaceAttack", false, "NO_LOS");
                           }
                        }

                        return true;
                     }
                  }
               }
            }
         }
      } else {
         return false;
      }
   }

   public void h(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      if (!this.b(var1, var2, var3, var4, var5, var6, "handleMaceAttack") && !this.a(var1, var2, var3, var4, var5, var6, "handleMaceAttack")) {
         if (!this.cUp.Ip().F(var3)) {
            this.a(var1, var2, var3, var5, var6, "handleMaceAttack", false, "INVALID_TARGET");
            this.i(var2, var5);
         } else if (var3 != null && !var3.isDead()) {
            if (!var3.getUniqueId().equals(var5.daE)) {
               this.a(var1, var2, var3, var5, var6, "handleMaceAttack", false, "TARGET_MISMATCH");
               this.i(var2, var5);
            } else {
               this.b(var1, var2, var3, var5);
               if (this.cUp.q(var2, var3, var4, var5, var6) && !this.g(var2, var3, var5)) {
                  this.a(var1, var2, var3, var5, var6, "handleMaceAttack", false, "MELEE_SUPPRESSED");
                  this.i(var2, var5);
               } else {
                  double var8 = var2.getLocation().distance(var3.getLocation());
                  double var10 = this.cUp.h(var2.getLocation(), var3.getLocation());
                  boolean var12 = !this.cUp.C(var2);
                  double var13 = var2.getVelocity().getY();
                  boolean var15 = var12 && var13 < -0.1;
                  boolean var16 = var8 <= 4.55 || var15 && var10 <= 4.5;
                  if (!var16) {
                     this.cUp.b(var1, var2, var3, var5, var6);
                  }

                  if (!var12 && this.cUp.C(var2) && var5.daF <= 0) {
                     this.a(var1, var2, var3, var5, var6, "handleMaceAttack", false, "NO_MACE_SWINGS_REMAINING");
                     this.i(var2, var5);
                  } else if (var6 - var5.daD > 5000L) {
                     this.a(var1, var2, var3, var5, var6, "handleMaceAttack", false, "MACE_SWAP_TIMEOUT");
                     this.i(var2, var5);
                  } else {
                     this.b(var1, var2, var3, var5);
                     if (var15 && var10 <= 4.5) {
                        double var25 = 0.0;
                        if (var5.cZY > 0.0) {
                           var25 = var5.cZY - var2.getLocation().getY();
                        }

                        boolean var19 = true;
                        long var20 = var6 - var5.ddS;
                        if (var20 > 120L) {
                           if (!(var13 < -0.6) && !(var25 > 5.0)) {
                              var5.ddT = !var5.ddT;
                              var19 = var5.ddT;
                           } else {
                              var19 = true;
                           }

                           var5.ddS = var6;
                        }

                        if (var19) {
                           this.cUp.Ip().a(var2, Material.MACE);
                        } else {
                           this.cUp.Ip().a(var2, Material.NETHERITE_SWORD, Material.DIAMOND_SWORD);
                        }

                        if (var8 <= 4.0 && var6 - var5.cZN >= 300L && var3.isValid() && !var3.isDead()) {
                           long var22 = System.currentTimeMillis();
                           this.a(
                              var1,
                              var2,
                              var3,
                              var5,
                              var22,
                              var19 ? "handleMaceAttack.airMace" : "handleMaceAttack.airSword",
                              true,
                              var19 ? "EXECUTE_AIR_MACE" : "EXECUTE_AIR_SWORD"
                           );
                           boolean var24 = var19 ? this.at(var2, var3, var4, var5, var22) : this.as(var2, var3, var4, var5, var22);
                           if (var24) {
                              var5.cZN = var22;
                              var5.daF--;
                           } else {
                              this.a(
                                 var1, var2, var3, var5, var22, var19 ? "handleMaceAttack.airMace" : "handleMaceAttack.airSword", false, "DIRECT_ATTACK_FAILED"
                              );
                           }
                        }
                     } else if (var12 && !var15 && var6 < var5.daD + 500L) {
                        this.cUp.Ip().a(var2, Material.MACE);
                        if (!var16) {
                           this.cUp.b(var1, var2, var3, var5, var6);
                        }
                     } else if (!var12 && var5.daF > 0 && var8 <= 4.0) {
                        this.cUp.Ip().a(var2, Material.MACE);
                        if (var6 - var5.cZN >= 600L && var3.isValid() && !var3.isDead()) {
                           long var17 = System.currentTimeMillis();
                           this.a(var1, var2, var3, var5, var17, "handleMaceAttack.groundMace", true, "EXECUTE_GROUND_MACE");
                           if (this.at(var2, var3, var4, var5, var17)) {
                              var5.cZN = var17;
                              var5.daF--;
                              if (var5.daF <= 0) {
                                 this.cUp.Ia().BD().b(var2, () -> this.i(var2, var5), 3L);
                              }
                           } else {
                              this.a(var1, var2, var3, var5, var17, "handleMaceAttack.groundMace", false, "DIRECT_ATTACK_FAILED");
                           }
                        }
                     } else {
                        if (var8 > 7.0 || var6 - var5.daD > 4000L) {
                           this.a(var1, var2, var3, var5, var6, "handleMaceAttack", false, "RESET_MACE_STATE");
                           this.i(var2, var5);
                        }
                     }
                  }
               }
            }
         } else {
            this.a(var1, var2, var3, var5, var6, "handleMaceAttack", false, "INVALID_ENTITY");
            this.i(var2, var5);
         }
      } else {
         this.i(var2, var5);
      }
   }

   public void i(Player var1, sR var2) {
      var2.daC = false;
      var2.daE = null;
      var2.daF = 0;
      var2.daG = false;
      var2.ddS = 0L;
      var2.ddT = true;
      this.cUp.Ip().a(var1, Material.END_CRYSTAL);
   }

   public double v1(Player var1) {
      Location var2 = var1.getLocation();
      World var3 = var2.getWorld();
      if (var3 == null) {
         return 50.0;
      } else {
         int var4 = Bukkit.getCurrentTick();
         sa var5 = this.cUq.get();
         if (var5.tick != var4) {
            var5.tick = var4;
            var5.cUw.clear();
         }

         UUID var6 = var1.getUniqueId();
         UUID var7 = var3.getUID();
         long var8 = Double.doubleToLongBits(var2.getX());
         long var10 = Double.doubleToLongBits(var2.getY());
         long var12 = Double.doubleToLongBits(var2.getZ());
         rZ var14 = var5.cUw.get(var6);
         if (var14 != null && var14.cUr.equals(var7) && var14.cUs == var8 && var14.cUt == var10 && var14.cUu == var12) {
            return var14.cUv;
         } else {
            int var15 = var2.getBlockX();
            int var16 = var2.getBlockZ();
            int var17 = (int)Math.floor(var2.getY() - 0.1);
            int var18 = var3.getMinHeight();
            double var19 = var2.getY() - Math.floor(var2.getY());

            for (int var21 = 0; var21 <= 50 && var17 - var21 >= var18; var21++) {
               Block var22 = this.cUp.c(var3, var15, var17 - var21, var16);
               if (var22.getType().isSolid()) {
                  double var23 = var21 + var19;
                  var5.cUw.put(var6, new rZ(var7, var8, var10, var12, var23));
                  return var23;
               }
            }

            var5.cUw.put(var6, new rZ(var7, var8, var10, var12, 50.0));
            return 50.0;
         }
      }
   }

   public boolean c(ud var1, Player var2, Player var3, sR var4, long var5, qQ var7) {
      if (!this.cUp.Ip().F(var3)) {
         this.a(var1, var2, var3, var4, var5, "hitWithKBSword", false, "INVALID_TARGET");
         return false;
      } else if (this.w(var4, var5)) {
         this.a(var1, var2, var3, var4, var5, "hitWithKBSword", false, "CRYSTAL_ACTION_PRIORITY");
         return false;
      } else if (!this.b(var1, var2, var3, var7, var4, var5, "hitWithKBSword") && !this.a(var1, var2, var3, var7, var4, var5, "hitWithKBSword")) {
         this.b(var1, var2, var3, var4);
         if (this.cUp.q(var2, var3, var7, var4, var5) && !this.g(var2, var3, var4)) {
            this.a(var1, var2, var3, var4, var5, "hitWithKBSword", false, "MELEE_SUPPRESSED");
            return false;
         } else if (this.r(var4, var5)) {
            this.a(var1, var2, var3, var4, var5, "hitWithKBSword", false, "PENDING_SWORD_ACTIVE");
            return false;
         } else {
            double var8 = var2.getLocation().distance(var3.getLocation());
            if (var8 > 3.0) {
               this.a(var1, var2, var3, var4, var5, "hitWithKBSword", false, "OUT_OF_RANGE");
               return false;
            } else {
               var2.setSprinting(false);
               this.b(var1, var2, var3, var4);
               if (!this.cUp.Ip().M(var2)) {
                  this.a(var1, var2, var3, var4, var5, "hitWithKBSword", false, "NO_SWORD");
                  return false;
               } else if (!this.b(var2, var4, var7, var5)) {
                  this.a(var1, var2, var3, var4, var5, "hitWithKBSword", false, "ATTACK_DELAY=" + this.c(var2, var4, var7, var5) + "ms");
                  return false;
               } else {
                  long var10 = this.a(var2, var4, var7, var5);
                  this.a(var1, var2, var3, var4, var5, "pendingSwordStart.kbSword", true, "KB_PENDING_SWORD_STARTED");
                  this.a(var1, var2, var3, var7, var4, var10, false, 1);
                  return true;
               }
            }
         }
      } else {
         return false;
      }
   }

   public boolean i(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      if (!this.cUp.Ip().F(var3)) {
         this.a(var1, var2, var3, var5, var6, "forceIdleSwordHit", false, "INVALID_TARGET");
         return false;
      } else if (this.a(var1, var2, var3, var4, var5, var6, "forceIdleSwordHit")) {
         return false;
      } else if (var5 != null
         && !var5.daB
         && !var5.daJ
         && !var5.dbC
         && !this.w(var5, var6)
         && !var5.dbS
         && !var5.dbT
         && !var5.dbs
         && !var5.daC
         && !var5.daG
         && !var5.dao
         && !var5.ddJ
         && !this.cUp.r(var5, var6)) {
         double var8 = var2.getLocation().distance(var3.getLocation());
         if (var8 > 3.35) {
            this.a(var1, var2, var3, var5, var6, "forceIdleSwordHit", false, "OUT_OF_RANGE");
            return false;
         } else if (!this.cUp.Im().o(var2.getEyeLocation(), var3.getEyeLocation())) {
            this.a(var1, var2, var3, var5, var6, "forceIdleSwordHit", false, "NO_LOS");
            return false;
         } else if (!this.cUp.Ip().M(var2)) {
            this.a(var1, var2, var3, var5, var6, "forceIdleSwordHit", false, "NO_SWORD");
            return false;
         } else if (!this.b(var2, var5, var4, var6)) {
            this.b(var1, var2, var3, var5);
            this.a(var1, var2, var3, var5, var6, "forceIdleSwordHit", false, "ATTACK_DELAY=" + this.c(var2, var5, var4, var6) + "ms");
            return false;
         } else {
            this.b(var1, var2, var3, var5);
            var2.setSprinting(true);
            this.cUp.Ia().BF().Db().l(var2, var3);
            var2.swingMainHand();
            this.v(var5, var6);
            var5.cZB = var6;
            this.a(var5, var2, var3, var6);
            this.cUp.x1(var2);
            this.a(var1, var2, var3, var5, var6, "forceIdleSwordHit", true, "IDLE_DIRECT_SWORD_HIT");
            return true;
         }
      } else {
         this.a(var1, var2, var3, var5, var6, "forceIdleSwordHit", false, "NON_IDLE_COMBAT_ACTION");
         return false;
      }
   }

   public void a(sR var1, Player var2, Player var3, long var4) {
      if (var1 != null && var2 != null && var3 != null) {
         var1.dbU = var3.getUniqueId();
         var1.dbW = var4;
         var1.dbX = var3.getLocation().getY();
         var1.dbV = var4 + 420L;
         var1.dbY = var3.getLocation().clone();
         var1.dbZ = var2.getLocation().clone();
         Vector var6 = var3.getLocation().toVector().subtract(var2.getLocation().toVector()).setY(0.0);
         if (var6.lengthSquared() < 0.001) {
            var6 = var2.getEyeLocation().getDirection().setY(0.0);
         }

         var1.dca = var6.lengthSquared() > 0.001 ? var6.normalize() : null;
         if (var4 - var1.dcg > 2200L) {
            var1.dcf = 0;
         }

         var1.dcf++;
         var1.dcg = var4;
      }
   }
}
