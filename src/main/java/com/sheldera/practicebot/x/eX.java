package com.sheldera.practicebot.x;

import java.io.File;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.function.Supplier;

final class eX {
   boolean Qe;
   File Nb;
   ScheduledFuture<?> Qf;
   Supplier<Map<String, Object>> Qg;

   eX(File var1, Supplier<Map<String, Object>> var2) {
      this.Nb = var1;
      this.Qg = var2;
   }

   synchronized void cancel() {
      if (this.Qf != null) {
         this.Qf.cancel(false);
         this.Qf = null;
      }
   }

   synchronized void a(File var1, Supplier<Map<String, Object>> var2) {
      this.Nb = var1;
      this.Qg = var2;
   }
}
