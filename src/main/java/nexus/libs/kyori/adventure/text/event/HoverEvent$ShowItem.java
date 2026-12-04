package nexus.libs.kyori.adventure.text.event;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.internal.Internals;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.key.Keyed;
import nexus.libs.kyori.adventure.nbt.api.BinaryTagHolder;
import nexus.libs.kyori.examination.Examinable;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.ScheduledForRemoval;

public final class HoverEvent$ShowItem implements Examinable {
   private final Key item;
   private final int count;
   @Nullable
   private final BinaryTagHolder nbt;
   private final Map<Key, DataComponentValue> dataComponents;

   @NotNull
   public static HoverEvent$ShowItem showItem(@NotNull Key var0, int var1) {
      return showItem(var0, var1, Collections.emptyMap());
   }

   @Deprecated
   @ScheduledForRemoval(
      inVersion = "5.0.0"
   )
   @NotNull
   public static HoverEvent$ShowItem of(@NotNull Key var0, int var1) {
      return showItem(var0, var1, Collections.emptyMap());
   }

   @NotNull
   public static HoverEvent$ShowItem showItem(@NotNull Keyed var0, int var1) {
      return showItem(var0, var1, Collections.emptyMap());
   }

   @Deprecated
   @ScheduledForRemoval(
      inVersion = "5.0.0"
   )
   @NotNull
   public static HoverEvent$ShowItem of(@NotNull Keyed var0, int var1) {
      return of(var0, var1, null);
   }

   @Deprecated
   @NotNull
   public static HoverEvent$ShowItem showItem(@NotNull Key var0, int var1, @Nullable BinaryTagHolder var2) {
      return new HoverEvent$ShowItem(Objects.requireNonNull(var0, "item"), var1, var2, Collections.emptyMap());
   }

   @Deprecated
   @ScheduledForRemoval(
      inVersion = "5.0.0"
   )
   @NotNull
   public static HoverEvent$ShowItem of(@NotNull Key var0, int var1, @Nullable BinaryTagHolder var2) {
      return new HoverEvent$ShowItem(Objects.requireNonNull(var0, "item"), var1, var2, Collections.emptyMap());
   }

   @Deprecated
   @NotNull
   public static HoverEvent$ShowItem showItem(@NotNull Keyed var0, int var1, @Nullable BinaryTagHolder var2) {
      return new HoverEvent$ShowItem(Objects.requireNonNull(var0, "item").key(), var1, var2, Collections.emptyMap());
   }

   @Deprecated
   @ScheduledForRemoval(
      inVersion = "5.0.0"
   )
   @NotNull
   public static HoverEvent$ShowItem of(@NotNull Keyed var0, int var1, @Nullable BinaryTagHolder var2) {
      return new HoverEvent$ShowItem(Objects.requireNonNull(var0, "item").key(), var1, var2, Collections.emptyMap());
   }

   @NotNull
   public static HoverEvent$ShowItem showItem(@NotNull Keyed var0, int var1, @NotNull Map<Key, ? extends DataComponentValue> var2) {
      return new HoverEvent$ShowItem(Objects.requireNonNull(var0, "item").key(), var1, null, var2);
   }

   private HoverEvent$ShowItem(@NotNull Key var1, int var2, @Nullable BinaryTagHolder var3, @NotNull Map<Key, ? extends DataComponentValue> var4) {
      this.item = var1;
      this.count = var2;
      this.nbt = var3;
      this.dataComponents = Collections.unmodifiableMap(new HashMap<>(var4));
   }

   @NotNull
   public Key item() {
      return this.item;
   }

   @NotNull
   public HoverEvent$ShowItem item(@NotNull Key var1) {
      return Objects.requireNonNull(var1, "item").equals(this.item) ? this : new HoverEvent$ShowItem(var1, this.count, this.nbt, this.dataComponents);
   }

   public int count() {
      return this.count;
   }

   @NotNull
   public HoverEvent$ShowItem count(int var1) {
      return var1 == this.count ? this : new HoverEvent$ShowItem(this.item, var1, this.nbt, this.dataComponents);
   }

   @Deprecated
   @Nullable
   public BinaryTagHolder nbt() {
      return this.nbt;
   }

   @Deprecated
   @NotNull
   public HoverEvent$ShowItem nbt(@Nullable BinaryTagHolder var1) {
      return Objects.equals(var1, this.nbt) ? this : new HoverEvent$ShowItem(this.item, this.count, var1, Collections.emptyMap());
   }

   @NotNull
   public Map<Key, DataComponentValue> dataComponents() {
      return this.dataComponents;
   }

   @NotNull
   public HoverEvent$ShowItem dataComponents(@NotNull Map<Key, DataComponentValue> var1) {
      return Objects.equals(this.dataComponents, var1)
         ? this
         : new HoverEvent$ShowItem(this.item, this.count, null, var1.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(new HashMap<>(var1)));
   }

   @NotNull
   public <V extends DataComponentValue> Map<Key, V> dataComponentsAs(@NotNull Class<V> var1) {
      if (this.dataComponents.isEmpty()) {
         return Collections.emptyMap();
      } else {
         HashMap var2 = new HashMap(this.dataComponents.size());

         for (Entry var4 : this.dataComponents.entrySet()) {
            var2.put((Key)var4.getKey(), DataComponentValueConverterRegistry.convert(var1, (Key)var4.getKey(), (DataComponentValue)var4.getValue()));
         }

         return Collections.unmodifiableMap(var2);
      }
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         HoverEvent$ShowItem var2 = (HoverEvent$ShowItem)var1;
         return this.item.equals(var2.item)
            && this.count == var2.count
            && Objects.equals(this.nbt, var2.nbt)
            && Objects.equals(this.dataComponents, var2.dataComponents);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      int var1 = this.item.hashCode();
      var1 = 31 * var1 + Integer.hashCode(this.count);
      var1 = 31 * var1 + Objects.hashCode(this.nbt);
      return 31 * var1 + Objects.hashCode(this.dataComponents);
   }

   @NotNull
   @Override
   public Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(
         ExaminableProperty.of("item", this.item),
         ExaminableProperty.of("count", this.count),
         ExaminableProperty.of("nbt", this.nbt),
         ExaminableProperty.of("dataComponents", this.dataComponents)
      );
   }

   @Override
   public String toString() {
      return Internals.toString(this);
   }
}
