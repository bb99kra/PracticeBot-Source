package com.sheldera.practicebot.x;

import java.util.NoSuchElementException;

public class dj {
   private dn mi;
   private int db;
   private cG mj;

   public dj c(dn var1) {
      this.mi = var1;
      this.db = 0;
      if (this.dV()) {
         this.l1();
      }

      return this;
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
         if (this.db < this.mi.ee()) {
            this.mj = this.mi.eg()[this.db];
            this.db++;
            return;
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
}
