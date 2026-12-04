package com.sheldera.practicebot.x;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

class dP<T, R> extends dO<T, R> {
   private final ArrayList<R> ny = new ArrayList<>();
   private t<T> gq;
   private final y nz;
   private final z1<T, R> nA;
   private final dQ<T> nB;

   dP(y var1, z1<T, R> var2, dQ<T> var3) {
      this.gq = var3.create();
      this.nz = var1;
      this.nA = var2;
      this.nB = var3;
   }

   @Override
   public int size() {
      return this.ny.size();
   }

   @Override
   public void clear() {
      this.ny.clear();
   }

   @Override
   public R get(int var1) {
      return this.ny.get(var1);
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
      if (this.nz != null && !this.nz.j(var1.ae())) {
         this.gq = var1;
      } else {
         Object var2 = this.nA.map(var1);
         this.ny.add((R)var2);
         this.gq = var1 == var2 ? this.nB.create() : var1;
      }
   }

   @Override
   boolean m(long[] var1, int var2) {
      return this.nz == null || this.nz.a(var2, var1);
   }

   @Override
   public Iterator<R> iterator() {
      return Collections.unmodifiableList(this.ny).iterator();
   }
}
