package com.sheldera.practicebot.x;

import com.google.common.collect.Iterables;
import com.sheldera.nexusnpc.api.event.NexusEnableEvent;
import com.sheldera.nexusnpc.api.util.Messaging;
import org.bukkit.Bukkit;

class gk implements Runnable {
   gk(gh var1) {
      this.aTl = var1;
   }

   @Override
   public void run() {
      if (this.aTl.aRA) {
         try {
            this.aTl.aRB = new gn(this.aTl);
         } catch (Throwable var2) {
            Messaging.f(aTm);
            var2.printStackTrace();
         }
      }

      this.aTl.aRE.b(this.aTl.aRz);
      this.aTl.shops.rJ();
      Messaging.a(aTn, Iterables.size(this.aTl.aRz), aTo);
      this.aTl.pm();
      this.aTl.V(gw.SAVE_TASK_FREQUENCY.asTicks());
      Bukkit.getPluginManager().callEvent(new NexusEnableEvent());
      this.aTl.aRC = new lk().a(this.aTl, 0L, 1L);
      this.aTl.enabled = true;
   }
}
