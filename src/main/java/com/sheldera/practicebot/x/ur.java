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
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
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

final class ur implements Listener {
   private final us doK;

   ur(us var1) {
      this.doK = var1;
   }

   @EventHandler(
      priority = EventPriority.LOWEST,
      ignoreCancelled = true
   )
   public void onDamage(EntityDamageEvent var1) {
      NPC var2 = this.doK.Od().e(var1.getEntity());
      if (var2 != null && var2.nt()) {
         var1.setCancelled(true);
      }
   }

   @EventHandler(
      priority = EventPriority.LOW,
      ignoreCancelled = true
   )
   public void onDeath(EntityDeathEvent var1) {
      NPC var2 = this.doK.Od().e(var1.getEntity());
      if (var2 != null) {
         if (!var2.mU().a(NPC$Metadata.DROPS_ITEMS, false)) {
            var1.getDrops().clear();
         }

         Bukkit.getPluginManager().callEvent(new NPCDeathEvent(var2, var1));
         var2.a(DespawnReason.DEATH);
      }
   }

   @EventHandler
   public void onNavigationBegin(NavigationBeginEvent var1) {
      this.doK.Of().bs(var1.getNPC());
   }

   @EventHandler
   public void onNavigationComplete(NavigationCompleteEvent var1) {
      this.doK.Of().bt(var1.getNPC());
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onNpcSpawn(NPCSpawnEvent var1) {
      this.doK.Of().bu(var1.getNPC());
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onNpcDespawn(NPCDespawnEvent var1) {
      this.doK.Of().br(var1.getNPC());
   }

   @EventHandler(
      ignoreCancelled = true
   )
   public void onNpcLinkToPlayer(NPCLinkToPlayerEvent var1) {
      NPC var2 = var1.getNPC();
      if (var2.nv()) {
         lc.markPoseDirty(var2.jw());
      }

      if (var2.jw() instanceof hZ var3) {
         if (hQ.aK(var3.getSkinName())) {
            hQ.c(var3).a(var3);
         }

         if (var2.jw() instanceof Player var6) {
            this.a(var1, var6);
         }
      }
   }

   private void a(NPCLinkToPlayerEvent var1, Player var2) {
      Entity var3 = var1.getNPC().jw();
      boolean var4 = var1.getNPC().mU().a(NPC$Metadata.RESET_YAW_ON_SPAWN, gw.RESET_YAW_ON_SPAWN.asBoolean());
      boolean var5 = lc.sendTabListAdd(var1.le(), var2);
      if (var5 && var1.getNPC().nx()) {
         NexusCoreAPI.in().a(var3.getLocation(), () -> {
            if (var3.isValid() && var1.le().isValid()) {
               lc.a(var1.le(), var2);
               lc.a(var3, ImmutableList.of(var1.le()), null, null, lc.getHeadYaw(var3));
               if (var4) {
                  lh.ARM_SWING.play(var2, var1.le());
               }
            }
         }, (long)gw.TABLIST_REMOVE_PACKET_DELAY.asTicks());
      } else {
         lc.a(var3, ImmutableList.of(var1.le()), null, null, lc.getHeadYaw(var3));
         if (var4) {
            NexusCoreAPI.in().a(var3, () -> lh.ARM_SWING.play(var2, var1.le()));
         }
      }
   }

   @EventHandler(
      priority = EventPriority.MONITOR
   )
   public void onJoin(PlayerJoinEvent var1) {
      this.doK.Of().a(var1.getPlayer(), gw.INITIAL_PLAYER_JOIN_SKIN_PACKET_DELAY.asTicks(), true);
      this.doK.ii().onJoin(var1);
      this.doK.pc().addPlayer(var1.getPlayer());
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onMove(PlayerMoveEvent var1) {
      this.doK.Of().x(var1.getPlayer());
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onQuit(PlayerQuitEvent var1) {
      this.doK.Of().removePlayer(var1.getPlayer().getUniqueId());
      this.doK.ii().onQuit(var1);
      this.doK.pc().removePlayer(var1.getPlayer());
   }

   @EventHandler(
      priority = EventPriority.MONITOR
   )
   public void onRespawn(PlayerRespawnEvent var1) {
      this.doK.Of().a(var1.getPlayer(), 15L, true);
      this.doK.Nf().BE().av(var1.getPlayer());
   }

   @EventHandler(
      priority = EventPriority.HIGHEST,
      ignoreCancelled = true
   )
   public void onWorldUnload(WorldUnloadEvent var1) {
      for (NPC var3 : this.doK.Od()) {
         if (var3.nv() && var3.jw().getWorld() == var1.getWorld()) {
            Location var4 = var3.nr();
            NexusCoreAPI.in().a(var4, () -> var3.a(DespawnReason.WORLD_UNLOAD));
         }
      }

      this.doK.ii().onWorldUnload(var1);
   }
}
