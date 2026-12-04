package com.sheldera.practicebot.x;

import org.bukkit.inventory.ItemStack;

public final class uO {
   private final String dsA;
   private final String dsB;
   private final String dsC;
   private final String dsD;
   private final String dsE;
   private final String dsF;
   private final String dsG;
   private final String dsH;
   private final String dsI;
   private final int dsJ;
   private final boolean dsK;
   private final boolean dsL;
   private final ItemStack dsM;
   private final uI dsN;
   private final uI dsO;
   private final uI dsP;
   private final uI dsQ;

   public uO(
      String var1,
      String var2,
      String var3,
      String var4,
      String var5,
      String var6,
      String var7,
      String var8,
      String var9,
      int var10,
      ItemStack var11,
      uI var12,
      uI var13,
      uI var14,
      uI var15
   ) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, true, true, var11, var12, var13, var14, var15);
   }

   public uO(
      String var1,
      String var2,
      String var3,
      String var4,
      String var5,
      String var6,
      String var7,
      String var8,
      String var9,
      int var10,
      boolean var11,
      boolean var12,
      ItemStack var13,
      uI var14,
      uI var15,
      uI var16,
      uI var17
   ) {
      this.dsA = var1;
      this.dsB = var2;
      this.dsC = var3;
      this.dsD = var4;
      this.dsE = var5;
      this.dsF = var6;
      this.dsG = var7;
      this.dsH = var8;
      this.dsI = var9;
      this.dsJ = var10;
      this.dsK = var11;
      this.dsL = var12;
      this.dsM = var13 != null ? var13.clone() : null;
      this.dsN = var14 != null ? new uI(var14) : uI.OU();
      this.dsO = var15 != null ? new uI(var15) : uI.OU();
      this.dsP = var16 != null ? new uI(var16) : uI.OU();
      this.dsQ = var17 != null ? new uI(var17) : uI.OU();
   }

   public uO(uO var1) {
      this(
         var1.dsA,
         var1.dsB,
         var1.dsC,
         var1.dsD,
         var1.dsE,
         var1.dsF,
         var1.dsG,
         var1.dsH,
         var1.dsI,
         var1.dsJ,
         var1.dsK,
         var1.dsL,
         var1.dsM,
         var1.dsN,
         var1.dsO,
         var1.dsP,
         var1.dsQ
      );
   }

   public String vY() {
      return this.dsB;
   }

   public String vZ() {
      return this.dsA;
   }

   public String wa() {
      return this.dsB;
   }

   public String wb() {
      return this.dsE;
   }

   public String wc() {
      return this.dsF;
   }

   public String wd() {
      return this.dsG;
   }

   public String we() {
      return this.dsH;
   }

   public String wf() {
      return this.dsC;
   }

   public String wg() {
      return this.dsD;
   }

   public String wi() {
      return this.dsI;
   }

   public int wj() {
      return this.dsJ;
   }

   public boolean uk() {
      return this.dsK;
   }

   public boolean ul() {
      return this.dsL;
   }

   public ItemStack wl() {
      return this.dsM != null ? this.dsM.clone() : null;
   }

   public uI PS() {
      return new uI(this.dsN);
   }

   public uI PT() {
      return new uI(this.dsO);
   }

   public uI PU() {
      return new uI(this.dsP);
   }

   public uI PV() {
      return new uI(this.dsQ);
   }
}
