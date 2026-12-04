package com.sheldera.practicebot.x;

class cd<T> {
   private final bU<T>[] jo;
   private int size;

   public cd(cc var1) {
      this.jp = var1;
      this.size = 0;
      this.jo = (bU<T>[])E.a(bU.class, 64);
   }

   public boolean isEmpty() {
      return this.size == 0;
   }

   public bU<T> d(bT var1) {
      bU var2 = this.jo[this.size++];
      if (var2 == null) {
         var2 = new bU(cc.a(this.jp), cc.b(this.jp));
         this.jo[this.size - 1] = var2;
      }

      var2.b(var1, cc.c(this.jp));
      return var2;
   }

   public bU<T> dp() {
      return this.jo[this.size - 1];
   }

   public bU<T> dq() {
      return this.jo[--this.size];
   }
}
