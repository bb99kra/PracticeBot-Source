package nexus.libs.kyori.adventure.text.object;

import java.util.Collections;
import java.util.Objects;
import java.util.UUID;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.examination.Examinable;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface ObjectContents extends Examinable {
   @Contract(
      value = "_, _ -> new",
      pure = true
   )
   @NotNull
   static SpriteObjectContents sprite(@NotNull Key var0, @NotNull Key var1) {
      return new SpriteObjectContentsImpl(Objects.requireNonNull(var0, "atlas"), Objects.requireNonNull(var1, "sprite"));
   }

   @Contract(
      value = "_ -> new",
      pure = true
   )
   @NotNull
   static SpriteObjectContents sprite(@NotNull Key var0) {
      return new SpriteObjectContentsImpl(SpriteObjectContents.DEFAULT_ATLAS, Objects.requireNonNull(var0, "sprite"));
   }

   @Contract(
      value = "-> new",
      pure = true
   )
   static PlayerHeadObjectContents$Builder playerHead() {
      return new PlayerHeadObjectContentsImpl$BuilderImpl();
   }

   @Contract(
      value = "_ -> new",
      pure = true
   )
   @NotNull
   static PlayerHeadObjectContents playerHead(@NotNull String var0) {
      return new PlayerHeadObjectContentsImpl(var0, null, Collections.emptyList(), true, null);
   }

   @Contract(
      value = "_ -> new",
      pure = true
   )
   @NotNull
   static PlayerHeadObjectContents playerHead(@NotNull UUID var0) {
      return new PlayerHeadObjectContentsImpl(null, var0, Collections.emptyList(), true, null);
   }

   @Contract(
      value = "_ -> new",
      pure = true
   )
   @NotNull
   static PlayerHeadObjectContents playerHead(PlayerHeadObjectContents$SkinSource var0) {
      return playerHead().skin(var0).build();
   }
}
