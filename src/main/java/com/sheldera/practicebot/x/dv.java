package com.sheldera.practicebot.x;

public class dv<T> {
   private final dV mH = new dV();
   private y fd;

   void a(dr var1, y var2) {
      this.fd = var2;
      this.mH.b(var1.et());
   }

   boolean i(t<T> var1) {
      while (this.mH.dX()) {
         ds var2 = this.mH.eI();
         if (this.a(var2, var1)) {
            return true;
         }
      }

      return false;
   }

   private boolean a(ds var1, t<T> var2) {
      long[] var3 = var1.af();
      Object var4 = var1.ag();
      if (var4 instanceof dr) {
         dr var5 = (dr)var4;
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
