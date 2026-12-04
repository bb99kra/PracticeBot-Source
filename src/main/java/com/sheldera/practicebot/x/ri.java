package com.sheldera.practicebot.x;

import java.util.UUID;

record ri(UUID cND, int cNE, int cNF, int cNG) {
   public UUID Da() {
      return this.cND;
   }

   public int Gp() {
      return this.cNE;
   }

   public int Gq() {
      return this.cNF;
   }

   public int Gr() {
      return this.cNG;
   }
}
