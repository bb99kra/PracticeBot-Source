package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityTransformEvent;

class fP implements Listener {
   fP(fL var1, gh var2) {
      this.aPo = var2;
   }

   @EventHandler
   public void onEntityTransform(EntityTransformEvent var1) {
      NPC var2 = this.aPo.il().e(var1.getEntity());
      if (var2 != null) {
         if (var2.nt()) {
            var1.setCancelled(true);
         }
      }
   }
}
