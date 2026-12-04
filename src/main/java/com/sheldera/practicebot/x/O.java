package com.sheldera.practicebot.x;

import java.util.Arrays;

public class O {
   private static final long[] eq = new long[0];
   private static final int er = 6;
   private static final int es = 64;
   private final int et;
   private final int eu;
   private long[][][] cK;
   private int[] cL;
   private int[] cM;

   public static O aW() {
      return aq.j1 ? new O(aq.k0, aq.k1) : new O(0, 0);
   }

   public static O d(int var0, int var1) {
      return aq.j1 ? new O(var0, var1) : new O(0, 0);
   }

   private O(int var1, int var2) {
      this.et = var1;
      this.eu = var2;
      this.cK = new long[var1 + 1][var2][];
      this.cL = new int[var1 + 1];
   }

   public long[] w(int var1) {
      if (var1 == 0) {
         return eq;
      } else if (var1 > this.et) {
         return new long[var1];
      } else {
         int var2 = this.cL[var1];
         if (var2 > 0) {
            this.cL[var1]--;
            long[] var3 = this.cK[var1][var2 - 1];
            Arrays.fill(var3, 0L);
            return var3;
         } else {
            return new long[var1];
         }
      }
   }

   public void o(long[] var1) {
      int var2 = var1.length;
      if (var2 != 0 && var2 <= this.et) {
         int var3 = this.cL[var2];
         if (var3 < this.eu) {
            this.cK[var2][var3] = var1;
            this.cL[var2]++;
         }
      }
   }

   public static int s(int var0) {
      int var1 = var0 + aq.i1 >>> 6;
      int var2 = aq.i0;
      return var1 / var2 * var2;
   }

   public long[] f(long[] var1, int var2) {
      long[] var3 = this.w(s(var2));
      if (var2 > 0) {
         System.arraycopy(var1, 0, var3, 0, var1.length);
      }

      this.o(var1);
      return var3;
   }

   public long[] v(int var1) {
      return this.w(s(var1));
   }

   public long[] o(long[] var1, long[] var2) {
      this.o(var1);
      return var2;
   }

   public long[] m(long[] var1) {
      long[] var2 = this.w(var1.length);
      System.arraycopy(var1, 0, var2, 0, var1.length);
      return var2;
   }

   public long[] g(long[] var1, int var2) {
      return this.h(var1, var2) ? var1 : this.f(var1, var2);
   }

   private boolean h(long[] var1, int var2) {
      return var1.length * 64 >= var2;
   }

   public long[] i(long[] var1, int var2) {
      int var3 = s(var2);
      if (var1.length == var3) {
         return var1;
      } else if (var3 == 0) {
         return eq;
      } else {
         long[] var4 = this.w(var3);
         System.arraycopy(var1, 0, var4, 0, var3);
         this.o(var1);
         return var4;
      }
   }
}
