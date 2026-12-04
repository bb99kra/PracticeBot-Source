package com.sheldera.practicebot.x;

public class wx {
   public static long e(double var0) {
      long var2 = Double.doubleToRawLongBits(var0);
      return var2 >= 0L ? var2 : var2 ^ Long.MAX_VALUE;
   }

   public static long a(float var0) {
      int var1 = Float.floatToRawIntBits(var0);
      return var1 >= 0 ? var1 : var1 ^ Integer.MAX_VALUE;
   }

   public static double g(long var0) {
      return Double.longBitsToDouble(var0 >= 0.0 ? var0 : var0 ^ Long.MAX_VALUE);
   }

   public static float h(long var0) {
      int var2 = (int)var0;
      return Float.intBitsToFloat(var2 >= 0.0 ? var2 : var2 ^ Integer.MAX_VALUE);
   }

   public static long[] b(double[] var0, long[] var1) {
      for (int var2 = 0; var2 < var0.length; var2++) {
         long var3 = Double.doubleToRawLongBits(var0[var2]);
         var1[var2] = var3 >= 0L ? var3 : var3 ^ Long.MAX_VALUE;
      }

      return var1;
   }

   public static long[] a(float[] var0, long[] var1) {
      for (int var2 = 0; var2 < var0.length; var2++) {
         int var3 = Float.floatToRawIntBits(var0[var2]);
         var1[var2] = var3 >= 0 ? var3 : var3 ^ Integer.MAX_VALUE;
      }

      return var1;
   }

   public static double[] b(long[] var0, double[] var1) {
      for (int var2 = 0; var2 < var0.length; var2++) {
         var1[var2] = Double.longBitsToDouble(var0[var2] >= 0.0 ? var0[var2] : var0[var2] ^ Long.MAX_VALUE);
      }

      return var1;
   }

   public static float[] a(long[] var0, float[] var1) {
      for (int var2 = 0; var2 < var0.length; var2++) {
         int var3 = (int)var0[var2];
         var1[var2] = Float.intBitsToFloat(var3 >= 0.0 ? var3 : var3 ^ Integer.MAX_VALUE);
      }

      return var1;
   }

   public static long a(String var0) {
      long var1 = 0L;

      int var3;
      for (var3 = 0; var3 < 6 && var3 < var0.length(); var3++) {
         var1 |= (byte)var0.charAt(var3);
         var1 <<= 8;
      }

      while (var3 < 6) {
         var1 <<= 8;
         var3++;
      }

      var1 <<= 8;
      return var1 | 65535 & var0.hashCode();
   }

   public static long a(long var0, int var2) {
      long var3 = Long.reverse(var0);
      return var3 >>> 64 - var2;
   }

   public static void a(long var0, long[] var2, int var3, int var4, int var5) {
      long var6 = 1L << var5 - 1;
      long var8 = 0L;
      long var10 = 0L;

      for (int var12 = 0; var12 < var5; var12++) {
         if ((var12 & 1) == 0) {
            var8 <<= 1;
            if ((var0 & var6) != 0L) {
               var8 |= 1L;
            }
         } else {
            var10 <<= 1;
            if ((var0 & var6) != 0L) {
               var10 |= 1L;
            }
         }

         var6 >>>= 1;
      }

      var2[var3] = var8;
      var2[var4] = var10;
   }

   public static long a(long[] var0, int var1, int var2, int var3) {
      long var4 = 1L;
      long var6 = 0L;
      long var8 = var0[var1];
      long var10 = var0[var2];

      for (int var12 = var3 - 1; var12 >= 0; var12--) {
         if ((var12 & 1) == 0) {
            if ((var8 & 1L) == 1L) {
               var6 |= var4;
            }

            var8 >>>= 1;
         } else {
            if ((var10 & 1L) == 1L) {
               var6 |= var4;
            }

            var10 >>>= 1;
         }

         var4 <<= 1;
      }

      return var6;
   }

   public static long[] d(int var0, long[] var1) {
      int var2 = var1.length;
      int var3 = var1.length * var0 + 63 >>> 6;
      long[] var4 = new long[var3];
      long var5 = 1L << var0 - 1;
      long var7 = Long.MIN_VALUE;
      int var9 = 0;
      int var10 = 0;

      for (int var11 = 0; var11 < var0 * var2; var11++) {
         if ((var1[var9] & var5) != 0L) {
            var4[var10] |= var7;
         } else {
            var4[var10] &= ~var7;
         }

         var7 >>>= 1;
         if (var7 == 0L) {
            var7 = Long.MIN_VALUE;
            var10++;
         }

         if (++var9 == var2) {
            var9 = 0;
            var5 >>>= 1;
         }
      }

      return var4;
   }

   public static long[] a(int var0, int var1, long[] var2) {
      long[] var3 = new long[var0];
      long var4 = 1L << var1 - 1;

      for (int var6 = 0; var6 < var1; var6++) {
         for (int var7 = 0; var7 < var3.length; var7++) {
            int var8 = var6 * var3.length + var7;
            boolean var9 = d(var2, var8);
            if (var9) {
               var3[var7] |= var4;
            }
         }

         var4 >>>= 1;
      }

      return var3;
   }

   public static boolean d(long[] var0, int var1) {
      int var2 = var1 >>> 6;
      var1 &= 63;
      return (var0[var2] & Long.MIN_VALUE >>> var1) != 0L;
   }

   public static boolean q(long var0, int var2) {
      return (var0 & Long.MIN_VALUE >>> var2) != 0L;
   }

   public static boolean g(long[] var0, int var1, long[] var2) {
      int var3 = var1 >>> 6;
      var1 &= 63;
      long var4 = Long.MIN_VALUE >>> var1;
      if ((var0[var3] & var4) != 0L) {
         var2[var3] |= var4;
         return true;
      } else {
         var2[var3] &= ~var4;
         return false;
      }
   }

   public static void a(long[] var0, int var1, boolean var2) {
      int var3 = var1 >>> 6;
      var1 &= 63;
      if (var2) {
         var0[var3] |= Long.MIN_VALUE >>> var1;
      } else {
         var0[var3] &= ~(Long.MIN_VALUE >>> var1);
      }
   }

   public static long a(long var0, int var2, boolean var3) {
      return var3 ? var0 | Long.MIN_VALUE >>> var2 : var0 & ~(Long.MIN_VALUE >>> var2);
   }

   public static long r(long var0, int var2) {
      return var0 | Long.MIN_VALUE >>> var2;
   }

   public static long s(long var0, int var2) {
      return var0 & ~(Long.MIN_VALUE >>> var2);
   }

   public static String e(long[] var0, int var1) {
      StringBuilder var2 = new StringBuilder();

      for (long var6 : var0) {
         var2.append(b(var6, var1));
         var2.append(", ");
      }

      return var2.toString();
   }

   public static String b(long var0, int var2) {
      StringBuilder var3 = new StringBuilder();

      for (int var4 = 0; var4 < var2; var4++) {
         long var5 = 1L << (int)(var2 - var4 - 1);
         if ((var0 & var5) != 0L) {
            var3.append("1");
         } else {
            var3.append("0");
         }

         if ((var4 + 1) % 8 == 0 && var4 + 1 < var2) {
            var3.append('.');
         }

         var5 >>>= 1;
      }

      return var3.toString();
   }
}
