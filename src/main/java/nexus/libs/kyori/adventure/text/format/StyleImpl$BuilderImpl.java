package nexus.libs.kyori.adventure.text.format;

import java.util.Objects;
import java.util.Set;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.event.ClickEvent;
import nexus.libs.kyori.adventure.text.event.HoverEvent;
import nexus.libs.kyori.adventure.text.event.HoverEventSource;
import nexus.libs.kyori.adventure.util.ARGBLike;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class StyleImpl$BuilderImpl implements Style$Builder {
   @Nullable
   Key font;
   @Nullable
   TextColor color;
   @Nullable
   ShadowColor shadowColor;
   DecorationMap decorations;
   @Nullable
   ClickEvent clickEvent;
   @Nullable
   HoverEvent<?> hoverEvent;
   @Nullable
   String insertion;

   StyleImpl$BuilderImpl() {
      this.decorations = DecorationMap.EMPTY;
   }

   StyleImpl$BuilderImpl(@NotNull StyleImpl var1) {
      this.color = var1.color;
      this.shadowColor = var1.shadowColor;
      this.decorations = var1.decorations;
      this.clickEvent = var1.clickEvent;
      this.hoverEvent = var1.hoverEvent;
      this.insertion = var1.insertion;
      this.font = var1.font;
   }

   @NotNull
   @Override
   public Style$Builder font(@Nullable Key var1) {
      this.font = var1;
      return this;
   }

   @NotNull
   @Override
   public Style$Builder color(@Nullable TextColor var1) {
      this.color = var1;
      return this;
   }

   @NotNull
   @Override
   public Style$Builder colorIfAbsent(@Nullable TextColor var1) {
      if (this.color == null) {
         this.color = var1;
      }

      return this;
   }

   @NotNull
   public Style$Builder shadowColor(@Nullable ARGBLike var1) {
      this.shadowColor = var1 == null ? null : ShadowColor.shadowColor(var1);
      return this;
   }

   @NotNull
   public Style$Builder shadowColorIfAbsent(@Nullable ARGBLike var1) {
      if (this.shadowColor == null) {
         this.shadowColor = var1 == null ? null : ShadowColor.shadowColor(var1);
      }

      return this;
   }

   @NotNull
   @Override
   public Style$Builder decoration(@NotNull TextDecoration var1, TextDecoration$State var2) {
      Objects.requireNonNull(var2, "state");
      Objects.requireNonNull(var1, "decoration");
      this.decorations = this.decorations.with(var1, var2);
      return this;
   }

   @NotNull
   @Override
   public Style$Builder decorationIfAbsent(@NotNull TextDecoration var1, TextDecoration$State var2) {
      Objects.requireNonNull(var2, "state");
      TextDecoration$State var3 = this.decorations.get(var1);
      if (var3 == TextDecoration$State.NOT_SET) {
         this.decorations = this.decorations.with(var1, var2);
      }

      if (var3 != null) {
         return this;
      } else {
         throw new IllegalArgumentException(String.format("unknown decoration '%s'", var1));
      }
   }

   @NotNull
   @Override
   public Style$Builder clickEvent(@Nullable ClickEvent var1) {
      this.clickEvent = var1;
      return this;
   }

   @NotNull
   @Override
   public Style$Builder hoverEvent(@Nullable HoverEventSource<?> var1) {
      this.hoverEvent = HoverEventSource.unbox(var1);
      return this;
   }

   @NotNull
   @Override
   public Style$Builder insertion(@Nullable String var1) {
      this.insertion = var1;
      return this;
   }

   @NotNull
   @Override
   public Style$Builder merge(@NotNull Style var1, Style$Merge$Strategy var2, @NotNull Set<Style$Merge> var3) {
      Objects.requireNonNull(var1, "style");
      Objects.requireNonNull(var2, "strategy");
      Objects.requireNonNull(var3, "merges");
      if (StyleImpl.nothingToMerge(var1, var2, var3)) {
         return this;
      } else {
         if (var3.contains(Style$Merge.COLOR)) {
            TextColor var4 = var1.color();
            if (var4 != null && (var2 == Style$Merge$Strategy.ALWAYS || var2 == Style$Merge$Strategy.IF_ABSENT_ON_TARGET && this.color == null)) {
               this.color(var4);
            }
         }

         if (var3.contains(Style$Merge.SHADOW_COLOR)) {
            ShadowColor var8 = var1.shadowColor();
            if (var8 != null && (var2 == Style$Merge$Strategy.ALWAYS || var2 == Style$Merge$Strategy.IF_ABSENT_ON_TARGET && this.shadowColor == null)) {
               this.shadowColor(var8);
            }
         }

         if (var3.contains(Style$Merge.DECORATIONS)) {
            int var9 = 0;

            for (int var5 = DecorationMap.DECORATIONS.length; var9 < var5; var9++) {
               TextDecoration var6 = DecorationMap.DECORATIONS[var9];
               TextDecoration$State var7 = var1.decoration(var6);
               if (var7 != TextDecoration$State.NOT_SET) {
                  if (var2 == Style$Merge$Strategy.ALWAYS) {
                     this.decoration(var6, var7);
                  } else if (var2 == Style$Merge$Strategy.IF_ABSENT_ON_TARGET) {
                     this.decorationIfAbsent(var6, var7);
                  }
               }
            }
         }

         if (var3.contains(Style$Merge.EVENTS)) {
            ClickEvent var10 = var1.clickEvent();
            if (var10 != null && (var2 == Style$Merge$Strategy.ALWAYS || var2 == Style$Merge$Strategy.IF_ABSENT_ON_TARGET && this.clickEvent == null)) {
               this.clickEvent(var10);
            }

            HoverEvent var13 = var1.hoverEvent();
            if (var13 != null && (var2 == Style$Merge$Strategy.ALWAYS || var2 == Style$Merge$Strategy.IF_ABSENT_ON_TARGET && this.hoverEvent == null)) {
               this.hoverEvent(var13);
            }
         }

         if (var3.contains(Style$Merge.INSERTION)) {
            String var11 = var1.insertion();
            if (var11 != null && (var2 == Style$Merge$Strategy.ALWAYS || var2 == Style$Merge$Strategy.IF_ABSENT_ON_TARGET && this.insertion == null)) {
               this.insertion(var11);
            }
         }

         if (var3.contains(Style$Merge.FONT)) {
            Key var12 = var1.font();
            if (var12 != null && (var2 == Style$Merge$Strategy.ALWAYS || var2 == Style$Merge$Strategy.IF_ABSENT_ON_TARGET && this.font == null)) {
               this.font(var12);
            }
         }

         return this;
      }
   }

   @NotNull
   public StyleImpl build() {
      return this.isEmpty()
         ? StyleImpl.EMPTY
         : new StyleImpl(this.font, this.color, this.shadowColor, this.decorations, this.clickEvent, this.hoverEvent, this.insertion);
   }

   private boolean isEmpty() {
      return this.color == null
         && this.shadowColor == null
         && this.decorations == DecorationMap.EMPTY
         && this.clickEvent == null
         && this.hoverEvent == null
         && this.insertion == null
         && this.font == null;
   }
}
