package com.sheldera.practicebot.x;

class bL<T> {
   private final bE<T>[] ir;
   private int size;

   bL(bK var1) {
      this.is = var1;
      this.size = 0;
      this.ir = (bE<T>[])E.a(bE.class, 64);
   }

   public boolean isEmpty() {
      return this.size == 0;
   }

   public bE<T> c(aY var1) {
      bE var2 = this.ir[this.size++];
      if (var2 == null) {
         var2 = new bE(bK.a(this.is), bK.b(this.is));
         this.ir[this.size - 1] = var2;
      }

      var2.a(bK.c(this.is), bK.d(this.is), var1, bK.e(this.is));
      return var2;
   }

   public bE<T> da() {
      return this.ir[this.size - 1];
   }

   public bE<T> db() {
      return this.ir[--this.size];
   }
}
