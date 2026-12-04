package com.sheldera.practicebot.x;

public class an<T> extends am<T> {
   private final long[] by;
   private final af<T> bz;
   private final aj<T> c0;
   private final int c1;

   protected an(af<T> var1, int var2, f0 var3) {
      super(var1, var2, var3);
      this.c1 = var2;
      this.bz = var1;
      this.by = new long[var2];
      this.c0 = new aj<>(new double[var2], null, Double.NaN);
   }

   public aj<T> d1() {
      double[] var1 = new double[this.c1];
      v var2 = this.bz.bi();
      this.bv.a(var2.ae(), var1);
      return new aj<>(var1, (T)var2.ag(), var2.bb());
   }

   public aj<T> e0() {
      v var1 = this.bz.bi();
      this.bv.a(var1.ae(), this.c0.bc());
      this.c0.a((T)var1.ag(), var1.bb());
      return this.c0;
   }

   public an<T> b(int var1, k var2, double... var3) {
      this.bv.a(var3, this.by);
      this.bz.a(var1, var2, this.by);
      return this;
   }
}
