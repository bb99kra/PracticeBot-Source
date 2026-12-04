package com.sheldera.practicebot.x;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class bw implements Iterable<by> {
   private final int bF;
   private final bt bG;
   private final h1 bH;
   private final double[] bI;
   private final double[] bJ;

   public bw(int var1) {
      this(bt.p(var1 * 2));
   }

   public bw(bt var1) {
      this(var1, new i0(var1.z1()));
   }

   public bw(bt var1, h1 var2) {
      this.bF = var1.z1() / 2;
      if (this.bF * 2 != var1.z1()) {
         throw new IllegalArgumentException("The backing tree's DIM must be a multiple of 2");
      } else {
         this.bG = var1;
         this.bH = var2;
         this.bI = new double[this.bF];
         Arrays.fill(this.bI, Double.NEGATIVE_INFINITY);
         this.bJ = new double[this.bF];
         Arrays.fill(this.bJ, Double.POSITIVE_INFINITY);
      }
   }

   public boolean n(double[] var1, double[] var2) {
      long[] var3 = new long[var1.length * 2];
      this.bH.a(var1, var2, var3);
      return this.bG.b(var3);
   }

   public boolean o(double[] var1, double[] var2) {
      long[] var3 = new long[var1.length * 2];
      this.bH.a(var1, var2, var3);
      return this.bG.f(var3);
   }

   public boolean h(double[] var1, double[] var2) {
      long[] var3 = new long[var1.length * 2];
      this.bH.a(var1, var2, var3);
      return this.bG.c(var3);
   }

   public boolean a(by var1) {
      return this.n(var1.u1(), var1.v0());
   }

   public boolean b(by var1) {
      return this.o(var1.u1(), var1.v0());
   }

   public boolean c(by var1) {
      return this.h(var1.u1(), var1.v0());
   }

   public bz d(by var1) {
      return this.p(var1.u1(), var1.v0());
   }

   public bz e(by var1) {
      return this.q(var1.u1(), var1.v0());
   }

   public bz p(double[] var1, double[] var2) {
      long[] var3 = new long[var1.length << 1];
      long[] var4 = new long[var1.length << 1];
      this.bH.a(var1, var1, var4);
      this.bH.a(var2, var2, var3);
      return new bz(this, this.bG.m(var4, var3), this.bF, null);
   }

   public bz q(double[] var1, double[] var2) {
      long[] var3 = new long[var1.length << 1];
      long[] var4 = new long[var1.length << 1];
      this.bH.a(this.bI, var1, var4);
      this.bH.a(var2, this.bJ, var3);
      return new bz(this, this.bG.m(var4, var3), this.bF, null);
   }

   @Override
   public Iterator<by> iterator() {
      return new c0(this, this.bG.z0(), this.bF, null);
   }

   public bt C() {
      return this.bG;
   }

   public boolean b(double[] var1, double[] var2, double[] var3, double[] var4) {
      long[] var5 = new long[var1.length << 1];
      long[] var6 = new long[var1.length << 1];
      this.bH.a(var1, var2, var5);
      this.bH.a(var3, var4, var6);
      return this.bG.n(var5, var6);
   }

   public List<by> k(double[] var1, double[] var2) {
      return this.a(var1, var2, Integer.MAX_VALUE, null, var0 -> new by(A.p(var0)));
   }

   public <R> List<R> a(double[] var1, double[] var2, int var3, y var4, B<R> var5) {
      long[] var6 = new long[var1.length << 1];
      long[] var7 = new long[var1.length << 1];
      this.bH.a(this.bI, var1, var7);
      this.bH.a(var2, this.bJ, var6);
      return ((c1)this.bG).a(var7, var6, var3, var4, var5);
   }

   public int size() {
      return this.bG.size();
   }
}
