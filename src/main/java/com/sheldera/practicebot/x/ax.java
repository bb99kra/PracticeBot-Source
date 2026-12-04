package com.sheldera.practicebot.x;

public class ax<T> extends aw<T> {
   private final long[] q1;
   private final af<T> r0;
   private final at<T> r1;
   private final int s0;

   protected ax(af<T> var1, int var2, f0 var3) {
      super(var1, var2, var3);
      this.s0 = var2;
      this.r0 = var1;
      this.q1 = new long[var2 + 1];
      this.r1 = new at<>(new double[var2], -1L, null, Double.NaN);
   }

   public at<T> i0() {
      double[] var1 = new double[this.s0];
      v var2 = this.r0.bi();
      this.p0.a(var2.ae(), var1);
      return new at<>(var1, var2.ae()[this.s0], (T)var2.ag(), var2.bb());
   }

   public at<T> i1() {
      v var1 = this.r0.bi();
      this.p0.a(var1.ae(), this.r1.bc());
      this.r1.a(var1.ae()[this.s0], (T)var1.ag(), var1.bb());
      return this.r1;
   }

   public ax<T> d(int var1, k var2, double... var3) {
      this.p0.a(var3, this.q1);
      this.r0.a(var1, var2, this.q1);
      return this;
   }
}
