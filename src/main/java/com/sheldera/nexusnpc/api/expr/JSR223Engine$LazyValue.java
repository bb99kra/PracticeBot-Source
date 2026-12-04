package com.sheldera.nexusnpc.api.expr;

import java.util.function.Supplier;

class JSR223Engine$LazyValue {
   private Object aBi;
   private boolean aBj = false;
   private final Supplier<?> aBk;

   JSR223Engine$LazyValue(Supplier<?> var1) {
      this.aBk = var1;
   }

   public Object ag() {
      if (!this.aBj) {
         this.aBi = this.aBk.get();
         this.aBj = true;
      }

      return this.aBi;
   }

   @Override
   public String toString() {
      Object var1 = this.ag();
      return var1 == null ? "" : var1.toString();
   }
}
