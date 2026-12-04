package com.sheldera.nexusnpc.nms.v26_2_R1.util;

import com.google.common.collect.ForwardingSet;
import com.sheldera.nexusnpc.api.event.NPCLinkToPlayerEvent;
import com.sheldera.nexusnpc.api.event.NPCUnlinkFromPlayerEvent;
import com.sheldera.practicebot.x.hz;
import java.util.Set;
import net.minecraft.server.network.ServerPlayerConnection;
import org.bukkit.Bukkit;

class NexusEntityTracker$1 extends ForwardingSet<ServerPlayerConnection> {
   NexusEntityTracker$1(NexusEntityTracker var1) {
      this.cal = var1;
   }

   public boolean add(ServerPlayerConnection var1) {
      boolean var2 = super.add(var1);
      if (var2 && NPCLinkToPlayerEvent.getHandlerList().getRegisteredListeners().length > 0) {
         Bukkit.getPluginManager()
            .callEvent(new NPCLinkToPlayerEvent(((hz)this.cal.cac).getNPC(), var1.getPlayer().getBukkitEntity(), !Bukkit.isPrimaryThread()));
      }

      return var2;
   }

   protected Set<ServerPlayerConnection> delegate() {
      return this.cal.cab;
   }

   public boolean remove(Object var1) {
      boolean var2 = super.remove(var1);
      if (var2 && NPCUnlinkFromPlayerEvent.getHandlerList().getRegisteredListeners().length > 0) {
         Bukkit.getPluginManager()
            .callEvent(new NPCUnlinkFromPlayerEvent(((hz)this.cal.cac).getNPC(), ((ServerPlayerConnection)var1).getPlayer().getBukkitEntity()));
      }

      return var2;
   }
}
