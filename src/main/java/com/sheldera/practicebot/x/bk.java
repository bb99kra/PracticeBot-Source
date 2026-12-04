package com.sheldera.practicebot.x;

import java.util.Arrays;

public class bk<T> extends bj<T> {
   private final long[] aA;
   private final long[] aB;
   private final ag<T> aC;
   private final long[] aD;
   private final long[] aE;
   private final boolean aF;

   private bk(ag<T> var1, int var2, g1 var3, boolean var4) {
      super(var1, var2, var3, null);
      this.aC = var1;
      this.aD = new long[var2];
      Arrays.fill(this.aD, Long.MIN_VALUE);
      this.aE = new long[var2];
      Arrays.fill(this.aE, Long.MAX_VALUE);
      this.aF = var4;
      this.aA = new long[var2 * 2];
      this.aB = new long[var2 * 2];
   }

   public void l(long[] var1, long[] var2) {
      if (this.aF) {
         this.Y.b(this.aD, var1, this.aA);
         this.Y.b(var2, this.aE, this.aB);
      } else {
         this.Y.b(var1, var1, this.aA);
         this.Y.b(var2, var2, this.aB);
      }

      this.aC.f(this.aA, this.aB);
   }
}
