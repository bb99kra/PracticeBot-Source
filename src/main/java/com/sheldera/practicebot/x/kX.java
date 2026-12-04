package com.sheldera.practicebot.x;

import java.util.Objects;
import java.util.UUID;
import java.util.function.Consumer;

class kX {
   Consumer<Object> bzs;
   UUID uuid;

   public kX(UUID var1, Consumer<Object> var2) {
      this.uuid = var1;
      this.bzs = var2;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         kX var2 = (kX)var1;
         return Objects.equals(this.uuid, var2.uuid);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return 31 + (this.uuid == null ? 0 : this.uuid.hashCode());
   }
}
