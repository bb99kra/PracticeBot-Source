package com.sheldera.practicebot.x;

import java.util.NoSuchElementException;

public class dW {
   private dZ nP = null;
   private int db = 0;
   private long[] nR;
   private long[] nS;
   private ds nQ;

   public dW a(dZ var1, long[] var2, long[] var3) {
      this.nR = var2;
      this.nS = var3;
      this.nP = var1;
      this.db = 0;
      if (this.dV()) {
         this.l1();
      }

      return this;
   }

   private boolean dV() {
      while (!this.nP.el()) {
         if (this.nP.ee() == -1) {
            this.nP = null;
            return false;
         }

         this.nP = this.nP.r0(0);
      }

      return true;
   }

   private void l1() {
      while (this.nP != null) {
         if (this.db >= this.nP.ee()) {
            this.nP = this.nP.eT();
            this.db = 0;
         } else {
            if (this.aa(this.nP.eL()[this.db])) {
               this.nQ = this.nP.eM()[this.db];
               this.db++;
               return;
            }

            this.db++;
         }
      }
   }

   public boolean dX() {
      return this.nP != null;
   }

   public ds eI() {
      if (!this.dX()) {
         throw new NoSuchElementException();
      } else {
         ds var1 = this.nQ;
         this.l1();
         return var1;
      }
   }

   public void af(long[] var1, long[] var2) {
      this.nR = var1;
      this.nS = var2;
   }

   private boolean aa(long[] var1) {
      return dq.f(var1, this.nR, this.nS);
   }
}
