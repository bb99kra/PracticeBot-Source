package com.sheldera.practicebot.x;

class aD<T> {
   private final Y<T>[] fP;
   private int size;

   public aD(aC var1) {
      this.fQ = var1;
      this.size = 0;
      this.fP = (Y<T>[])E.a(Y.class, 64);
   }

   public boolean isEmpty() {
      return this.size == 0;
   }

   public Y<T> e(S var1) {
      Y var2 = this.fP[this.size++];
      if (var2 == null) {
         var2 = new Y(aC.a(this.fQ), aC.b(this.fQ));
         this.fP[this.size - 1] = var2;
      }

      var2.a(aC.c(this.fQ), aC.d(this.fQ), var1, aC.e(this.fQ));
      return var2;
   }

   public Y<T> ck() {
      return this.fP[this.size - 1];
   }

   public Y<T> cl() {
      return this.fP[--this.size];
   }
}
