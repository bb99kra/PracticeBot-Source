package com.sheldera.practicebot.x;

import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityPickupItemEvent;

class fM implements Listener {
   fM(fL var1) {
   }

   @EventHandler(
      priority = EventPriority.MONITOR
   )
   public void onEntityPickupItem(EntityPickupItemEvent var1) {
      if (var1.getItem() instanceof hz) {
         var1.setCancelled(true);
      }
   }
}
