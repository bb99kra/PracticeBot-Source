package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerRunnable;
import org.bukkit.entity.Player;

class hU extends SchedulerRunnable {
   hU(hT var1, Player var2, boolean var3, long var4) {
      this.bmp = var2;
      this.bmq = var3;
      this.bmr = var4;
      this.bms = var1;
   }

   @Override
   public void run() {
      for (hZ var3 : this.bms.a(this.bmp, this.bmq, false)) {
         if (Messaging.ow()) {
            Messaging.d(bmt, var3.getBukkitEntity(), bmu, this.bmp, bmv + this.bmr + bmw, this.bmq + bmx);
         }

         var3.getSkinTracker().v(this.bmp);
      }
   }
}
