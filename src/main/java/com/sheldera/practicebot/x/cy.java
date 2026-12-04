package com.sheldera.practicebot.x;

class cy<T> {
   private final cC<T>[] ky;
   private int size;

   public cy(cx var1, int var2) {
      this.kz = var1;
      this.size = 0;
      this.ky = (cC<T>[])E.a(cC.class, var2);
   }

   public boolean isEmpty() {
      return this.size == 0;
   }

   public cC<T> b(cz<T> var1, long var2) {
      cC var4 = this.ky[this.size++];
      if (var4 == null) {
         var4 = new cC();
         this.ky[this.size - 1] = var4;
      }

      var4.a(cx.a(this.kz), cx.b(this.kz), var2, var1, cx.c(this.kz) && this.size == 1);
      return var4;
   }

   public cC<T> dy() {
      return this.ky[this.size - 1];
   }

   public cC<T> dz() {
      return this.ky[--this.size];
   }
}
