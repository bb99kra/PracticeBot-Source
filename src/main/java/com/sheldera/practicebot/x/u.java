package com.sheldera.practicebot.x;

import java.util.Comparator;

public final class u<T> implements Comparator<t<T>> {
   private final long[] ap;

   public u(long[] var1) {
      this.ap = var1;
   }

   public int a(t<T> var1, t<T> var2) {
      double var3 = this.i(t.a(var1)) - this.i(t.a(var2));
      return var3 > 0.0 ? 1 : (var3 < 0.0 ? -1 : 0);
   }

   private final double i(long[] var1) {
      double var2 = 0.0;

      for (int var4 = 0; var4 < this.ap.length; var4++) {
         double var5 = var1[var4] - this.ap[var4];
         var2 += var5 * var5;
      }

      return var2;
   }
}
