package com.sheldera.practicebot.x;

import java.util.NoSuchElementException;

public final class aR<T> implements h<T> {
   private final aS<T> gT;
   private long gU;
   private long gV;
   private final boolean gW;
   private final g<T> gX;
   private final g<T> gY;
   private boolean gQ;
   boolean fI = false;

   public aR(int var1) {
      this.gT = new aS(this, aT.bi(var1));
      this.gW = var1 == 64;
      this.gX = new g<>(0L, new long[var1], null);
      this.gY = new g<>(0L, new long[var1], null);
   }

   @Override
   public void a(f var1, long var2, long var4) {
      this.b((aT<T>)var1.aa(), var2, var4);
   }

   @Override
   public void a(f var1) {
      this.b((aT<T>)var1.aa(), Long.MIN_VALUE, Long.MAX_VALUE);
   }

   public h<T> b(aT<T> var1, long var2, long var4) {
      this.gU = var2;
      this.gV = var4;
      aS.a(this.gT, 0);
      this.fI = false;
      if (var1 == null) {
         this.fI = true;
         return this;
      } else {
         this.gT.b(var1, 0L);
         this.cg();
         return this;
      }
   }

   private void cg() {
      g var1 = this.gQ ? this.gX : this.gY;

      while (!this.gT.isEmpty()) {
         for (aV var2 = this.gT.cC(); var2.a(var1); var2 = this.gT.b(var2.cH(), var2.cJ())) {
            if (!var2.cG()) {
               this.gQ = !this.gQ;
               return;
            }
         }

         this.gT.cD();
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
         g var1 = this.gQ ? this.gY : this.gX;
         this.cg();
         return var1;
      }
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException();
   }
}
