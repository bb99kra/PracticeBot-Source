package com.sheldera.practicebot.x;

import java.util.NoSuchElementException;

public final class aC<T> implements ag<T> {
   private final int fL;
   private final aD<T> fM;
   private final long[] fN;
   private long[] fj;
   private long[] fk;
   private y fd;
   private final aM<T> fO;
   private t<T> fG;
   private t<T> fH;
   private boolean fI = false;

   public aC(aM<T> var1, y var2) {
      this.fL = var1.bn();
      this.fd = var2;
      this.fM = new aD(this);
      this.fN = new long[this.fL];
      this.fO = var1;
      this.fG = new t<>(new long[this.fL], null);
      this.fH = new t<>(new long[this.fL], null);
   }

   public aC<T> s(long[] var1, long[] var2) {
      this.fj = var1;
      this.fk = var2;
      aD.a(this.fM, 0);
      this.fI = false;
      if (this.fO.cv() == null) {
         this.fI = true;
         return this;
      } else {
         this.fM.e(this.fO.cv());
         this.cg();
         return this;
      }
   }

   private void cg() {
      t var1 = this.fG;

      while (!this.fM.isEmpty()) {
         for (Y var2 = this.fM.ck(); var2.i(var1); var2 = this.fM.e((S)var1.az())) {
            if (!var1.ba()) {
               this.fG = this.fH;
               this.fH = var1;
               return;
            }
         }

         this.fM.cl();
      }

      this.fI = true;
   }

   @Override
   public long[] ai() {
      long[] var1 = this.bh().ae();
      long[] var2 = new long[var1.length];
      if (this.fL > 10) {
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

   public void cj() {
      while (aD.a(this.fM) > 1 && !this.fM.ck().cb()) {
         this.fM.cl();
      }

      if (this.fd != null) {
         while (!this.fM.isEmpty() && !this.fd.a(this.fM.ck().ca().bM() + 1, this.fN)) {
            this.fM.cl();
         }
      }

      while (!this.fM.isEmpty() && !this.fM.ck().r(this.fj, this.fk)) {
         this.fM.cl();
      }
   }
}
