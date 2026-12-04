package com.sheldera.practicebot.x;

import java.util.Arrays;

public class br<T> extends bp<T> {
   private final long[] aZ;
   private final long[] bA;
   private final ag<T> bB;
   private final double[] bC;
   private final double[] bD;
   private final boolean bE;

   protected br(ag<T> var1, int var2, h1 var3, boolean var4) {
      super(var1, var2, var3);
      this.bB = var1;
      this.bC = new double[var2];
      Arrays.fill(this.bC, Double.NEGATIVE_INFINITY);
      this.bD = new double[var2];
      Arrays.fill(this.bD, Double.POSITIVE_INFINITY);
      this.bE = var4;
      this.aZ = new long[var2 * 2];
      this.bA = new long[var2 * 2];
   }

   public br<T> m(double[] var1, double[] var2) {
      if (this.bE) {
         this.aQ.a(this.bC, var1, this.aZ);
         this.aQ.a(var2, this.bD, this.bA);
      } else {
         this.aQ.a(var1, var1, this.aZ);
         this.aQ.a(var2, var2, this.bA);
      }

      this.bB.f(this.aZ, this.bA);
      return this;
   }
}
