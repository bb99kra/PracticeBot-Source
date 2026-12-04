package com.sheldera.practicebot.x;

public class az<T> extends aw<T> {
   private final long[] u0;
   private final ab<T> u1;

   protected az(ab<T> var1, ac<T> var2, f0 var3) {
      super(var1, var2.bn() - 1, var3);
      this.u1 = var1;
      this.u0 = new long[this.p1 + 1];
   }

   public az<T> d(double var1, double... var3) {
      this.p0.a(var3, this.u0);
      this.u1.a(var1, this.u0);
      return this;
   }
}
