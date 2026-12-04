package com.sheldera.practicebot.x;

import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.ArrayList;
import org.bukkit.entity.Entity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.world.EntitiesLoadEvent;
import org.bukkit.event.world.EntitiesUnloadEvent;

class fO implements Listener {
   fO(fL var1, gh var2) {
      this.aPm = var2;
      this.aPn = var1;
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onEntitiesLoad(EntitiesLoadEvent var1) {
      this.aPn.a(var1);
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onEntitiesUnload(EntitiesUnloadEvent var1) {
      ArrayList var2 = Lists.newArrayList(
         this.aPm
            .ii()
            .a(
               var1.getWorld(),
               new double[]{(var1.getChunk().getX() << 4) - 0.5, 0.0, (var1.getChunk().getZ() << 4) - 0.5},
               new double[]{(var1.getChunk().getX() + 1 << 4) + 0.5, 256.0, (var1.getChunk().getZ() + 1 << 4) + 0.5}
            )
      );

      for (Entity var4 : var1.getEntities()) {
         NPC var5 = this.aPm.il().e(var4);
         if (var5 != null && var5.jw() != null && !var2.contains(var5)) {
            var2.add(var5);
         }
      }

      if (!var2.isEmpty()) {
         this.aPn.a(var1, var2);
      }
   }
}
