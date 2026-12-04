package nexus.libs.kyori.adventure.text.object;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import nexus.libs.kyori.adventure.key.Key;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class PlayerHeadObjectContentsImpl$BuilderImpl implements PlayerHeadObjectContents$Builder {
   @Nullable
   private String name;
   @Nullable
   private UUID id;
   private final List<PlayerHeadObjectContents$ProfileProperty> properties = new ArrayList<>();
   private boolean hat = true;
   @Nullable
   private Key texture;

   PlayerHeadObjectContentsImpl$BuilderImpl() {
   }

   PlayerHeadObjectContentsImpl$BuilderImpl(@NotNull PlayerHeadObjectContentsImpl var1) {
      this.name = PlayerHeadObjectContentsImpl.access$000(var1);
      this.id = PlayerHeadObjectContentsImpl.access$100(var1);
      this.properties.addAll(PlayerHeadObjectContentsImpl.access$200(var1));
      this.hat = PlayerHeadObjectContentsImpl.access$300(var1);
      this.texture = PlayerHeadObjectContentsImpl.access$400(var1);
   }

   @Override
   public PlayerHeadObjectContents$Builder name(@Nullable String var1) {
      this.name = var1;
      return this;
   }

   @Override
   public PlayerHeadObjectContents$Builder id(@Nullable UUID var1) {
      this.id = var1;
      return this;
   }

   @Override
   public PlayerHeadObjectContents$Builder profileProperty(PlayerHeadObjectContents$ProfileProperty var1) {
      this.properties.add(Objects.requireNonNull(var1, "property"));
      return this;
   }

   @Override
   public PlayerHeadObjectContents$Builder profileProperties(@NotNull Collection<PlayerHeadObjectContents$ProfileProperty> var1) {
      for (PlayerHeadObjectContents$ProfileProperty var3 : Objects.requireNonNull(var1, "properties")) {
         this.profileProperty(var3);
      }

      return this;
   }

   private void clearProfile() {
      this.name = null;
      this.id = null;
      this.properties.clear();
      this.texture = null;
   }

   @Override
   public PlayerHeadObjectContents$Builder skin(PlayerHeadObjectContents$SkinSource var1) {
      this.clearProfile();
      Objects.requireNonNull(var1, "skinSource").applySkinToPlayerHeadContents(this);
      return this;
   }

   @Override
   public PlayerHeadObjectContents$Builder hat(boolean var1) {
      this.hat = var1;
      return this;
   }

   @Override
   public PlayerHeadObjectContents$Builder texture(@Nullable Key var1) {
      this.texture = var1;
      return this;
   }

   @NotNull
   @Override
   public PlayerHeadObjectContents build() {
      return new PlayerHeadObjectContentsImpl(this.name, this.id, this.properties, this.hat, this.texture);
   }
}
