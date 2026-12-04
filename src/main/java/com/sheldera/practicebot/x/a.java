package com.sheldera.practicebot.x;

public class a<T> implements f {
   private final long[] a;
   private final aO<T> o;
   private final int depth;

   private a(int var1, int var2) {
      this.o = aO.be(var1 * var2);
      this.a = new long[var1 * var2];
      if (this.w() > 62) {
         System.err.println("Warning: dims=" + this.w());
      }

      this.depth = var2;
   }

   public static <T> a<T> a(int var0, int var1) {
      return new a<>(var0, var1);
   }

   private long a(long[] var1) {
      long var2 = 0L;

      for (int var4 = 0; var4 < var1.length; var4++) {
         var2 <<= this.depth;
         var2 |= var1[var4];
      }

      return var2;
   }

   public T a(long[] var1, T var2) {
      return this.o.e(this.a(var1), this.a, (T)var2);
   }

   public boolean b(long... var1) {
      return this.o.d(this.a(var1), this.a);
   }

   public boolean c(long... var1) {
      return this.o.e(this.a(var1), this.a);
   }

   public T d(long... var1) {
      return this.o.f(this.a(var1), this.a);
   }

   public T e(long... var1) {
      return this.o.c(this.a(var1));
   }

   public boolean f(long[] var1) {
      return this.o.l(this.a(var1));
   }

   public String u() {
      return this.o.u();
   }

   @Override
   public int size() {
      return this.o.size();
   }

   @Override
   public int w() {
      return this.o.w();
   }

   @Override
   public Object aa() {
      return this.o.cz();
   }
}
