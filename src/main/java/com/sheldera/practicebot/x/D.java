package com.sheldera.practicebot.x;

import java.util.Arrays;

public final class D {
   private final int dE;
   public int dF;
   public int dG;
   public int dH;
   public int dI;
   public int dJ;
   public long dK;
   public int dL;
   public int[] dM;
   public int[] dN = new int[64];
   public int[] dO = new int[64];
   public int[] dP = new int[32];

   public D() {
      this(64);
   }

   public D(int var1) {
      this.dE = var1;
      this.dM = new int[var1];
   }

   @Override
   public String toString() {
      K var1 = new K();
      var1.c("  nNodes = " + this.dF);
      var1.c("  avgNodeDepth = " + (double)this.dL / this.dF);
      var1.c("  AHC=" + this.dG + "  NI=" + this.dI + "  nNtNodes=" + this.dH);
      double var2 = this.a(var1);
      var1.c("  avgPostLen = " + var2 + " (" + (this.dE - var2) + ")");
      return var1.toString();
   }

   public String aK() {
      K var1 = new K();
      var1.c("  infixLen      = " + Arrays.toString(this.dN));
      var1.c("  nodeSizeLog   = " + Arrays.toString(this.dP));
      var1.c("  nodeDepthHist = " + Arrays.toString(this.dO));
      var1.c("  depthHist     = " + Arrays.toString(this.dM));
      return var1.toString();
   }

   public double a(K var1) {
      long var2 = 0L;
      int var4 = 0;

      for (int var5 = 0; var5 < this.dE; var5++) {
         if (var1 != null) {
         }

         var2 += (long)(this.dE - var5) * this.dM[var5];
         var4 += this.dM[var5];
      }

      return (double)var2 / var4;
   }

   public int aL() {
      return this.dF;
   }

   public int aM() {
      return this.dG;
   }

   public int aN() {
      return this.dH;
   }

   public int aO() {
      return this.dI;
   }

   public long aP() {
      return this.dK;
   }

   public int bo() {
      return this.dE;
   }
}
