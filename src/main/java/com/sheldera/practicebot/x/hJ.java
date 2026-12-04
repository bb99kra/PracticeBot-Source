package com.sheldera.practicebot.x;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;
import team.unnamed.mocha.runtime.value.NumberValue;
import team.unnamed.mocha.runtime.value.ObjectProperty;
import team.unnamed.mocha.runtime.value.ObjectValue;
import team.unnamed.mocha.runtime.value.Value;

class hJ implements ObjectValue {
   private final Map<String, Value> bkq = new HashMap<>();
   private final Map<String, Supplier<?>> bkr = new HashMap<>();

   public Value aI(String var1) {
      Value var2 = this.bkq.get(var1);
      if (var2 != null) {
         return var2;
      } else {
         Supplier var3 = this.bkr.get(var1);
         if (var3 != null) {
            Object var4 = var3.get();
            return hH.am(var4);
         } else {
            return NumberValue.zero();
         }
      }
   }

   public ObjectProperty aJ(String var1) {
      return ObjectProperty.property(this.aI(var1), false);
   }

   public boolean a(String var1, Value var2) {
      this.bkr.remove(var1);
      this.bkq.put(var1, var2);
      return true;
   }

   public void b(String var1, Value var2) {
      this.bkq.put(var1, var2);
   }

   public void b(String var1, Supplier<?> var2) {
      this.bkr.put(var1, var2);
   }

   @Override
   public String toString() {
      return bks + this.bkq + bkt + this.bkr + bku;
   }
}
