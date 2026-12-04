package com.sheldera.practicebot.x;

import java.util.NoSuchElementException;

public final class cU<T> implements ag<T> {
   private final int lw;
   private final cV<T> lx;
   private long[] fj;
   private long[] fk;
   private y fd;
   private final dh<T> ly;
   private t<T> fG;
   private t<T> fH;
   private boolean fI = false;

   public cU(dh<T> var1, y var2) {
      this.lw = var1.bn();
      this.fd = var2;
      this.lx = new cV(this);
      this.ly = var1;
      this.fG = new t<>(new long[this.lw], null);
      this.fH = new t<>(new long[this.lw], null);
   }

   public cU<T> y(long[] var1, long[] var2) {
      this.fj = var1;
      this.fk = var2;
      cV.a(this.lx, 0);
      this.fI = false;
      if (this.ly.dT() == null) {
         this.fI = true;
         return this;
      } else {
         this.lx.d(this.ly.dT(), null);
         this.cg();
         return this;
      }
   }

   private void cg() {
      t var1 = this.fG;

      while (!this.lx.isEmpty()) {
         for (cO var2 = this.lx.dQ(); var2.i(var1); var2 = this.lx.d((cF)var1.az(), var1.ae())) {
            if (!var1.ba()) {
               this.fG = this.fH;
               this.fH = var1;
               return;
            }
         }

         this.lx.dR();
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
      Object var1 = this.bh().ag();
      return (T)(var1 == aq.h0 ? null : var1);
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
