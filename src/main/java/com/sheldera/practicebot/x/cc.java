package com.sheldera.practicebot.x;

import java.util.NoSuchElementException;

public final class cc<T> implements ad<T> {
   private final int jk;
   private final cd<T> jl;
   private final long[] jm;
   private y fd;
   private final cs<T> jn;
   private t<T> fG;
   private t<T> fH;
   private boolean fI = false;

   public cc(cs<T> var1, y var2) {
      this.jk = var1.bn();
      this.fd = var2;
      this.jl = new cd(this);
      this.jm = new long[this.jk];
      this.jn = var1;
      this.fG = new t<>(new long[this.jk], null);
      this.fH = new t<>(new long[this.jk], null);
   }

   public cc<T> doReset() {
      cd.a(this.jl, 0);
      this.fI = false;
      if (this.jn.du() == null) {
         this.fI = true;
         return this;
      } else {
         this.jl.d(this.jn.du());
         this.cg();
         return this;
      }
   }

   private void cg() {
      t var1 = this.fG;

      while (!this.jl.isEmpty()) {
         for (bU var2 = this.jl.dp(); var2.i(var1); var2 = this.jl.d((bT)var1.az())) {
            if (!var1.ba()) {
               this.fG = this.fH;
               this.fH = var1;
               return;
            }
         }

         this.jl.dq();
      }

      this.fI = true;
   }

   @Override
   public long[] ai() {
      long[] var1 = this.bh().ae();
      long[] var2 = new long[var1.length];
      if (this.jk > 10) {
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
