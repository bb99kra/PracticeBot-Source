package nexus.libs.kyori.adventure.text.object;

import java.util.Objects;
import nexus.libs.kyori.adventure.internal.Internals;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class PlayerHeadObjectContentsImpl$ProfilePropertyImpl implements PlayerHeadObjectContents$ProfileProperty {
   private final String name;
   private final String value;
   @Nullable
   private final String signature;

   PlayerHeadObjectContentsImpl$ProfilePropertyImpl(@NotNull String var1, @NotNull String var2, @Nullable String var3) {
      this.name = var1;
      this.value = var2;
      this.signature = var3;
   }

   @NotNull
   @Override
   public String name() {
      return this.name;
   }

   @NotNull
   @Override
   public String value() {
      return this.value;
   }

   @Nullable
   @Override
   public String signature() {
      return this.signature;
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof PlayerHeadObjectContentsImpl$ProfilePropertyImpl)) {
         return false;
      } else {
         PlayerHeadObjectContentsImpl$ProfilePropertyImpl var2 = (PlayerHeadObjectContentsImpl$ProfilePropertyImpl)var1;
         return Objects.equals(this.name, var2.name) && Objects.equals(this.value, var2.value) && Objects.equals(this.signature, var2.signature);
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.name, this.value, this.signature);
   }

   @Override
   public String toString() {
      return Internals.toString(this);
   }
}
