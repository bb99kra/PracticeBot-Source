package com.sheldera.nexusnpc.api.gui;

import java.lang.invoke.MethodHandle;

class InventoryMenu$Bindable<T> {
   MethodHandle aCc;
   T aCd;

   public InventoryMenu$Bindable(MethodHandle var1, T var2) {
      this.aCc = var1;
      this.aCd = (T)var2;
   }

   public void a(Object var1, Object var2) {
      if (this.aCc != null) {
         try {
            this.aCc.invoke((Object)var1, (Object)var2);
         } catch (Throwable var4) {
            var4.printStackTrace();
         }
      }
   }
}
