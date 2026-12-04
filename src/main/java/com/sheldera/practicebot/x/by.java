package com.sheldera.practicebot.x;

import java.util.Arrays;

public class by {
   private final double[] bK;
   private final double[] bL;

   public by(double[] var1, double[] var2) {
      this.bK = var1;
      this.bL = var2;
   }

   public by(double[] var1) {
      int var2 = var1.length >> 1;
      this.bK = new double[var2];
      this.bL = new double[var2];
      System.arraycopy(var1, 0, this.bK, 0, var2);
      System.arraycopy(var1, var2, this.bL, 0, var2);
   }

   public double[] u1() {
      return this.bK;
   }

   public double[] v0() {
      return this.bL;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 != null && var1 instanceof by) {
         by var2 = (by)var1;
         return Arrays.equals(this.bK, var2.bK) && Arrays.equals(this.bL, var2.bL);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Arrays.hashCode(this.bK) ^ Arrays.hashCode(this.bL);
   }

   @Override
   public String toString() {
      return "{" + Arrays.toString(this.bK) + "," + Arrays.toString(this.bL) + "}";
   }
}
