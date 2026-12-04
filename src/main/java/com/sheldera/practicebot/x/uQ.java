package com.sheldera.practicebot.x;

public final class uQ {
   private final boolean dsR;
   private final int dsS;
   private final int dsT;
   private final int dsU;
   private final int dsV;
   private final int dsW;
   private final int dsX;
   private final boolean dsY;
   private final boolean dsZ;
   private final boolean dta;
   private final boolean dtb;
   private final boolean dtc;
   private final boolean dtd;
   private final boolean dte;
   private final boolean dtf;
   private final boolean dtg;
   private final boolean dth;
   private final int dti;
   private final boolean dtj;

   public static uQ PW() {
      return new uQ(true, 2, 2, nM.bY(2), nM.bZ(2), nM.ca(2), nM.cb(2), true, true, true, true, true, true, true, true, true, true, 15, false);
   }

   public uQ(
      boolean var1,
      int var2,
      int var3,
      int var4,
      int var5,
      int var6,
      int var7,
      boolean var8,
      boolean var9,
      boolean var10,
      boolean var11,
      boolean var12,
      boolean var13,
      boolean var14,
      boolean var15,
      boolean var16,
      boolean var17,
      int var18,
      boolean var19
   ) {
      this.dsR = true;
      this.dsS = Math.max(0, Math.min(3, var2));
      this.dsT = Math.max(0, Math.min(3, var3));
      this.dsU = bX(var4);
      this.dsV = bX(var5);
      this.dsW = bX(var6);
      this.dsX = bX(var7);
      this.dsY = var8;
      this.dsZ = var9;
      this.dta = var10;
      this.dtb = var11;
      this.dtc = var12;
      this.dtd = var13;
      this.dte = var14;
      this.dtf = var15;
      this.dtg = var16;
      this.dth = var17;
      this.dti = Math.max(0, Math.min(100, var18));
      this.dtj = var19;
   }

   public uQ(uQ var1) {
      uQ var2 = var1 == null ? PW() : var1;
      this.dsR = var2.dsR;
      this.dsS = var2.dsS;
      this.dsT = var2.dsT;
      this.dsU = var2.dsU;
      this.dsV = var2.dsV;
      this.dsW = var2.dsW;
      this.dsX = var2.dsX;
      this.dsY = var2.dsY;
      this.dsZ = var2.dsZ;
      this.dta = var2.dta;
      this.dtb = var2.dtb;
      this.dtc = var2.dtc;
      this.dtd = var2.dtd;
      this.dte = var2.dte;
      this.dtf = var2.dtf;
      this.dtg = var2.dtg;
      this.dth = var2.dth;
      this.dti = var2.dti;
      this.dtj = var2.dtj;
   }

   public boolean isEnabled() {
      return this.dsR;
   }

   public int Pc() {
      return this.dsS;
   }

   public int Pd() {
      return this.dsT;
   }

   public int PX() {
      return this.dsU;
   }

   public int PY() {
      return this.dsV;
   }

   public int PZ() {
      return this.dsW;
   }

   public int Qa() {
      return this.dsX;
   }

   public boolean Qb() {
      return this.dsY;
   }

   public boolean Hx() {
      return this.dsZ;
   }

   public boolean Qc() {
      return this.dta;
   }

   public boolean Qd() {
      return this.dtb;
   }

   public boolean Qe() {
      return this.dtc;
   }

   public boolean Ph() {
      return this.dtd;
   }

   public boolean Qf() {
      return this.dte;
   }

   public boolean Qg() {
      return this.dtf;
   }

   public boolean Qh() {
      return this.dtg;
   }

   public boolean Qi() {
      return this.dth;
   }

   public int Qj() {
      return this.dti;
   }

   public boolean Qk() {
      return this.dtj;
   }

   private static int bX(int var0) {
      return Math.max(0, Math.min(100, var0));
   }
}
