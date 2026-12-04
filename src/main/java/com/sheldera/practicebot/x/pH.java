package com.sheldera.practicebot.x;

public record pH(boolean cET, boolean cEU, boolean cEV, boolean cEW, boolean cEX, boolean cEY) {
   public boolean FC() {
      return this.cET || this.cEU || this.cEV || this.cEW || this.cEX || this.cEY;
   }

   public boolean FD() {
      return this.cET;
   }

   public boolean FE() {
      return this.cEU;
   }

   public boolean FF() {
      return this.cEV;
   }

   public boolean FG() {
      return this.cEW;
   }

   public boolean FH() {
      return this.cEX;
   }

   public boolean FI() {
      return this.cEY;
   }
}
