package com.sheldera.practicebot.x;

import java.util.UUID;
import org.bukkit.entity.EntityType;

final class fK {
   private final String anE;
   private final String anF;
   private final EntityType anG;
   private final UUID anH;

   fK(UUID var1, String var2, String var3, EntityType var4) {
      this.anH = var1;
      this.anF = var2;
      this.anE = var3;
      this.anG = var4;
   }

   String displayName() {
      return this.anE;
   }

   String hO() {
      return this.anF;
   }

   EntityType hP() {
      return this.anG;
   }

   UUID hQ() {
      return this.anH;
   }
}
