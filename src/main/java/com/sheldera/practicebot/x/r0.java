package com.sheldera.practicebot.x;

import java.util.Comparator;

class r0<C> implements q1<C> {
   private final Comparator<C> dp;

   r0(Comparator<C> var1) {
      this.dp = var1;
   }

   @Override
   public boolean less(C var1, C var2) {
      return this.dp.compare((C)var1, (C)var2) < 0;
   }
}
