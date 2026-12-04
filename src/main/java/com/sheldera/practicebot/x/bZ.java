package com.sheldera.practicebot.x;

class bZ<T, R> {
   private final bY<T, R>[] je;
   private int size;

   private bZ(bW var1) {
      this.jf = var1;
      this.je = E.a((Class<bY<T, R>>)bY.class, 64);
      this.size = 0;
   }

   bY<T, R> dk() {
      bY var1 = this.je[this.size++];
      if (var1 == null) {
         var1 = new bY(this.jf, null);
         this.je[this.size - 1] = var1;
      }

      return var1;
   }

   bY<T, R> dl() {
      return this.je[--this.size];
   }
}
