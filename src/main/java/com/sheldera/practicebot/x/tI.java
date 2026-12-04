package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import org.bukkit.Statistic;
import org.bukkit.entity.AreaEffectCloud;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.EvokerFangs;
import org.bukkit.entity.Mob;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityTargetLivingEntityEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.world.WorldUnloadEvent;
import org.bukkit.inventory.EquipmentSlot;

public class tI implements Listener {
   private final PracticeBotPlugin dlq;

   public tI(PracticeBotPlugin var1) {
      this.dlq = var1;
   }

   @EventHandler(
      priority = EventPriority.LOWEST,
      ignoreCancelled = true
   )
   public void onMobTargetsPracticeBot(EntityTargetLivingEntityEvent var1) {
      if (var1.getEntity() instanceof Mob && this.aq(var1.getTarget())) {
         var1.setCancelled(true);
      }
   }

   @EventHandler(
      priority = EventPriority.LOWEST,
      ignoreCancelled = true
   )
   public void onMobDamagesPracticeBot(EntityDamageByEntityEvent var1) {
      if (this.aq(var1.getEntity())) {
         if (this.ar(var1.getDamager()) != null) {
            var1.setCancelled(true);
            var1.setDamage(0.0);
         }
      }
   }

   private boolean aq(Entity var1) {
      if (var1 != null && this.dlq.Br() && uk.Oa().f(var1)) {
         ud var2 = uk.Oa().at(var1);
         return var2 != null && this.dlq.BE().g(var2);
      } else {
         return false;
      }
   }

   private Mob ar(Entity var1) {
      if (var1 instanceof Mob var8) {
         return var8;
      } else if (var1 instanceof Projectile var2 && var2.getShooter() instanceof Mob var11) {
         return var11;
      } else if (var1 instanceof AreaEffectCloud var5 && var5.getSource() instanceof Mob var10) {
         return var10;
      } else if (var1 instanceof TNTPrimed var6 && var6.getSource() instanceof Mob var9) {
         return var9;
      } else {
         return var1 instanceof EvokerFangs var7 && var7.getOwner() instanceof Mob var3 ? var3 : null;
      }
   }

   @EventHandler
   public void onJoin(PlayerJoinEvent var1) {
      if (this.dlq.Br()) {
         this.dlq.BE().aw(var1.getPlayer());
         this.dlq.BD().c(() -> this.dlq.BE().Ct(), 1L);
         this.dlq.BD().c(() -> this.dlq.BE().Ct(), 20L);
      }
   }

   @EventHandler
   public void onQuit(PlayerQuitEvent var1) {
      if (this.dlq.Br()) {
         Player var2 = var1.getPlayer();
         ud var3 = this.dlq.BE().au(var2);
         if (var3 != null) {
            this.dlq.BE().a(var3, oi.OWNER_QUIT);
         }

         this.dlq.BE().a(var2.getUniqueId(), oi.TARGET_QUIT);
         this.dlq.Bv().am(var2.getUniqueId());
         this.dlq.BQ().remove(var2.getUniqueId());
         this.dlq.BS().remove(var2.getUniqueId());
      }
   }

   @EventHandler(
      priority = EventPriority.MONITOR
   )
   public void onPlayerChangedWorld(PlayerChangedWorldEvent var1) {
      if (this.dlq.Bf() && this.dlq.Br()) {
         this.dlq.BE().x(var1.getPlayer().getUniqueId());
      }
   }

