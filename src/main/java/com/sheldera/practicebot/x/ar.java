package com.sheldera.practicebot.x;

public abstract class ar {
   public static final boolean l0 = false;
   public static final boolean l1 = false;
   public static final Object m0 = aq.h0;
   public static int h1 = 100;
   public static int i0;
   public static int i1;
   public static int j0;
   public static boolean j1 = true;
   public static int k0 = 10000;
   public static int k1 = 100;

   private ar() {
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

   public static final void f0() {
   }

   @Deprecated
   public static final int j(int var0) {
      return (int)(8.0 * Math.ceil(var0 / 8.0));
   }

   public static final long[] k(int var0) {
      return new long[1 + (var0 - 1 >>> 6)];
   }

   @Deprecated
   public static final int b(long[] var0, long[] var1, int var2) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   public static final int a(long[] var0, long[] var1, long[] var2) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   public static final long a(long[] var0, int var1, int var2) {
      long var3 = 1L << var2 - 1 - var1;
      long var5 = 0L;

      for (long var10 : var0) {
         var5 <<= 1;
         if ((var3 & var10) != 0L) {
            var5 |= 1L;
         }
      }

      return var5;
   }

   @Deprecated
   public static final long[] c(long[] var0, int var1) {
      long var2 = 1L << var1;
      long[] var4 = k(var0.length);
      int var5 = dq.l1(var0.length);
      int var6 = 0;

      for (int var7 = 0; var7 < var4.length; var7++) {
         long var8 = 0L;

         for (int var10 = 0; var10 < var5; var10++) {
            var8 <<= 1;
            var8 |= (var2 & var0[var6++]) >>> var1;
         }

         var4[var7] = var8;
         var5 = 64;
      }

      return var4;
   }

   public static final void a(long[] var0, int var1, long[] var2) {
      long var3 = 1L << var1;
      int var5 = dq.l1(var0.length);
      int var6 = 0;

      for (int var7 = 0; var7 < var2.length; var7++) {
         long var8 = 0L;

         for (int var10 = 0; var10 < var5; var10++) {
            var8 <<= 1;
            var8 |= (var3 & var0[var6++]) >>> var1;
         }

         var2[var7] = var8;
         var5 = 64;
      }
   }

   @Deprecated
   public static long[] b(long[] var0, int var1) {
      long[] var2 = new long[var1];
      long var3 = 1L << var1 - 1;
      int var5 = var1 - 1;

      for (int var6 = 0; var6 < var1; var6++) {
         long var7 = 0L;

         for (long var12 : var0) {
            var7 <<= 1;
            var7 |= (var3 & var12) >>> var5;
         }

         var2[var6] = var7;
         var3 >>>= 1;
         var5--;
      }

      return var2;
   }

   public static void b(long[] var0, int var1, long[] var2) {
      long var3 = 1L << var1;
      int var5 = dq.l1(var2.length);
      int var6 = var2.length - 1;

      for (int var7 = 0; var7 < var0.length; var7++) {
         long var8 = Long.rotateLeft(var0[var7], var1);

         for (int var10 = var5 - 1; var10 >= 0; var10--) {
            var2[var6] = var2[var6] & ~var3 | var3 & var8;
            var8 = Long.rotateRight(var8, 1);
            var6--;
         }

         var5 = 64;
      }
   }

   static {
      h(1);
   }
}
