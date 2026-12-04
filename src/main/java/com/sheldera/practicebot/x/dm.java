package com.sheldera.practicebot.x;

public class dm {
   private final P<cG> ml = P.a(cG[]::new);
   private final O mm = O.aW();
   private final P<dn> mn = P.a(dn[]::new);
   private final Q<dn> mo = Q.c(null);
   private final Q<cG> mp = Q.c(cG::new);

   public static dm ea() {
      return new dm();
   }

   private dm() {
   }

   public cG[] c0(int var1) {
      return this.ml.an(var1);
   }

   public cG[] a(cG[] var1, int var2) {
      cG[] var3 = this.ml.an(var2);
      System.arraycopy(var1, 0, var3, 0, var1.length);
      this.ml.b(var1);
      return var3;
   }

   public long[] c1(int var1) {
      return this.mm.w(var1);
   }

   public long[] f(long[] var1, int var2) {
      long[] var3 = this.mm.w(var2);
      System.arraycopy(var1, 0, var3, 0, var1.length);
      this.mm.o(var1);
      return var3;
   }

   public dn[] d0(int var1) {
      return this.mn.an(var1);
   }

   public dn[] a(dn[] var1, int var2) {
      dn[] var3 = this.mn.an(var2);
      System.arraycopy(var1, 0, var3, 0, var1.length);
      this.mn.b(var1);
      return var3;
   }

   public void f(dn var1) {
      this.mm.o(var1.ef());
      if (var1.el()) {
         var1.er();
         this.ml.b(var1.eg());
      } else {
         this.mn.b(var1.eo());
      }

      var1.ep();
      this.mo.p(var1);
   }

   public dn a(cF var1, dn var2, boolean var3, dn var4, dh<?> var5) {
      dn var6 = this.mo.get();
      if (var6 != null) {
         var6.a(var1, var2, var3, var4);
         return var6;
      } else {
         return new dn(var1, var2, var3, var4, var5);
      }
   }

   public cG eb() {
      return this.mp.get();
   }

   void d(cG var1) {
      var1.b(0L, null, null);
      this.mp.p(var1);
   }
}
