package com.sheldera.practicebot.x;

import java.util.ArrayList;

class aL<T> extends aH<T, t<T>> {
   private final ArrayList<t<T>> gu = new ArrayList<>();
   private t<T> gq;
   private final y gv;

   public aL(int var1, y var2) {
      this.gq = new t<>(new long[var1], null);
      this.gv = var2;
   }

   @Override
   public int size() {
      return this.gu.size();
   }

   @Override
   public void clear() {
      this.gu.clear();
   }

   public t<T> bc(int var1) {
      return this.gu.get(var1);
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
      if (this.gv != null && !this.gv.j(var1.ae())) {
         this.gq = var1;
      } else {
         this.gu.add(var1);
         this.gq = new t<>(new long[var1.ae().length], null);
      }
   }

   @Override
   boolean m(long[] var1, int var2) {
      return this.gv == null || this.gv.a(var2, var1);
   }
}
