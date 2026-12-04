package com.sheldera.practicebot.x;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

class aI<T, R> extends aH<T, R> {
   private final ArrayList<R> gp = new ArrayList<>();
   private t<T> gq;
   private final y gr;
   private final z1<T, R> gs;
   private final aJ<T> gt;

   public aI(y var1, z1<T, R> var2, aJ<T> var3) {
      this.gq = var3.create();
      this.gr = var1;
      this.gs = var2;
      this.gt = var3;
   }

   @Override
   public int size() {
      return this.gp.size();
   }

   @Override
   public void clear() {
      this.gp.clear();
   }

   @Override
   public R get(int var1) {
      return this.gp.get(var1);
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
      if (this.gr != null && !this.gr.j(var1.ae())) {
         this.gq = var1;
      } else {
         Object var2 = this.gs.map(var1);
         this.gp.add((R)var2);
         this.gq = var1 == var2 ? this.gt.create() : var1;
      }
   }

   @Override
   boolean m(long[] var1, int var2) {
      return this.gr == null || this.gr.a(var2, var1);
   }

   @Override
   public Iterator<R> iterator() {
      return Collections.unmodifiableList(this.gp).iterator();
   }
}
