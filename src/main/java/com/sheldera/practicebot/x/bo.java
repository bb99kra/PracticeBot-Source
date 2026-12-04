package com.sheldera.practicebot.x;

import java.util.Arrays;

public class bo<T> {
   private final double[] aM;
   private final double[] aN;
   private T value;

   public bo(double[] var1, double[] var2, T var3) {
      this.aM = var1;
      this.aN = var2;
      this.value = (T)var3;
   }

   public T value() {
      return this.value;
   }

   public double[] u1() {
      return this.aM;
   }

   public double[] v0() {
      return this.aN;
   }

   void c(T var1) {
      this.value = (T)var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (!(var1 instanceof bo)) {
         return false;
      } else {
         bo var2 = (bo)var1;
         return Arrays.equals(this.aM, var2.aM) && Arrays.equals(this.aN, var2.aN);
      }
   }

   @Override
   public int hashCode() {
      return Arrays.hashCode(this.aM) ^ Arrays.hashCode(this.aN);
   }

   @Override
   public String toString() {
      return "{" + Arrays.toString(this.aM) + "," + Arrays.toString(this.aN) + "} => " + this.value;
   }
}
