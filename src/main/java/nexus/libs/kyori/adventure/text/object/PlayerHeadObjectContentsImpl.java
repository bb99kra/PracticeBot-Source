package nexus.libs.kyori.adventure.text.object;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import nexus.libs.kyori.adventure.internal.Internals;
import nexus.libs.kyori.adventure.key.Key;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class PlayerHeadObjectContentsImpl implements PlayerHeadObjectContents {
   @Nullable
   private final String name;
   @Nullable
   private final UUID id;
   private final List<PlayerHeadObjectContents$ProfileProperty> properties;
   private final boolean hat;
   @Nullable
   private final Key texture;

   PlayerHeadObjectContentsImpl(
      @Nullable String var1, @Nullable UUID var2, @NotNull List<PlayerHeadObjectContents$ProfileProperty> var3, boolean var4, @Nullable Key var5
   ) {
      this.name = var1;
      this.id = var2;
      if (var3.isEmpty()) {
         this.properties = Collections.emptyList();
      } else {
         this.properties = Collections.unmodifiableList(new ArrayList<>(Objects.requireNonNull(var3, "properties")));
      }

      this.hat = var4;
      this.texture = var5;
   }

   @Nullable
   @Override
   public String name() {
      return this.name;
   }

   @Nullable
   @Override
   public UUID id() {
      return this.id;
   }

   @NotNull
   @Override
   public List<PlayerHeadObjectContents$ProfileProperty> profileProperties() {
      return this.properties;
   }

   @Override
   public boolean hat() {
      return this.hat;
   }

   @Nullable
   @Override
   public Key texture() {
      return this.texture;
   }

   @NotNull
   @Override
   public PlayerHeadObjectContents$Builder toBuilder() {
      return new PlayerHeadObjectContentsImpl$BuilderImpl(this);
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof PlayerHeadObjectContents)) {
         return false;
      } else {
         PlayerHeadObjectContentsImpl var2 = (PlayerHeadObjectContentsImpl)var1;
         return Objects.equals(this.name, var2.name)
            && Objects.equals(this.id, var2.id)
            && Objects.equals(this.properties, var2.properties)
            && this.hat == var2.hat
            && Objects.equals(this.texture, var2.texture);
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.name, this.id, this.properties, this.hat, this.texture);
   }

   @Override
   public String toString() {
      return Internals.toString(this);
   }
}