   @EventHandler(
      priority = EventPriority.LOWEST
   )
   public void onPlayerInteractEntity(PlayerInteractEntityEvent var1) {
      if (this.dlq.Bf()) {
         if (this.dlq.Br()) {
            if (var1.getHand() == EquipmentSlot.HAND) {
               if (uk.Oa().f(var1.getRightClicked())) {
                  ud var2 = uk.Oa().at(var1.getRightClicked());
                  if (var2 != null && var2.o(nM.class)) {
                     Player var3 = var1.getPlayer();
                     if (var3.isSneaking()) {
                        nM var4 = var2.ah(nM.class);
                        if (var4 != null) {
                           if (var4.tL()) {
                              var1.setCancelled(true);
                              this.dlq.BD().c(var3, () -> {
                                 try {
                                    var3.clearActiveItem();
                                 } catch (Exception var2x) {
                                 }
                              });
                              this.dlq.BL().a(var3, var2);
                           } else if (this.dlq.BE().l(var2)) {
                              var1.setCancelled(true);
                              this.dlq.BD().c(var3, () -> {
                                 try {
                                    var3.clearActiveItem();
                                 } catch (Exception var2x) {
                                 }
                              });
                           } else {
                              var1.setCancelled(true);
                              this.dlq.BD().c(var3, () -> {
                                 try {
                                    var3.clearActiveItem();
                                 } catch (Exception var2x) {
                                 }
                              });
                              if (!var4.vX()) {
                                 var3.sendMessage(nY.cK("bot-gui-disabled"));
                              } else {
                                 boolean var5 = var4.ai(var3);
                                 boolean var6 = var3.hasPermission(this.dlq.Bs().yJ()) || var3.isOp();
                                 if (!var5 && !var6) {
                                    var3.sendMessage(nY.cK("not-your-bot"));
                                 } else {
                                    if (var4.tp() == nN.CPVP) {
                                       this.dlq.BD().c(var3, () -> this.dlq.Bw().a(var3, var2, var4));
                                    } else if (var4.tp() == nN.MACE) {
                                       this.dlq.BD().c(var3, () -> this.dlq.By().a(var3, var2, var4));
                                    } else if (var4.tp() == nN.CART && this.dlq.BA() != null) {
                                       this.dlq.BD().c(var3, () -> this.dlq.BA().a(var3, var2, var4));
                                    } else if (var4.tp() == nN.UHC && this.dlq.BC() != null) {
                                       this.dlq.BD().c(var3, () -> this.dlq.BC().a(var3, var2, var4));
                                    } else {
                                       this.dlq.BD().c(var3, () -> this.dlq.BH().b(var3, var2, var4));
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

   @EventHandler(
      priority = EventPriority.HIGHEST
   )
   public void onPlayerDeath(PlayerDeathEvent var1) {
      if (this.dlq.Bf()) {
         if (this.dlq.Br()) {
            Player var2 = var1.getEntity();
            if (uk.Oa().f(var2)) {
               var1.setDeathMessage(null);
               var1.setDroppedExp(0);
               var1.getDrops().clear();
               var1.setKeepInventory(true);
               var1.setKeepLevel(true);
               Player var6 = var2.getKiller();
               if (var6 != null && !uk.Oa().f(var6)) {
                  this.aS(var6);
               }

               ud var7 = uk.Oa().at(var2);
               uj.a(this.dlq, var7, var2.getLocation().clone(), var6 == null ? null : var6.getUniqueId());
            } else {
               Player var3 = var2.getKiller();
               if (var3 != null && uk.Oa().f(var3)) {
                  ud var4 = uk.Oa().at(var3);
                  if (var4 == null || !this.dlq.BE().e(var4)) {
                     return;
                  }

                  var1.setDeathMessage(null);
                  nM var5 = var4.ah(nM.class);
                  this.dlq.BN().i(var4, var2.getUniqueId());
                  if (var5 != null && this.dlq.BM() != null) {
                     this.dlq.BM().r(var4, var2, var5);
                  }

                  if (this.dlq.BE().l(var4) && var5 != null && var5.aj(var2)) {
                     this.dlq.BE().b(var4, var2);
                  }

                  if (this.dlq.Bs().xJ() && var4.o(nM.class) && var5 != null && var5.ai(var2)) {
                     this.dlq.BE().a(var4, oi.OWNER_DEATH);
                     var2.sendMessage(nY.cK("bot-despawned-owner-death"));
                  }

                  this.aT(var2);
               }
            }
         }
      }
   }

   @EventHandler(
      priority = EventPriority.MONITOR
   )
   public void onWorldUnload(WorldUnloadEvent var1) {
      if (this.dlq.Bf()) {
         if (this.dlq.Br()) {
            this.dlq.BE().a(var1.getWorld(), oi.WORLD_UNLOAD);
         }
      }
   }

   private void aS(Player var1) {
      this.dlq.BD().b(var1, () -> {
         this.a(var1, Statistic.PLAYER_KILLS);
         this.a(var1, Statistic.KILL_ENTITY, EntityType.PLAYER);
      }, 1L);
   }

   private void aT(Player var1) {
      this.dlq.BD().b(var1, () -> {
         this.a(var1, Statistic.DEATHS);
         this.a(var1, Statistic.ENTITY_KILLED_BY, EntityType.PLAYER);
      }, 1L);
   }

   private void a(Player var1, Statistic var2) {
      try {
         int var3 = var1.getStatistic(var2);
         if (var3 > 0) {
            var1.setStatistic(var2, var3 - 1);
         }
      } catch (Exception var4) {
      }
   }

   private void a(Player var1, Statistic var2, EntityType var3) {
      try {
         int var4 = var1.getStatistic(var2, var3);
         if (var4 > 0) {
            var1.setStatistic(var2, var3, var4 - 1);
         }
      } catch (Exception var5) {
      }
   }
}
