package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.util.schedulers.SchedulerRunnable;
import org.bukkit.entity.FishHook;
import org.bukkit.event.entity.ProjectileHitEvent;

class fQ extends SchedulerRunnable {
   int aPp;

   fQ(fL var1, ProjectileHitEvent var2) {
      this.aPq = var2;
      this.aPr = var1;
      this.aPp = 0;
   }

   @Override
   public void run() {
      if (this.aPp++ <= 5 && this.aPr.aOj.isEnabled()) {
         lc.removeHookIfNecessary((FishHook)this.aPq.getEntity());
      } else {
         this.cancel();
      }
   }
}
