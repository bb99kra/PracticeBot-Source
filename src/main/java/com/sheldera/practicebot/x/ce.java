package com.sheldera.practicebot.x;

import java.util.NoSuchElementException;

public final class ce<T> implements ag<T> {
   private final int jq;
   private final cf<T> jr;
   private final long[] js;
   private long[] fj;
   private long[] fk;
   private y fd;
   private final cs<T> jt;
   private t<T> fG;
   private t<T> fH;
   private boolean fI = false;

   public ce(cs<T> var1, y var2) {
      this.jq = var1.bn();
      this.fd = var2;
      this.jr = new cf(this);
      this.js = new long[this.jq];
      this.jt = var1;
      this.fG = new t<>(new long[this.jq], null);
      this.fH = new t<>(new long[this.jq], null);
   }

   public ce<T> v(long[] var1, long[] var2) {
      this.fj = var1;
      this.fk = var2;
      cf.a(this.jr, 0);
      this.fI = false;
      if (this.jt.du() == null) {
         this.fI = true;
         return this;
      } else {
         this.jr.e(this.jt.du());
         this.cg();
         return this;
      }
   }

   private void cg() {
      t var1 = this.fG;

      while (!this.jr.isEmpty()) {
         for (ca var2 = this.jr.dr(); var2.i(var1); var2 = this.jr.e((bT)var1.az())) {
            if (!var1.ba()) {
               this.fG = this.fH;
               this.fH = var1;
               return;
            }
         }

         this.jr.ds();
      }

      this.fI = true;
   }

   @Override
   public long[] ai() {
      long[] var1 = this.bh().ae();
      long[] var2 = new long[var1.length];
      if (this.jq > 10) {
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
      while (cf.a(this.jr) > 1 && !this.jr.dr().cb()) {
         this.jr.ds();
      }

      if (this.fd != null) {
         while (!this.jr.isEmpty() && !this.fd.a(this.jr.dr().dm().bM() + 1, this.js)) {
            this.jr.ds();
         }
      }

      while (!this.jr.isEmpty() && !this.jr.dr().r(this.fj, this.fk)) {
         this.jr.ds();
      }
   }
}
