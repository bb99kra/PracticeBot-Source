package com.sheldera.practicebot.x;

public record pf(int cDy, int cDz, int cDA, int cDB, int cDC, boolean cDD, boolean cDE, boolean cDF) {
   public pf(int cDy, int cDz, int cDA, int cDB, int cDC, boolean cDD, boolean cDE, boolean cDF) {
      if (cDy >= 0 && cDz >= 0 && cDA >= 0 && cDB >= 0 && cDC >= 0) {
         this.cDy = cDy;
         this.cDz = cDz;
         this.cDA = cDA;
         this.cDB = cDB;
         this.cDC = cDC;
         this.cDD = cDD;
         this.cDE = cDE;
         this.cDF = cDF;
      } else {
         throw new IllegalArgumentException("resource counts cannot be negative");
      }
   }

   public pf(int var1, int var2, int var3, int var4, boolean var5, boolean var6, boolean var7) {
      this(var1, var2, var3, var4, 64, var5, var6, var7);
   }

   public int EG() {
      return this.cDy;
   }

   public int EH() {
      return this.cDz;
   }

   public int EI() {
      return this.cDA;
   }

   public int EJ() {
      return this.cDB;
   }

   public int EK() {
      return this.cDC;
   }

   public boolean EL() {
      return this.cDD;
   }

   public boolean EM() {
      return this.cDE;
   }

   public boolean EN() {
      return this.cDF;
   }
}
