package com.sheldera.practicebot.x;

public record om(int cvI, int cvJ) {
   public int CS() {
      return this.cvI;
   }

   public int CT() {
      return this.cvJ;
   }
}
