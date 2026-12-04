package com.sheldera.practicebot.x;

import java.util.NoSuchElementException;

public final class aA<T> implements ad<T> {
   private final int fC;
   private final aB<T> fD;
   private final long[] fE;
   private y fd;
   private final aM<T> fF;
   private t<T> fG;
   private t<T> fH;
   private boolean fI = false;

   public aA(aM<T> var1, y var2) {
      this.fC = var1.bn();
      this.fd = var2;
      this.fD = new aB(this);
      this.fE = new long[this.fC];
      this.fF = var1;
      this.fG = new t<>(new long[this.fC], null);
      this.fH = new t<>(new long[this.fC], null);
   }

   public aA<T> cf() {
      aB.a(this.fD, 0);
      this.fI = false;
      if (this.fF.cv() == null) {
         this.fI = true;
         return this;
      } else {
         this.fD.d(this.fF.cv());
         this.cg();
         return this;
      }
   }

   private void cg() {
      t var1 = this.fG;

      while (!this.fD.isEmpty()) {
         for (T var2 = this.fD.ch(); var2.i(var1); var2 = this.fD.d((S)var1.az())) {
            if (!var1.ba()) {
               this.fG = this.fH;
               this.fH = var1;
               return;
            }
         }

         this.fD.ci();
      }

      this.fI = true;
   }

   @Override
   public long[] ai() {
      long[] var1 = this.bh().ae();
      long[] var2 = new long[var1.length];
      if (this.fC > 10) {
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
