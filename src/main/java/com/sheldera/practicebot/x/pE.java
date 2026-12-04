package com.sheldera.practicebot.x;

import java.util.Objects;

public record pE(pF cEH, pO cEI, pD cEJ, pJ cEK) {
   public pE(pF cEH, pO cEI, pD cEJ, pJ cEK) {
      Objects.requireNonNull(cEH, "directive");
      Objects.requireNonNull(cEJ, "reason");
      Objects.requireNonNull(cEK, "recovery");
      if ((cEH == pF.START || cEH == pF.CONTINUE || cEH == pF.COMPLETE || cEH == pF.RECOVER || cEH == pF.YIELD_SURVIVAL) && cEI == null) {
         throw new IllegalArgumentException(cEH + " requires a technique");
      } else {
         this.cEH = cEH;
         this.cEI = cEI;
         this.cEJ = cEJ;
         this.cEK = cEK;
      }
   }

   public pF Fr() {
      return this.cEH;
   }

   public pO EC() {
      return this.cEI;
   }

   public pD Fs() {
      return this.cEJ;
   }

   public pJ Ft() {
      return this.cEK;
   }
}
