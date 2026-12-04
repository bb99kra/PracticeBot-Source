package nexus.libs.kyori.adventure.text;

import java.util.regex.MatchResult;
import org.jetbrains.annotations.NotNull;

@FunctionalInterface
public interface TextReplacementConfig$Condition {
   @NotNull
   PatternReplacementResult shouldReplace(@NotNull MatchResult var1, int var2, int var3);
}
