package com.sheldera.practicebot.x;

import java.util.NoSuchElementException;

public final class dG<T> implements ag<T> {
   private final int ne;
   private final dH<T> nf;
   private long[] fj;
   private long[] fk;
   private y fd;
   private final dT<T> ng;
   private t<T> fG;
   private t<T> fH;
   private boolean fI = false;

   public dG(dT<T> var1, y var2) {
      this.ne = var1.bn();
      this.fd = var2;
      this.nf = new dH(this);
      this.ng = var1;
      this.fG = new t<>(new long[this.ne], null);
      this.fH = new t<>(new long[this.ne], null);
   }

   public dG<T> ae(long[] var1, long[] var2) {
      this.fj = var1;
      this.fk = var2;
      dH.a(this.nf, 0);
      this.fI = false;
      if (this.ng.eG() == null) {
         this.fI = true;
         return this;
      } else {
         this.nf.d(this.ng.eG(), null);
         this.cg();
         return this;
      }
   }

   private void cg() {
      t var1 = this.fG;

      while (!this.nf.isEmpty()) {
         for (dA var2 = this.nf.eD(); var2.i(var1); var2 = this.nf.d((dr)var1.az(), var1.ae())) {
            if (!var1.ba()) {
               this.fG = this.fH;
               this.fH = var1;
               return;
            }
         }

         this.nf.eE();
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
