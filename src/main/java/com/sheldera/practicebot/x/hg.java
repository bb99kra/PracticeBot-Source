package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.util.schedulers.SchedulerRunnable;
import java.util.function.Consumer;

class hg extends SchedulerRunnable {
   hg(he var1, Consumer var2) {
      this.bho = var2;
   }

   @Override
   public void run() {
      this.bho.accept(this::cancel);
   }
}
