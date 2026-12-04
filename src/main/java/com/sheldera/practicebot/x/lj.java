package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerRunnable;
import java.util.function.Supplier;
import org.bukkit.entity.Player;
import org.bukkit.metadata.FixedMetadataValue;

class lj extends SchedulerRunnable {
   lj(lh var1, Player var2, Supplier var3) {
      this.bMe = var2;
      this.bMf = var3;
      this.bMg = var1;
   }

   @Override
   public void run() {
      if (!lc.isValid(this.bMe)) {
         this.cancel();
      } else {
         lc.playAnimation(lh.STOP_USE_ITEM, this.bMe, (Iterable<Player>)this.bMf.get());
         lc.playAnimation(this.bMg, this.bMe, (Iterable<Player>)this.bMf.get());
         if (!this.bMe.hasMetadata(bMh)) {
            this.bMe.setMetadata(bMh, new FixedMetadataValue(NexusCoreAPI.im(), this));
         }
      }
   }
}
