package com.sheldera.practicebot.x;

import com.google.common.primitives.Doubles;
import team.unnamed.mocha.runtime.value.Value;

class hL implements Value {
   private Double bkF;
   private final String bkG;

   hL(String var1) {
      this.bkG = var1;
   }

   public boolean pY() {
      try {
         return Double.parseDouble(this.bkG) != 0.0;
      } catch (NumberFormatException var2) {
         return bkH.equalsIgnoreCase(this.bkG.trim()) || !this.bkG.isEmpty();
      }
   }

   public double pZ() {
      if (this.bkF == null) {
         this.bkF = Doubles.tryParse(this.bkG.trim());
      }

      return this.bkF;
   }

   public String qa() {
      return this.bkG;
   }
}
