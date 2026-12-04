package com.sheldera.practicebot.x;

public class qS {
   public final double cLF;
   public final double cLG;
   public final long cLH;
   public final long cLI;
   public final long cLJ;
   public final long cLK;
   public final long cLL;
   public final long cLM;
   public final long cLN;
   public final int cLO;
   public final long cLP;
   public final long cLQ;
   public final int cLR;
   public final long cLS;
   public final long cLT;
   public final int cLU;

   public qS(double var1, double var3, long var5, long var7, long var9) {
      this(var1, var3, var5, var5, var7, var7, var9);
   }

   public qS(double var1, double var3, long var5, long var7, long var9, long var11, long var13) {
      this(var1, var3, var5, var7, var9, var11, var13, 0, 0L, 0L, 0, 0L, 0L, 0);
   }

   public qS(
      double var1,
      double var3,
      long var5,
      long var7,
      long var9,
      long var11,
      long var13,
      int var15,
      long var16,
      long var18,
      int var20,
      long var21,
      long var23,
      int var25
   ) {
      this.cLF = var1;
      this.cLG = var3;
      this.cLJ = ac(var5, var7);
      this.cLK = ad(var5, var7);
      this.cLL = ac(var9, var11);
      this.cLM = ad(var9, var11);
      this.cLH = this.cLK;
      this.cLI = this.cLM;
      this.cLN = Math.max(100L, var13);
      this.cLO = cK(var15);
      this.cLP = aa(var16, var18);
      this.cLQ = ab(var16, var18);
      this.cLR = cK(var20);
      this.cLS = aa(var21, var23);
      this.cLT = ab(var21, var23);
      this.cLU = cK(var25);
   }

   private static long ac(long var0, long var2) {
      long var4 = Math.max(1L, var0);
      long var6 = Math.max(1L, var2);
      return Math.min(var4, var6);
   }

   private static long ad(long var0, long var2) {
      long var4 = Math.max(1L, var0);
      long var6 = Math.max(1L, var2);
      return Math.max(var4, var6);
   }

   private static long aa(long var0, long var2) {
      long var4 = Math.max(0L, var0);
      long var6 = Math.max(0L, var2);
      return Math.min(var4, var6);
   }

   private static long ab(long var0, long var2) {
      long var4 = Math.max(0L, var0);
      long var6 = Math.max(0L, var2);
      return Math.max(var4, var6);
   }

   private static int cK(int var0) {
      return Math.max(0, Math.min(100, var0));
   }

   @Override
   public String toString() {
      return "DifficultyPreset{aggression="
         + this.cLF
         + ", place="
         + this.cLJ
         + "-"
         + this.cLK
         + ", break="
         + this.cLL
         + "-"
         + this.cLM
         + ", sword="
         + this.cLN
         + ", reaction="
         + this.cLO
         + "%/"
         + this.cLP
         + "-"
         + this.cLQ
         + ", miss="
         + this.cLR
         + "%/"
         + this.cLS
         + "-"
         + this.cLT
         + ", pearl-restraint="
         + this.cLU
         + "%}";
   }
}
