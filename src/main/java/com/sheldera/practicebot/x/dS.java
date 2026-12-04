package com.sheldera.practicebot.x;

import java.util.ArrayList;

class dS<T> extends dO<T, t<T>> {
   private final ArrayList<t<T>> nC = new ArrayList<>();
   private t<T> gq;
   private final y nD;

   public dS(int var1, y var2) {
      this.gq = new t<>(new long[var1], null);
      this.nD = var2;
   }

   @Override
   public int size() {
      return this.nC.size();
   }

   @Override
   public void clear() {
      this.nC.clear();
   }

   public t<T> bc(int var1) {
      return this.nC.get(var1);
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
      if (this.nD != null && !this.nD.j(var1.ae())) {
         this.gq = var1;
      } else {
         this.nC.add(var1);
         this.gq = new t<>(new long[var1.ae().length], null);
      }
   }

   @Override
   boolean m(long[] var1, int var2) {
      return this.nD == null || this.nD.a(var2, var1);
   }
}
