package com.sheldera.practicebot.x;

import java.util.NoSuchElementException;

public final class bK<T> implements ag<T> {
   private final int in;
   private final bL<T> io;
   private final long[] ip;
   private long[] fj;
   private long[] fk;
   private y fd;
   private final bR<T> iq;
   private t<T> fG;
   private t<T> fH;
   private boolean fI = false;

   public bK(bR<T> var1, y var2) {
      this.in = var1.bn();
      this.fd = var2;
      this.io = new bL(this);
      this.ip = new long[this.in];
      this.iq = var1;
      this.fG = new t<>(new long[this.in], null);
      this.fH = new t<>(new long[this.in], null);
   }

   public bK<T> u(long[] var1, long[] var2) {
      this.fj = var1;
      this.fk = var2;
      bL.a(this.io, 0);
      this.fI = false;
      if (this.iq.dd() == null) {
         this.fI = true;
         return this;
      } else {
         this.io.c(this.iq.dd());
         this.cg();
         return this;
      }
   }

   private void cg() {
      t var1 = this.fG;

      while (!this.io.isEmpty()) {
         for (bE var2 = this.io.da(); var2.i(var1); var2 = this.io.c((aY)var1.az())) {
            if (!var1.ba()) {
               this.fG = this.fH;
               this.fH = var1;
               return;
            }
         }

         this.io.db();
      }

      this.fI = true;
   }

   @Override
   public long[] ai() {
      long[] var1 = this.bh().ae();
      long[] var2 = new long[var1.length];
      if (this.in > 10) {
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
      while (bL.a(this.io) > 1 && !this.io.da().cb()) {
         this.io.db();
      }

      if (this.fd != null) {
         while (!this.io.isEmpty() && !this.fd.a(this.io.da().cU().bM() + 1, this.ip)) {
            this.io.db();
         }
      }

      while (!this.io.isEmpty() && !this.io.da().r(this.fj, this.fk)) {
         this.io.db();
      }
   }
}
