package com.sheldera.nexusnpc.api.util.schedulers;

import com.sheldera.nexusnpc.api.util.schedulers.runnables.SpigotSchedulerRunnable;

final class SchedulerRunnable$SpigotSchedulerRunnableImpl extends SpigotSchedulerRunnable {
   private final SchedulerRunnable aOa;

   SchedulerRunnable$SpigotSchedulerRunnableImpl(SchedulerRunnable var1) {
      this.aOa = var1;
   }

   @Override
   public void run() {
      this.aOa.run();
   }

   @Override
   protected SchedulerTask a(SchedulerTask var1) {
      this.aOa.a(var1);
      return var1;
   }
}
