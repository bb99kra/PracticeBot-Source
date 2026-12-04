package nexus.libs.kyori.adventure.text.event;

import java.util.Objects;
import java.util.UUID;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.internal.Internals;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.key.Keyed;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.examination.Examinable;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.ScheduledForRemoval;

public final class HoverEvent$ShowEntity implements Examinable {
   private final Key type;
   private final UUID id;
   private final Component name;

   @NotNull
   public static HoverEvent$ShowEntity showEntity(@NotNull Key var0, @NotNull UUID var1) {
      return showEntity(var0, var1, null);
   }

   @Deprecated
   @ScheduledForRemoval(
      inVersion = "5.0.0"
   )
   @NotNull
   public static HoverEvent$ShowEntity of(@NotNull Key var0, @NotNull UUID var1) {
      return of(var0, var1, null);
   }

   @NotNull
   public static HoverEvent$ShowEntity showEntity(@NotNull Keyed var0, @NotNull UUID var1) {
      return showEntity(var0, var1, null);
   }

   @Deprecated
   @ScheduledForRemoval(
      inVersion = "5.0.0"
   )
   @NotNull
   public static HoverEvent$ShowEntity of(@NotNull Keyed var0, @NotNull UUID var1) {
      return of(var0, var1, null);
   }

   @NotNull
   public static HoverEvent$ShowEntity showEntity(@NotNull Key var0, @NotNull UUID var1, @Nullable Component var2) {
      return new HoverEvent$ShowEntity(Objects.requireNonNull(var0, "type"), Objects.requireNonNull(var1, "id"), var2);
   }

   @Deprecated
   @ScheduledForRemoval(
      inVersion = "5.0.0"
   )
   @NotNull
   public static HoverEvent$ShowEntity of(@NotNull Key var0, @NotNull UUID var1, @Nullable Component var2) {
      return new HoverEvent$ShowEntity(Objects.requireNonNull(var0, "type"), Objects.requireNonNull(var1, "id"), var2);
   }

   @NotNull
   public static HoverEvent$ShowEntity showEntity(@NotNull Keyed var0, @NotNull UUID var1, @Nullable Component var2) {
      return new HoverEvent$ShowEntity(Objects.requireNonNull(var0, "type").key(), Objects.requireNonNull(var1, "id"), var2);
   }

   @Deprecated
   @ScheduledForRemoval(
      inVersion = "5.0.0"
   )
   @NotNull
   public static HoverEvent$ShowEntity of(@NotNull Keyed var0, @NotNull UUID var1, @Nullable Component var2) {
      return new HoverEvent$ShowEntity(Objects.requireNonNull(var0, "type").key(), Objects.requireNonNull(var1, "id"), var2);
   }

   private HoverEvent$ShowEntity(@NotNull Key var1, @NotNull UUID var2, @Nullable Component var3) {
      this.type = var1;
      this.id = var2;
      this.name = var3;
   }

   @NotNull
   public Key type() {
      return this.type;
   }

   @NotNull
   public HoverEvent$ShowEntity type(@NotNull Key var1) {
      return Objects.requireNonNull(var1, "type").equals(this.type) ? this : new HoverEvent$ShowEntity(var1, this.id, this.name);
   }

   @NotNull
   public HoverEvent$ShowEntity type(@NotNull Keyed var1) {
      return this.type(Objects.requireNonNull(var1, "type").key());
   }

   @NotNull
   public UUID id() {
      return this.id;
   }

   @NotNull
   public HoverEvent$ShowEntity id(@NotNull UUID var1) {
      return Objects.requireNonNull(var1).equals(this.id) ? this : new HoverEvent$ShowEntity(this.type, var1, this.name);
   }

   @Nullable
   public Component name() {
      return this.name;
   }

   @NotNull
   public HoverEvent$ShowEntity name(@Nullable Component var1) {
      return Objects.equals(var1, this.name) ? this : new HoverEvent$ShowEntity(this.type, this.id, var1);
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         HoverEvent$ShowEntity var2 = (HoverEvent$ShowEntity)var1;
         return this.type.equals(var2.type) && this.id.equals(var2.id) && Objects.equals(this.name, var2.name);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      int var1 = this.type.hashCode();
      var1 = 31 * var1 + this.id.hashCode();
      return 31 * var1 + Objects.hashCode(this.name);
   }

   @NotNull
   @Override
   public Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(ExaminableProperty.of("type", this.type), ExaminableProperty.of("id", this.id), ExaminableProperty.of("name", this.name));
   }

   @Override
   public String toString() {
      return Internals.toString(this);
   }
}
