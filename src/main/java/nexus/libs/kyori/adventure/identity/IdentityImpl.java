package nexus.libs.kyori.adventure.identity;

import java.util.UUID;
import nexus.libs.kyori.adventure.internal.Internals;
import nexus.libs.kyori.examination.Examinable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class IdentityImpl implements Identity, Examinable {
   private final UUID uuid;

   IdentityImpl(UUID var1) {
      this.uuid = var1;
   }

   @NotNull
   @Override
   public UUID uuid() {
      return this.uuid;
   }

   @Override
   public String toString() {
      return Internals.toString(this);
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof Identity)) {
         return false;
      } else {
         Identity var2 = (Identity)var1;
         return this.uuid.equals(var2.uuid());
      }
   }

   @Override
   public int hashCode() {
      return this.uuid.hashCode();
   }
}
