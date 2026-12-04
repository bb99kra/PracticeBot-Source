/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.regex.MatchResult;
import java.util.regex.Pattern;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.PatternReplacementResult;
import nexus.libs.kyori.adventure.text.TextComponent$Builder;
import nexus.libs.kyori.adventure.text.TextReplacementConfig;
import nexus.libs.kyori.adventure.text.TextReplacementConfig$Builder;
import nexus.libs.kyori.adventure.text.TextReplacementConfig$Condition;
import nexus.libs.kyori.adventure.text.TextReplacementConfigImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class TextReplacementConfigImpl$Builder
implements TextReplacementConfig$Builder {
    @Nullable
    Pattern matchPattern;
    @Nullable
    BiFunction<MatchResult, TextComponent$Builder, ComponentLike> replacement;
    TextReplacementConfig$Condition continuer = (matchResult, n2, n3) -> PatternReplacementResult.REPLACE;
    boolean replaceInsideHoverEvents = true;

    TextReplacementConfigImpl$Builder() {
    }

    TextReplacementConfigImpl$Builder(TextReplacementConfigImpl textReplacementConfigImpl) {
        this.matchPattern = TextReplacementConfigImpl.access$000(textReplacementConfigImpl);
        this.replacement = TextReplacementConfigImpl.access$100(textReplacementConfigImpl);
        this.continuer = TextReplacementConfigImpl.access$200(textReplacementConfigImpl);
    }

    @Override
    @NotNull
    public TextReplacementConfigImpl$Builder match(@NotNull Pattern pattern) {
        this.matchPattern = Objects.requireNonNull(pattern, "pattern");
        return this;
    }

    @Override
    @NotNull
    public TextReplacementConfigImpl$Builder condition(TextReplacementConfig$Condition textReplacementConfig$Condition) {
        this.continuer = Objects.requireNonNull(textReplacementConfig$Condition, "continuation");
        return this;
    }

    @Override
    @NotNull
    public TextReplacementConfigImpl$Builder replacement(@NotNull BiFunction<MatchResult, TextComponent$Builder, ComponentLike> biFunction) {
        this.replacement = Objects.requireNonNull(biFunction, "replacement");
        return this;
    }

    @Override
    public TextReplacementConfig$Builder replaceInsideHoverEvents(boolean bl2) {
        this.replaceInsideHoverEvents = bl2;
        return this;
    }

    @Override
    @NotNull
    public TextReplacementConfig build() {
        if (this.matchPattern == null) {
            throw new IllegalStateException("A pattern must be provided to match against");
        }
        if (this.replacement == null) {
            throw new IllegalStateException("A replacement action must be provided");
        }
        return new TextReplacementConfigImpl(this);
    }
}

