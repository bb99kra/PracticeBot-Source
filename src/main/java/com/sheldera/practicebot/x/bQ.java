package com.sheldera.practicebot.x;

import java.util.ArrayList;

class bQ<T> extends bM<T, t<T>> {
   private final ArrayList<t<T>> ix = new ArrayList<>();
   private t<T> gq;
   private final y iy;

   public bQ(int var1, y var2) {
      this.gq = new t<>(new long[var1], null);
      this.iy = var2;
   }

   @Override
   public int size() {
      return this.ix.size();
   }

   @Override
   public void clear() {
      this.ix.clear();
   }

   public t<T> bc(int var1) {
      return this.ix.get(var1);
   }

   @Override
   t<T> ct() {
      t var1 = this.gq;
      this.gq = null;
      return var1;
   }

   @Override
   void v(t<T> var1) {
      if (this.gq == null) {
         this.gq = var1;
      }
   }

   @Override
   void w(t<T> var1) {
      if (this.iy != null && !this.iy.j(var1.ae())) {
         this.gq = var1;
      } else {
         this.ix.add(var1);
         this.gq = new t<>(new long[var1.ae().length], null);
      }
   }

   @Override
   boolean m(long[] var1, int var2) {
      return this.iy == null || this.iy.a(var2, var1);
   }
}
