package com.sheldera.practicebot.x;

import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.Callable;

public class fV extends fX {
   private final Callable<Map<String, int[]>> aPT;

   public fV(String var1, Callable<Map<String, int[]>> var2) {
      super(var1);
      this.aPT = var2;
   }

   @Override
   protected ga oU() {
      fZ var1 = new fZ();
      Map var2 = this.aPT.call();
      if (var2 != null && !var2.isEmpty()) {
         boolean var3 = true;

         for (Entry var5 : var2.entrySet()) {
            if (((int[])var5.getValue()).length != 0) {
               var3 = false;
               var1.a((String)var5.getKey(), (int[])var5.getValue());
            }
         }

         return var3 ? null : new fZ().a(aPU, var1.oV()).oV();
      } else {
         return null;
      }
   }
}
