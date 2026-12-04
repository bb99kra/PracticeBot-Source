package com.sheldera.practicebot.x;

public class ay<T> extends aw<T> {
   private final long[] s1;
   private final long[] t0;
   private final ag<T> t1;

   protected ay(ag<T> var1, int var2, f0 var3) {
      super(var1, var2, var3);
      this.t1 = var1;
      this.s1 = new long[var2 + 1];
      this.t0 = new long[var2 + 1];
   }

   public void d(double[] var1, double[] var2) {
      this.p0.a(var1, this.s1);
      this.p0.a(var2, this.t0);
      this.s1[this.p1] = Long.MIN_VALUE;
      this.t0[this.p1] = Long.MAX_VALUE;
      this.t1.f(this.s1, this.t0);
   }
}
