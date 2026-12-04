package nexus.libs.kyori.adventure.text.event;

import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.internal.Internals;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.key.Keyed;
import nexus.libs.kyori.adventure.nbt.api.BinaryTagHolder;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.format.Style$Builder;
import nexus.libs.kyori.adventure.text.format.StyleBuilderApplicable;
import nexus.libs.kyori.adventure.text.renderer.ComponentRenderer;
import nexus.libs.kyori.examination.Examinable;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class HoverEvent<V> implements HoverEventSource<V>, StyleBuilderApplicable, Examinable {
   private final HoverEvent$Action<V> action;
   private final V value;

   @NotNull
   public static HoverEvent<Component> showText(@NotNull ComponentLike var0) {
      return showText(var0.asComponent());
   }

   @NotNull
   public static HoverEvent<Component> showText(@NotNull Component var0) {
      return new HoverEvent<>(HoverEvent$Action.SHOW_TEXT, var0);
   }

   @NotNull
   public static HoverEvent<HoverEvent$ShowItem> showItem(@NotNull Key var0, int var1) {
      return showItem(var0, var1, Collections.emptyMap());
   }

   @NotNull
   public static HoverEvent<HoverEvent$ShowItem> showItem(@NotNull Keyed var0, int var1) {
      return showItem(var0, var1, Collections.emptyMap());
   }

   @Deprecated
   @NotNull
   public static HoverEvent<HoverEvent$ShowItem> showItem(@NotNull Key var0, int var1, @Nullable BinaryTagHolder var2) {
      return showItem(HoverEvent$ShowItem.showItem(var0, var1, var2));
   }

   @Deprecated
   @NotNull
   public static HoverEvent<HoverEvent$ShowItem> showItem(@NotNull Keyed var0, int var1, @Nullable BinaryTagHolder var2) {
      return showItem(HoverEvent$ShowItem.showItem(var0, var1, var2));
   }

   @NotNull
   public static HoverEvent<HoverEvent$ShowItem> showItem(@NotNull Keyed var0, int var1, @NotNull Map<Key, ? extends DataComponentValue> var2) {
      return showItem(HoverEvent$ShowItem.showItem(var0, var1, var2));
   }

   @NotNull
   public static HoverEvent<HoverEvent$ShowItem> showItem(@NotNull HoverEvent$ShowItem var0) {
      return new HoverEvent<>(HoverEvent$Action.SHOW_ITEM, var0);
   }

   @NotNull
   public static HoverEvent<HoverEvent$ShowEntity> showEntity(@NotNull Key var0, @NotNull UUID var1) {
      return showEntity(var0, var1, null);
   }

   @NotNull
   public static HoverEvent<HoverEvent$ShowEntity> showEntity(@NotNull Keyed var0, @NotNull UUID var1) {
      return showEntity(var0, var1, null);
   }

   @NotNull
   public static HoverEvent<HoverEvent$ShowEntity> showEntity(@NotNull Key var0, @NotNull UUID var1, @Nullable Component var2) {
      return showEntity(HoverEvent$ShowEntity.of(var0, var1, var2));
   }

   @NotNull
   public static HoverEvent<HoverEvent$ShowEntity> showEntity(@NotNull Keyed var0, @NotNull UUID var1, @Nullable Component var2) {
      return showEntity(HoverEvent$ShowEntity.of(var0, var1, var2));
   }

   @NotNull
   public static HoverEvent<HoverEvent$ShowEntity> showEntity(@NotNull HoverEvent$ShowEntity var0) {
      return new HoverEvent<>(HoverEvent$Action.SHOW_ENTITY, var0);
   }

   @Deprecated
   @NotNull
   public static HoverEvent<String> showAchievement(@NotNull String var0) {
      return new HoverEvent<>(HoverEvent$Action.SHOW_ACHIEVEMENT, var0);
   }

   @NotNull
   public static <V> HoverEvent<V> hoverEvent(@NotNull HoverEvent$Action<V> var0, @NotNull V var1) {
      return new HoverEvent<>(var0, (V)var1);
   }

   private HoverEvent(@NotNull HoverEvent$Action<V> var1, @NotNull V var2) {
      this.action = Objects.requireNonNull(var1, "action");
      this.value = Objects.requireNonNull((V)var2, "value");
   }

   @NotNull
   public HoverEvent$Action<V> action() {
      return this.action;
   }

   @NotNull
   public V value() {
      return this.value;
   }

   @NotNull
   public HoverEvent<V> value(@NotNull V var1) {
      return new HoverEvent<>(this.action, (V)var1);
   }

   @NotNull
   public <C> HoverEvent<V> withRenderedValue(@NotNull ComponentRenderer<C> var1, @NotNull C var2) {
      Object var3 = this.value;
      Object var4 = HoverEvent$Action.access$000(this.action).render(var1, var2, var3);
      return var4 != var3 ? new HoverEvent<>(this.action, (V)var4) : this;
   }

   @NotNull
   @Override
   public HoverEvent<V> asHoverEvent() {
      return this;
   }

   @NotNull
   @Override
   public HoverEvent<V> asHoverEvent(@NotNull UnaryOperator<V> var1) {
      return var1 == UnaryOperator.identity() ? this : new HoverEvent<>(this.action, var1.apply(this.value));
   }

   @Override
   public void styleApply(Style$Builder var1) {
      var1.hoverEvent(this);
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         HoverEvent var2 = (HoverEvent)var1;
         return this.action == var2.action && this.value.equals(var2.value);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      int var1 = this.action.hashCode();
      return 31 * var1 + this.value.hashCode();
   }

   @NotNull
   @Override
   public Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(ExaminableProperty.of("action", this.action), ExaminableProperty.of("value", this.value));
   }

   @Override
   public String toString() {
      return Internals.toString(this);
   }
}
