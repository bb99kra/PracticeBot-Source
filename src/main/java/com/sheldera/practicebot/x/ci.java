package com.sheldera.practicebot.x;

import java.util.ArrayList;

class ci<T> extends cn<T, v<T>> {
   private final ArrayList<v<T>> jE = new ArrayList<>();
   private v<T> gj;
   private final ArrayList<v<T>> jF;

   public ci(int var1, ArrayList<v<T>> var2) {
      this.jF = var2;
      this.gj = cg.b(var2, new long[var1], null, 0.0);
   }

   @Override
   public int size() {
      return this.jE.size();
   }

   @Override
   public void clear() {
      this.jE.clear();
   }

   public v<T> bb(int var1) {
      return this.jE.get(var1);
   }

   v<T> cs() {
      v var1 = this.gj;
      this.gj = null;
      return var1;
   }

   @Override
   void v(t<T> var1) {
      if (this.gj == null) {
         this.gj = (v<T>)var1;
      }
   }

   @Override
   void w(t<T> var1) {
      this.jE.add((v<T>)var1);
      this.gj = cg.b(this.jF, new long[var1.ae().length], null, 0.0);
   }

   @Override
   boolean m(long[] var1, int var2) {
      return true;
   }
}
