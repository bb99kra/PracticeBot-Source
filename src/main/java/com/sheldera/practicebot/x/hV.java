package com.sheldera.practicebot.x;

import com.google.common.collect.Sets;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerRunnable;
import java.util.ArrayList;
import java.util.HashSet;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

class hV extends SchedulerRunnable {
   hV(hT var1) {
      this.bmy = var1;
   }

   @Override
   public void run() {
      if (!this.bmy.bmg.isEmpty() && !this.bmy.bmh.isEmpty()) {
         ArrayList var1 = new ArrayList(10);
         HashSet var2 = Sets.newHashSet();

         for (Player var4 : Bukkit.getOnlinePlayers()) {
            var2.add(var4.getUniqueId());
            if (!var4.hasMetadata(bmz)) {
               this.bmy.a(var4, var1);

               for (hZ var6 : var1) {
                  hX var7 = this.bmy.a(var4, false);
                  var7.bmB.add(var6);
                  this.bmy.bmi.bmA.offer(new hY(var4, var6));
               }

               var1.clear();
            }
         }

         this.bmy.bmh.keySet().removeIf(var1x -> !var2.contains(var1x));
      }
   }
}
