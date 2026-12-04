package com.sheldera.practicebot.x;

import java.util.NoSuchElementException;

public final class cx<T> implements h<T> {
   private final cy<T> ku;
   private long gU;
   private long gV;
   private final boolean kv;
   private final g<T> kw;
   private final g<T> kx;
   private boolean gQ;
   boolean fI = false;

   public cx(int var1) {
      this.ku = new cy(this, cz.bi(var1));
      this.kv = var1 == 64;
      this.kw = new g<>(0L, new long[var1], null);
      this.kx = new g<>(0L, new long[var1], null);
   }

   @Override
   public void a(f var1, long var2, long var4) {
      this.b((cz<T>)var1.aa(), var2, var4);
   }

   @Override
   public void a(f var1) {
      this.b((cz<T>)var1.aa(), Long.MIN_VALUE, Long.MAX_VALUE);
   }

   public h<T> b(cz<T> var1, long var2, long var4) {
      this.gU = var2;
      this.gV = var4;
      cy.a(this.ku, 0);
      this.fI = false;
      if (var1 == null) {
         this.fI = true;
         return this;
      } else {
         this.ku.b(var1, 0L);
         this.cg();
         return this;
      }
   }

   private void cg() {
      g var1 = this.gQ ? this.kw : this.kx;

      while (!this.ku.isEmpty()) {
         for (cC var2 = this.ku.dy(); var2.a(var1); var2 = this.ku.b(var2.dB(), var2.cJ())) {
            if (!var2.cG()) {
               this.gQ = !this.gQ;
               return;
            }
         }

         this.ku.dz();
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
         g var1 = this.gQ ? this.kx : this.kw;
         this.cg();
         return var1;
      }
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException();
   }
}
