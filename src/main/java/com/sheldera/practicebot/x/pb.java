package com.sheldera.practicebot.x;

import java.util.Objects;

public record pb(int cDo, int cDp, pf cDq, pj cDr, pa cDs) {
   public pb(int cDo, int cDp, pf cDq, pj cDr, pa cDs) {
      cDo = oY.cx(cDo);
      cDp = oY.cx(cDp);
      Objects.requireNonNull(cDq, "resources");
      Objects.requireNonNull(cDr, "terrain");
      Objects.requireNonNull(cDs, "combat");
      this.cDo = cDo;
      this.cDp = cDp;
      this.cDq = cDq;
      this.cDr = cDr;
      this.cDs = cDs;
   }

   public int skillLevel() {
      return this.cDo;
   }

   public int aggression() {
      return this.cDp;
   }

   public pf Ex() {
      return this.cDq;
   }

   public pj Ey() {
      return this.cDr;
   }

   public pa Ez() {
      return this.cDs;
   }
}
