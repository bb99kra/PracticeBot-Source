package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerTask;
import org.bukkit.entity.Entity;

class ll implements Runnable {
   final Entity bMn;
   private final Runnable bMo;
   private final Runnable bMp;
   private final Runnable bMq;
   private final SchedulerTask bMr;

   public ll(Entity var1, Runnable var2) {
      this.bMn = var1;
      this.bMq = var2;
      this.bMo = () -> {
         if (!this.bMn.isValid()) {
            lk.w(this.bMn);
         } else {
            this.bMq.run();
         }
      };
      this.bMp = () -> lk.w(this.bMn);
      this.bMr = SpigotUtil.oF() ? NexusCoreAPI.in().a(this.bMn, this.bMo, this.bMp, 1L, 1L) : null;
   }

   @Override
   public void run() {
      this.bMo.run();
   }

   void cancel() {
      if (this.bMr != null && !this.bMr.isCancelled()) {
         this.bMr.cancel();
      }
   }
}
