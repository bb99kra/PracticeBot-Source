package com.sheldera.practicebot.x;

import java.util.ArrayList;

class dg<T> extends dc<T, t<T>> {
   private final ArrayList<t<T>> lT = new ArrayList<>();
   private t<T> gq;
   private final y lU;

   public dg(int var1, y var2) {
      this.gq = new t<>(new long[var1], null);
      this.lU = var2;
   }

   @Override
   public int size() {
      return this.lT.size();
   }

   @Override
   public void clear() {
      this.lT.clear();
   }

   public t<T> bc(int var1) {
      return this.lT.get(var1);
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
      if (this.lU != null && !this.lU.j(var1.ae())) {
         this.gq = var1;
      } else {
         this.lT.add(var1);
         this.gq = new t<>(new long[var1.ae().length], null);
      }
   }

   @Override
   boolean m(long[] var1, int var2) {
      return this.lU == null || this.lU.a(var2, var1);
   }
}
