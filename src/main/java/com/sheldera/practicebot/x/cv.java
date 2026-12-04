package com.sheldera.practicebot.x;

import java.util.NoSuchElementException;

public final class cv<T> implements h<T> {
   private final cw<T> kp;
   private long gM;
   private long gN;
   private final g<T> kq;
   private final g<T> kr;
   private boolean gQ;
   boolean fI = false;

   public cv(int var1) {
      this.kp = new cw(this, cz.bi(var1));
      this.kq = new g<>(0L, new long[var1], null);
      this.kr = new g<>(0L, new long[var1], null);
   }

   @Override
   public void a(f var1, long var2, long var4) {
      this.a((cz<T>)var1.aa(), var2, var4);
   }

   @Override
   public void a(f var1) {
      throw new UnsupportedOperationException();
   }

   public cv<T> a(cz<T> var1, long var2, long var4) {
      this.gM = var2;
      this.gN = var4;
      cw.a(this.kp, 0);
      this.fI = false;
      if (var1 == null) {
         this.fI = true;
         return this;
      } else {
         this.kp.a(var1, 0L);
         this.cg();
         return this;
      }
   }

   private void cg() {
      g var1 = this.gQ ? this.kq : this.kr;

      while (!this.kp.isEmpty()) {
         for (cB var2 = this.kp.dw(); var2.a(var1); var2 = this.kp.a(var2.dB(), var2.cJ())) {
            if (!var2.cG()) {
               this.gQ = !this.gQ;
               return;
            }
         }

         this.kp.dx();
      }

      this.fI = true;
   }

   @Override
   public long ap() {
      return this.ar().an();
   }

   @Override
   public long[] aj() {
      long[] var1 = this.ar().af();
      long[] var2 = new long[var1.length];
      System.arraycopy(var1, 0, var2, 0, var1.length);
      return var2;
   }

   @Override
   public T ak() {
      return this.ar().ag();
   }

   @Override
   public boolean hasNext() {
      return !this.fI;
   }

   @Deprecated
   @Override
   public g<T> aq() {
      return new g<>(this.ar());
   }

   @Override
   public T next() {
      return this.ar().ag();
   }

   @Override
   public g<T> ar() {
      if (this.fI) {
         throw new NoSuchElementException();
      } else {
         g var1 = this.gQ ? this.kr : this.kq;
         this.cg();
         return var1;
      }
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException();
   }

   public void d(long var1, long var3) {
      while (cw.a(this.kp) > 1 && !this.kp.dw().h(var1, var3)) {
         this.kp.dx();
      }

      while (!this.kp.isEmpty() && !this.kp.dw().g(var1, var3)) {
         this.kp.dx();
      }
   }
}
