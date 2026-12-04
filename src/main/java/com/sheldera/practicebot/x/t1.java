package com.sheldera.practicebot.x;

import java.util.Comparator;

class t1<C> implements t0<C> {
   private final Comparator<C> du;

   t1(Comparator<C> var1) {
      this.du = var1;
   }

   @Override
   public boolean less(C var1, C var2) {
      return this.du.compare((C)var1, (C)var2) < 0;
   }
}
