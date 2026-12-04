package com.sheldera.practicebot.x;

import java.util.Arrays;

class J {
   private final int ec;
   private final int ed;
   long[][][] cK;
   int[] cL;

   J(int var1, int var2) {
      this.ec = var1;
      this.ed = var2;
      this.cK = new long[var1 + 1][var2][];
      this.cL = new int[var1 + 1];
   }

   long[] w(int var1) {
      if (var1 == 0) {
         return I.aS();
      } else if (var1 <= this.ec && aq.j1) {
         synchronized (this) {
            int var3 = this.cL[var1];
            if (var3 > 0) {
               this.cL[var1]--;
               long[] var4 = this.cK[var1][var3 - 1];
               Arrays.fill(var4, 0L);
               return var4;
            }
         }

         return new long[var1];
      } else {
         return new long[var1];
      }
   }

   synchronized void o(long[] var1) {
      int var2 = var1.length;
      if (var2 != 0 && var2 <= this.ec && aq.j1) {
         synchronized (this) {
            int var4 = this.cL[var2];
            if (var4 < this.ed) {
               this.cK[var2][var4] = var1;
               this.cL[var2]++;
            }
         }
      }
   }
}
