package com.sheldera.practicebot.x;

class aB<T> {
   private final T<T>[] fJ;
   private int size;

   public aB(aA var1) {
      this.fK = var1;
      this.size = 0;
      this.fJ = (T<T>[])E.a(T.class, 64);
   }

   public boolean isEmpty() {
      return this.size == 0;
   }

   public T<T> d(S var1) {
      T var2 = this.fJ[this.size++];
      if (var2 == null) {
         var2 = new T(aA.a(this.fK), aA.b(this.fK));
         this.fJ[this.size - 1] = var2;
      }

      var2.b(var1, aA.c(this.fK));
      return var2;
   }

   public T<T> ch() {
      return this.fJ[this.size - 1];
   }

   public T<T> ci() {
      return this.fJ[--this.size];
   }
}
