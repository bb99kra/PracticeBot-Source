package com.sheldera.practicebot.x;

import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.Callable;

public class fY extends fX {
   private final Callable<Map<String, Map<String, Integer>>> aQc;

   public fY(String var1, Callable<Map<String, Map<String, Integer>>> var2) {
      super(var1);
      this.aQc = var2;
   }

   @Override
   public ga oU() {
      fZ var1 = new fZ();
      Map var2 = this.aQc.call();
      if (var2 != null && !var2.isEmpty()) {
         boolean var3 = true;

         for (Entry var5 : var2.entrySet()) {
            fZ var6 = new fZ();
            boolean var7 = true;

            for (Entry var9 : ((Map)var2.get(var5.getKey())).entrySet()) {
               var6.g((String)var9.getKey(), (Integer)var9.getValue());
               var7 = false;
            }

            if (!var7) {
               var3 = false;
               var1.a((String)var5.getKey(), var6.oV());
            }
         }

         return var3 ? null : new fZ().a(aQd, var1.oV()).oV();
      } else {
         return null;
      }
   }
}
