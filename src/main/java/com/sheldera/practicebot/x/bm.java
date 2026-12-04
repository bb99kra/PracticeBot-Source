package com.sheldera.practicebot.x;

import java.util.Arrays;
import java.util.List;
import java.util.function.BiFunction;

public class bm<T> implements Iterable<T> {
   private final int aG;
   private final ac<T> aH;
   private final h1 aI;
   private final q aJ;
   private final double[] aK;
   private final double[] aL;

   protected bm(int var1) {
      this(ac.d(var1 * 2));
   }

   public bm(ac<T> var1) {
      this(var1, new i0(var1.bn()));
   }

   public bm(ac<T> var1, h1 var2) {
      this.aG = var1.bn() / 2;
      if (this.aG * 2 != var1.bn()) {
         throw new IllegalArgumentException("The backing tree's DIM must be a multiple of 2");
      } else {
         this.aH = var1;
         this.aI = var2;
         this.aJ = new s(var2, this.aG);
         this.aK = new double[this.aG];
         Arrays.fill(this.aK, Double.NEGATIVE_INFINITY);
         this.aL = new double[this.aG];
         Arrays.fill(this.aL, Double.POSITIVE_INFINITY);
      }
   }

   public static <T> bm<T> d(ac<T> var0) {
      return new bm<>(var0, new i0(var0.bn()));
   }

   public static <T> bm<T> o(int var0) {
      return new bm<>(var0);
   }

   public static <T> bm<T> a(int var0, h1 var1) {
      return new bm<>(ac.d(var0 * 2), var1);
   }

   public T a(double[] var1, double[] var2, T var3) {
      long[] var4 = new long[var1.length * 2];
      this.aI.a(var1, var2, var4);
      return this.aH.a(var4, (T)var3);
   }

   public T g(double[] var1, double[] var2) {
      long[] var3 = new long[var1.length * 2];
      this.aI.a(var1, var2, var3);
      return this.aH.e(var3);
   }

   public boolean h(double[] var1, double[] var2) {
      long[] var3 = new long[var1.length * 2];
      this.aI.a(var1, var2, var3);
      return this.aH.c(var3);
   }

   public T a(bo<T> var1) {
      return this.a(var1.u1(), var1.v0(), (T)var1.value());
   }

   public T b(bo<T> var1) {
      return this.g(var1.u1(), var1.v0());
   }

   public boolean c(bo<T> var1) {
      return this.h(var1.u1(), var1.v0());
   }

   public br<T> d(bo<T> var1) {
      return this.i(var1.u1(), var1.v0());
   }

   public br<T> e(bo<T> var1) {
      return this.j(var1.u1(), var1.v0());
   }

   public br<T> i(double[] var1, double[] var2) {
      long[] var3 = new long[var1.length << 1];
      long[] var4 = new long[var1.length << 1];
      this.aI.a(var1, var1, var4);
      this.aI.a(var2, var2, var3);
      return new br<>(this.aH.c(var4, var3), this.aG, this.aI, false);
   }

   public br<T> j(double[] var1, double[] var2) {
      long[] var3 = new long[var1.length << 1];
      long[] var4 = new long[var1.length << 1];
      this.aI.a(this.aK, var1, var4);
      this.aI.a(var2, this.aL, var3);
      return new br<>(this.aH.c(var4, var3), this.aG, this.aI, true);
   }

   public bq<T> a(int var1, q var2, double... var3) {
      long[] var4 = new long[2 * this.aG];
      this.aI.a(var3, var3, var4);
      q var5 = var2 == null ? this.aJ : var2;
      return new bq<>(this.aH.a(var1, var5, null, var4), this.aG, this.aI);
   }

   public bp<T> t0() {
      return new bp<>(this.aH.bm(), this.aG, this.aI);
   }

   public T a(double[] var1, double[] var2, double[] var3, double[] var4) {
      long[] var5 = new long[var1.length << 1];
      long[] var6 = new long[var1.length << 1];
      this.aI.a(var1, var2, var5);
      this.aI.a(var3, var4, var6);
      return this.aH.d(var5, var6);
   }

   public List<bo<T>> k(double[] var1, double[] var2) {
      return this.b(var1, var2, Integer.MAX_VALUE, null, var2x -> {
         double[] var3 = new double[var1.length];
         double[] var4 = new double[var1.length];
         this.aI.a(var2x.ae(), var3, var4);
         return new bo<>(var3, var4, var2x.ag());
      });
   }

   public <R> List<R> b(double[] var1, double[] var2, int var3, y var4, z1<T, R> var5) {
      long[] var6 = new long[var1.length << 1];
      long[] var7 = new long[var1.length << 1];
      this.aI.a(this.aK, var1, var7);
      this.aI.a(var2, this.aL, var6);
      return this.aH.a(var7, var6, var3, var4, var5);
   }

   public int size() {
      return this.aH.size();
   }

   public T l(double[] var1, double[] var2) {
      long[] var3 = new long[var1.length * 2];
      this.aI.a(var1, var2, var3);
      return this.aH.d(var3);
   }

   public void clear() {
      this.aH.clear();
   }

   public ac<T> bw() {
      return this.aH;
   }

   public h1 t1() {
      return this.aI;
   }

   @Override
   public String toString() {
      return this.aH.toString();
   }

   public int u0() {
      return this.aG;
   }

   public T b(double[] var1, double[] var2, T var3) {
      Object var4 = this.l(var1, var2);
      return (T)(var4 == null ? var3 : var4);
   }

   public T c(double[] var1, double[] var2, T var3) {
      long[] var4 = new long[var1.length * 2];
      this.aI.a(var1, var2, var4);
      return this.aH.d(var4, (T)var3);
   }

   public boolean d(double[] var1, double[] var2, T var3) {
      long[] var4 = new long[var1.length * 2];
      this.aI.a(var1, var2, var4);
      return this.aH.e(var4, (T)var3);
   }

   public boolean a(double[] var1, double[] var2, T var3, T var4) {
      long[] var5 = new long[var1.length * 2];
      this.aI.a(var1, var2, var5);
      return this.aH.a(var5, (T)var3, (T)var4);
   }

   public T e(double[] var1, double[] var2, T var3) {
      long[] var4 = new long[var1.length * 2];
      this.aI.a(var1, var2, var4);
      return this.aH.f(var4, (T)var3);
   }

   public T a(double[] var1, double[] var2, BiFunction<double[], double[], ? extends T> var3) {
      long[] var4 = new long[var1.length * 2];
      this.aI.a(var1, var2, var4);
      return this.aH.a(var4, var3x -> (T)var3.apply(var1, var2));
   }

   public T a(double[] var1, double[] var2, bs<double[], ? super T, ? extends T> var3) {
      long[] var4 = new long[var1.length * 2];
      this.aI.a(var1, var2, var4);
      return this.aH.a(var4, (var3x, var4x) -> (T)var3.a(var1, var2, var4x));
   }

   public T b(double[] var1, double[] var2, bs<double[], ? super T, ? extends T> var3) {
      long[] var4 = new long[var1.length * 2];
      this.aI.a(var1, var2, var4);
      return this.aH.b(var4, (var3x, var4x) -> (T)var3.a(var1, var2, var4x));
   }
}
