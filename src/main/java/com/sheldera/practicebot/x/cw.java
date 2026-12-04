package com.sheldera.practicebot.x;

class cw<T> {
   private final cB<T>[] ks;
   private int size;

   public cw(cv var1, int var2) {
      this.kt = var1;
      this.size = 0;
      this.ks = (cB<T>[])E.a(cB.class, var2);
   }

   public boolean isEmpty() {
      return this.size == 0;
   }

   public cB<T> a(cz<T> var1, long var2) {
      cB var4 = this.ks[this.size++];
      if (var4 == null) {
         var4 = new cB();
         this.ks[this.size - 1] = var4;
      }

      var4.a(cv.a(this.kt), cv.b(this.kt), var2, var1);
      return var4;
   }

   public cB<T> dw() {
      return this.ks[this.size - 1];
   }

   public cB<T> dx() {
      return this.ks[--this.size];
   }
}
