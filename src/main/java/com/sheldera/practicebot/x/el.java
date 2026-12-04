package com.sheldera.practicebot.x;

class el<T> {
   private final ee<T>[] py;
   private int size;

   public el(ek var1) {
      this.pz = var1;
      this.size = 0;
      this.py = (ee<T>[])E.a(ee.class, 64);
   }

   public boolean isEmpty() {
      return this.size == 0;
   }

   public boolean d(ec<T> var1) {
      var1.ae(ek.a(this.pz));
      ee var2 = this.py[this.size++];
      if (var2 == null) {
         var2 = new ee(ek.b(this.pz), ek.a(this.pz));
         this.py[this.size - 1] = var2;
      }

      var2.b(var1, ek.c(this.pz));
      return true;
   }

   public ee<T> fB() {
      return this.py[this.size - 1];
   }

   public ee<T> fC() {
      return this.py[--this.size];
   }
}
