package com.sheldera.practicebot.x;

public class bf<T> extends bc<T> {
   private final long[] M;
   private final ab<Object> N;

   protected bf(ab<Object> var1, ac<Object> var2, f0 var3) {
      super(var1, var2.bn(), var3);
      this.N = var1;
      this.M = new long[var2.bn()];
   }

   public bf<T> f(double var1, double... var3) {
      this.x1.a(var3, this.M);
      this.N.a(var1, this.M);
      super.l0();
      return this;
   }
}
