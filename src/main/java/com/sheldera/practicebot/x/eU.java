package com.sheldera.practicebot.x;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

final class eU {
   private final List<eS> PT;

   eU(List<eS> var1) {
      this.PT = Collections.unmodifiableList(new ArrayList<>(var1));
   }

   int gx() {
      return this.a(eT.FAIL);
   }

   List<eS> gy() {
      return this.PT;
   }

   int gz() {
      return this.a(eT.WARN);
   }

   private int a(eT var1) {
      int var2 = 0;

      for (eS var4 : this.PT) {
         if (var4.PR == var1) {
            var2++;
         }
      }

      return var2;
   }
}
