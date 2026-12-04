package nexus.libs.kyori.adventure.text;

import java.util.function.BiFunction;
import java.util.regex.MatchResult;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.internal.Internals;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;

final class TextReplacementConfigImpl implements TextReplacementConfig {
   private final Pattern matchPattern;
   private final BiFunction<MatchResult, TextComponent$Builder, ComponentLike> replacement;
   private final TextReplacementConfig$Condition continuer;
   private final boolean replaceInsideHoverEvents;

   TextReplacementConfigImpl(TextReplacementConfigImpl$Builder var1) {
      this.matchPattern = var1.matchPattern;
      this.replacement = var1.replacement;
      this.continuer = var1.continuer;
      this.replaceInsideHoverEvents = var1.replaceInsideHoverEvents;
   }

   @NotNull
   @Override
   public Pattern matchPattern() {
      return this.matchPattern;
   }

   TextReplacementRenderer$State createState() {
      return new TextReplacementRenderer$State(this.matchPattern, this.replacement, this.continuer, this.replaceInsideHoverEvents);
   }

   public TextReplacementConfig$Builder toBuilder() {
      return new TextReplacementConfigImpl$Builder(this);
   }

   @NotNull
   @Override
   public Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(
         ExaminableProperty.of("matchPattern", this.matchPattern),
         ExaminableProperty.of("replacement", this.replacement),
         ExaminableProperty.of("continuer", this.continuer)
      );
   }

   @Override
   public String toString() {
      return Internals.toString(this);
   }
}
