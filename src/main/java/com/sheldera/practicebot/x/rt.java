package com.sheldera.practicebot.x;

import java.util.UUID;

record rt(int cPI, long cPJ, UUID cPK, int cPL, int cPM, int cPN, int cPO, int cPP) {
   public int IO() {
      return this.cPI;
   }

   public long IW() {
      return this.cPJ;
   }

   public UUID Da() {
      return this.cPK;
   }

   public int IX() {
      return this.cPL;
   }

   public int Ja() {
      return this.cPM;
   }

   public int IY() {
      return this.cPN;
   }

   public int IV() {
      return this.cPO;
   }

   public int Ig() {
      return this.cPP;
   }
}
