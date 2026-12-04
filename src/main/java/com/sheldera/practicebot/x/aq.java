package com.sheldera.practicebot.x;

public abstract class aq {
   public static final boolean g0 = false;
   public static final boolean g1 = false;
   public static final Object h0 = new Object();
   public static int h1 = 100;
   public static int i0;
   public static int i1;
   public static int j0;
   public static boolean j1 = true;
   public static int k0 = 10000;
   public static int k1 = 100;

   private aq() {
   }

   public static void h(int var0) {
      if (var0 == 0) {
         i1 = 63;
         i0 = 1;
         j0 = 1;
      } else {
         i1 = 64 * var0 - 1;
         i0 = var0;
         j0 = 2 * var0 - 1;
      }
   }

   public static void f(boolean var0) {
      j1 = var0;
   }

   public static void e1() {
   }

   public static int i(int var0) {
      return (int)(8.0 * Math.ceil(var0 / 8.0));
   }

   public static int a(long[] var0, long[] var1, int var2) {
      if (var2 == 0) {
         return 0;
      } else {
         long var3 = var2 == 64 ? -1L : ~(-1L << var2);
         return a(var0, var1, var3);
      }
   }

   public static int a(long[] var0, long[] var1, long var2) {
      long var4 = 0L;

      for (int var6 = 0; var6 < var0.length; var6++) {
         var4 |= var0[var6] ^ var1[var6];
      }

      var4 &= var2;
      return 64 - Long.numberOfLeadingZeros(var4);
   }

   public static long a(long[] var0, int var1) {
      long var2 = 1L << var1;
      long var4 = 0L;

      for (int var6 = 0; var6 < var0.length; var6++) {
         var4 <<= 1;
         var4 |= (var2 & var0[var6]) >>> var1;
      }

      return var4;
   }

   public static long[] b(long[] var0, int var1) {
      long[] var2 = new long[var1];
      long var3 = 1L << var1 - 1;
      int var5 = var1 - 1;

      for (int var6 = 0; var6 < var1; var6++) {
         long var7 = 0L;

         for (int var9 = 0; var9 < var0.length; var9++) {
            var7 <<= 1;
            var7 |= (var3 & var0[var9]) >>> var5;
         }

         var2[var6] = var7;
         var3 >>>= 1;
         var5--;
      }

      return var2;
   }

   public static void a(long var0, int var2, long[] var3) {
      long var4 = 1L << var2;
      var0 = Long.rotateLeft(var0, var2);

      for (int var6 = var3.length - 1; var6 >= 0; var6--) {
         var3[var6] = var3[var6] & ~var4 | var4 & var0;
         var0 = Long.rotateRight(var0, 1);
      }
   }

   public static <T> Object j(T var0) {
      return var0 == null ? h0 : var0;
   }

   public static <T> T k(Object var0) {
      return (T)(var0 == h0 ? null : var0);
   }

   static {
      h(1);
   }
}
