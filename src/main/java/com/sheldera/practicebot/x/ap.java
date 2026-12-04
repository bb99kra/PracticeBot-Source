package com.sheldera.practicebot.x;

public class ap<T> extends am<T> {
   private final long[] e1;
   private final ab<T> f0;
   private final int f1;

   protected ap(ab<T> var1, ac<T> var2, f0 var3) {
      super(var1, var2.bn(), var3);
      this.f1 = var2.bn();
      this.f0 = var1;
      this.e1 = new long[this.f1];
   }

   public ap<T> b(double var1, double... var3) {
      this.bv.a(var3, this.e1);
      this.f0.a(var1, this.e1);
      return this;
   }
}
