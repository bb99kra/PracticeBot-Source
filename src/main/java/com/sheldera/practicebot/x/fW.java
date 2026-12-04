package com.sheldera.practicebot.x;

import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.Callable;

public class fW extends fX {
   private final Callable<Map<String, Integer>> aPV;

   public fW(String var1, Callable<Map<String, Integer>> var2) {
      super(var1);
      this.aPV = var2;
   }

   @Override
   protected ga oU() {
      fZ var1 = new fZ();
      Map var2 = this.aPV.call();
      if (var2 != null && !var2.isEmpty()) {
         boolean var3 = true;

         for (Entry var5 : var2.entrySet()) {
            if ((Integer)var5.getValue() != 0) {
               var3 = false;
               var1.g((String)var5.getKey(), (Integer)var5.getValue());
            }
         }

         return var3 ? null : new fZ().a(aPW, var1.oV()).oV();
      } else {
         return null;
      }
   }
}
