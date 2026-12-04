package com.sheldera.practicebot.x;

class cQ<T> {
   private final cJ<T>[] lp;
   private int size;

   cQ(cP var1) {
      this.lq = var1;
      this.size = 0;
      this.lp = (cJ<T>[])E.a(cJ.class, 64);
   }

   public boolean isEmpty() {
      return this.size == 0;
   }

   public cJ<T> a(cF var1) {
      cJ var2 = this.lp[this.size++];
      if (var2 == null) {
         var2 = new cJ();
         this.lp[this.size - 1] = var2;
      }

      var2.a(var1, cP.a(this.lq));
      return var2;
   }

   public cJ<T> dN() {
      return this.lp[this.size - 1];
   }

   public cJ<T> dO() {
      return this.lp[--this.size];
   }
}
