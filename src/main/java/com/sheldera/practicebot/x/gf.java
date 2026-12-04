package com.sheldera.practicebot.x;

import java.util.concurrent.Callable;

public class gf extends fX {
   private final Callable<Integer> aRp;

   public gf(String var1, Callable<Integer> var2) {
      super(var1);
      this.aRp = var2;
   }

   @Override
   protected ga oU() {
      int var1 = this.aRp.call();
      return var1 == 0 ? null : new fZ().g(aRq, var1).oV();
   }
}
