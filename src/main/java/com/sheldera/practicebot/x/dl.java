package com.sheldera.practicebot.x;

public class dl {
   private cG[] mk;
   private int iF;

   public dl a(dn var1, cG[] var2) {
      this.mk = var2;
      this.iF = 0;
      dn var3 = this.d(var1);
      this.e(var3);
      return this;
   }

   private dn d(dn var1) {
      while (!var1.el()) {
         if (var1.ee() == -1) {
            return null;
         }

         var1 = var1.k1(0);
      }

      return var1;
   }

   private void e(dn var1) {
      while (var1 != null) {
         cG[] var2 = var1.eg();
         System.arraycopy(var2, 0, this.mk, this.iF, var1.ee());
         this.iF = this.iF + var1.ee();
         var1 = var1.eq();
      }
   }

   public int dZ() {
      return this.iF;
   }
}
