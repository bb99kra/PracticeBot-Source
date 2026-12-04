package com.sheldera.practicebot.x;

import java.util.ArrayList;

class cr<T> extends cn<T, t<T>> {
   private final ArrayList<t<T>> ka = new ArrayList<>();
   private t<T> gq;
   private final y kb;

   public cr(int var1, y var2) {
      this.gq = new t<>(new long[var1], null);
      this.kb = var2;
   }

   @Override
   public int size() {
      return this.ka.size();
   }

   @Override
   public void clear() {
      this.ka.clear();
   }

   public t<T> bc(int var1) {
      return this.ka.get(var1);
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
      if (this.kb != null && !this.kb.j(var1.ae())) {
         this.gq = var1;
      } else {
         this.ka.add(var1);
         this.gq = new t<>(new long[var1.ae().length], null);
      }
   }

   @Override
   boolean m(long[] var1, int var2) {
      return this.kb == null || this.kb.a(var2, var1);
   }
}
