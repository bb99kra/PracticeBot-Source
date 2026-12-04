package com.sheldera.nexusnpc.api.util.schedulers.adapter;

import com.sheldera.nexusnpc.api.util.schedulers.SchedulerTask;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitTask;

public class SpigotSchedulerTask implements SchedulerTask {
   private final BukkitTask aOh;

   public SpigotSchedulerTask(BukkitTask var1) {
      this.aOh = var1;
   }

   @Override
   public void cancel() {
      this.aOh.cancel();
   }

   public BukkitTask oS() {
      return this.aOh;
   }

   @Override
   public Plugin im() {
      return this.aOh.getOwner();
   }

   @Override
   public boolean isCancelled() {
      return this.aOh.isCancelled();
   }

   @Override
   public boolean oQ() {
      return false;
   }
}
