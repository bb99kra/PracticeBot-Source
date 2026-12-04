/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Statistic
 *  org.bukkit.entity.AreaEffectCloud
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.EvokerFangs
 *  org.bukkit.entity.Mob
 *  org.bukkit.entity.Player
 *  org.bukkit.entity.Projectile
 *  org.bukkit.entity.TNTPrimed
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.Listener
 *  org.bukkit.event.entity.EntityDamageByEntityEvent
 *  org.bukkit.event.entity.EntityTargetLivingEntityEvent
 *  org.bukkit.event.entity.PlayerDeathEvent
 *  org.bukkit.event.player.PlayerChangedWorldEvent
 *  org.bukkit.event.player.PlayerInteractEntityEvent
 *  org.bukkit.event.player.PlayerJoinEvent
 *  org.bukkit.event.player.PlayerQuitEvent
 *  org.bukkit.event.world.WorldUnloadEvent
 *  org.bukkit.inventory.EquipmentSlot
 *  org.bukkit.projectiles.ProjectileSource
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.nN;
import com.sheldera.practicebot.x.nY;
import com.sheldera.practicebot.x.oi;
import com.sheldera.practicebot.x.ud;
import com.sheldera.practicebot.x.uj;
import com.sheldera.practicebot.x.uk;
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
import org.bukkit.projectiles.ProjectileSource;

