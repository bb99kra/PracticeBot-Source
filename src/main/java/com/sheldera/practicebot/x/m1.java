package com.sheldera.practicebot.x;

import java.util.Arrays;

public class m1 {
   private final int cI;
   private final int cJ;
   long[][][] cK;
   int[] cL;
   int[] cM;

   m1(int var1, int var2) {
      this.cI = var1;
      this.cJ = var2;
      this.cK = new long[var1 + 1][var2][];
      this.cL = new int[var1 + 1];
   }

   long[] w(int var1) {
      if (var1 == 0) {
         return m0.cz;
      } else {
         if (aq.j1) {
            if (var1 > this.cI) {
               return new long[var1];
            }

            synchronized (this) {
               int var3 = this.cL[var1];
               if (var3 > 0) {
                  this.cL[var1]--;
                  long[] var4 = this.cK[var1][var3 - 1];
                  Arrays.fill(var4, 0L);
                  return var4;
               }
            }
         }

         return new long[var1];
      }
   }

   void o(long[] var1) {
      if (aq.j1) {
         int var2 = var1.length;
         if (var2 == 0 || var2 > this.cI) {
            return;
         }

         synchronized (this) {
            int var4 = this.cL[var2];
            if (var4 < this.cJ) {
               this.cK[var2][var4] = var1;
               this.cL[var2]++;
            }
         }
      }
   }

   public String G() {
      String var1 = "";
      int var2 = 0;

      for (int var3 = 0; var3 < this.cL.length; var3++) {
         var1 = var1 + "" + var3 + ":" + this.cL[var3] + " ";
         var2 += var3 * this.cL[var3];
      }

      return var1;
   }
}
