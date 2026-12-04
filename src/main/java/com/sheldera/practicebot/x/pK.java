package com.sheldera.practicebot.x;

import java.util.Objects;

public record pK(pO cEZ, pI cFa, long cFb, long cFc, pH cFd) {
   public pK(pO cEZ, pI cFa, long cFb, long cFc, pH cFd) {
      Objects.requireNonNull(cEZ, "technique");
      Objects.requireNonNull(cFa, "progress");
      Objects.requireNonNull(cFd, "effects");
      if (cFb >= 0L && cFc >= cFb) {
         this.cEZ = cEZ;
         this.cFa = cFa;
         this.cFb = cFb;
         this.cFc = cFc;
         this.cFd = cFd;
      } else {
         throw new IllegalArgumentException("invalid sequence time window");
      }
   }

   public boolean FJ() {
      return this.cFa.ordinal() >= pI.FIRST_VISIBLE_ACTION.ordinal() || this.cFd.FC();
   }

   public pO EC() {
      return this.cEZ;
   }

   public pI FK() {
      return this.cFa;
   }

   public long FL() {
      return this.cFb;
   }

   public long FM() {
      return this.cFc;
   }

   public pH FN() {
      return this.cFd;
   }
}
