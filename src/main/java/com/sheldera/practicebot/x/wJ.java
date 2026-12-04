package com.sheldera.practicebot.x;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class wJ<V> implements Iterator<V> {
   private long dMj = 0L;
   private V dLl = (V)null;
   private boolean dMk = true;
   private final wL<V>[] dMl;
   private static final byte dMm = 0;
   private static final byte dMn = 1;
   private static final byte dMo = 2;
   private final byte[] dMp;
   private int dLb = -1;

   public wJ() {
      this.dMl = E.a(wL.class, 64);
      this.dMp = new byte[64];
   }

   public wJ<V> a(wH<V> var1) {
      this.dLb = -1;
      this.dMk = true;
      this.dMp[0] = 0;
      wI var2 = var1.dMg;
      if (var2.size == 0) {
         this.dMk = false;
         return this;
      } else if (var2.size == 1) {
         this.dLl = var2.dKO;
         this.dMj = var2.dMi;
         return this;
      } else {
         this.dMl[++this.dLb] = var2.dMh;
         this.l1();
         return this;
      }
   }

   private void l1() {
      while (this.dLb >= 0) {
         wL var1 = this.dMl[this.dLb];
         if (this.dMp[this.dLb] == 0) {
            this.dMp[this.dLb] = 1;
            if (var1.dMs == null) {
               this.dLl = var1.dLr;
               this.dMj = var1.dMu;
               return;
            }

            this.dMl[++this.dLb] = var1.dMs;
            this.dMp[this.dLb] = 0;
         } else if (this.dMp[this.dLb] == 1) {
            this.dMp[this.dLb] = 2;
            if (var1.dMt == null) {
               this.dLl = var1.dLs;
               this.dMj = var1.dMv;
               this.dLb--;
               return;
            }

            this.dMl[++this.dLb] = var1.dMt;
            this.dMp[this.dLb] = 0;
         } else {
            this.dLb--;
         }
      }

      this.dLl = null;
      this.dMj = 0L;
      this.dMk = false;
   }

   @Override
   public boolean hasNext() {
      return this.dMk;
   }

   @Override
   public V next() {
      if (!this.hasNext()) {
         throw new NoSuchElementException();
      } else {
         Object var1 = this.dLl;
         this.l1();
         return (V)var1;
      }
   }

   public long ap() {
      if (!this.hasNext()) {
         throw new NoSuchElementException();
      } else {
         long var1 = this.dMj;
         this.l1();
         return var1;
      }
   }

   public wK<V> Si() {
      if (!this.hasNext()) {
         throw new NoSuchElementException();
      } else {
         wK var1 = new wK(this.dMj, this.dLl);
         this.l1();
         return var1;
      }
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException();
   }
}
