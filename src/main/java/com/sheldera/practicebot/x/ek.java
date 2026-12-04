package com.sheldera.practicebot.x;

import java.util.NoSuchElementException;

public final class ek<T> implements ad<T> {
   public static int pm = 0;
   public static int pn = 0;
   public static int po = 0;
   public static int pp = 0;
   public static int pq = 0;
   public static int pr = 0;
   public static long ps = 0L;
   private final int pt;
   private final el<T> pu;
   private final long[] pv;
   private y fd;
   private final es<T> pw;
   private t<T> px;
   boolean fI = false;

   public ek(es<T> var1, y var2) {
      this.pt = var1.bn();
      this.fd = var2;
      this.pu = new el(this);
      this.pv = new long[this.pt];
      this.pw = var1;
   }

   public ek<T> fA() {
      el.a(this.pu, 0);
      this.fI = false;
      if (this.pw.fG() == null) {
         this.fI = true;
         return this;
      } else {
         if (this.pu.d(this.pw.fG())) {
            this.cg();
         } else {
            this.fI = true;
         }

         return this;
      }
   }

   private void cg() {
      label22:
      while (!this.pu.isEmpty()) {
         ee var1 = this.pu.fB();

         while (var1.ft()) {
            if (!var1.cG()) {
               this.px = var1.fu();
               return;
            }

            aq.a(var1.cK(), var1.fs().bM(), this.pv);
            if (this.pu.d(var1.fr())) {
               continue label22;
            }
         }

         this.pu.fC();
      }

      this.fI = true;
   }

   @Override
   public long[] ai() {
      long[] var1 = this.bh().ae();
      long[] var2 = new long[var1.length];
      if (this.pt > 10) {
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
         t var1 = this.px;
         this.cg();
         return var1;
      }
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException();
   }
}
