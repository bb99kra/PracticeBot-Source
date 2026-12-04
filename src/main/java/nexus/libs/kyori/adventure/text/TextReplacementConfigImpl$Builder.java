package nexus.libs.kyori.adventure.text;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.regex.MatchResult;
import java.util.regex.Pattern;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class TextReplacementConfigImpl$Builder implements TextReplacementConfig$Builder {
   @Nullable
   Pattern matchPattern;
   @Nullable
   BiFunction<MatchResult, TextComponent$Builder, ComponentLike> replacement;
   TextReplacementConfig$Condition continuer = (var0, var1, var2) -> PatternReplacementResult.REPLACE;
   boolean replaceInsideHoverEvents = true;

   TextReplacementConfigImpl$Builder() {
   }

   TextReplacementConfigImpl$Builder(TextReplacementConfigImpl var1) {
      this.matchPattern = TextReplacementConfigImpl.access$000(var1);
      this.replacement = TextReplacementConfigImpl.access$100(var1);
      this.continuer = TextReplacementConfigImpl.access$200(var1);
   }

   @NotNull
   public TextReplacementConfigImpl$Builder match(@NotNull Pattern var1) {
      this.matchPattern = Objects.requireNonNull(var1, "pattern");
      return this;
   }

   @NotNull
   public TextReplacementConfigImpl$Builder condition(TextReplacementConfig$Condition var1) {
      this.continuer = Objects.requireNonNull(var1, "continuation");
      return this;
   }

   @NotNull
   public TextReplacementConfigImpl$Builder replacement(@NotNull BiFunction<MatchResult, TextComponent$Builder, ComponentLike> var1) {
      this.replacement = Objects.requireNonNull(var1, "replacement");
      return this;
   }

   @Override
   public TextReplacementConfig$Builder replaceInsideHoverEvents(boolean var1) {
      this.replaceInsideHoverEvents = var1;
      return this;
   }

   @NotNull
   public TextReplacementConfig build() {
      if (this.matchPattern == null) {
         throw new IllegalStateException("A pattern must be provided to match against");
      } else if (this.replacement == null) {
         throw new IllegalStateException("A replacement action must be provided");
      } else {
         return new TextReplacementConfigImpl(this);
      }
   }
}
