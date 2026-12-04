package com.sheldera.practicebot.x;

import java.util.UUID;

record oh(UUID cvo, long cvp) {

   public UUID CA() {
      return this.cvo;
   }

   public long CB() {
      return this.cvp;
   }
}
