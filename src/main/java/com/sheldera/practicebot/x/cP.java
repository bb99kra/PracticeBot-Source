package com.sheldera.practicebot.x;

import java.util.NoSuchElementException;

public final class cP<T> implements ad<T> {
   private final cQ<T> ln;
   private y fd;
   private final dh<T> lo;
   private t<T> fG;
   private t<T> fH;
   private boolean fI = false;

   public cP(dh<T> var1, y var2) {
      this.fd = var2;
      this.ln = new cQ(this);
      this.lo = var1;
      this.fG = new t<>(new long[var1.bn()], null);
      this.fH = new t<>(new long[var1.bn()], null);
   }

   public cP<T> dM() {
      cQ.a(this.ln, 0);
      this.fI = false;
      if (this.lo.dT() == null) {
         this.fI = true;
         return this;
      } else {
         this.ln.a(this.lo.dT());
         this.cg();
         return this;
      }
   }

   private void cg() {
      t var1 = this.fG;

      while (!this.ln.isEmpty()) {
         for (cJ var2 = this.ln.dN(); var2.i(var1); var2 = this.ln.a((cF)var1.az())) {
            if (!var1.ba()) {
               this.fG = this.fH;
               this.fH = var1;
               return;
            }
         }

         this.ln.dO();
      }

      this.fI = true;
   }

   @Override
   public long[] ai() {
      long[] var1 = this.bh().ae();
      long[] var2 = new long[var1.length];
      N.c(var1, 0, var2, 0, var1.length);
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
         t var1 = this.fH;
         this.cg();
         return var1;
      }
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException();
   }
}
