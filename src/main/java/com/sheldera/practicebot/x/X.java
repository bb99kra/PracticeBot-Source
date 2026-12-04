package com.sheldera.practicebot.x;

class X<T, R> {
   private final W<T, R>[] ft;
   private int size;

   private X(U var1) {
      this.fu = var1;
      this.ft = E.a((Class<W<T, R>>)W.class, 64);
      this.size = 0;
   }

   W<T, R> bW() {
      W var1 = this.ft[this.size++];
      if (var1 == null) {
         var1 = new W(this.fu, null);
         this.ft[this.size - 1] = var1;
      }

      return var1;
   }

   W<T, R> bX() {
      return this.ft[--this.size];
   }
}
