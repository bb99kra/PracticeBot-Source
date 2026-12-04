package com.sheldera.nexusnpc.api.gui;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import java.util.function.Consumer;
import org.bukkit.entity.HumanEntity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

class InputMenus$1 implements Listener {
   InputMenus$1(HumanEntity var1, Consumer var2, InventoryMenu var3) {
      this.aBs = var1;
      this.aBt = var2;
      this.aBu = var3;
   }

   @EventHandler(
      ignoreCancelled = true
   )
   public void onPlayerChat(AsyncPlayerChatEvent var1) {
      if (var1.getPlayer().equals(this.aBs)) {
         HandlerList.unregisterAll(this);
         String var2 = var1.getMessage();
         var1.setCancelled(true);
         NexusCoreAPI.in().a(var1.getPlayer(), () -> {
            if (!var2.equals(aBv) && !var2.equals(aBw) && !var2.equals(aBx)) {
               var1x.accept(var2);
            } else {
               var1x.accept("");
            }

            var2x.c(var3);
         });
      }
   }
}
