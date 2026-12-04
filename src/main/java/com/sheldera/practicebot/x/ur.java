/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.Event
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.Listener
 *  org.bukkit.event.entity.EntityDamageEvent
 *  org.bukkit.event.entity.EntityDeathEvent
 *  org.bukkit.event.player.PlayerJoinEvent
 *  org.bukkit.event.player.PlayerMoveEvent
 *  org.bukkit.event.player.PlayerQuitEvent
 *  org.bukkit.event.player.PlayerRespawnEvent
 *  org.bukkit.event.world.WorldUnloadEvent
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.ImmutableList;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.ai.event.NavigationBeginEvent;
import com.sheldera.nexusnpc.api.ai.event.NavigationCompleteEvent;
import com.sheldera.nexusnpc.api.event.DespawnReason;
import com.sheldera.nexusnpc.api.event.NPCDeathEvent;
import com.sheldera.nexusnpc.api.event.NPCDespawnEvent;
import com.sheldera.nexusnpc.api.event.NPCLinkToPlayerEvent;
import com.sheldera.nexusnpc.api.event.NPCSpawnEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.hQ;
import com.sheldera.practicebot.x.hZ;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.lh;
import com.sheldera.practicebot.x.us;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.event.world.WorldUnloadEvent;

final class ur
implements Listener {
    private final us doK;

    ur(us us2) {
        this.doK = us2;
    }

    @EventHandler(priority=EventPriority.LOWEST, ignoreCancelled=true)
    public void onDamage(EntityDamageEvent entityDamageEvent) {
        NPC nPC = this.doK.Od().e(entityDamageEvent.getEntity());
        if (nPC != null && nPC.nt()) {
            entityDamageEvent.setCancelled(true);
        }
    }

    @EventHandler(priority=EventPriority.LOW, ignoreCancelled=true)
    public void onDeath(EntityDeathEvent entityDeathEvent) {
        NPC nPC = this.doK.Od().e((Entity)entityDeathEvent.getEntity());
        if (nPC == null) {
            return;
        }
        if (!nPC.mU().a(NPC$Metadata.DROPS_ITEMS, false).booleanValue()) {
            entityDeathEvent.getDrops().clear();
        }
        Bukkit.getPluginManager().callEvent((Event)new NPCDeathEvent(nPC, entityDeathEvent));
        nPC.a(DespawnReason.DEATH);
    }

    @EventHandler
    public void onNavigationBegin(NavigationBeginEvent navigationBeginEvent) {
        this.doK.Of().bs(navigationBeginEvent.getNPC());
    }

    @EventHandler
    public void onNavigationComplete(NavigationCompleteEvent navigationCompleteEvent) {
        this.doK.Of().bt(navigationCompleteEvent.getNPC());
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onNpcSpawn(NPCSpawnEvent nPCSpawnEvent) {
        this.doK.Of().bu(nPCSpawnEvent.getNPC());
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onNpcDespawn(NPCDespawnEvent nPCDespawnEvent) {
        this.doK.Of().br(nPCDespawnEvent.getNPC());
    }

    @EventHandler(ignoreCancelled=true)
    public void onNpcLinkToPlayer(NPCLinkToPlayerEvent nPCLinkToPlayerEvent) {
        Entity entity;
        Entity entity2;
        NPC nPC = nPCLinkToPlayerEvent.getNPC();
        if (nPC.nv()) {
            lc.markPoseDirty(nPC.jw());
        }
        if (!((entity2 = nPC.jw()) instanceof hZ)) {
            return;
        }
        hZ hZ2 = (hZ)entity2;
        if (hQ.aK(hZ2.getSkinName())) {
            hQ.c(hZ2).a(hZ2);
        }
        if ((entity = nPC.jw()) instanceof Player) {
            entity2 = (Player)entity;
            this.a(nPCLinkToPlayerEvent, (Player)entity2);
        }
    }

    private void a(NPCLinkToPlayerEvent nPCLinkToPlayerEvent, Player player) {
        Entity entity = nPCLinkToPlayerEvent.getNPC().jw();
        boolean bl2 = nPCLinkToPlayerEvent.getNPC().mU().a(NPC$Metadata.RESET_YAW_ON_SPAWN, gw.RESET_YAW_ON_SPAWN.asBoolean());
        boolean bl3 = lc.sendTabListAdd(nPCLinkToPlayerEvent.le(), player);
        if (!bl3 || !nPCLinkToPlayerEvent.getNPC().nx()) {
            lc.a(entity, (Iterable<Player>)ImmutableList.of((Object)nPCLinkToPlayerEvent.le()), null, null, Float.valueOf(lc.getHeadYaw(entity)));
            if (bl2) {
                NexusCoreAPI.in().a(entity, () -> lh.ARM_SWING.play(player, nPCLinkToPlayerEvent.le()));
            }
            return;
        }
        NexusCoreAPI.in().a(entity.getLocation(), () -> {
            if (!entity.isValid() || !nPCLinkToPlayerEvent.le().isValid()) {
                return;
            }
            lc.a(nPCLinkToPlayerEvent.le(), player);
            lc.a(entity, (Iterable<Player>)ImmutableList.of((Object)nPCLinkToPlayerEvent.le()), null, null, Float.valueOf(lc.getHeadYaw(entity)));
            if (bl2) {
                lh.ARM_SWING.play(player, nPCLinkToPlayerEvent.le());
            }
        }, (long)gw.TABLIST_REMOVE_PACKET_DELAY.asTicks());
    }

    @EventHandler(priority=EventPriority.MONITOR)
    public void onJoin(PlayerJoinEvent playerJoinEvent) {
        this.doK.Of().a(playerJoinEvent.getPlayer(), gw.INITIAL_PLAYER_JOIN_SKIN_PACKET_DELAY.asTicks(), true);
        this.doK.ii().onJoin(playerJoinEvent);
        this.doK.pc().addPlayer(playerJoinEvent.getPlayer());
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onMove(PlayerMoveEvent playerMoveEvent) {
        this.doK.Of().x(playerMoveEvent.getPlayer());
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onQuit(PlayerQuitEvent playerQuitEvent) {
        this.doK.Of().removePlayer(playerQuitEvent.getPlayer().getUniqueId());
        this.doK.ii().onQuit(playerQuitEvent);
        this.doK.pc().removePlayer(playerQuitEvent.getPlayer());
    }

    @EventHandler(priority=EventPriority.MONITOR)
    public void onRespawn(PlayerRespawnEvent playerRespawnEvent) {
        this.doK.Of().a(playerRespawnEvent.getPlayer(), 15L, true);
        this.doK.Nf().BE().av(playerRespawnEvent.getPlayer());
    }

    @EventHandler(priority=EventPriority.HIGHEST, ignoreCancelled=true)
    public void onWorldUnload(WorldUnloadEvent worldUnloadEvent) {
        for (NPC nPC : this.doK.Od()) {
            if (!nPC.nv() || nPC.jw().getWorld() != worldUnloadEvent.getWorld()) continue;
            Location location = nPC.nr();
            NexusCoreAPI.in().a(location, () -> nPC.a(DespawnReason.WORLD_UNLOAD));
        }
        this.doK.ii().onWorldUnload(worldUnloadEvent);
    }
}

