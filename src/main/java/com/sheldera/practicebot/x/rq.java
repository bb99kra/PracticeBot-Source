package com.sheldera.practicebot.x;

import java.util.UUID;

record rq(UUID cPo, int cPp, int cPq, int cPr, UUID cPs, int cPt, int cPu, int cPv) {
   public UUID Da() {
      return this.cPo;
   }

   public int Gp() {
      return this.cPp;
   }

   public int Gq() {
      return this.cPq;
   }

   public int Gr() {
      return this.cPr;
   }

   public UUID IR() {
      return this.cPs;
   }

   public int IS() {
      return this.cPt;
   }

   public int IT() {
      return this.cPu;
   }

   public int IU() {
      return this.cPv;
   }
}
