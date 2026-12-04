package com.sheldera.practicebot.x;

import java.util.Comparator;

class x1<C> implements x0<C> {
   private final Comparator<C> dA;

   x1(Comparator<C> var1) {
      this.dA = var1;
   }

   @Override
   public boolean less(C var1, C var2) {
      return this.dA.compare((C)var1, (C)var2) < 0;
   }
}
