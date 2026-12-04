package com.sheldera.practicebot.x;

public record op(int cwa, int cwb) {
   public int CS() {
      return this.cwa;
   }

   public int CT() {
      return this.cwb;
   }
}
