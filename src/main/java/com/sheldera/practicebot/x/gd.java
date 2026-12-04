package com.sheldera.practicebot.x;

import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.Callable;

public class gd extends fX {
   private final Callable<Map<String, Integer>> aRl;

   public gd(String var1, Callable<Map<String, Integer>> var2) {
      super(var1);
      this.aRl = var2;
   }

   @Override
   protected ga oU() {
      fZ var1 = new fZ();
      Map var2 = this.aRl.call();
      if (var2 != null && !var2.isEmpty()) {
         for (Entry var4 : var2.entrySet()) {
            var1.a((String)var4.getKey(), new int[]{(Integer)var4.getValue()});
         }

         return new fZ().a(aRm, var1.oV()).oV();
      } else {
         return null;
      }
   }
}
