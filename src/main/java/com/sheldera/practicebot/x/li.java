package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerRunnable;
import org.bukkit.entity.Player;

class li extends SchedulerRunnable {
   li(lh var1, NPC var2, Player var3) {
      this.bMb = var2;
      this.bMc = var3;
   }

   @Override
   public void cancel() {
      super.cancel();
      this.bMb.mV();
   }

   @Override
   public void run() {
      if (this.bMc.isValid() && this.bMc.hasMetadata(bMd) && this.bMc.getMetadata(bMd).get(0).asBoolean()) {
         if (!lc.getPassengers(this.bMb.jw()).contains(this.bMc)) {
            lc.mount(this.bMb.jw(), this.bMc);
         }
      } else {
         this.cancel();
      }
   }
}
