package com.sheldera.practicebot.x;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

class dd<T, R> extends dc<T, R> {
   private final ArrayList<R> lP = new ArrayList<>();
   private t<T> gq;
   private final y lQ;
   private final z1<T, R> lR;
   private final de<T> lS;

   dd(y var1, z1<T, R> var2, de<T> var3) {
      this.gq = var3.create();
      this.lQ = var1;
      this.lR = var2;
      this.lS = var3;
   }

   @Override
   public int size() {
      return this.lP.size();
   }

   @Override
   public void clear() {
      this.lP.clear();
   }

   @Override
   public R get(int var1) {
      return this.lP.get(var1);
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
      if (this.lQ != null && !this.lQ.j(var1.ae())) {
         this.gq = var1;
      } else {
         Object var2 = this.lR.map(var1);
         this.lP.add((R)var2);
         this.gq = var1 == var2 ? this.lS.create() : var1;
      }
   }

   @Override
   boolean m(long[] var1, int var2) {
      return this.lQ == null || this.lQ.a(var2, var1);
   }

   @Override
   public Iterator<R> iterator() {
      return Collections.unmodifiableList(this.lP).iterator();
   }
}
