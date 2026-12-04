package com.sheldera.practicebot.x;

import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;

public class ai<T> {
   private final ac<T> br;
   private final f0 bs;

   protected ai(int var1, f0 var2) {
      this.br = ac.d(var1);
      this.bs = var2;
   }

   protected ai(ac<T> var1) {
      this.br = var1;
      this.bs = new f1();
   }

   public static <T> ai<T> g(int var0) {
      return new ai<>(var0, new f1());
   }

   public static <T> ai<T> a(int var0, f0 var1) {
      return new ai<>(var0, var1);
   }

   public static <T> ai<T> a(ac<T> var0) {
      return new ai<>(var0);
   }

   public int size() {
      return this.br.size();
   }

   public T b(double[] var1, T var2) {
      long[] var3 = new long[var1.length];
      this.bs.a(var1, var3);
      return this.br.a(var3, (T)var2);
   }

   public boolean b(double... var1) {
      long[] var2 = new long[var1.length];
      this.bs.a(var1, var2);
      return this.br.c(var2);
   }

   public T c(double... var1) {
      long[] var2 = new long[var1.length];
      this.bs.a(var1, var2);
      return this.br.d(var2);
   }

   public T d(double... var1) {
      long[] var2 = new long[var1.length];
      this.bs.a(var1, var2);
      return this.br.e(var2);
   }

   public al<T> bv() {
      return new al<>(this.br.bm(), this.br.bn(), this.bs);
   }

   public ao<T> a(double[] var1, double[] var2) {
      long[] var3 = new long[var1.length];
      long[] var4 = new long[var2.length];
      this.bs.a(var1, var3);
      this.bs.a(var2, var4);
      return new ao<>(this.br.c(var3, var4), this.br.bn(), this.bs);
   }

   public ap<T> a(double var1, double... var3) {
      return this.a(var1, l.ac, var3);
   }

   public ap<T> a(double var1, k var3, double... var4) {
      if (var3 == null) {
         var3 = l.ac;
      }

      long[] var5 = new long[var4.length];
      this.bs.a(var4, var5);
      ab var6 = this.br.a(var1, (k)var3, var5);
      return new ap<>(var6, this.br, this.bs);
   }

   public int bn() {
      return this.br.bn();
   }

   public an<T> a(int var1, double... var2) {
      long[] var3 = new long[var2.length];
      this.bs.a(var2, var3);
      af var4 = this.br.a(var1, l.ac, null, var3);
      return new an<>(var4, this.br.bn(), this.bs);
   }

   public an<T> a(int var1, k var2, double... var3) {
      long[] var4 = new long[var3.length];
      this.bs.a(var3, var4);
      af var5 = this.br.a(var1, var2, null, var4);
      return new an<>(var5, this.br.bn(), this.bs);
   }

   public T b(double[] var1, double[] var2) {
      long[] var3 = new long[var1.length];
      long[] var4 = new long[var2.length];
      this.bs.a(var1, var3);
      this.bs.a(var2, var4);
      return this.br.d(var3, var4);
   }

   public List<ak<T>> c(double[] var1, double[] var2) {
      return this.a(var1, var2, Integer.MAX_VALUE, null, var0 -> new ak<>(A.p(var0.ae()), var0.ag()));
   }

   public <R> List<R> a(double[] var1, double[] var2, int var3, y var4, z1<T, R> var5) {
      long[] var6 = new long[var1.length];
      long[] var7 = new long[var2.length];
      this.bs.a(var1, var7);
      this.bs.a(var2, var6);
      return this.br.a(var7, var6, var3, var4, var5);
   }

   public void clear() {
      this.br.clear();
   }

   public ac<T> bw() {
      return this.br;
   }

   public f0 bx() {
      return this.bs;
   }

   public String u() {
      return this.br.u();
   }

   @Override
   public String toString() {
      return this.br.toString();
   }

   public D bk() {
      return this.br.bk();
   }

   public T c(double[] var1, T var2) {
      Object var3 = this.c(var1);
      return (T)(var3 == null ? var2 : var3);
   }

   public T d(double[] var1, T var2) {
      long[] var3 = new long[var1.length];
      this.bs.a(var1, var3);
      return this.br.d(var3, (T)var2);
   }

   public boolean e(double[] var1, T var2) {
      long[] var3 = new long[var1.length];
      this.bs.a(var1, var3);
      return this.br.e(var3, (T)var2);
   }

   public boolean a(double[] var1, T var2, T var3) {
      long[] var4 = new long[var1.length];
      this.bs.a(var1, var4);
      return this.br.a(var4, (T)var2, (T)var3);
   }

   public T f(double[] var1, T var2) {
      long[] var3 = new long[var1.length];
      this.bs.a(var1, var3);
      return this.br.f(var3, (T)var2);
   }

   public T a(double[] var1, Function<double[], ? extends T> var2) {
      long[] var3 = new long[var1.length];
      this.bs.a(var1, var3);
      return this.br.a(var3, var2x -> (T)var2.apply(var1));
   }

   public T a(double[] var1, BiFunction<double[], ? super T, ? extends T> var2) {
      long[] var3 = new long[var1.length];
      this.bs.a(var1, var3);
      return this.br.a(var3, (var2x, var3x) -> (T)var2.apply(var1, var3x));
   }

   public T b(double[] var1, BiFunction<double[], ? super T, ? extends T> var2) {
      long[] var3 = new long[var1.length];
      this.bs.a(var1, var3);
      return this.br.b(var3, (var2x, var3x) -> (T)var2.apply(var1, var3x));
   }
}
