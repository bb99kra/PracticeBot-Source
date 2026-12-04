package com.sheldera.practicebot.x;

public class n0 {
   static final int cN = 6;
   public static final int cO = 64;
   private static final int cP = 63;
   private static final long cQ = -1L;
   private static final long cR = Long.MIN_VALUE;
   private static final int cS = 8;
   static int cu = 0;
   static int cv = 0;
   static int cw = 0;
   static int cx = 0;
   static int cG = 0;

   public static long j(long[] var0, int var1) {
      return var0[var1];
   }

   public static void c(long[] var0, int var1, long[] var2) {
      for (int var3 = 0; var3 < var2.length; var3++) {
         var2[var3] = var0[var1 + var3];
      }
   }

   public static long b(long[] var0, int var1, int var2) {
      int var3 = var1 >>> 6;
      int var4 = var1 & 63;
      long var5 = -1L >>> var4;
      long var7 = var0[var3] & var5;
      int var9 = var1 + var2 - 1 & 63;
      var9++;
      if (var4 + var2 > 64) {
         var7 <<= var9;
         long var10 = -1L >>> var9;
         var7 |= Long.rotateLeft(var0[var3 + 1] & ~var10, var9);
      } else {
         var7 >>>= 64 - var9;
      }

      return var7;
   }

   public static void a(long[] var0, int var1, long var2) {
      var0[var1] = var2;
   }

   public static void d(long[] var0, int var1, long[] var2) {
      for (int var3 = 0; var3 < var2.length; var3++) {
         var0[var1 + var3] = var2[var3];
      }
   }

   public static void a(long[] var0, int var1, int var2, long var3) {
      if (var2 != 0) {
         int var5 = var1 >>> 6;
         int var6 = var1 & 63;
         int var7 = var1 + var2 - 1;
         int var8 = var7 & 63;
         var8++;
         long var9 = -1L >>> var6;
         long var11 = var8 == 64 ? 0L : -1L >>> var8;
         if (var8 <= var6) {
            var0[var5] &= ~var9;
            var0[var5] |= var3 >>> var1 + var2 & var9;
            var0[var5 + 1] = var0[var5 + 1] & var11;
            var0[var5 + 1] = var0[var5 + 1] | Long.rotateRight(var3, var8) & ~var11;
         } else {
            long var13 = var9 & ~var11;
            var0[var5] &= ~var13;
            var0[var5] |= var3 << 64 - var8 & var13;
         }
      }
   }

   public static void c(long[] var0, int var1, int var2) {
      if (var2 != 0 && var1 + var2 < var0.length * 64) {
         int var3 = var1;
         int var4 = var1 + var2;
         int var5 = var0.length - var4;
         if (var5 > 16) {
            System.arraycopy(var0, var1, var0, var4, var5);
         } else {
            for (int var6 = var5 - 1; var6 >= 0; var6--) {
               var0[var4 + var6] = var0[var3 + var6];
            }
         }
      }
   }

   public static void d(long[] var0, int var1, int var2) {
      if (var2 != 0 && var1 + var2 < var0.length * 64) {
         int var3 = var1 + var2;
         int var4 = var1;
         int var5 = var0.length - var3;
         if (var5 > 16) {
            System.arraycopy(var0, var3, var0, var1, var5);
         } else {
            for (int var6 = 0; var6 < var5; var6++) {
               var0[var4 + var6] = var0[var3 + var6];
            }
         }
      }
   }

   public static void a(long[] var0, int var1, long[] var2, int var3, int var4) {
      if (var4 != 0) {
         if (var4 >= 16) {
            System.arraycopy(var0, var1, var2, var3, var4);
         } else {
            for (int var5 = 0; var5 < var4; var5++) {
               var2[var3 + var5] = var0[var1 + var5];
            }
         }
      }
   }

   public static boolean d(long[] var0, int var1) {
      int var2 = var1 >>> 6;
      var1 &= 63;
      return (var0[var2] & Long.MIN_VALUE >>> var1) != 0L;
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

   public static int a(long[] var0, int var1, int var2, long var3, int var5, int var6) {
      int var7 = var5 + var6;
      int var8 = 0;
      int var9 = var2 - 1;

      while (var8 <= var9) {
         int var10 = var8 + var9 >>> 1;
         long var11 = var0[var10 * var7 + var1];
         if (var11 < var3) {
            var8 = var10 + 1;
         } else {
            if (var11 <= var3) {
               return var10;
            }

            var9 = var10 - 1;
         }
      }

      return -(var8 + 1);
   }

   public static int b(long[] var0, int var1, int var2, long var3) {
      int var5 = 0;
      int var6 = var2 - 1;

      while (var5 <= var6) {
         int var7 = var5 + var6 >>> 1;
         long var8 = var0[var7 + var1];
         if (var8 < var3) {
            var5 = var7 + 1;
         } else {
            if (var8 <= var3) {
               return var7;
            }

            var6 = var7 - 1;
         }
      }

      return -(var5 + 1);
   }

   public static int s(int var0) {
      return var0;
   }

   public static long[] f(long[] var0, int var1) {
      long[] var2 = new long[s(var1)];
      a(var0, 0, var2, 0, var0.length);
      return var2;
   }

   public static long[] v(int var0) {
      return new long[s(var0)];
   }

   public static long[] g(long[] var0, int var1) {
      return h(var0, var1) ? var0 : f(var0, var1);
   }

   public static boolean h(long[] var0, int var1) {
      return var0.length >= var1;
   }

   public static long[] i(long[] var0, int var1) {
      int var2 = s(var1);
      if (var0.length == var2) {
         return var0;
      } else {
         long[] var3 = new long[var2];
         a(var0, 0, var3, 0, var2);
         return var3;
      }
   }

   public static int n(long[] var0) {
      return var0.length * 8;
   }

   public static int u(int var0) {
      return var0 * 8;
   }

   public static String i(long var0) {
      return b(var0, 64);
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

   public static String e(long[] var0, int var1) {
      StringBuilder var2 = new StringBuilder();

      for (long var6 : var0) {
         var2.append(b(var6, var1));
         var2.append(", ");
      }

      return var2.toString();
   }

   public static String f(int[] var0, int var1) {
      StringBuilder var2 = new StringBuilder();
      int[] var3 = var0;
      int var4 = var0.length;

      for (int var5 = 0; var5 < var4; var5++) {
         long var6 = var3[var5];
         var2.append(b(var6, var1));
         var2.append(", ");
      }

      return var2.toString();
   }

   public static String l(long[] var0) {
      StringBuilder var1 = new StringBuilder();

      for (long var5 : var0) {
         var1.append(b(var5, 64));
         var1.append(", ");
      }

      return var1.toString();
   }

   public static String F() {
      return "Array create: " + k1.cu + "  exp:" + k1.cv + "  trm:" + k1.cw + "  oldRS:" + k1.cx + " / " + k1.cG;
   }
}
