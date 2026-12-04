package com.sheldera.practicebot.x;

public class b<T> implements f {
   private final long[] p;
   private final aO<T> q;

   private b() {
      this.q = aO.be(64);
      this.p = new long[this.w()];
   }

   private b(int var1) {
      this.q = aO.be(var1);
      this.p = new long[this.w()];
   }

   public static <T> b<T> ab() {
      return new b<>();
   }

   public static <T> b<T> c(int var0) {
      return new b<>(var0);
   }

   public T a(long var1, T var3) {
      return this.q.e(var1, this.p, (T)var3);
   }

   public T a(long var1, long[] var3, T var4) {
      return this.q.e(var1, var3, (T)var4);
   }

   public boolean a(long var1) {
      return this.q.e(var1, this.p);
   }

   public T b(long var1) {
      return this.q.f(var1, this.p);
   }

   public T a(long var1, long[] var3) {
      return this.q.f(var1, var3);
   }

   public T c(long var1) {
      return this.q.c(var1);
   }

   public boolean d(long var1) {
      return this.q.c(var1) != null;
   }

   public String u() {
      return this.q.u();
   }

   public h<T> a(long var1, long var3) {
      return this.q.c(var1, var3);
   }

   public h<T> b(long var1, long var3) {
      return this.q.b(var1, var3);
   }

   public h<T> ac() {
      return this.q.ac();
   }

   public boolean ad() {
      return this.q.ad();
   }

   @Override
   public int size() {
      return this.q.size();
   }

   @Override
   public int w() {
      return this.q.w();
   }

   @Override
   public Object aa() {
      return this.q.cz();
   }
}
