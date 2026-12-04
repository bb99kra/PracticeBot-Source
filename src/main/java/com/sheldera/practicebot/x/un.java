package com.sheldera.practicebot.x;

import java.util.UUID;

public record un(UUID doG, String doH, String doI, String doJ) {
   public boolean CI() {
      return this.doI != null && !this.doI.isBlank();
   }

   public UUID hQ() {
      return this.doG;
   }

   public String name() {
      return this.doH;
   }

   public String texture() {
      return this.doI;
   }

   public String signature() {
      return this.doJ;
   }
}
