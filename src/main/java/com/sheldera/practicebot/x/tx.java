package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.api.event.PracticeBotTargetChangeCause;
import io.papermc.paper.event.player.PlayerShieldDisableEvent;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.Sound;
import org.bukkit.SoundCategory;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.AbstractArrow;
import org.bukkit.entity.EnderCrystal;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDamageEvent.DamageCause;
import org.bukkit.event.player.PlayerItemBreakEvent;
import org.bukkit.event.player.PlayerItemDamageEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.Damageable;
import org.bukkit.util.Vector;

public class tx implements Listener {
   private static final int dkL = 336;
   private static final long dkM = 350L;
   private final PracticeBotPlugin dkN;
   private final Map<UUID, Long> dkO = new ConcurrentHashMap<>();

   public tx(PracticeBotPlugin var1) {
      this.dkN = var1;
   }

   @EventHandler(
      priority = EventPriority.HIGHEST,
      ignoreCancelled = true
   )
   public void onBotItemDamage(PlayerItemDamageEvent var1) {
      if (this.isReady()) {
         Player var2 = var1.getPlayer();
         tz var3 = this.ap(var2);
         if (var3 != null) {
            nM var4 = var3.Nn();
            this.dkN.BE().Cn().at(var2);
            if (!var4.tU()) {
               if (var4.uj() && var1.getItem().getType() == Material.SHIELD) {
                  var1.setCancelled(true);
               } else if (var4.vy() && var4.vS() && !af(var1.getItem().getType())) {
                  var1.setCancelled(true);
               } else if (var4.us()) {
                  Material var5 = var1.getItem().getType();
                  if (var5 == Material.MACE || var5.name().endsWith("_AXE")) {
                     var1.setCancelled(true);
                  }
               }
            }
         }
      }
   }

