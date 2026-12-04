package com.sheldera.practicebot.x;

import java.util.Arrays;
import java.util.function.BiFunction;

public class bg<T> implements Iterable<T> {
   private final int O;
   private final ac<T> P;
   private final g1 Q;
   private final long[] R;
   private final long[] S;

   private bg(int var1) {
      this(ac.d(var1 * 2));
   }

   public bg(ac<T> var1) {
      this.O = var1.bn() / 2;
      if (this.O * 2 != var1.bn()) {
         throw new IllegalArgumentException("The backing tree's DIM must be a multiple of 2");
      } else {
         this.P = var1;
         this.Q = new h0();
         this.R = new long[this.O];
         Arrays.fill(this.R, Long.MIN_VALUE);
         this.S = new long[this.O];
         Arrays.fill(this.S, Long.MAX_VALUE);
      }
   }

   public static <T> bg<T> c(ac<T> var0) {
      return new bg<>(var0);
   }

   public static <T> bg<T> n(int var0) {
      return new bg<>(var0);
   }

   public T b(long[] var1, long[] var2, T var3) {
      long[] var4 = new long[var1.length * 2];
      this.Q.b(var1, var2, var4);
      return this.P.a(var4, (T)var3);
   }

   public T g(long[] var1, long[] var2) {
      long[] var3 = new long[var1.length * 2];
      this.Q.b(var1, var2, var3);
      return this.P.e(var3);
   }

   public boolean h(long[] var1, long[] var2) {
      long[] var3 = new long[var1.length * 2];
      this.Q.b(var1, var2, var3);
      return this.P.c(var3);
   }

   public T i(long[] var1, long[] var2) {
      long[] var3 = new long[var1.length * 2];
      this.Q.b(var1, var2, var3);
      return this.P.d(var3);
   }

   public T a(bi<T> var1) {
      return this.b(var1.r0(), var1.r1(), (T)var1.value());
   }

   public T b(bi<T> var1) {
      return this.g(var1.r0(), var1.r1());
   }

   public boolean c(bi<T> var1) {
      return this.h(var1.r0(), var1.r1());
   }

   public bk<T> d(bi<T> var1) {
      return this.j(var1.r0(), var1.r1());
   }

   public bk<T> e(bi<T> var1) {
      return this.k(var1.r0(), var1.r1());
   }

   public bk<T> j(long[] var1, long[] var2) {
      long[] var3 = new long[var1.length << 1];
      long[] var4 = new long[var1.length << 1];
      this.Q.b(var1, var1, var4);
      this.Q.b(var2, var2, var3);
      return new bk<>(this.P.c(var4, var3), this.O, this.Q, false, null);
   }

   public bk<T> k(long[] var1, long[] var2) {
      long[] var3 = new long[var1.length << 1];
      long[] var4 = new long[var1.length << 1];
      this.Q.b(this.R, var1, var4);
      this.Q.b(var2, this.S, var3);
      return new bk<>(this.P.c(var4, var3), this.O, this.Q, true, null);
   }

   public bj<T> q1() {
      return new bj<>(this.P.bm(), this.O, this.Q, null);
   }

   public T a(long[] var1, long[] var2, long[] var3, long[] var4) {
      long[] var5 = new long[var1.length << 1];
      long[] var6 = new long[var1.length << 1];
      this.Q.b(var1, var2, var5);
      this.Q.b(var3, var4, var6);
      return this.P.d(var5, var6);
   }

   public int size() {
      return this.P.size();
   }

   public void clear() {
      this.P.clear();
   }

   public int bn() {
      return this.O;
   }

   public D bk() {
      return this.P.bk();
   }

   public String u() {
      return this.P.u();
   }

   public T c(long[] var1, long[] var2, T var3) {
      Object var4 = this.i(var1, var2);
      return (T)(var4 == null ? var3 : var4);
   }

   public T d(long[] var1, long[] var2, T var3) {
      long[] var4 = new long[var1.length * 2];
      this.Q.b(var1, var2, var4);
      return this.P.d(var4, (T)var3);
   }

   public boolean e(long[] var1, long[] var2, T var3) {
      long[] var4 = new long[var1.length * 2];
      this.Q.b(var1, var2, var4);
      return this.P.e(var4, (T)var3);
   }

   public boolean a(long[] var1, long[] var2, T var3, T var4) {
      long[] var5 = new long[var1.length * 2];
      this.Q.b(var1, var2, var5);
      return this.P.a(var5, (T)var3, (T)var4);
   }

   public T f(long[] var1, long[] var2, T var3) {
      long[] var4 = new long[var1.length * 2];
      this.Q.b(var1, var2, var4);
      return this.P.f(var4, (T)var3);
   }

   public T a(long[] var1, long[] var2, BiFunction<long[], long[], ? extends T> var3) {
      long[] var4 = new long[var1.length * 2];
      this.Q.b(var1, var2, var4);
      return this.P.a(var4, var3x -> (T)var3.apply(var1, var2));
   }

   public T a(long[] var1, long[] var2, bl<long[], ? super T, ? extends T> var3) {
      long[] var4 = new long[var1.length * 2];
      this.Q.b(var1, var2, var4);
      return this.P.a(var4, (var3x, var4x) -> (T)var3.a(var1, var2, var4x));
   }

   public T b(long[] var1, long[] var2, bl<long[], ? super T, ? extends T> var3) {
      long[] var4 = new long[var1.length * 2];
      this.Q.b(var1, var2, var4);
      return this.P.b(var4, (var3x, var4x) -> (T)var3.a(var1, var2, var4x));
   }
}
