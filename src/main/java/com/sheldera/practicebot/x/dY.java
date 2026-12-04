package com.sheldera.practicebot.x;

public class dY {
   private final P<ds> nU = P.a(ds[]::new);
   private final M nV = M.aV();
   private final P<dZ> nW = P.a(dZ[]::new);
   private final Q<dZ> nX = Q.c(null);

   public static dY eJ() {
      return new dY();
   }

   private dY() {
   }

   public ds[] n0(int var1) {
      return this.nU.am(var1);
   }

   public ds[] a(ds[] var1, int var2) {
      return this.nU.a(var1, var2);
   }

   public long[][] n1(int var1) {
      return this.nV.ar(var1);
   }

   public long[][] a(long[][] var1, int var2) {
      return this.nV.a(var1, var2);
   }

   public dZ[] o0(int var1) {
      return this.nW.am(var1);
   }

   public dZ[] a(dZ[] var1, int var2) {
      return this.nW.a(var1, var2);
   }

   public void e(dZ var1) {
      this.nV.b(var1.eL());
      if (var1.el()) {
         var1.er();
         this.nU.c(var1.eM());
      } else {
         this.nW.c(var1.eS());
      }

      var1.ep();
      this.nX.p(var1);
   }

   public dZ a(dr var1, dZ var2, boolean var3, dZ var4, dT<?> var5) {
      dZ var6 = this.nX.get();
      if (var6 != null) {
         var6.a(var1, var2, var3, var4);
         return var6;
      } else {
         return new dZ(var1, var2, var3, var4, var5);
      }
   }
}
