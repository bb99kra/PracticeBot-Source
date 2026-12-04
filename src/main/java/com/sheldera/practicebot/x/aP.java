package com.sheldera.practicebot.x;

import java.util.NoSuchElementException;

public final class aP<T> implements h<T> {
   private final aQ<T> gL;
   private long gM;
   private long gN;
   private final g<T> gO;
   private final g<T> gP;
   private boolean gQ;
   boolean fI = false;

   public aP(int var1) {
      this.gL = new aQ(this, aT.bi(var1));
      this.gO = new g<>(0L, new long[var1], null);
      this.gP = new g<>(0L, new long[var1], null);
   }

   @Override
   public void a(f var1, long var2, long var4) {
      this.a((aT<T>)var1.aa(), var2, var4);
   }

   @Override
   public void a(f var1) {
      throw new UnsupportedOperationException();
   }

   public aP<T> a(aT<T> var1, long var2, long var4) {
      this.gM = var2;
      this.gN = var4;
      aQ.a(this.gL, 0);
      this.fI = false;
      if (var1 == null) {
         this.fI = true;
         return this;
      } else {
         this.gL.a(var1, 0L);
         this.cg();
         return this;
      }
   }

   private void cg() {
      g var1 = this.gQ ? this.gO : this.gP;

      while (!this.gL.isEmpty()) {
         for (aU var2 = this.gL.cA(); var2.a(var1); var2 = this.gL.a(var2.cH(), var2.cJ())) {
            if (!var2.cG()) {
               this.gQ = !this.gQ;
               return;
            }
         }

         this.gL.cB();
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
         g var1 = this.gQ ? this.gP : this.gO;
         this.cg();
         return var1;
      }
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException();
   }

   public void d(long var1, long var3) {
      while (aQ.a(this.gL) > 1 && !this.gL.cA().h(var1, var3)) {
         this.gL.cB();
      }

      while (!this.gL.isEmpty() && !this.gL.cA().g(var1, var3)) {
         this.gL.cB();
      }
   }
}
