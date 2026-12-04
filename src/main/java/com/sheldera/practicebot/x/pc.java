package com.sheldera.practicebot.x;

import java.util.Objects;

public record pc(pd cDt, pO cDu, pg cDv, pe cDw, pi cDx) {
   public pc(pd cDt, pO cDu, pg cDv, pe cDw, pi cDx) {
      Objects.requireNonNull(cDt, "directive");
      Objects.requireNonNull(cDv, "riskBand");
      Objects.requireNonNull(cDw, "healthAction");
      Objects.requireNonNull(cDx, "spacingAction");
      if (cDt == pd.EXECUTE_TECHNIQUE != (cDu != null)) {
         throw new IllegalArgumentException("only EXECUTE_TECHNIQUE decisions carry a technique");
      } else {
         this.cDt = cDt;
         this.cDu = cDu;
         this.cDv = cDv;
         this.cDw = cDw;
         this.cDx = cDx;
      }
   }

   public boolean EA() {
      return this.cDu != null;
   }

   public pd EB() {
      return this.cDt;
   }

   public pO EC() {
      return this.cDu;
   }

   public pg ED() {
      return this.cDv;
   }

   public pe EE() {
      return this.cDw;
   }

   public pi EF() {
      return this.cDx;
   }
}
