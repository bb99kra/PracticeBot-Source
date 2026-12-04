package com.sheldera.practicebot.x;

import java.util.UUID;

record pV(UUID cGa, int cGb, int cGc) {
   public UUID Da() {
      return this.cGa;
   }

   public int Gp() {
      return this.cGb;
   }

   public int Gr() {
      return this.cGc;
   }
}
