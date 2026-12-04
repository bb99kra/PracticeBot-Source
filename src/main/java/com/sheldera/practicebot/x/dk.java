package com.sheldera.practicebot.x;

import java.util.NoSuchElementException;

public class dk {
   private dn mi = null;
   private int db = 0;
   private long gM;
   private long gN;
   private cG mj;

   public dk a(dn var1, long var2, long var4, int var6) {
      this.gM = var2;
      this.gN = var4;
      this.mi = var1;
      this.db = 0;
      if (var6 > 4 && Long.bitCount(var2 ^ var4) == 0) {
         long var7 = var2;
         dn var9 = var1;

         while (var9 != null && !var9.el()) {
            var9 = var9.o(var7);
         }

         if (var9 != null) {
            this.db = var9.r(var7);
            if (this.db >= 0) {
               this.mj = var9.eg()[this.db];
               this.mi = var9;
            } else {
               this.mi = null;
            }

            this.db = Integer.MAX_VALUE;
         } else {
            this.mi = null;
         }

         return this;
      } else {
         if (this.dV()) {
            this.l1();
         }

         return this;
      }
   }

   private boolean dV() {
      while (!this.mi.el()) {
         if (this.mi.ee() == -1) {
            this.mi = null;
            return false;
         }

         this.mi = this.mi.k1(0);
      }

      return true;
   }

   private void l1() {
      while (this.mi != null) {
         int var1 = this.mi.ee();

         for (long[] var2 = this.mi.ef(); this.db < var1; this.db++) {
            long var3 = var2[this.db];
            if (this.n(var3)) {
               this.mj = this.mi.eg()[this.db];
               this.db++;
               return;
            }

            if (var3 > this.gN) {
               this.mi = null;
               return;
            }
         }

         this.mi = this.mi.eq();
         this.db = 0;
      }
   }

   public boolean dX() {
      return this.mi != null;
   }

   public cG dY() {
      if (!this.dX()) {
         throw new NoSuchElementException();
      } else {
         cG var1 = this.mj;
         this.l1();
         return var1;
      }
   }

   public void d(long var1, long var3) {
      this.gM = var1;
      this.gN = var3;
   }

   private boolean n(long var1) {
      return ((var1 | this.gM) & this.gN) == var1;
   }
}
