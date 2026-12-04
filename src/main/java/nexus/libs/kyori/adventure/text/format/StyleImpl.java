package nexus.libs.kyori.adventure.text.format;

import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.internal.Internals;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.event.ClickEvent;
import nexus.libs.kyori.adventure.text.event.HoverEvent;
import nexus.libs.kyori.adventure.text.event.HoverEventSource;
import nexus.libs.kyori.adventure.util.ARGBLike;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class StyleImpl implements Style {
   static final StyleImpl EMPTY = new StyleImpl(null, null, null, DecorationMap.EMPTY, null, null, null);
   @Nullable
   final Key font;
   @Nullable
   final TextColor color;
   @Nullable
   final ShadowColor shadowColor;
   @NotNull
   final DecorationMap decorations;
   @Nullable
   final ClickEvent clickEvent;
   @Nullable
   final HoverEvent<?> hoverEvent;
   @Nullable
   final String insertion;

   StyleImpl(
      @Nullable Key var1,
      @Nullable TextColor var2,
      @Nullable ShadowColor var3,
      @NotNull Map<TextDecoration, TextDecoration$State> var4,
      @Nullable ClickEvent var5,
      @Nullable HoverEvent<?> var6,
      @Nullable String var7
   ) {
      this.font = var1;
      this.color = var2;
      this.shadowColor = var3;
      this.decorations = DecorationMap.fromMap(var4);
      this.clickEvent = var5;
      this.hoverEvent = var6;
      this.insertion = var7;
   }

   @Nullable
   @Override
   public Key font() {
      return this.font;
   }

   @NotNull
   @Override
   public Style font(@Nullable Key var1) {
      return Objects.equals(this.font, var1)
         ? this
         : new StyleImpl(var1, this.color, this.shadowColor, this.decorations, this.clickEvent, this.hoverEvent, this.insertion);
   }

   @Nullable
   @Override
   public TextColor color() {
      return this.color;
   }

   @NotNull
   @Override
   public Style color(@Nullable TextColor var1) {
      return Objects.equals(this.color, var1)
         ? this
         : new StyleImpl(this.font, var1, this.shadowColor, this.decorations, this.clickEvent, this.hoverEvent, this.insertion);
   }

   @NotNull
   @Override
   public Style colorIfAbsent(@Nullable TextColor var1) {
      return (Style)(this.color == null ? this.color(var1) : this);
   }

   @Nullable
   @Override
   public ShadowColor shadowColor() {
      return this.shadowColor;
   }

   @NotNull
   public Style shadowColor(@Nullable ARGBLike var1) {
      return Objects.equals(this.shadowColor, var1)
         ? this
         : new StyleImpl(
            this.font, this.color, var1 == null ? null : ShadowColor.shadowColor(var1), this.decorations, this.clickEvent, this.hoverEvent, this.insertion
         );
   }

   @NotNull
   public Style shadowColorIfAbsent(@Nullable ARGBLike var1) {
      return (Style)(this.shadowColor == null ? this.shadowColor(var1) : this);
   }

   @Override
   public TextDecoration$State decoration(@NotNull TextDecoration var1) {
      TextDecoration$State var2 = this.decorations.get(var1);
      if (var2 != null) {
         return var2;
      } else {
         throw new IllegalArgumentException(String.format("unknown decoration '%s'", var1));
      }
   }

   @NotNull
   @Override
   public Style decoration(@NotNull TextDecoration var1, TextDecoration$State var2) {
      Objects.requireNonNull(var2, "state");
      return this.decoration(var1) == var2
         ? this
         : new StyleImpl(this.font, this.color, this.shadowColor, this.decorations.with(var1, var2), this.clickEvent, this.hoverEvent, this.insertion);
   }

   @NotNull
   @Override
   public Style decorationIfAbsent(@NotNull TextDecoration var1, TextDecoration$State var2) {
      Objects.requireNonNull(var2, "state");
      TextDecoration$State var3 = this.decorations.get(var1);
      if (var3 == TextDecoration$State.NOT_SET) {
         return new StyleImpl(this.font, this.color, this.shadowColor, this.decorations.with(var1, var2), this.clickEvent, this.hoverEvent, this.insertion);
      } else if (var3 != null) {
         return this;
      } else {
         throw new IllegalArgumentException(String.format("unknown decoration '%s'", var1));
      }
   }

   @NotNull
   @Override
   public Map<TextDecoration, TextDecoration$State> decorations() {
      return this.decorations;
   }

   @NotNull
   @Override
   public Style decorations(@NotNull Map<TextDecoration, TextDecoration$State> var1) {
      return new StyleImpl(
         this.font, this.color, this.shadowColor, DecorationMap.merge(var1, this.decorations), this.clickEvent, this.hoverEvent, this.insertion
      );
   }

   @Nullable
   @Override
   public ClickEvent clickEvent() {
      return this.clickEvent;
   }

   @NotNull
   @Override
   public Style clickEvent(@Nullable ClickEvent var1) {
      return new StyleImpl(this.font, this.color, this.shadowColor, this.decorations, var1, this.hoverEvent, this.insertion);
   }

   @Nullable
   @Override
   public HoverEvent<?> hoverEvent() {
      return this.hoverEvent;
   }

   @NotNull
   @Override
   public Style hoverEvent(@Nullable HoverEventSource<?> var1) {
      return new StyleImpl(this.font, this.color, this.shadowColor, this.decorations, this.clickEvent, HoverEventSource.unbox(var1), this.insertion);
   }

   @Nullable
   @Override
   public String insertion() {
      return this.insertion;
   }

   @NotNull
   @Override
   public Style insertion(@Nullable String var1) {
      return Objects.equals(this.insertion, var1)
         ? this
         : new StyleImpl(this.font, this.color, this.shadowColor, this.decorations, this.clickEvent, this.hoverEvent, var1);
   }

   @NotNull
   @Override
   public Style merge(@NotNull Style var1, Style$Merge$Strategy var2, @NotNull Set<Style$Merge> var3) {
      if (nothingToMerge(var1, var2, var3)) {
         return this;
      } else if (this.isEmpty() && Style$Merge.hasAll(var3)) {
         return var1;
      } else {
         Style$Builder var4 = this.toBuilder();
         var4.merge(var1, var2, var3);
         return var4.build();
      }
   }

   @NotNull
   @Override
   public Style unmerge(@NotNull Style var1) {
      if (this.isEmpty()) {
         return this;
      } else {
         StyleImpl$BuilderImpl var2 = new StyleImpl$BuilderImpl(this);
         if (Objects.equals(this.font(), var1.font())) {
            var2.font(null);
         }

         if (Objects.equals(this.color(), var1.color())) {
            var2.color(null);
         }

         if (Objects.equals(this.shadowColor(), var1.shadowColor())) {
            var2.shadowColor(null);
         }

         int var3 = 0;

         for (int var4 = DecorationMap.DECORATIONS.length; var3 < var4; var3++) {
            TextDecoration var5 = DecorationMap.DECORATIONS[var3];
            if (this.decoration(var5) == var1.decoration(var5)) {
               var2.decoration(var5, TextDecoration$State.NOT_SET);
            }
         }

         if (Objects.equals(this.clickEvent(), var1.clickEvent())) {
            var2.clickEvent(null);
         }

         if (Objects.equals(this.hoverEvent(), var1.hoverEvent())) {
            var2.hoverEvent(null);
         }

         if (Objects.equals(this.insertion(), var1.insertion())) {
            var2.insertion(null);
         }

         return var2.build();
      }
   }

   static boolean nothingToMerge(@NotNull Style var0, Style$Merge$Strategy var1, @NotNull Set<Style$Merge> var2) {
      if (var1 == Style$Merge$Strategy.NEVER) {
         return true;
      } else {
         return var0.isEmpty() ? true : var2.isEmpty();
      }
   }

   @Override
   public boolean isEmpty() {
      return this == EMPTY;
   }

   @NotNull
   @Override
   public Style$Builder toBuilder() {
      return new StyleImpl$BuilderImpl(this);
   }

   @NotNull
   @Override
   public Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.concat(
         this.decorations.examinableProperties(),
         Stream.of(
            ExaminableProperty.of("color", this.color),
            ExaminableProperty.of("shadowColor", this.shadowColor),
            ExaminableProperty.of("clickEvent", this.clickEvent),
            ExaminableProperty.of("hoverEvent", this.hoverEvent),
            ExaminableProperty.of("insertion", this.insertion),
            ExaminableProperty.of("font", this.font)
         )
      );
   }

   @NotNull
   @Override
   public String toString() {
      return Internals.toString(this);
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof StyleImpl)) {
         return false;
      } else {
         StyleImpl var2 = (StyleImpl)var1;
         return Objects.equals(this.color, var2.color)
            && this.decorations.equals(var2.decorations)
            && Objects.equals(this.shadowColor, var2.shadowColor)
            && Objects.equals(this.clickEvent, var2.clickEvent)
            && Objects.equals(this.hoverEvent, var2.hoverEvent)
            && Objects.equals(this.insertion, var2.insertion)
            && Objects.equals(this.font, var2.font);
      }
   }

   @Override
   public int hashCode() {
      int var1 = Objects.hashCode(this.color);
      var1 = 31 * var1 + Objects.hashCode(this.shadowColor);
      var1 = 31 * var1 + this.decorations.hashCode();
      var1 = 31 * var1 + Objects.hashCode(this.clickEvent);
      var1 = 31 * var1 + Objects.hashCode(this.hoverEvent);
      var1 = 31 * var1 + Objects.hashCode(this.insertion);
      return 31 * var1 + Objects.hashCode(this.font);
   }
}
