package com.sheldera.practicebot.x;

public class bn<T> extends bo<T> {
   private double ar;

   public bn(double[] var1, double[] var2, T var3, double var4) {
      super(var1, var2, (T)var3);
      this.ar = var4;
   }

   void b(T var1, double var2) {
      this.c((T)var1);
      this.ar = var2;
   }

   public double bb() {
      return this.ar;
   }

   @Override
   public String toString() {
      return super.toString() + " dist=" + this.ar;
   }
}
