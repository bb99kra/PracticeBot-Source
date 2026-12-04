package com.sheldera.practicebot.x;

import java.util.Arrays;

public class bq<T> extends bp<T> {
   private final long[] aS;
   private final af<T> aT;
   private final double[] aU;
   private final double[] aV;
   private final int aW;
   protected final h1 aX;
   private final bn<T> aY;

   protected bq(af<T> var1, int var2, h1 var3) {
      super(var1, var2, var3);
      this.aT = var1;
      this.aU = new double[var2];
      Arrays.fill(this.aU, Double.NEGATIVE_INFINITY);
      this.aV = new double[var2];
      Arrays.fill(this.aV, Double.POSITIVE_INFINITY);
      this.aS = new long[var2 * 2];
      this.aW = var2;
      this.aX = var3;
      this.aY = new bn<>(new double[var2], new double[var2], null, Double.NaN);
   }

   public bq<T> g(int var1, k var2, double[] var3) {
      this.aX.a(var3, var3, this.aS);
      this.aT.a(var1, var2, this.aS);
      return this;
   }

   @Override
   public boolean hasNext() {
      return this.aO.hasNext();
   }

   @Override
   public T next() {
      return this.ak();
   }

   @Override
   public T ak() {
      return this.aO.ak();
   }

   public bn<T> w1() {
      double[] var1 = new double[this.aW];
      double[] var2 = new double[this.aW];
      v var3 = this.aT.bi();
      this.aX.a(var3.ae(), var1, var2);
      return new bn<>(var1, var2, (T)var3.ag(), var3.bb());
   }

   public bn<T> x0() {
      v var1 = this.aT.bi();
      this.aX.a(var1.ae(), this.aY.u1(), this.aY.v0());
      this.aY.b((T)var1.ag(), var1.bb());
      return this.aY;
   }

   @Override
   public void remove() {
      this.aO.remove();
   }
}
