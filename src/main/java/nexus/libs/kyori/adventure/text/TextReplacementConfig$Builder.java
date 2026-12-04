/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.intellij.lang.annotations.RegExp
 *  org.jetbrains.annotations.Contract
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.regex.MatchResult;
import java.util.regex.Pattern;
import nexus.libs.kyori.adventure.builder.AbstractBuilder;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.PatternReplacementResult;
import nexus.libs.kyori.adventure.text.TextComponent$Builder;
import nexus.libs.kyori.adventure.text.TextReplacementConfig;
import nexus.libs.kyori.adventure.text.TextReplacementConfig$Condition;
import nexus.libs.kyori.adventure.util.Buildable$Builder;
import nexus.libs.kyori.adventure.util.IntFunction2;
import org.intellij.lang.annotations.RegExp;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface TextReplacementConfig$Builder
extends AbstractBuilder<TextReplacementConfig>,
Buildable$Builder<TextReplacementConfig> {
    @Contract(value="_ -> this")
    default public TextReplacementConfig$Builder matchLiteral(String string) {
        return this.match(Pattern.compile(string, 16));
    }

    @Contract(value="_ -> this")
    @NotNull
    default public TextReplacementConfig$Builder match(@NotNull @RegExp String string) {
        return this.match(Pattern.compile(string));
    }

    @Contract(value="_ -> this")
    @NotNull
    public TextReplacementConfig$Builder match(@NotNull Pattern var1);

    @NotNull
    default public TextReplacementConfig$Builder once() {
        return this.times(1);
    }

    @Contract(value="_ -> this")
    @NotNull
    default public TextReplacementConfig$Builder times(int n2) {
        return this.condition((int n3, int n4) -> n4 < n2 ? PatternReplacementResult.REPLACE : PatternReplacementResult.STOP);
    }

    @Contract(value="_ -> this")
    @NotNull
    default public TextReplacementConfig$Builder condition(@NotNull IntFunction2<PatternReplacementResult> intFunction2) {
        return this.condition((MatchResult matchResult, int n2, int n3) -> (PatternReplacementResult)((Object)((Object)intFunction2.apply(n2, n3))));
    }

    @Contract(value="_ -> this")
    @NotNull
    public TextReplacementConfig$Builder condition(@NotNull TextReplacementConfig$Condition var1);

    @Contract(value="_ -> this")
    @NotNull
    default public TextReplacementConfig$Builder replacement(@NotNull String string) {
        Objects.requireNonNull(string, "replacement");
        return this.replacement((TextComponent$Builder textComponent$Builder) -> textComponent$Builder.content(string));
    }

    @Contract(value="_ -> this")
    @NotNull
    default public TextReplacementConfig$Builder replacement(@Nullable ComponentLike componentLike) {
        Component component = ComponentLike.unbox(componentLike);
        return this.replacement((MatchResult matchResult, TextComponent$Builder textComponent$Builder) -> component);
    }

    @Contract(value="_ -> this")
    @NotNull
    default public TextReplacementConfig$Builder replacement(@NotNull Function<TextComponent$Builder, ComponentLike> function) {
        Objects.requireNonNull(function, "replacement");
        return this.replacement((MatchResult matchResult, TextComponent$Builder textComponent$Builder) -> (ComponentLike)function.apply((TextComponent$Builder)textComponent$Builder));
    }

    @Contract(value="_ -> this")
    @NotNull
    public TextReplacementConfig$Builder replacement(@NotNull BiFunction<MatchResult, TextComponent$Builder, ComponentLike> var1);

    @Contract(value="_ -> this")
    @NotNull
    public TextReplacementConfig$Builder replaceInsideHoverEvents(boolean var1);
}

