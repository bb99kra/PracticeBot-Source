package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.NPCSpawnEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.npc.NPC$NPCUpdate;
import com.sheldera.nexusnpc.api.trait.trait.Equipment;
import com.sheldera.nexusnpc.api.trait.trait.PlayerFilter;
import com.sheldera.nexusnpc.core.trait.SkinTrait;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

final class fx implements Listener {
   private volatile boolean enabled = true;

   void fQ() {
      this.enabled = false;
   }

   int j(NPC var1) {
      return var1.mU().a(NPC$Metadata.RESPAWN_DELAY, -1);
   }

   @EventHandler(
      ignoreCancelled = true,
      priority = EventPriority.MONITOR
   )
   public void onSpawn(NPCSpawnEvent var1) {
      if (!lt.e1(var1.getNPC())) {
         this.b(var1.getNPC(), 1L);
         this.b(var1.getNPC(), 10L);
      }
   }

   void k(NPC var1) {
      this.b(var1, 1L);
   }

   void a(NPC var1, int var2) {
      if (var2 < 0) {
         var1.mU().c(NPC$Metadata.RESPAWN_DELAY);
      } else {
         var1.mU().c(NPC$Metadata.RESPAWN_DELAY, var2);
      }
   }

   private void b(NPC var1, long var2) {
      if (this.enabled && var1 != null && !lt.e1(var1) && var1.nv()) {
         Entity var4 = var1.jw();
         if (var4 != null) {
            NexusCoreAPI.in().a(var4, () -> {
               if (this.enabled && var1.nv() && var1.jw() == var4) {
                  Equipment var3 = var1.n(Equipment.class);
                  if (var3 != null) {
                     var3.onSpawn();
                  }

                  SkinTrait var4x = var1.n(SkinTrait.class);
                  if (var4x != null) {
                     var4x.onSpawn();
                  }

                  PlayerFilter var5 = var1.n(PlayerFilter.class);
                  if (var5 != null) {
                     var5.recalculate();
                  }

                  if (var1.jw() instanceof Player) {
                     lc.addOrRemoveFromPlayerList(var1.jw(), var1.nw() || var1.nx());
                  }

                  var1.b(NPC$NPCUpdate.PACKET);
               }
            }, var2);
         }
      }
   }
}
