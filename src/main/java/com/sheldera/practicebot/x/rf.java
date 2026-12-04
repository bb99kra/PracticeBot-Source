package com.sheldera.practicebot.x;

import java.util.UUID;

record rf(UUID cNt, int cNu, int cNv, int cNw, int cNx, int cNy) {
   public UUID Da() {
      return this.cNt;
   }

   public int Gp() {
      return this.cNu;
   }

   public int Gq() {
      return this.cNv;
   }

   public int Gr() {
      return this.cNw;
   }

   public int If() {
      return this.cNx;
   }

   public int Ig() {
      return this.cNy;
   }
}
