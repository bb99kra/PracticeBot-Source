package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerTeleportEvent;

public final class tB implements Listener {
   private final PracticeBotPlugin dkU;

   public tB(PracticeBotPlugin var1) {
      this.dkU = var1;
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onPracticeBotTeleport(PlayerTeleportEvent var1) {
      if (this.dkU.Br() && this.dkU.BE() != null) {
         Player var2 = var1.getPlayer();
         if (uk.Oa().f(var2)) {
            ud var3 = uk.Oa().at(var2);
            if (var3 != null && this.dkU.BE().e(var3)) {
               this.dkU.BE().n(var3);
            }
         }
      }
   }
}
