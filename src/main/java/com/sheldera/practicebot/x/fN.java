package com.sheldera.practicebot.x;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerPickupItemEvent;

class fN implements Listener {
   fN(fL var1) {
   }

   @EventHandler
   public void onPlayerPickupItemEvent(PlayerPickupItemEvent var1) {
      if (var1.getItem() instanceof hz) {
         var1.setCancelled(true);
      }
   }
}
