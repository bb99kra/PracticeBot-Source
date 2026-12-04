package com.sheldera.practicebot.x;

import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;

public class as<T> {
   private final ac<T> m1;
   private final f0 n0;

   protected as(int var1, f0 var2) {
      this.m1 = ac.d(var1 + 1);
      this.n0 = var2;
   }

   protected as(ac<T> var1) {
      this.m1 = var1;
      this.n0 = new f1();
   }

   public static <T> as<T> l(int var0) {
      return new as<>(var0, new f1());
   }

   public static <T> as<T> b(int var0, f0 var1) {
      return new as<>(var0, var1);
   }

   public static <T> as<T> b(ac<T> var0) {
      return new as<>(var0);
   }

   public int size() {
      return this.m1.size();
   }

   public T a(double[] var1, long var2, T var4) {
      return this.m1.a(this.d(var1, var2), (T)var4);
   }

   public boolean a(double[] var1, long var2) {
      return this.m1.c(this.d(var1, var2));
   }

   public T b(double[] var1, long var2) {
      return this.m1.d(this.d(var1, var2));
   }

   public T c(double[] var1, long var2) {
      return this.m1.e(this.d(var1, var2));
   }

   public av<T> f1() {
      return new av<>(this.m1.bm(), this.m1.bn() - 1, this.n0);
   }

   public ay<T> e(double[] var1, double[] var2) {
      long[] var3 = new long[var1.length + 1];
      long[] var4 = new long[var2.length + 1];
      this.n0.a(var1, var3);
      this.n0.a(var2, var4);
      var3[var3.length - 1] = Long.MIN_VALUE;
      var4[var4.length - 1] = Long.MAX_VALUE;
      return new ay<>(this.m1.c(var3, var4), this.m1.bn() - 1, this.n0);
   }

   public az<T> c(double var1, double... var3) {
      return this.b(var1, o.af, var3);
   }

   public az<T> b(double var1, k var3, double... var4) {
      if (var3 == null) {
         var3 = o.af;
      }

      long[] var5 = new long[var4.length + 1];
      this.n0.a(var4, var5);
      ab var6 = this.m1.a(var1, (k)var3, var5);
      return new az<>(var6, this.m1, this.n0);
   }

   public int bn() {
      return this.m1.bn();
   }

   public ax<T> b(int var1, double... var2) {
      long[] var3 = new long[var2.length + 1];
      this.n0.a(var2, var3);
      af var4 = this.m1.a(var1, o.af, null, var3);
      return new ax<>(var4, this.m1.bn() - 1, this.n0);
   }

   public ax<T> c(int var1, k var2, double... var3) {
      long[] var4 = new long[var3.length + 1];
      this.n0.a(var3, var4);
      af var5 = this.m1.a(var1, var2, null, var4);
      return new ax<>(var5, this.m1.bn() - 1, this.n0);
   }

   public T a(double[] var1, long var2, double[] var4) {
      return this.m1.d(this.d(var1, var2), this.d(var4, var2));
   }

   public List<au<T>> c(double[] var1, double[] var2) {
      return this.a(var1, var2, Integer.MAX_VALUE, null, var1x -> new au<>(A.p(var1x.ae()), var1x.ae()[var1.length], var1x.ag()));
   }

   public <R> List<R> a(double[] var1, double[] var2, int var3, y var4, z1<T, R> var5) {
      long[] var6 = new long[var1.length];
      long[] var7 = new long[var2.length];
      this.n0.a(var1, var7);
      this.n0.a(var2, var6);
      return this.m1.a(var7, var6, var3, var4, var5);
   }

   public void clear() {
      this.m1.clear();
   }

   public ac<T> bw() {
      return this.m1;
   }

   public f0 bx() {
      return this.n0;
   }

   public String u() {
      return this.m1.u();
   }

   @Override
   public String toString() {
      return this.m1.toString();
   }

   public D bk() {
      return this.m1.bk();
   }

   public T b(double[] var1, long var2, T var4) {
      Object var5 = this.b(var1, var2);
      return (T)(var5 == null ? var4 : var5);
   }

   public T c(double[] var1, long var2, T var4) {
      return this.m1.d(this.d(var1, var2), (T)var4);
   }

   public boolean d(double[] var1, long var2, T var4) {
      return this.m1.e(this.d(var1, var2), (T)var4);
   }

   public boolean a(double[] var1, long var2, T var4, T var5) {
      return this.m1.a(this.d(var1, var2), (T)var4, (T)var5);
   }

   public T e(double[] var1, long var2, T var4) {
      return this.m1.f(this.d(var1, var2), (T)var4);
   }

   public T a(double[] var1, long var2, Function<double[], ? extends T> var4) {
      return this.m1.a(this.d(var1, var2), var2x -> (T)var4.apply(var1));
   }

   public T a(double[] var1, long var2, BiFunction<double[], ? super T, ? extends T> var4) {
      return this.m1.a(this.d(var1, var2), (var2x, var3) -> (T)var4.apply(var1, var3));
   }

   public T b(double[] var1, long var2, BiFunction<double[], ? super T, ? extends T> var4) {
      return this.m1.b(this.d(var1, var2), (var2x, var3) -> (T)var4.apply(var1, var3));
   }

   private long[] d(double[] var1, long var2) {
      long[] var4 = new long[var1.length + 1];
      this.n0.a(var1, var4);
      var4[var1.length] = var2;
      return var4;
   }
}
