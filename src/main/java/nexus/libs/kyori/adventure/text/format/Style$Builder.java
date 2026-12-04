package nexus.libs.kyori.adventure.text.format;

import java.util.Map;
import java.util.Set;
import nexus.libs.kyori.adventure.builder.AbstractBuilder;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.event.ClickEvent;
import nexus.libs.kyori.adventure.text.event.HoverEventSource;
import nexus.libs.kyori.adventure.util.Buildable$Builder;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface Style$Builder extends AbstractBuilder<Style>, MutableStyleSetter<Style$Builder>, Buildable$Builder<Style> {
   @Contract("_ -> this")
   @NotNull
   Style$Builder font(@Nullable Key var1);

   @Contract("_ -> this")
   @NotNull
   Style$Builder color(@Nullable TextColor var1);

   @Contract("_ -> this")
   @NotNull
   Style$Builder colorIfAbsent(@Nullable TextColor var1);

   @Contract("_ -> this")
   @NotNull
   default Style$Builder decorate(@NotNull TextDecoration var1) {
      return (Style$Builder)MutableStyleSetter.super.decorate(var1);
   }

   @Contract("_ -> this")
   @NotNull
   default Style$Builder decorate(@NotNull TextDecoration... var1) {
      return (Style$Builder)MutableStyleSetter.super.decorate(var1);
   }

   @Contract("_, _ -> this")
   @NotNull
   default Style$Builder decoration(@NotNull TextDecoration var1, boolean var2) {
      return (Style$Builder)MutableStyleSetter.super.decoration(var1, var2);
   }

   @Contract("_ -> this")
   @NotNull
   default Style$Builder decorations(@NotNull Map<TextDecoration, TextDecoration$State> var1) {
      return (Style$Builder)MutableStyleSetter.super.decorations(var1);
   }

   @Contract("_, _ -> this")
   @NotNull
   Style$Builder decoration(@NotNull TextDecoration var1, TextDecoration$State var2);

   @Contract("_, _ -> this")
   @NotNull
   Style$Builder decorationIfAbsent(@NotNull TextDecoration var1, TextDecoration$State var2);

   @Contract("_ -> this")
   @NotNull
   Style$Builder clickEvent(@Nullable ClickEvent var1);

   @Contract("_ -> this")
   @NotNull
   Style$Builder hoverEvent(@Nullable HoverEventSource<?> var1);

   @Contract("_ -> this")
   @NotNull
   Style$Builder insertion(@Nullable String var1);

   @Contract("_ -> this")
   @NotNull
   default Style$Builder merge(@NotNull Style var1) {
      return this.merge(var1, Style$Merge.all());
   }

   @Contract("_, _ -> this")
   @NotNull
   default Style$Builder merge(@NotNull Style var1, Style$Merge$Strategy var2) {
      return this.merge(var1, var2, Style$Merge.all());
   }

   @Contract("_, _ -> this")
   @NotNull
   default Style$Builder merge(@NotNull Style var1, @NotNull Style$Merge... var2) {
      return var2.length == 0 ? this : this.merge(var1, Style$Merge.merges(var2));
   }

   @Contract("_, _, _ -> this")
   @NotNull
   default Style$Builder merge(@NotNull Style var1, Style$Merge$Strategy var2, @NotNull Style$Merge... var3) {
      return var3.length == 0 ? this : this.merge(var1, var2, Style$Merge.merges(var3));
   }

   @Contract("_, _ -> this")
   @NotNull
   default Style$Builder merge(@NotNull Style var1, @NotNull Set<Style$Merge> var2) {
      return this.merge(var1, Style$Merge$Strategy.ALWAYS, var2);
   }

   @Contract("_, _, _ -> this")
   @NotNull
   Style$Builder merge(@NotNull Style var1, Style$Merge$Strategy var2, @NotNull Set<Style$Merge> var3);

   @Contract("_ -> this")
   @NotNull
   default Style$Builder apply(@NotNull StyleBuilderApplicable var1) {
      var1.styleApply(this);
      return this;
   }

   @NotNull
   Style build();
}
