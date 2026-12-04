package com.sheldera.practicebot.x;

import java.util.Comparator;

public class w<T> extends x<T> {
   public static final Comparator<w<?>> as = (var0, var1) -> {
      double var2 = var0.ar - var1.ar;
      return var2 > 0.0 ? 1 : (var2 < 0.0 ? -1 : 0);
   };
   private double ar;

   public w(double[] var1, T var2, double var3) {
      super(var1, (T)var2);
      this.ar = var3;
   }

   public w(x<T> var1, double var2) {
      super(var1);
      this.ar = var2;
   }

   public w(w<T> var1) {
      super(var1);
      this.ar = var1.bb();
   }

   public void a(double[] var1, T var2, double var3) {
      System.arraycopy(var1, 0, this.bc(), 0, this.bc().length);
      this.a((T)var2, var3);
   }

   public void a(x<T> var1, double var2) {
      super.c((T)var1.ag());
      System.arraycopy(var1.bc(), 0, this.bc(), 0, this.bc().length);
      this.ar = var2;
   }

   public void a(T var1, double var2) {
      super.c((T)var1);
      this.ar = var2;
   }

   public void clear() {
      this.ar = Double.MAX_VALUE;
   }

   public double bb() {
      return this.ar;
   }

   public void b(double var1) {
      this.ar = var1;
   }

   @Override
   public String toString() {
      return super.toString() + " dist=" + this.ar;
   }
}
