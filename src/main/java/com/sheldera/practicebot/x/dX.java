package com.sheldera.practicebot.x;

public class dX {
   private ds[] nT;
   private int iF;

   public dX a(dZ var1, ds[] var2) {
      this.nT = var2;
      this.iF = 0;
      dZ var3 = this.c(var1);
      this.d(var3);
      return this;
   }

   private dZ c(dZ var1) {
      while (!var1.el()) {
         if (var1.ee() == -1) {
            return null;
         }

         var1 = var1.r0(0);
      }

      return var1;
   }

   private void d(dZ var1) {
      while (var1 != null) {
         ds[] var2 = var1.eM();
         System.arraycopy(var2, 0, this.nT, this.iF, var1.ee());
         this.iF = this.iF + var1.ee();
         var1 = var1.eT();
      }
   }

   public int dZ() {
      return this.iF;
   }
}
