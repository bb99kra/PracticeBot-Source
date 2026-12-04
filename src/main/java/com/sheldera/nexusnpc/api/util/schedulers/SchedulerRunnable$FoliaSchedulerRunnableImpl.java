package com.sheldera.nexusnpc.api.util.schedulers;

import com.sheldera.nexusnpc.api.util.schedulers.runnables.FoliaSchedulerRunnable;

final class SchedulerRunnable$FoliaSchedulerRunnableImpl extends FoliaSchedulerRunnable {
   private final SchedulerRunnable aNZ;

   SchedulerRunnable$FoliaSchedulerRunnableImpl(SchedulerRunnable var1) {
      this.aNZ = var1;
   }

   @Override
   public void run() {
      this.aNZ.run();
   }

   @Override
   protected SchedulerTask a(SchedulerTask var1) {
      this.aNZ.a(var1);
      return var1;
   }
}
