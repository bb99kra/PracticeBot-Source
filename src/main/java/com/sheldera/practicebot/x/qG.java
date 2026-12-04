package com.sheldera.practicebot.x;

import java.util.UUID;

record qG(UUID cKf, String cKg) {
   public UUID uuid() {
      return this.cKf;
   }

   public String name() {
      return this.cKg;
   }
}
