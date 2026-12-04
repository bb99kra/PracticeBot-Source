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
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.internal.Internals;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.TextComponent$Builder;
import nexus.libs.kyori.adventure.text.TextReplacementConfig;
import nexus.libs.kyori.adventure.text.TextReplacementConfig$Builder;
import nexus.libs.kyori.adventure.text.TextReplacementConfig$Condition;
import nexus.libs.kyori.adventure.text.TextReplacementConfigImpl$Builder;
import nexus.libs.kyori.adventure.text.TextReplacementRenderer$State;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;

final class TextReplacementConfigImpl
implements TextReplacementConfig {
    private final Pattern matchPattern;
    private final BiFunction<MatchResult, TextComponent$Builder, ComponentLike> replacement;
    private final TextReplacementConfig$Condition continuer;
    private final boolean replaceInsideHoverEvents;

    TextReplacementConfigImpl(TextReplacementConfigImpl$Builder textReplacementConfigImpl$Builder) {
        this.matchPattern = textReplacementConfigImpl$Builder.matchPattern;
        this.replacement = textReplacementConfigImpl$Builder.replacement;
        this.continuer = textReplacementConfigImpl$Builder.continuer;
        this.replaceInsideHoverEvents = textReplacementConfigImpl$Builder.replaceInsideHoverEvents;
    }

    @Override
    @NotNull
    public Pattern matchPattern() {
        return this.matchPattern;
    }

    TextReplacementRenderer$State createState() {
        return new TextReplacementRenderer$State(this.matchPattern, this.replacement, this.continuer, this.replaceInsideHoverEvents);
    }

    @Override
    public TextReplacementConfig$Builder toBuilder() {
        return new TextReplacementConfigImpl$Builder(this);
    }

    @Override
    @NotNull
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("matchPattern", this.matchPattern), ExaminableProperty.of("replacement", this.replacement), ExaminableProperty.of("continuer", this.continuer));
    }

    public String toString() {
        return Internals.toString(this);
    }

    static /* synthetic */ Pattern access$000(TextReplacementConfigImpl textReplacementConfigImpl) {
        return textReplacementConfigImpl.matchPattern;
    }

    static /* synthetic */ BiFunction access$100(TextReplacementConfigImpl textReplacementConfigImpl) {
        return textReplacementConfigImpl.replacement;
    }

    static /* synthetic */ TextReplacementConfig$Condition access$200(TextReplacementConfigImpl textReplacementConfigImpl) {
        return textReplacementConfigImpl.continuer;
    }
}

