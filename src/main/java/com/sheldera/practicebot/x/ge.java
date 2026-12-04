package com.sheldera.practicebot.x;

import java.util.concurrent.Callable;

public class ge extends fX {
   private final Callable<String> aRn;

   public ge(String var1, Callable<String> var2) {
      super(var1);
      this.aRn = var2;
   }

   @Override
   protected ga oU() {
      String var1 = this.aRn.call();
      return var1 != null && !var1.isEmpty() ? new fZ().s(aRo, var1).oV() : null;
   }
}
