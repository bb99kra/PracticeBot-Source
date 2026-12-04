package com.sheldera.practicebot.x;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class wB<V> implements Iterator<V> {
   private final long[] dLj;
   private long[] dLk = null;
   private V dLl = (V)null;
   private final wC<V>[] dLm;
   private static final byte dLn = 0;
   private static final byte dLo = 1;
   private static final byte dLp = 2;
   private final byte[] dLq;
   private int dLb = -1;

   public wB(wy<V> var1, int var2) {
      this.dLm = (wC<V>[])(new Object[var2]);
      this.dLq = new byte[var2];
      int var3 = var2 + 63 >>> 6;
      this.dLj = new long[var3];
      if (wy.a(var1) != null) {
         this.m(wy.a(var1), (V)wy.b(var1));
      } else if (wy.c(var1) != null) {
         wC var4 = wy.c(var1);
         wy.a(var4, this.dLj);
         this.dLm[++this.dLb] = wy.c(var1);
         this.l1();
      }
   }

   private void l1() {
      while (this.dLb >= 0) {
         wC var1 = this.dLm[this.dLb];
         if (this.dLq[this.dLb] == 0) {
            this.dLq[this.dLb] = 1;
            wx.a(this.dLj, var1.dLz, false);
            if (var1.dLv != null) {
               wy.an(var1.dLv, this.dLj);
               this.m(this.dLj, var1.dLr);
               return;
            }

            wy.a(var1.dLt, this.dLj);
            this.dLm[++this.dLb] = var1.dLt;
            this.dLq[this.dLb] = 0;
         } else if (this.dLq[this.dLb] == 1) {
            this.dLq[this.dLb] = 2;
            wx.a(this.dLj, var1.dLz, true);
            if (var1.dLw != null) {
               wy.an(var1.dLw, this.dLj);
               this.m(this.dLj, var1.dLs);
               this.dLb--;
               return;
            }

            wy.a(var1.dLu, this.dLj);
            this.dLm[++this.dLb] = var1.dLu;
            this.dLq[this.dLb] = 0;
         } else {
            this.dLb--;
         }
      }

      this.dLl = null;
      this.dLk = null;
   }

   private void m(long[] var1, V var2) {
      this.dLl = (V)var2;
      this.dLk = wy.ap(var1);
   }

   @Override
   public boolean hasNext() {
      return this.dLk != null;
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

   public long[] ai() {
      if (!this.hasNext()) {
         throw new NoSuchElementException();
      } else {
         long[] var1 = this.dLk;
         this.l1();
         return var1;
      }
   }

   public wA<V> Se() {
      if (!this.hasNext()) {
         throw new NoSuchElementException();
      } else {
         wA var1 = new wA(this.dLk, this.dLl);
         this.l1();
         return var1;
      }
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException();
   }
}
