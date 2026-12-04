package com.sheldera.practicebot.x;

class aS<T> {
   private final aV<T>[] gZ;
   private int size;

   public aS(aR var1, int var2) {
      this.ha = var1;
      this.size = 0;
      this.gZ = (aV<T>[])E.a(aV.class, var2);
   }

   public boolean isEmpty() {
      return this.size == 0;
   }

   public aV<T> b(aT<T> var1, long var2) {
      aV var4 = this.gZ[this.size++];
      if (var4 == null) {
         var4 = new aV();
         this.gZ[this.size - 1] = var4;
      }

      var4.a(aR.a(this.ha), aR.b(this.ha), var2, var1, aR.c(this.ha) && this.size == 1);
      return var4;
   }

   public aV<T> cC() {
      return this.gZ[this.size - 1];
   }

   public aV<T> cD() {
      return this.gZ[--this.size];
   }
}
