package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.util.schedulers.SchedulerRunnable;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

class hW extends SchedulerRunnable {
   final Queue<hY> bmA = new ConcurrentLinkedQueue<>();

   @Override
   public void run() {
      hY var1;
      while ((var1 = this.bmA.poll()) != null) {
         var1.bmH.getSkinTracker().v(var1.bmI);
      }
   }
}
