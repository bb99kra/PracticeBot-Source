package com.sheldera.practicebot.x;

import io.papermc.paper.threadedregions.scheduler.ScheduledTask;
import org.bukkit.entity.Player;

final class ow {
   final Player cwX;
   volatile ScheduledTask aOf;

   ow(Player var1) {
      this.cwX = var1;
   }

   void cancel() {
      ScheduledTask var1 = this.aOf;
      if (var1 != null) {
         var1.cancel();
      }
   }

   boolean isActive() {
      ScheduledTask var1 = this.aOf;
      return var1 != null && !var1.isCancelled();
   }
}
