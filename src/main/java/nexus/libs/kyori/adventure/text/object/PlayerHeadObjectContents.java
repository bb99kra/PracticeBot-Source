package nexus.libs.kyori.adventure.text.object;

import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface PlayerHeadObjectContents extends ObjectContents {
   boolean DEFAULT_HAT = true;

   @Nullable
   String name();

   @Nullable
   UUID id();

   @NotNull
   List<PlayerHeadObjectContents$ProfileProperty> profileProperties();

   boolean hat();

   @Nullable
   Key texture();

   @Contract(
      value = "-> new",
      pure = true
   )
   @NotNull
   PlayerHeadObjectContents$Builder toBuilder();

   @Contract(
      value = "_, _ -> new",
      pure = true
   )
   static PlayerHeadObjectContents$ProfileProperty property(@NotNull String var0, @NotNull String var1) {
      return new PlayerHeadObjectContentsImpl$ProfilePropertyImpl(Objects.requireNonNull(var0, "name"), Objects.requireNonNull(var1, "value"), null);
   }

   @Contract(
      value = "_, _, _ -> new",
      pure = true
   )
   static PlayerHeadObjectContents$ProfileProperty property(@NotNull String var0, @NotNull String var1, @Nullable String var2) {
      return new PlayerHeadObjectContentsImpl$ProfilePropertyImpl(Objects.requireNonNull(var0, "name"), Objects.requireNonNull(var1, "value"), var2);
   }

   @NotNull
   @Override
   default Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(
         ExaminableProperty.of("name", this.name()),
         ExaminableProperty.of("id", this.id()),
         ExaminableProperty.of("profileProperties", this.profileProperties()),
         ExaminableProperty.of("hat", this.hat()),
         ExaminableProperty.of("texture", this.texture())
      );
   }
}
