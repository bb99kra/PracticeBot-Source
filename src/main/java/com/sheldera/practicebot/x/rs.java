package com.sheldera.practicebot.x;

import java.util.UUID;

record rs(int cPB, long cPC, UUID cPD, int cPE, int cPF, int cPG, int cPH) {
   public int IO() {
      return this.cPB;
   }

   public long IW() {
      return this.cPC;
   }

   public UUID Da() {
      return this.cPD;
   }

   public int IX() {
      return this.cPE;
   }

   public int IY() {
      return this.cPF;
   }

   public int IV() {
      return this.cPG;
   }

   public int IZ() {
      return this.cPH;
   }
}
