package com.sheldera.practicebot.x;

public class ao<T> extends am<T> {
   private final long[] d0;
   private final long[] d1;
   private final ag<T> e0;

   protected ao(ag<T> var1, int var2, f0 var3) {
      super(var1, var2, var3);
      this.e0 = var1;
      this.d0 = new long[var2];
      this.d1 = new long[var2];
   }

   public void d(double[] var1, double[] var2) {
      this.bv.a(var1, this.d0);
      this.bv.a(var2, this.d1);
      this.e0.f(this.d0, this.d1);
   }
}
