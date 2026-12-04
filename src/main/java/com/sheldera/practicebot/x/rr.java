package com.sheldera.practicebot.x;

import java.util.UUID;

record rr(UUID cPw, int cPx, int cPy, int cPz, int cPA) {
   public UUID Da() {
      return this.cPw;
   }

   public int Gp() {
      return this.cPx;
   }

   public int Gq() {
      return this.cPy;
   }

   public int Gr() {
      return this.cPz;
   }

   public int IV() {
      return this.cPA;
   }
}
