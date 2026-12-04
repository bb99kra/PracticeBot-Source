package com.sheldera.practicebot.x;

import java.util.NoSuchElementException;

public final class bF<T> implements ad<T> {
   private final int hS;
   private final bG<T> hT;
   private final long[] hU;
   private y fd;
   private final bR<T> hV;
   private t<T> fG;
   private t<T> fH;
   private boolean fI = false;

   public bF(bR<T> var1, y var2) {
      this.hS = var1.bn();
      this.fd = var2;
      this.hT = new bG(this);
      this.hU = new long[this.hS];
      this.hV = var1;
      this.fG = new t<>(new long[this.hS], null);
      this.fH = new t<>(new long[this.hS], null);
   }

   public bF<T> cV() {
      bG.a(this.hT, 0);
      this.fI = false;
      if (this.hV.dd() == null) {
         this.fI = true;
         return this;
      } else {
         this.hT.b(this.hV.dd());
         this.cg();
         return this;
      }
   }

   private void cg() {
      t var1 = this.fG;

      while (!this.hT.isEmpty()) {
         for (aZ var2 = this.hT.cX(); var2.i(var1); var2 = this.hT.b((aY)var1.az())) {
            if (!var1.ba()) {
               this.fG = this.fH;
               this.fH = var1;
               return;
            }
         }

         this.hT.cY();
      }

      this.fI = true;
   }

   @Override
   public long[] ai() {
      long[] var1 = this.bh().ae();
      long[] var2 = new long[var1.length];
      if (this.hS > 10) {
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
