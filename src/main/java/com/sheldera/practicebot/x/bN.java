package com.sheldera.practicebot.x;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

class bN<T, R> extends bM<T, R> {
   private final ArrayList<R> it = new ArrayList<>();
   private t<T> gq;
   private final y iu;
   private final z1<T, R> iv;
   private final bO<T> iw;

   public bN(y var1, z1<T, R> var2, bO<T> var3) {
      this.gq = var3.create();
      this.iu = var1;
      this.iv = var2;
      this.iw = var3;
   }

   @Override
   public int size() {
      return this.it.size();
   }

   @Override
   public void clear() {
      this.it.clear();
   }

   @Override
   public R get(int var1) {
      return this.it.get(var1);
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
      if (this.iu != null && !this.iu.j(var1.ae())) {
         this.gq = var1;
      } else {
         Object var2 = this.iv.map(var1);
         this.it.add((R)var2);
         this.gq = var1 == var2 ? this.iw.create() : var1;
      }
   }

   @Override
   boolean m(long[] var1, int var2) {
      return this.iu == null || this.iu.a(var2, var1);
   }

   @Override
   public Iterator<R> iterator() {
      return Collections.unmodifiableList(this.it).iterator();
   }
}
