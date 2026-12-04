package com.sheldera.practicebot.x;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

class co<T, R> extends cn<T, R> {
   private final ArrayList<R> jW = new ArrayList<>();
   private t<T> gq;
   private final y jX;
   private final z1<T, R> jY;
   private final cp<T> jZ;

   public co(y var1, z1<T, R> var2, cp<T> var3) {
      this.gq = var3.create();
      this.jX = var1;
      this.jY = var2;
      this.jZ = var3;
   }

   @Override
   public int size() {
      return this.jW.size();
   }

   @Override
   public void clear() {
      this.jW.clear();
   }

   @Override
   public R get(int var1) {
      return this.jW.get(var1);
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
      if (this.jX != null && !this.jX.j(var1.ae())) {
         this.gq = var1;
      } else {
         Object var2 = this.jY.map(var1);
         this.jW.add((R)var2);
         this.gq = var1 == var2 ? this.jZ.create() : var1;
      }
   }

   @Override
   boolean m(long[] var1, int var2) {
      return this.jX == null || this.jX.a(var2, var1);
   }

   @Override
   public Iterator<R> iterator() {
      return Collections.unmodifiableList(this.jW).iterator();
   }
}
