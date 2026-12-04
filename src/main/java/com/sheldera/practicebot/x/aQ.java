package com.sheldera.practicebot.x;

class aQ<T> {
   private final aU<T>[] gR;
   private int size;

   public aQ(aP var1, int var2) {
      this.gS = var1;
      this.size = 0;
      this.gR = (aU<T>[])E.a(aU.class, var2);
   }

   public boolean isEmpty() {
      return this.size == 0;
   }

   public aU<T> a(aT<T> var1, long var2) {
      aU var4 = this.gR[this.size++];
      if (var4 == null) {
         var4 = new aU();
         this.gR[this.size - 1] = var4;
      }

      var4.a(aP.a(this.gS), aP.b(this.gS), var2, var1);
      return var4;
   }

   public aU<T> cA() {
      return this.gR[this.size - 1];
   }

   public aU<T> cB() {
      return this.gR[--this.size];
   }
}
