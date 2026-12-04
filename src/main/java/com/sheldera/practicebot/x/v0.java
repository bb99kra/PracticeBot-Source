package com.sheldera.practicebot.x;

import java.util.Comparator;

class v0<C> implements u1<C> {
   private final Comparator<C> dx;

   v0(Comparator<C> var1) {
      this.dx = var1;
   }

   @Override
   public boolean less(C var1, C var2) {
      return this.dx.compare((C)var1, (C)var2) < 0;
   }
}
