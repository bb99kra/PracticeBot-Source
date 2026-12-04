package com.sheldera.practicebot.x;

import java.util.Arrays;

public class dq {
   private static final long mB = -1L;

   public static int l0(int var0) {
      return var0 & 63;
   }

   public static int l1(int var0) {
      return 1 + (var0 - 1 & 63);
   }

   public static int m0(int var0) {
      return var0 >> 6;
   }

   public static int z(long[] var0, long[] var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < var0.length; var3++) {
         var2 += Long.bitCount(var0[var3] ^ var1[var3]);
      }

      return var2;
   }

   public static int a(long[][] var0, int var1, int var2, long[] var3) {
      int var4 = var1;
      int var5 = var2 - 1;
      int var6 = var3.length - 1;

      while (var4 <= var5) {
         int var7 = var4 + var5 >>> 1;
         int var8 = var7 + var1;
         long[] var9 = var0[var8];

         for (int var10 = 0; var10 <= var6; var10++) {
            int var11 = Long.compareUnsigned(var9[var10], var3[var10]);
            if (var11 < 0) {
               var4 = var7 + 1;
               break;
            }

            if (var11 > 0) {
               var5 = var7 - 1;
               break;
            }

            if (var10 == var6) {
               return var7;
            }
         }
      }

      return -(var4 + 1);
   }

   public static boolean aa(long[] var0, long[] var1) {
      for (int var2 = 0; var2 < var0.length; var2++) {
         if (var0[var2] != var1[var2]) {
            return Long.compareUnsigned(var0[var2], var1[var2]) < 0;
         }
      }

      return false;
   }

   public static boolean ab(long[] var0, long[] var1) {
      for (int var2 = 0; var2 < var0.length; var2++) {
         if (var0[var2] != var1[var2]) {
            return Long.compareUnsigned(var0[var2], var1[var2]) < 0;
         }
      }

      return true;
   }

   public static boolean ac(long[] var0, long[] var1) {
      for (int var2 = 0; var2 < var0.length; var2++) {
         if (var0[var2] != var1[var2]) {
            return false;
         }
      }

      return true;
   }

   public static void a(long[] var0, int var1, int var2, long[] var3) {
      if (var2 != 0) {
         int var4 = l1(var2);

         for (int var5 = 0; var5 < var3.length; var5++) {
            m0.c(var0, var1, var4, var3[var5]);
            var1 += var4;
            var4 = 64;
         }
      }
   }

   public static long[] m1(int var0) {
      return new long[1 + (var0 - 1 >>> 6)];
   }

   public static void b(long[] var0, long[] var1) {
      System.arraycopy(var1, 0, var0, 0, var1.length);
   }

   public static void v(long[] var0) {
      Arrays.fill(var0, 0L);
   }

   public static boolean f(long[] var0, long[] var1, long[] var2) {
      for (int var3 = 0; var3 < var0.length; var3++) {
         if (((var0[var3] | var1[var3]) & var2[var3]) != var0[var3]) {
            return false;
         }
      }

      return true;
   }

   public static long[] w(long[] var0) {
      for (int var1 = var0.length - 1; var1 >= 0; var1--) {
         Object var2 = var0[var1]++;
         if (Long.compareUnsigned((long)var2, var0[var1]) < 0) {
            return var0;
         }
      }

      return var0;
   }

   public static long[] x(long[] var0) {
      for (int var1 = var0.length - 1; var1 >= 0; var1--) {
         Object var2 = var0[var1]--;
         if (Long.compareUnsigned((long)var2, var0[var1]) > 0) {
            return var0;
         }
      }

      return var0;
   }

   public static boolean g(long[] var0, long[] var1, long[] var2) {
      int var3 = var0.length - 1;

      for (int var4 = var3; var4 >= 0; var4--) {
         long var5 = var0[var4];
         long var7 = a(var5, var1[var4], var2[var4]);
         var0[var4] = var7;
         if (Long.compareUnsigned(var7, var5) > 0) {
            return true;
         }
      }

      return false;
   }

   static long a(long var0, long var2, long var4) {
      long var6 = var0 | ~var4;
      return ++var6 & var4 | var2;
   }

   public static int g(long[] var0, long[] var1, int var2) {
      int var3 = l1(var2);
      long var4 = var3 == 64 ? -1L : ~(-1L << var2);
      int var6 = 0;

      for (int var7 = 0; var7 < var0.length; var7++) {
         var6 += Long.bitCount(var0[var7] | ~var1[var7] & var4);
         var4 = -1L;
      }

      return var6;
   }

   public static int a(long[] var0, long[] var1, int var2) {
      int var3 = var0.length - m0(var2) - 1;
      int var4 = l0(var2);
      long var5 = var4 == 63 ? -1L : ~(-1L << var4 + 1);

      for (int var7 = var3; var7 < var0.length; var7++) {
         long var8 = (var0[var7] ^ var1[var7]) & var5;
         if (var8 != 0L) {
            int var10 = 64 - Long.numberOfLeadingZeros(var8);
            return var10 + 64 * (var0.length - var7 - 1);
         }

         var5 = -1L;
      }

      return 0;
   }

   public static int a(long[] var0, long[] var1, int var2, int var3) {
      int var4 = var0.length - m0(var3) - 1;
      int var5 = var0.length - m0(var2 + 1);
      int var6 = l0(var3);
      long var7 = var6 == 63 ? -1L : ~(-1L << var6 + 1);

      for (int var9 = var4; var9 < var5; var9++) {
         long var10 = (var0[var9] ^ var1[var9]) & var7;
         if (var10 != 0L) {
            int var12 = 64 - Long.numberOfLeadingZeros(var10);
            var12 += 64 * (var0.length - var9 - 1);
            return var12 > var2 ? var12 : 0;
         }

         var7 = -1L;
      }

      return 0;
   }

   public static boolean h(long[] var0, long[] var1, int var2) {
      int var3 = var0.length - m0(var2) - 1;
      int var4 = l0(var2);
      long var5 = var4 == 63 ? -1L : ~(-1L << var4 + 1);

      for (int var7 = var3; var7 < var0.length; var7++) {
         long var8 = (var0[var7] ^ var1[var7]) & var5;
         if (var8 != 0L) {
            return true;
         }

         var5 = -1L;
      }

      return false;
   }

   public static boolean b(long[] var0, long[] var1, int var2, int var3) {
      int var4 = var0.length - m0(var3) - 1;
      int var5 = var0.length - m0(var2 + 1);
      int var6 = l0(var3);
      long var7 = var6 == 63 ? -1L : ~(-1L << var6 + 1);

      for (int var9 = var4; var9 < var5; var9++) {
         long var10 = (var0[var9] ^ var1[var9]) & var7;
         if (var10 != 0L) {
            int var12 = 64 - Long.numberOfLeadingZeros(var10);
            var12 += 64 * (var0.length - var9 - 1);
            return var12 > var2;
         }

         var7 = -1L;
      }

      return false;
   }
}
