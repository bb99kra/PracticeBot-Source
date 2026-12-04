/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text;

import java.util.function.BiFunction;
import java.util.regex.MatchResult;
import java.util.regex.Pattern;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.TextComponent$Builder;
import nexus.libs.kyori.adventure.text.TextReplacementConfig$Condition;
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

    TextReplacementRenderer$State(@NotNull Pattern pattern, @NotNull BiFunction<MatchResult, TextComponent$Builder, ComponentLike> biFunction, TextReplacementConfig$Condition textReplacementConfig$Condition, boolean bl2) {
        this.pattern = pattern;
        this.replacement = biFunction;
        this.continuer = textReplacementConfig$Condition;
        this.replaceInsideHoverEvents = bl2;
    }
}

