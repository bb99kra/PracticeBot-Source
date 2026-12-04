package com.sheldera.nexusnpc.api.util.schedulers;

import org.bukkit.plugin.Plugin;

public interface SchedulerTask {
   void cancel();

   Object oP();

   Plugin im();

   boolean isCancelled();

   boolean oQ();
}