   private static boolean af(Material var0) {
      if (var0 == null) {
         return false;
      } else {
         String var1 = var0.name();
         return var1.endsWith("_HELMET") || var1.endsWith("_CHESTPLATE") || var1.endsWith("_LEGGINGS") || var1.endsWith("_BOOTS");
      }
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onBotItemBreak(PlayerItemBreakEvent var1) {
      Material var2 = var1.getBrokenItem().getType();
      if ((af(var2) || var2 == Material.SHIELD) && this.isReady()) {
         tz var3 = this.ap(var1.getPlayer());
         if (var3 != null) {
            nM var4 = var3.Nn();
            if (af(var2) && !var4.tU()) {
               var4.j(var1.getBrokenItem().getType());
               Player var5 = var1.getPlayer();
               this.dkN.BD().b(var5, () -> this.dkN.BE().Cn().at(var5), 1L);
            }

            if (var2 == Material.SHIELD && this.ac(var4)) {
               var4.a(System.currentTimeMillis(), var4.ue());
               var4.bf(false);
               var4.bg(false);
               var4.cdG = false;
               var4.cdH = false;
               var4.cdK = false;
               var4.cdJ = 0L;
            }
         }
      }
   }

   @EventHandler(
      priority = EventPriority.HIGHEST,
      ignoreCancelled = true
   )
   public void onPlayerBotExplosionDamage(EntityDamageEvent var1) {
      if (var1.getEntity() instanceof Player var2) {
         if (var1.getCause() == DamageCause.BLOCK_EXPLOSION || var1.getCause() == DamageCause.ENTITY_EXPLOSION) {
            if (this.isReady() && uk.Oa().at(var2) == null) {
               UUID var7 = var1 instanceof EntityDamageByEntityEvent var5 && var5.getDamager() instanceof EnderCrystal var4 ? var4.getUniqueId() : null;
               Location var8 = var1.getCause() == DamageCause.ENTITY_EXPLOSION ? this.dkN.Bv().c(var2, var7) : this.dkN.Bv().p0(var2);
               if (var8 == null) {
                  var8 = var1.getCause() == DamageCause.ENTITY_EXPLOSION ? this.dkN.Bv().p0(var2) : this.dkN.Bv().c(var2, var7);
               }

               if (var8 != null && this.aO(var2) && this.m(var2, var8)) {
                  boolean var9 = this.c(var2, var1.getDamage());
                  var1.setCancelled(true);
                  var1.setDamage(0.0);
                  if (!var9) {
                     var2.getWorld().playSound(var2.getLocation(), Sound.ITEM_SHIELD_BLOCK, SoundCategory.PLAYERS, 1.0F, 1.0F);
                  }
               }
            }
         }
      }
   }

   @EventHandler(
      priority = EventPriority.HIGH
   )
   public void onBotAnyDamage(EntityDamageEvent var1) {
      if (this.isReady()) {
         if (var1 instanceof EntityDamageByEntityEvent var2) {
            tz var3 = this.ap(var2.getDamager());
            if (var3 != null && var3.Nn().tL()) {
               var1.setCancelled(true);
               return;
            }
         }

         tz var15 = this.ap(var1.getEntity());
         if (var15 != null) {
            ud var16 = var15.Hn();
            nM var4 = var15.Nn();
            Player var5 = var15.player();
            if (var4.tL()) {
               var1.setCancelled(true);
            } else {
               long var6 = System.currentTimeMillis();
               DamageCause var8 = var1.getCause();
               if (var8 == DamageCause.FALL && qi.g1(var5)) {
                  var1.setCancelled(true);
                  var1.setDamage(0.0);
                  var5.setFallDistance(0.0F);
               } else if (var8 == DamageCause.FALL && this.m(var5, var4, var6)) {
                  var1.setCancelled(true);
                  var1.setDamage(0.0);
                  var5.setFallDistance(0.0F);
               } else if (!this.a(var1, var5, var4, var6)) {
                  if (!var4.uc() && (var8 == DamageCause.ENTITY_EXPLOSION || var8 == DamageCause.BLOCK_EXPLOSION || var8 == DamageCause.SONIC_BOOM)) {
                     var4.ap(var6);
                     var16.NX().cancelNavigation();
                     this.a(var16, var5, var4, null);
                  }

                  if (var4.ub()) {
                     double var9 = var5.getHealth();
                     double var11 = var1.getFinalDamage();
                     if (var9 - var11 <= 0.0) {
                        double var13 = var9 - 1.0;
                        if (var13 < 0.0) {
                           var13 = 0.0;
                        }

                        var1.setDamage(var13);
                     }
                  }

                  if (var1 instanceof EntityDamageByEntityEvent var17 && !var1.isCancelled()) {
                     this.a(var17, var15);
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
   public void onTemplateBotDamagedByPlayer(EntityDamageEvent var1) {
      if (!(var1.getFinalDamage() <= 0.0) && this.isReady()) {
         tz var2 = this.ap(var1.getEntity());
         if (var2 != null && this.dkN.BE().l(var2.Hn())) {
            ud var3 = var2.Hn();

            Object var4;
            try {
               var4 = var1.getDamageSource().getCausingEntity();
            } catch (RuntimeException var9) {
               var4 = null;
            }

            if (var4 == null && var1 instanceof EntityDamageByEntityEvent var5) {
               if (var5.getDamager() instanceof Projectile var6 && var6.getShooter() instanceof Player var7) {
                  var4 = var7;
               } else {
                  var4 = var5.getDamager();
               }
            }

            if (var4 instanceof Player var10) {
               this.dkN.BE().a(var3, var10);
            }
         }
      }
   }

   private boolean m(Player var1, nM var2, long var3) {
      if (var2 != null && var2.us()) {
         boolean var5 = var3 - var2.cgn <= 3000L;
         boolean var6 = var3 - var2.cfC <= 3000L;
         if (!var5 && !var6) {
            return false;
         } else {
            double var7 = var2.cgo;
            if (var7 < 0.025) {
               return false;
            } else {
               boolean var9 = var2.cgp > -2.35 || var7 > 0.14;
               return var9 && (var1.isGliding() || var2.cfH || var5);
            }
         }
      } else {
         return false;
      }
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onUhcBotConfirmedHit(EntityDamageByEntityEvent var1) {
      if (!(var1.getFinalDamage() <= 0.0) && this.isReady() && var1.getEntity() instanceof Player var2) {
         boolean var4;
         Player var10;
         if (this.b(var1) && var1.getDamager() instanceof Player var7) {
            var10 = var7;
            var4 = false;
         } else {
            if (!(var1.getDamager() instanceof AbstractArrow var5)
               || var5.getWeapon() == null
               || var5.getWeapon().getType() != Material.CROSSBOW
               || !(var5.getShooter() instanceof Player var6)) {
               return;
            }

            var10 = var6;
            var4 = true;
         }

         tz var11 = this.ap(var10);
         if (var11 != null) {
            ud var14 = var11.Hn();
            nM var9 = var11.Nn();
            if (var9 != null && var9.uu() && var9.vy() && this.dkN.BB() != null) {
               if (var4) {
                  this.dkN.BB().c(var14, var10, var2, System.currentTimeMillis());
               } else {
                  this.dkN.BB().a(var14, var10, var2, System.currentTimeMillis());
               }
            }
         }
      }
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onUhcBotShieldDisable(PlayerShieldDisableEvent var1) {
      if (var1.getDamager() instanceof Player var2 && this.isReady()) {
         tz var6 = this.ap(var2);
         if (var6 != null) {
            ud var4 = var6.Hn();
            nM var5 = var6.Nn();
            if (var5 != null && var5.uu() && var5.vy() && this.dkN.BB() != null) {
               this.dkN.BB().a(var4, var2, var1.getPlayer(), System.currentTimeMillis(), var1.getCooldown());
            }
         }
      }
   }

   @EventHandler(
      priority = EventPriority.MONITOR
   )
   public void onUhcArrowShieldImpact(EntityDamageByEntityEvent var1) {
      if (var1.getDamager() instanceof AbstractArrow var2
         && var2.getPierceLevel() <= 0
         && var2.getShooter() instanceof Player var3
         && var1.getEntity() instanceof Player var4
         && this.isReady()
         && uk.Oa().at(var4) == null) {
         tz var16 = this.ap(var3);
         if (var16 != null) {
            ud var6 = var16.Hn();
            nM var7 = var16.Nn();
            if (var7 != null && var7.uu() && var7.vy() && this.dkN.BF().Dc().j0(var4)) {
               Location var8 = this.a(var1, var4);
               if (var8 != null && this.dkN.BF().Dc().b(var4, var8)) {
                  long var9 = System.currentTimeMillis();
                  long var11 = this.dkO.getOrDefault(var4.getUniqueId(), 0L);
                  if (var9 - var11 >= 45L) {
                     this.dkO.put(var4.getUniqueId(), var9);
                     float var13 = 0.88F + ThreadLocalRandom.current().nextFloat() * 0.24F;
                     var4.getWorld().playSound(var4.getLocation(), Sound.ITEM_SHIELD_BLOCK, SoundCategory.PLAYERS, 1.0F, var13);
                  }
               }
            }
         }
      }
   }

   private void a(EntityDamageByEntityEvent var1, tz var2) {
      ud var3 = var2.Hn();
      nM var4 = var2.Nn();
      Player var5 = var2.player();
      long var6 = System.currentTimeMillis();
      Location var8 = this.a(var1, var5);
      boolean var9 = var8 != null && this.dkN.BF().Dc().b(var5, var8);
      ItemStack var10 = var5.getInventory().getItemInOffHand();
      ItemStack var11 = var5.getInventory().getItemInMainHand();
      boolean var12 = var10 != null && var10.getType() == Material.SHIELD || var11 != null && var11.getType() == Material.SHIELD;
      boolean var13 = this.R(var5);
      boolean var14 = var13 && this.n(var5, var4, var6);
      boolean var15 = var4.ua() && var12 && !var4.am(var6) && var4.cdG && var14;
      if (!var15 && !var13) {
         var4.cdG = false;
         var4.cdH = false;
      }
      boolean var16 = switch (var1.getCause()) {
         case ENTITY_ATTACK, ENTITY_SWEEP_ATTACK -> true;
         case PROJECTILE -> {
            if (var1.getDamager() instanceof AbstractArrow var17 && var17.getPierceLevel() > 0) {
               yield false;
            }

            yield true;
         }
         default -> false;
      };
      boolean var26 = var15 && var16 && var9;
      String var27 = var1.getDamager().getType().name().toLowerCase();
      boolean var19 = var27.contains("wind")
         || var27.contains("breeze")
         || var1.getCause() == DamageCause.ENTITY_EXPLOSION
         || var1.getCause() == DamageCause.PROJECTILE;
      Player var20 = var1.getDamager() instanceof Player var21 ? var21 : null;
      if (var20 != null) {
         var4.cdE = var6;
         if (!var26) {
            var4.aw(var6);
         }

         if (!var26 && this.b(var1) && var4.uu() && var4.vy() && this.dkN.BB() != null) {
            this.dkN.BB().n(var3, var5, var20, var4, var6);
         }

         if (nM.an(var20)) {
            this.dkN.ar(var20);
         }

         boolean var28 = var4.tI() ? nM.ao(var20) && this.dkN.BE().g(uk.Oa().at(var20)) : nM.an(var20);
         if (var4.tH() && this.b(var1) && var28 && !var4.aj(var20)) {
            this.dkN.BE().a(var3, var20.getUniqueId(), PracticeBotTargetChangeCause.DAMAGED_BY_TARGET);
         }

         if (var4.ua() && !var4.am(var6)) {
            var4.cdK = true;
            var4.cdJ = var6 + 500L;
         }
      }

      boolean var29 = false;
      if (var20 != null) {
         ItemStack var30 = var20.getInventory().getItemInMainHand();
         if (var30 != null && var30.getType().name().endsWith("_AXE")) {
            var29 = true;
         }
      }

      if (var26) {
         double var31 = var1.getDamage();
         var1.setCancelled(true);
         var1.setDamage(0.0);
         if (this.a(var5, var4, var10, var11, var31)) {
            this.a(var3, var5, var4, var20, var8, var6, false);
         } else if (var29) {
            long var24 = var4.uh();
            this.dkN.BF().Dc().a(var5, var4, var6, var24);
            var5.getWorld().playSound(var5.getLocation(), Sound.ITEM_SHIELD_BREAK, SoundCategory.PLAYERS, 1.0F, 1.0F);
            this.a(var3, var5, var4, var20, var8, var6, false);
         } else {
            var5.getWorld().playSound(var5.getLocation(), Sound.ITEM_SHIELD_BLOCK, SoundCategory.PLAYERS, 1.0F, 1.0F);
            this.a(var3, var5, var4, var20, var8, var6, true);
         }
      } else {
         this.a(var3, var5, var4, var20);
         if (!var4.uu() || var19) {
            var4.cee = true;
            var4.cef = var6;
            var4.ao(150L);
         }

         if (!var4.uc() && var19) {
            var3.NX().cancelNavigation();
         }

         if (var4.uc()) {
            var4.cee = false;
            var4.cew = false;
            var4.cev = 0L;
            var4.cdD = var6;
            var3.NX().cancelNavigation();
         } else {
            var4.cdD = var6;
            if (!this.R(var5)) {
               var4.cdG = false;
               var4.cdH = false;
            }
         }
      }
   }

   private void ba(ud var1) {
      if (var1 != null) {
         ub var2 = var1.ah(ub.class);
         if (var2 != null && var2.getFollowing() != null) {
            var2.follow(null);
         }

         var1.NX().cancelNavigation();
      }
   }

   private void a(ud var1, Player var2, nM var3, Player var4, Location var5, long var6, boolean var8) {
      var3.wT();
      var3.z0(false);
      var3.wU();
      var3.cdL = Math.min(var3.cdL, var6);
      if (var8) {
         var3.m(var6, 350L);
         var3.cdG = true;
         var3.cdH = true;
         var3.cdK = true;
         var3.cdJ = Math.max(var3.cdJ, var3.cdM);
      } else {
         var3.cdM = var6;
      }

      this.ba(var1);
      var2.setGravity(true);
      var2.setSprinting(false);
      this.dkN.BF().Dc().a(var2, var3, var5, var6);
      if (var8 && var4 != null && var3.uu() && var3.vy() && this.dkN.BB() != null) {
         this.dkN.BB().o(var1, var2, var4, var3, var6);
      }

      Location var9 = var5 == null ? null : var5.clone();
      this.dkN.BD().c(var2, () -> {
         if (var2.isValid()) {
            this.dkN.BF().Dc().a(var2, var3, var9, System.currentTimeMillis());
         }
      });
   }

   private Location a(EntityDamageByEntityEvent var1, Player var2) {
      Entity var3 = var1.getDamager();
      if (var3 instanceof Projectile var4) {
         Vector var5 = var4.getVelocity().clone();
         if (var5.lengthSquared() > 1.0E-6) {
            return var2.getEyeLocation().clone().subtract(var5.normalize().multiply(1.25));
         }
      }

      if (var3 instanceof LivingEntity var9) {
         return var9.getEyeLocation();
      } else {
         try {
            Location var7 = var1.getDamageSource().getDamageLocation();
            if (var7 != null
               && var7.getWorld() != null
               && var7.getWorld().equals(var2.getWorld())
               && var7.toVector().setY(0.0).distanceSquared(var2.getEyeLocation().toVector().setY(0.0)) > 1.0E-6) {
               return var7;
            }
         } catch (Throwable var6) {
         }

         Location var8 = var3.getLocation();
         return var8.getWorld() != null && var8.getWorld().equals(var2.getWorld()) ? var8 : null;
      }
   }

   private boolean a(Player var1, nM var2, ItemStack var3, ItemStack var4, double var5) {
      if (!(var5 < 3.0) && (var2.tU() || !var2.uj() && (!var2.vy() || !var2.vS()))) {
         EquipmentSlot var7;
         ItemStack var8;
         if (var3 != null && var3.getType() == Material.SHIELD) {
            var7 = EquipmentSlot.OFF_HAND;
            var8 = var3;
         } else {
            if (var4 == null || var4.getType() != Material.SHIELD) {
               return false;
            }

            var7 = EquipmentSlot.HAND;
            var8 = var4;
         }

         int var9 = this.a(var8, 1 + (int)Math.floor(var5));
         if (var9 <= 0) {
            return false;
         } else if (var8.getItemMeta() instanceof Damageable var10) {
            if (var10.isUnbreakable()) {
               var10.setUnbreakable(false);
            }

            short var13 = 336;
            if (var13 <= 0) {
               return false;
            } else {
               int var12 = var10.getDamage() + var9;
               if (var12 >= var13) {
                  this.a(var1, var2, var7);
                  return true;
               } else {
                  var10.setDamage(var12);
                  var8.setItemMeta(var10);
                  if (var7 == EquipmentSlot.OFF_HAND) {
                     var1.getInventory().setItemInOffHand(var8);
                  } else {
                     var1.getInventory().setItemInMainHand(var8);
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

   private int a(ItemStack var1, int var2) {
      int var3 = this.ae(var1);
      if (var3 <= 0) {
         return var2;
      } else {
         int var4 = 0;
         ThreadLocalRandom var5 = ThreadLocalRandom.current();

         for (int var6 = 0; var6 < var2; var6++) {
            if (var5.nextInt(var3 + 1) == 0) {
               var4++;
            }
         }

         return var4;
      }
   }

   private int ae(ItemStack var1) {
      try {
         Enchantment var2 = Registry.ENCHANTMENT.get(NamespacedKey.minecraft("unbreaking"));
         return var2 != null ? var1.getEnchantmentLevel(var2) : 0;
      } catch (Exception var3) {
         return 0;
      }
   }

   private void a(Player var1, nM var2, EquipmentSlot var3) {
      this.dkN.BF().Dc().i1(var1);
      if (var3 == EquipmentSlot.OFF_HAND) {
         var1.getInventory().setItemInOffHand(null);
      } else {
         var1.getInventory().setItemInMainHand(null);
      }

      var2.bf(false);
      var2.bg(false);
      var2.a(System.currentTimeMillis(), var3 == EquipmentSlot.HAND);
      var2.cdG = false;
      var2.cdH = false;
      var2.cdK = false;
      var2.cdJ = 0L;
      var2.cdz = 0L;
      var1.getWorld().playSound(var1.getLocation(), Sound.ITEM_SHIELD_BREAK, SoundCategory.PLAYERS, 1.0F, 1.0F);
      Player var4 = var2.tF();
      if (var4 != null) {
         var4.sendMessage(nY.cK("shield-broken"));
      }
   }

   private void a(ud var1, Player var2, nM var3, Player var4) {
      if (var3.wP()) {
         this.b(var1);
         this.dkN.Bv().r(var2, var4);
      } else if (var3.us()) {
         var1.NX().cancelNavigation();
         var1.NZ();
         if (var4 != null && this.dkN.Bx() != null) {
            this.dkN.Bx().a(var2, var3, var4);
         }
      } else if (var3.uu()) {
         var1.NX().cancelNavigation();
      } else {
         if (var3.tO()) {
            Player var5 = var3.tK();
            if (!nM.al(var5)) {
               var5 = var4;
            }

            this.dkN.BF().Db().a(var1, var2, var5);
         }
      }
   }

   private boolean b(EntityDamageByEntityEvent var1) {
      return switch (var1.getCause()) {
         case ENTITY_ATTACK, ENTITY_SWEEP_ATTACK -> var1.getDamager() instanceof Player;
         default -> false;
      };
   }

   private boolean l(Player var1, Location var2) {
      return this.R(var1) && this.m(var1, var2);
   }

   private boolean aO(Player var1) {
      if (var1 != null && var1.getCooldown(Material.SHIELD) <= 0) {
         try {
            return var1.isBlocking() && this.R(var1);
         } catch (RuntimeException var3) {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean a(EntityDamageEvent var1, Player var2, nM var3, long var4) {
      DamageCause var6 = var1.getCause();
      if (var6 != DamageCause.BLOCK_EXPLOSION && var6 != DamageCause.ENTITY_EXPLOSION) {
         return false;
      } else if (var3.ua() && !var3.am(var4)) {
         Location var7 = this.dkN.Bv().p0(var2);
         if (var7 != null && this.l(var2, var7) && this.n(var2, var3, var4)) {
            ItemStack var8 = var2.getInventory().getItemInOffHand();
            ItemStack var9 = var2.getInventory().getItemInMainHand();
            boolean var10 = this.a(var2, var3, var8, var9, var1.getDamage());
            var1.setCancelled(true);
            var1.setDamage(0.0);
            if (!var10) {
               var2.getWorld().playSound(var2.getLocation(), Sound.ITEM_SHIELD_BLOCK, SoundCategory.PLAYERS, 1.0F, 1.0F);
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean c(Player var1, double var2) {
      if (var2 < 3.0) {
         return false;
      } else {
         ItemStack var4 = var1.getInventory().getItemInOffHand();
         ItemStack var5 = var1.getInventory().getItemInMainHand();
         EquipmentSlot var6;
         ItemStack var7;
         if (var4 != null && var4.getType() == Material.SHIELD) {
            var6 = EquipmentSlot.OFF_HAND;
            var7 = var4;
         } else {
            if (var5 == null || var5.getType() != Material.SHIELD) {
               return false;
            }

            var6 = EquipmentSlot.HAND;
            var7 = var5;
         }

         if (var7.getItemMeta() instanceof Damageable var8 && !var8.isUnbreakable()) {
            int var11 = this.a(var7, 1 + (int)Math.floor(var2));
            if (var11 <= 0) {
               return false;
            } else {
               int var10 = var8.getDamage() + var11;
               if (var10 >= 336) {
                  this.a(var1, var6);
                  return true;
               } else {
                  var8.setDamage(var10);
                  var7.setItemMeta(var8);
                  if (var6 == EquipmentSlot.OFF_HAND) {
                     var1.getInventory().setItemInOffHand(var7);
                  } else {
                     var1.getInventory().setItemInMainHand(var7);
                  }

                  return false;
               }
            }
         } else {
            return false;
         }
      }
   }

   private void a(Player var1, EquipmentSlot var2) {
      if (var2 == EquipmentSlot.OFF_HAND) {
         var1.getInventory().setItemInOffHand(null);
      } else {
         var1.getInventory().setItemInMainHand(null);
      }

      try {
         var1.setCooldown(Material.SHIELD, 100);
         var1.clearActiveItem();
      } catch (Exception var4) {
      }

      var1.getWorld().playSound(var1.getLocation(), Sound.ITEM_SHIELD_BREAK, SoundCategory.PLAYERS, 1.0F, 1.0F);
   }

   private boolean R(Player var1) {
      try {
         if (var1.getCooldown(Material.SHIELD) > 0) {
            return false;
         }
      } catch (Exception var5) {
      }

      boolean var2;
      try {
         var2 = var1.isHandRaised();
      } catch (Exception var4) {
         return false;
      }

      if (!var2) {
         return false;
      } else {
         try {
            ItemStack var3 = var1.getActiveItem();
            return var3 != null && var3.getType() == Material.SHIELD;
         } catch (Exception var6) {
            return false;
         }
      }
   }

   private boolean n(Player var1, nM var2, long var3) {
      if (var2 != null && var2.cdG && var2.cdI > 0L) {
         long var5 = Math.max(250L, this.dkN.Bs().yG());
         return var3 - var2.cdI >= var5 && this.dkN.BF().Dc().j0(var1);
      } else {
         return false;
      }
   }

   private boolean ac(nM var1) {
      return var1 != null && var1.tO() && !var1.wP() && !var1.us() && !var1.ut() && !var1.uu();
   }

   private boolean m(Player var1, Location var2) {
      if (var2 != null && var2.getWorld() != null && var2.getWorld().equals(var1.getWorld())) {
         Vector var3 = var1.getLocation().getDirection();
         var3.setY(0.0);
         if (var3.lengthSquared() < 0.001) {
            return false;
         } else {
            Vector var4 = var2.toVector().subtract(var1.getLocation().toVector());
            var4.setY(0.0);
            if (var4.lengthSquared() < 0.001) {
               return false;
            } else {
               var3.normalize();
               var4.normalize();
               double var5 = Math.max(-1.0, Math.min(1.0, var3.dot(var4)));
               double var7 = Math.toDegrees(Math.acos(var5));
               double var9 = Math.min(180.0, this.dkN.Bs().yF());
               return var7 <= var9 / 2.0;
            }
         }
      } else {
         return false;
      }
   }

   private void b(ud var1) {
      if (var1 != null) {
         ub var2 = var1.ah(ub.class);
         if (var2 != null && var2.getFollowing() != null) {
            var2.follow(null);
         }

         var1.NZ();
      }
   }

   private boolean isReady() {
      return this.dkN.Br() && this.dkN.Bf();
   }

   private tz ap(Entity var1) {
      if (var1 instanceof Player var2) {
         ud var3 = uk.Oa().at(var1);
         if (var3 == null) {
            return null;
         } else {
            nM var4 = var3.ah(nM.class);
            return var4 == null ? null : new tz(var3, var4, var2);
         }
      } else {
         return null;
      }
   }
}
