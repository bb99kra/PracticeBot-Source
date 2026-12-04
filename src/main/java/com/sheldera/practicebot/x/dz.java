package com.sheldera.practicebot.x;

class dz<T, R> {
   private final dy<T, R>[] mP;
   private int size;

   private dz(dw var1) {
      this.mQ = var1;
      this.mP = E.a((Class<dy<T, R>>)dy.class, 64);
      this.size = 0;
   }

   dy<T, R> ex() {
      dy var1 = this.mP[this.size++];
      if (var1 == null) {
         var1 = new dy(this.mQ, dw.a(this.mQ), null);
         this.mP[this.size - 1] = var1;
      }

      return var1;
   }

   dy<T, R> ey() {
      return this.mP[--this.size];
   }
}