public class tI
implements Listener {
    private final PracticeBotPlugin dlq;

    public tI(PracticeBotPlugin practiceBotPlugin) {
        this.dlq = practiceBotPlugin;
    }

    @EventHandler(priority=EventPriority.LOWEST, ignoreCancelled=true)
    public void onMobTargetsPracticeBot(EntityTargetLivingEntityEvent entityTargetLivingEntityEvent) {
        if (!(entityTargetLivingEntityEvent.getEntity() instanceof Mob) || !this.aq((Entity)entityTargetLivingEntityEvent.getTarget())) {
            return;
        }
        entityTargetLivingEntityEvent.setCancelled(true);
    }

    @EventHandler(priority=EventPriority.LOWEST, ignoreCancelled=true)
    public void onMobDamagesPracticeBot(EntityDamageByEntityEvent entityDamageByEntityEvent) {
        if (!this.aq(entityDamageByEntityEvent.getEntity())) {
            return;
        }
        if (this.ar(entityDamageByEntityEvent.getDamager()) == null) {
            return;
        }
        entityDamageByEntityEvent.setCancelled(true);
        entityDamageByEntityEvent.setDamage(0.0);
    }

    private boolean aq(Entity entity) {
        if (entity == null || !this.dlq.Br() || !uk.Oa().f(entity)) {
            return false;
        }
        ud ud2 = uk.Oa().at(entity);
        return ud2 != null && this.dlq.BE().g(ud2);
    }

    private Mob ar(Entity entity) {
        Projectile projectile;
        ProjectileSource projectileSource;
        if (entity instanceof Mob) {
            Mob mob = (Mob)entity;
            return mob;
        }
        if (entity instanceof Projectile && (projectileSource = (projectile = (Projectile)entity).getShooter()) instanceof Mob) {
            Mob mob = (Mob)projectileSource;
            return mob;
        }
        if (entity instanceof AreaEffectCloud && (projectileSource = (projectile = (AreaEffectCloud)entity).getSource()) instanceof Mob) {
            Mob mob = (Mob)projectileSource;
            return mob;
        }
        if (entity instanceof TNTPrimed && (projectileSource = (projectile = (TNTPrimed)entity).getSource()) instanceof Mob) {
            Mob mob = (Mob)projectileSource;
            return mob;
        }
        if (entity instanceof EvokerFangs && (projectileSource = (projectile = (EvokerFangs)entity).getOwner()) instanceof Mob) {
            Mob mob = (Mob)projectileSource;
            return mob;
        }
        return null;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent playerJoinEvent) {
        if (!this.dlq.Br()) {
            return;
        }
        this.dlq.BE().aw(playerJoinEvent.getPlayer());
        this.dlq.BD().c(() -> this.dlq.BE().Ct(), 1L);
        this.dlq.BD().c(() -> this.dlq.BE().Ct(), 20L);
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent playerQuitEvent) {
        if (!this.dlq.Br()) {
            return;
        }
        Player player = playerQuitEvent.getPlayer();
        ud ud2 = this.dlq.BE().au(player);
        if (ud2 != null) {
            this.dlq.BE().a(ud2, oi.OWNER_QUIT);
        }
        this.dlq.BE().a(player.getUniqueId(), oi.TARGET_QUIT);
        this.dlq.Bv().am(player.getUniqueId());
        this.dlq.BQ().remove(player.getUniqueId());
        this.dlq.BS().remove(player.getUniqueId());
    }

    @EventHandler(priority=EventPriority.MONITOR)
    public void onPlayerChangedWorld(PlayerChangedWorldEvent playerChangedWorldEvent) {
        if (!this.dlq.Bf() || !this.dlq.Br()) {
            return;
        }
        this.dlq.BE().x(playerChangedWorldEvent.getPlayer().getUniqueId());
    }

    @EventHandler(priority=EventPriority.LOWEST)
    public void onPlayerInteractEntity(PlayerInteractEntityEvent playerInteractEntityEvent) {
        boolean bl2;
        if (!this.dlq.Bf()) {
            return;
        }
        if (!this.dlq.Br()) {
            return;
        }
        if (playerInteractEntityEvent.getHand() != EquipmentSlot.HAND) {
            return;
        }
        if (!uk.Oa().f(playerInteractEntityEvent.getRightClicked())) {
            return;
        }
        ud ud2 = uk.Oa().at(playerInteractEntityEvent.getRightClicked());
        if (ud2 == null || !ud2.o(nM.class)) {
            return;
        }
        Player player = playerInteractEntityEvent.getPlayer();
        if (!player.isSneaking()) {
            return;
        }
        nM nM2 = ud2.ah(nM.class);
        if (nM2 == null) {
            return;
        }
        if (nM2.tL()) {
            playerInteractEntityEvent.setCancelled(true);
            this.dlq.BD().c((Entity)player, () -> {
                try {
                    player.clearActiveItem();
                }
                catch (Exception exception) {
                    // empty catch block
                }
            });
            this.dlq.BL().a(player, ud2);
            return;
        }
        if (this.dlq.BE().l(ud2)) {
            playerInteractEntityEvent.setCancelled(true);
            this.dlq.BD().c((Entity)player, () -> {
                try {
                    player.clearActiveItem();
                }
                catch (Exception exception) {
                    // empty catch block
                }
            });
            return;
        }
        playerInteractEntityEvent.setCancelled(true);
        this.dlq.BD().c((Entity)player, () -> {
            try {
                player.clearActiveItem();
            }
            catch (Exception exception) {
                // empty catch block
            }
        });
        if (!nM2.vX()) {
            player.sendMessage(nY.cK("bot-gui-disabled"));
            return;
        }
        boolean bl3 = nM2.ai(player);
        boolean bl4 = bl2 = player.hasPermission(this.dlq.Bs().yJ()) || player.isOp();
        if (!bl3 && !bl2) {
            player.sendMessage(nY.cK("not-your-bot"));
            return;
        }
        if (nM2.tp() == nN.CPVP) {
            this.dlq.BD().c((Entity)player, () -> this.dlq.Bw().a(player, ud2, nM2));
        } else if (nM2.tp() == nN.MACE) {
            this.dlq.BD().c((Entity)player, () -> this.dlq.By().a(player, ud2, nM2));
        } else if (nM2.tp() == nN.CART && this.dlq.BA() != null) {
            this.dlq.BD().c((Entity)player, () -> this.dlq.BA().a(player, ud2, nM2));
        } else if (nM2.tp() == nN.UHC && this.dlq.BC() != null) {
            this.dlq.BD().c((Entity)player, () -> this.dlq.BC().a(player, ud2, nM2));
        } else {
            this.dlq.BD().c((Entity)player, () -> this.dlq.BH().b(player, ud2, nM2));
        }
    }

    @EventHandler(priority=EventPriority.HIGHEST)
    public void onPlayerDeath(PlayerDeathEvent playerDeathEvent) {
        if (!this.dlq.Bf()) {
            return;
        }
        if (!this.dlq.Br()) {
            return;
        }
        Player player = playerDeathEvent.getEntity();
        if (uk.Oa().f((Entity)player)) {
            playerDeathEvent.setDeathMessage(null);
            playerDeathEvent.setDroppedExp(0);
            playerDeathEvent.getDrops().clear();
            playerDeathEvent.setKeepInventory(true);
            playerDeathEvent.setKeepLevel(true);
            Player player2 = player.getKiller();
            if (player2 != null && !uk.Oa().f((Entity)player2)) {
                this.aS(player2);
            }
            ud ud2 = uk.Oa().at((Entity)player);
            uj.a(this.dlq, ud2, player.getLocation().clone(), player2 == null ? null : player2.getUniqueId());
            return;
        }
        Player player3 = player.getKiller();
        if (player3 != null && uk.Oa().f((Entity)player3)) {
            ud ud3 = uk.Oa().at((Entity)player3);
            if (ud3 == null || !this.dlq.BE().e(ud3)) {
                return;
            }
            playerDeathEvent.setDeathMessage(null);
            nM nM2 = ud3.ah(nM.class);
            this.dlq.BN().i(ud3, player.getUniqueId());
            if (nM2 != null && this.dlq.BM() != null) {
                this.dlq.BM().r(ud3, player, nM2);
            }
            if (this.dlq.BE().l(ud3) && nM2 != null && nM2.aj(player)) {
                this.dlq.BE().b(ud3, player);
            }
            if (this.dlq.Bs().xJ() && ud3.o(nM.class) && nM2 != null && nM2.ai(player)) {
                this.dlq.BE().a(ud3, oi.OWNER_DEATH);
                player.sendMessage(nY.cK("bot-despawned-owner-death"));
            }
            this.aT(player);
        }
    }

    @EventHandler(priority=EventPriority.MONITOR)
    public void onWorldUnload(WorldUnloadEvent worldUnloadEvent) {
        if (!this.dlq.Bf()) {
            return;
        }
        if (!this.dlq.Br()) {
            return;
        }
        this.dlq.BE().a(worldUnloadEvent.getWorld(), oi.WORLD_UNLOAD);
    }

    private void aS(Player player) {
        this.dlq.BD().b((Entity)player, () -> {
            this.a(player, Statistic.PLAYER_KILLS);
            this.a(player, Statistic.KILL_ENTITY, EntityType.PLAYER);
        }, 1L);
    }

    private void aT(Player player) {
        this.dlq.BD().b((Entity)player, () -> {
            this.a(player, Statistic.DEATHS);
            this.a(player, Statistic.ENTITY_KILLED_BY, EntityType.PLAYER);
        }, 1L);
    }

    private void a(Player player, Statistic statistic) {
        try {
            int n2 = player.getStatistic(statistic);
            if (n2 > 0) {
                player.setStatistic(statistic, n2 - 1);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private void a(Player player, Statistic statistic, EntityType entityType) {
        try {
            int n2 = player.getStatistic(statistic, entityType);
            if (n2 > 0) {
                player.setStatistic(statistic, entityType, n2 - 1);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }
}

