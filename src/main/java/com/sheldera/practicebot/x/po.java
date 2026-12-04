package com.sheldera.practicebot.x;

import java.util.Objects;

public record po(pO cEc, int cEd, int cEe, int cEf, int cEg, int cEh, int cEi, pm cEj) {
   public po(pO cEc, int cEd, int cEe, int cEf, int cEg, int cEh, int cEi, pm cEj) {
      Objects.requireNonNull(cEc, "technique");
      Objects.requireNonNull(cEj, "missKind");
      if (cEd >= 0 && cEe >= 0 && cEf >= 0 && cEg >= 0 && cEh >= 0) {
         this.cEc = cEc;
         this.cEd = cEd;
         this.cEe = cEe;
         this.cEf = cEf;
         this.cEg = cEg;
         this.cEh = cEh;
         this.cEi = cEi;
         this.cEj = cEj;
      } else {
         throw new IllegalArgumentException("timings cannot be negative");
      }
   }

   public int a(pp var1) {
      Objects.requireNonNull(var1, "stage");

      return switch (var1) {
         case REACTION -> this.cEd;
         case AIM -> this.cEe;
         case PEARL, BLOCK, RAIL, CART -> this.cEf + (this.cEj == pm.PLACEMENT_FUMBLE ? 2 : 0);
         case FIRE_OR_RELEASE -> this.cEg + (this.cEj == pm.LATE_RELEASE ? 2 : 0);
         case RECOVERY -> this.cEh;
      };
   }

   public boolean b(pp var1) {
      Objects.requireNonNull(var1, "stage");
      return this.cEj == pm.AIM_ABORT ? var1 == pp.REACTION || var1 == pp.RECOVERY : this.cEj != pm.PLACEMENT_FUMBLE || var1 != pp.CART;
   }

   public pO EC() {
      return this.cEc;
   }

   public int Fe() {
      return this.cEd;
   }

   public int Ff() {
      return this.cEe;
   }

   public int Fg() {
      return this.cEf;
   }

   public int Fh() {
      return this.cEg;
   }

   public int Fi() {
      return this.cEh;
   }

   public int Fj() {
      return this.cEi;
   }

   public pm Fk() {
      return this.cEj;
   }
}
