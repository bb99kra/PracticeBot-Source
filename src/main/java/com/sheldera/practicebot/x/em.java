package com.sheldera.practicebot.x;

import java.util.NoSuchElementException;

public final class em<T> implements ag<T> {
   private final int pA;
   private final en<T> pB;
   private final long[] pC;
   private long[] fj;
   private long[] fk;
   private y fd;
   private final es<T> pD;
   private t<T> px;
   boolean fI = false;

   public em(es<T> var1, y var2) {
      this.pA = var1.bn();
      this.fd = var2;
      this.pB = new en(this);
      this.pC = new long[this.pA];
      this.pD = var1;
   }

   public em<T> ah(long[] var1, long[] var2) {
      this.fj = var1;
      this.fk = var2;
      en.a(this.pB, 0);
      this.fI = false;
      if (this.pD.fG() == null) {
         this.fI = true;
         return this;
      } else {
         if (this.pB.d(this.pD.fG())) {
            this.cg();
         } else {
            this.fI = true;
         }

         return this;
      }
   }

   private void cg() {
      label22:
      while (!this.pB.isEmpty()) {
         ej var1 = this.pB.fD();

         while (var1.ft()) {
            if (!var1.cG()) {
               this.px = var1.fu();
               return;
            }

            aq.a(var1.cK(), var1.fs().bM(), this.pC);
            if (this.pB.d(var1.fr())) {
               continue label22;
            }
         }

         this.pB.fE();
      }

      this.fI = true;
   }

   @Override
   public long[] ai() {
      long[] var1 = this.bh().ae();
      long[] var2 = new long[var1.length];
      if (this.pA > 10) {
         System.arraycopy(var1, 0, var2, 0, var1.length);
      } else {
         for (int var3 = 0; var3 < var1.length; var3++) {
            var2[var3] = var1[var3];
         }
      }

      return var2;
   }

   @Override
   public T ak() {
      return this.bh().ag();
   }

   @Override
   public boolean hasNext() {
      return !this.fI;
   }

   public t<T> bg() {
      return new t<>(this.bh());
   }

   @Override
   public T next() {
      return this.bh().ag();
   }

   @Override
   public t<T> bh() {
      if (this.fI) {
         throw new NoSuchElementException();
      } else {
         t var1 = this.px;
         this.cg();
         return var1;
      }
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException();
   }
}
