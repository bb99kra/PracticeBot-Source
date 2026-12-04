package com.sheldera.practicebot.x;

import java.util.function.BiConsumer;

public abstract class fX {
   private final String aPX;

   protected fX(String var1) {
      if (var1 == null) {
         throw new IllegalArgumentException(aPY);
      } else {
         this.aPX = var1;
      }
   }

   protected abstract ga oU();

   public ga a(BiConsumer<String, Throwable> var1, boolean var2) {
      fZ var3 = new fZ();
      var3.s(aPZ, this.aPX);

      try {
         ga var4 = this.oU();
         if (var4 == null) {
            return null;
         }

         var3.a(aQa, var4);
      } catch (Throwable var5) {
         if (var2) {
            var1.accept(aQb + this.aPX, var5);
         }

         return null;
      }

      return var3.oV();
   }
}
