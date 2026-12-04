package com.sheldera.practicebot.x;

public class cJ<T> {
   private final dj le = new dj();
   private y fd;

   void a(cF var1, y var2) {
      this.fd = var2;
      this.le.c(var1.dE());
   }

   boolean i(t<T> var1) {
      while (this.le.dX()) {
         cG var2 = this.le.dY();
         if (this.a(var2, var1)) {
            return true;
         }
      }

      return false;
   }

   private boolean a(cG var1, t<T> var2) {
      long[] var3 = var1.af();
      Object var4 = var1.ag();
      if (var4 instanceof cF) {
         cF var5 = (cF)var4;
         if (this.fd != null && !this.fd.a(var5.cP() + 1, var3)) {
            return false;
         }

         var2.h(var3);
         var2.i(var5);
      } else {
         if (this.fd != null && !this.fd.j(var3)) {
            return false;
         }

         var2.h(var3);
         var2.h(var4);
      }

      return true;
   }
}
