package com.sheldera.practicebot.x;

import java.util.Arrays;

class F {
   private final int dS;
   private final int dT;
   Object[][][] dU;
   int[] cL;

   F(int var1, int var2) {
      this.dS = var1;
      this.dT = var2;
      this.dU = new Object[var1 + 1][var2][];
      this.cL = new int[var1 + 1];
   }

   Object[] an(int var1) {
      if (var1 == 0) {
         return E.aQ();
      } else if (var1 <= this.dS && aq.j1) {
         synchronized (this) {
            int var3 = this.cL[var1];
            if (var3 > 0) {
               this.cL[var1]--;
               Object[] var4 = this.dU[var1][var3 - 1];
               this.dU[var1][var3 - 1] = null;
               return var4;
            }
         }

         return new Object[var1];
      } else {
         return new Object[var1];
      }
   }

   void b(Object[] var1) {
      int var2 = var1.length;
      if (var2 != 0 && var2 <= this.dS && aq.j1) {
         synchronized (this) {
            int var4 = this.cL[var2];
            if (var4 < this.dT) {
               Arrays.fill(var1, null);
               this.dU[var2][var4] = var1;
               this.cL[var2]++;
            }
         }
      }
   }
}
