package com.sheldera.practicebot.x;

public final class uL {
   private final boolean drN;
   private final boolean drO;
   private final boolean drP;
   private final boolean drQ;
   private final boolean drR;
   private final boolean drS;
   private final int drT;
   private final int drU;
   private final int drV;
   private final int drW;
   private final boolean drX;
   private final double drY;
   private final int drZ;

   public uL(boolean var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6, int var7, int var8, int var9, int var10) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, true, 4.5, 2);
   }

   public uL(
      boolean var1,
      boolean var2,
      boolean var3,
      boolean var4,
      boolean var5,
      boolean var6,
      int var7,
      int var8,
      int var9,
      int var10,
      boolean var11,
      double var12,
      int var14
   ) {
      this.drN = var1;
      this.drO = var2;
      this.drP = var3;
      this.drQ = var4;
      this.drR = var5;
      this.drS = var6;
      this.drT = var7;
      this.drU = var8;
      this.drV = var9;
      this.drW = var10;
      this.drX = var11;
      this.drY = Math.max(1.0, Math.min(10.0, Math.round(var12 * 2.0) / 2.0));
      this.drZ = Math.max(0, Math.min(3, var14));
   }

   public uL(uL var1) {
      this(var1.drN, var1.drO, var1.drP, var1.drQ, var1.drR, var1.drS, var1.drT, var1.drU, var1.drV, var1.drW, var1.drX, var1.drY, var1.drZ);
   }

   public boolean PF() {
      return this.drN;
   }

   public boolean PG() {
      return this.drO;
   }

   public boolean PH() {
      return this.drP;
   }

   public boolean PI() {
      return this.drQ;
   }

   public boolean PJ() {
      return this.drR;
   }

   public boolean PK() {
      return this.drS;
   }

   public int PL() {
      return this.drT;
   }

   public int Pd() {
      return this.drU;
   }

   public int PM() {
      return this.drV;
   }

   public int PN() {
      return this.drW;
   }

   public boolean PO() {
      return this.drX;
   }

   public double PP() {
      return this.drY;
   }

   public int PQ() {
      return this.drZ;
   }
}
