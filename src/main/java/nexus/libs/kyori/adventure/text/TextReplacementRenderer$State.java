package nexus.libs.kyori.adventure.text;

import java.util.function.BiFunction;
import java.util.regex.MatchResult;
import java.util.regex.Pattern;
import org.jetbrains.annotations.NotNull;

final class TextReplacementRenderer$State {
   final Pattern pattern;
   final BiFunction<MatchResult, TextComponent$Builder, ComponentLike> replacement;
   final TextReplacementConfig$Condition continuer;
   final boolean replaceInsideHoverEvents;
   boolean running = true;
   int matchCount = 0;
   int replaceCount = 0;
   boolean firstMatch = true;

   TextReplacementRenderer$State(
      @NotNull Pattern var1, @NotNull BiFunction<MatchResult, TextComponent$Builder, ComponentLike> var2, TextReplacementConfig$Condition var3, boolean var4
   ) {
      this.pattern = var1;
      this.replacement = var2;
      this.continuer = var3;
      this.replaceInsideHoverEvents = var4;
   }
}
