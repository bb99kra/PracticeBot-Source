package com.sheldera.practicebot.npc.nexus;

import com.sheldera.nexusnpc.api.event.NPCDeathEvent;
import com.sheldera.nexusnpc.api.event.NPCSpawnEvent;
import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.uj;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

final class NexusNpcEventBridge implements Listener {
   private final NexusNpcBackend backend;
   private final PracticeBotPlugin plugin;

   NexusNpcEventBridge(PracticeBotPlugin var1, NexusNpcBackend var2) {
      this.plugin = var1;
      this.backend = var2;
   }

   @EventHandler(
      priority = EventPriority.MONITOR
   )
   public void onNpcDeath(NPCDeathEvent var1) {
      Player var2 = var1.ln().getEntity().getKiller();
      uj.a(this.plugin, this.backend.wrap(var1.getNPC()), var1.ln().getEntity().getLocation().clone(), var2 == null ? null : var2.getUniqueId());
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onNpcSpawn(NPCSpawnEvent var1) {
      this.plugin.BE().o(this.backend.wrap(var1.getNPC()));
   }
}
