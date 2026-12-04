package com.sheldera.practicebot.x;

import java.util.NoSuchElementException;

public final class dB<T> implements ad<T> {
   private final dC<T> mV;
   private y fd;
   private final dT<T> mW;
   private t<T> fG;
   private t<T> fH;
   private boolean fI = false;

   public dB(dT<T> var1, y var2) {
      int var3 = var1.bn();
      this.fd = var2;
      this.mV = new dC(this);
      this.mW = var1;
      this.fG = new t<>(new long[var3], null);
      this.fH = new t<>(new long[var3], null);
   }

   public dB<T> ez() {
      dC.a(this.mV, 0);
      this.fI = false;
      if (this.mW.eG() == null) {
         this.fI = true;
         return this;
      } else {
         this.mV.a(this.mW.eG());
         this.cg();
         return this;
      }
   }

   private void cg() {
      t var1 = this.fG;

      while (!this.mV.isEmpty()) {
         for (dv var2 = this.mV.eA(); var2.i(var1); var2 = this.mV.a((dr)var1.az())) {
            if (!var1.ba()) {
               this.fG = this.fH;
               this.fH = var1;
               return;
            }
         }

         this.mV.eB();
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
