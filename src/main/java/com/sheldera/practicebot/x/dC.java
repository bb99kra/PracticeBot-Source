package com.sheldera.practicebot.x;

class dC<T> {
   private final dv<T>[] mX;
   private int size;

   dC(dB var1) {
      this.mY = var1;
      this.size = 0;
      this.mX = (dv<T>[])E.a(dv.class, 64);
   }

   public boolean isEmpty() {
      return this.size == 0;
   }

   public dv<T> a(dr var1) {
      dv var2 = this.mX[this.size++];
      if (var2 == null) {
         var2 = new dv();
         this.mX[this.size - 1] = var2;
      }

      var2.a(var1, dB.a(this.mY));
      return var2;
   }

   public dv<T> eA() {
      return this.mX[this.size - 1];
   }

   public dv<T> eB() {
      return this.mX[--this.size];
   }
}
