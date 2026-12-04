package com.sheldera.practicebot.x;

import java.util.Arrays;

class H {
   private final int dX;
   private final int dY;
   byte[][][] dZ;
   int[] cL;

   H(int var1, int var2) {
      this.dX = var1;
      this.dY = var2;
      this.dZ = new byte[var1 + 1][var2][];
      this.cL = new int[var1 + 1];
   }

   byte[] ap(int var1) {
      if (var1 == 0) {
         return G.aR();
      } else if (var1 <= this.dX && aq.j1) {
         synchronized (this) {
            int var3 = this.cL[var1];
            if (var3 > 0) {
               this.cL[var1]--;
               byte[] var4 = this.dZ[var1][var3 - 1];
               Arrays.fill(var4, (byte)0);
               return var4;
            }
         }

         return new byte[var1];
      } else {
         return new byte[var1];
      }
   }

   synchronized void c(byte[] var1) {
      int var2 = var1.length;
      if (var2 != 0 && var2 <= this.dX && aq.j1) {
         synchronized (this) {
            int var4 = this.cL[var2];
            if (var4 < this.dY) {
               this.dZ[var2][var4] = var1;
               this.cL[var2]++;
            }
         }
      }
   }
}
