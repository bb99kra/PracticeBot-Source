package com.sheldera.practicebot.x;

import java.util.Arrays;

public class M {
   private static final long[][] eg = new long[0][];
   private final int eh;
   private final int ei;
   private long[][][][] ej;
   private int[] cL;

   public static M aV() {
      return aq.j1 ? new M(aq.k0, aq.k1) : new M(0, 0);
   }

   private M(int var1, int var2) {
      this.eh = var1;
      this.ei = var2;
      this.ej = new long[var1 + 1][var2][][];
      this.cL = new int[var1 + 1];
   }

   private long[][] aq(int var1) {
      if (var1 == 0) {
         return eg;
      } else if (var1 > this.eh) {
         return new long[var1][];
      } else {
         int var2 = this.cL[var1];
         if (var2 > 0) {
            this.cL[var1]--;
            long[][] var3 = this.ej[var1][var2 - 1];
            this.ej[var1][var2 - 1] = (long[][])null;
            return var3;
         } else {
            return new long[var1][];
         }
      }
   }

   private void a(long[][] var1) {
      int var2 = var1.length;
      if (var2 != 0 && var2 <= this.eh) {
         int var3 = this.cL[var2];
         if (var3 < this.ei) {
            Arrays.fill(var1, null);
            this.ej[var2][var3] = var1;
            this.cL[var2]++;
         }
      }
   }

   public int s(int var1) {
      int var2 = var1 + aq.j0;
      int var3 = aq.i0 * 2;
      return var2 / var3 * var3;
   }

   public long[][] a(long[][] var1, int var2) {
      long[][] var3 = this.ar(var2);
      System.arraycopy(var1, 0, var3, 0, var1.length);
      this.a(var1);
      return var3;
   }

   public long[][] ar(int var1) {
      return this.aq(this.s(var1));
   }

   public long[][] a(long[][] var1, long[][] var2) {
      if (var1 != null) {
         this.a(var1);
      }

      return var2;
   }

   public void b(long[][] var1) {
      if (var1 != null) {
         this.a(var1);
      }
   }

   public long[][] c(long[][] var1) {
      long[][] var2 = this.ar(var1.length);
      System.arraycopy(var1, 0, var2, 0, var1.length);
      return var2;
   }
}
