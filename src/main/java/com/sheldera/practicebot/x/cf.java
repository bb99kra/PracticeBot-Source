package com.sheldera.practicebot.x;

class cf<T> {
   private final ca<T>[] ju;
   private int size;

   public cf(ce var1) {
      this.jv = var1;
      this.size = 0;
      this.ju = (ca<T>[])E.a(ca.class, 64);
   }

   public boolean isEmpty() {
      return this.size == 0;
   }

   public ca<T> e(bT var1) {
      ca var2 = this.ju[this.size++];
      if (var2 == null) {
         var2 = new ca(ce.a(this.jv), ce.b(this.jv));
         this.ju[this.size - 1] = var2;
      }

      var2.a(ce.c(this.jv), ce.d(this.jv), var1, ce.e(this.jv));
      return var2;
   }

   public ca<T> dr() {
      return this.ju[this.size - 1];
   }

   public ca<T> ds() {
      return this.ju[--this.size];
   }
}
