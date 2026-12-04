package com.sheldera.practicebot.x;

public class be<T> extends bc<T> {
   private final long[] J;
   private final long[] K;
   private final ag<Object> L;

   protected be(ag<Object> var1, int var2, f0 var3) {
      super(var1, var2, var3);
      this.L = var1;
      this.J = new long[var2];
      this.K = new long[var2];
   }

   public void d(double[] var1, double[] var2) {
      this.x1.a(var1, this.J);
      this.x1.a(var2, this.K);
      this.L.f(this.J, this.K);
      super.l0();
   }
}
