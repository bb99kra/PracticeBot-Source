/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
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
import nexus.libs.kyori.adventure.text.format.DecorationMap;
import nexus.libs.kyori.adventure.text.format.ShadowColor;
import nexus.libs.kyori.adventure.text.format.Style;
import nexus.libs.kyori.adventure.text.format.Style$Builder;
import nexus.libs.kyori.adventure.text.format.Style$Merge;
import nexus.libs.kyori.adventure.text.format.Style$Merge$Strategy;
import nexus.libs.kyori.adventure.text.format.StyleImpl$BuilderImpl;
import nexus.libs.kyori.adventure.text.format.TextColor;
import nexus.libs.kyori.adventure.text.format.TextDecoration;
import nexus.libs.kyori.adventure.text.format.TextDecoration$State;
import nexus.libs.kyori.adventure.util.ARGBLike;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class StyleImpl
implements Style {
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

    StyleImpl(@Nullable Key key, @Nullable TextColor textColor, @Nullable ShadowColor shadowColor, @NotNull Map<TextDecoration, TextDecoration$State> map, @Nullable ClickEvent clickEvent, @Nullable HoverEvent<?> hoverEvent, @Nullable String string) {
        this.font = key;
        this.color = textColor;
        this.shadowColor = shadowColor;
        this.decorations = DecorationMap.fromMap(map);
        this.clickEvent = clickEvent;
        this.hoverEvent = hoverEvent;
        this.insertion = string;
    }

    @Override
    @Nullable
    public Key font() {
        return this.font;
    }

    @Override
    @NotNull
    public Style font(@Nullable Key key) {
        if (Objects.equals(this.font, key)) {
            return this;
        }
        return new StyleImpl(key, this.color, this.shadowColor, this.decorations, this.clickEvent, this.hoverEvent, this.insertion);
    }

    @Override
    @Nullable
    public TextColor color() {
        return this.color;
    }

    @Override
    @NotNull
    public Style color(@Nullable TextColor textColor) {
        if (Objects.equals(this.color, textColor)) {
            return this;
        }
        return new StyleImpl(this.font, textColor, this.shadowColor, this.decorations, this.clickEvent, this.hoverEvent, this.insertion);
    }

    @Override
    @NotNull
    public Style colorIfAbsent(@Nullable TextColor textColor) {
        if (this.color == null) {
            return this.color(textColor);
        }
        return this;
    }

    @Override
    @Nullable
    public ShadowColor shadowColor() {
        return this.shadowColor;
    }

    @Override
    @NotNull
    public Style shadowColor(@Nullable ARGBLike aRGBLike) {
        if (Objects.equals(this.shadowColor, aRGBLike)) {
            return this;
        }
        return new StyleImpl(this.font, this.color, aRGBLike == null ? null : ShadowColor.shadowColor(aRGBLike), this.decorations, this.clickEvent, this.hoverEvent, this.insertion);
    }

    @Override
    @NotNull
    public Style shadowColorIfAbsent(@Nullable ARGBLike aRGBLike) {
        if (this.shadowColor == null) {
            return this.shadowColor(aRGBLike);
        }
        return this;
    }

    @Override
    public TextDecoration$State decoration(@NotNull TextDecoration textDecoration) {
        TextDecoration$State textDecoration$State = this.decorations.get(textDecoration);
        if (textDecoration$State != null) {
            return textDecoration$State;
        }
        throw new IllegalArgumentException(String.format("unknown decoration '%s'", textDecoration));
    }

    @Override
    @NotNull
    public Style decoration(@NotNull TextDecoration textDecoration, TextDecoration$State textDecoration$State) {
        Objects.requireNonNull(textDecoration$State, "state");
        if (this.decoration(textDecoration) == textDecoration$State) {
            return this;
        }
        return new StyleImpl(this.font, this.color, this.shadowColor, this.decorations.with(textDecoration, textDecoration$State), this.clickEvent, this.hoverEvent, this.insertion);
    }

    @Override
    @NotNull
    public Style decorationIfAbsent(@NotNull TextDecoration textDecoration, TextDecoration$State textDecoration$State) {
        Objects.requireNonNull(textDecoration$State, "state");
        TextDecoration$State textDecoration$State2 = this.decorations.get(textDecoration);
        if (textDecoration$State2 == TextDecoration$State.NOT_SET) {
            return new StyleImpl(this.font, this.color, this.shadowColor, this.decorations.with(textDecoration, textDecoration$State), this.clickEvent, this.hoverEvent, this.insertion);
        }
        if (textDecoration$State2 != null) {
            return this;
        }
        throw new IllegalArgumentException(String.format("unknown decoration '%s'", textDecoration));
    }

    @Override
    @NotNull
    public Map<TextDecoration, TextDecoration$State> decorations() {
        return this.decorations;
    }

    @Override
    @NotNull
    public Style decorations(@NotNull Map<TextDecoration, TextDecoration$State> map) {
        return new StyleImpl(this.font, this.color, this.shadowColor, DecorationMap.merge(map, this.decorations), this.clickEvent, this.hoverEvent, this.insertion);
    }

    @Override
    @Nullable
    public ClickEvent clickEvent() {
        return this.clickEvent;
    }

    @Override
    @NotNull
    public Style clickEvent(@Nullable ClickEvent clickEvent) {
        return new StyleImpl(this.font, this.color, this.shadowColor, this.decorations, clickEvent, this.hoverEvent, this.insertion);
    }

    @Override
    @Nullable
    public HoverEvent<?> hoverEvent() {
        return this.hoverEvent;
    }

    @Override
    @NotNull
    public Style hoverEvent(@Nullable HoverEventSource<?> hoverEventSource) {
        return new StyleImpl(this.font, this.color, this.shadowColor, this.decorations, this.clickEvent, HoverEventSource.unbox(hoverEventSource), this.insertion);
    }

    @Override
    @Nullable
    public String insertion() {
        return this.insertion;
    }

    @Override
    @NotNull
    public Style insertion(@Nullable String string) {
        if (Objects.equals(this.insertion, string)) {
            return this;
        }
        return new StyleImpl(this.font, this.color, this.shadowColor, this.decorations, this.clickEvent, this.hoverEvent, string);
    }

    @Override
    @NotNull
    public Style merge(@NotNull Style style, Style$Merge$Strategy style$Merge$Strategy, @NotNull Set<Style$Merge> set) {
        if (StyleImpl.nothingToMerge(style, style$Merge$Strategy, set)) {
            return this;
        }
        if (this.isEmpty() && Style$Merge.hasAll(set)) {
            return style;
        }
        Style$Builder style$Builder = this.toBuilder();
        style$Builder.merge(style, style$Merge$Strategy, set);
        return style$Builder.build();
    }

    @Override
    @NotNull
    public Style unmerge(@NotNull Style style) {
        if (this.isEmpty()) {
            return this;
        }
        StyleImpl$BuilderImpl styleImpl$BuilderImpl = new StyleImpl$BuilderImpl(this);
        if (Objects.equals(this.font(), style.font())) {
            styleImpl$BuilderImpl.font(null);
        }
        if (Objects.equals(this.color(), style.color())) {
            styleImpl$BuilderImpl.color(null);
        }
        if (Objects.equals(this.shadowColor(), style.shadowColor())) {
            styleImpl$BuilderImpl.shadowColor(null);
        }
        for (TextDecoration textDecoration : DecorationMap.DECORATIONS) {
            if (this.decoration(textDecoration) != style.decoration(textDecoration)) continue;
            styleImpl$BuilderImpl.decoration(textDecoration, TextDecoration$State.NOT_SET);
        }
        if (Objects.equals(this.clickEvent(), style.clickEvent())) {
            styleImpl$BuilderImpl.clickEvent(null);
        }
        if (Objects.equals(this.hoverEvent(), style.hoverEvent())) {
            styleImpl$BuilderImpl.hoverEvent((HoverEventSource)null);
        }
        if (Objects.equals(this.insertion(), style.insertion())) {
            styleImpl$BuilderImpl.insertion(null);
        }
        return styleImpl$BuilderImpl.build();
    }

    static boolean nothingToMerge(@NotNull Style style, Style$Merge$Strategy style$Merge$Strategy, @NotNull Set<Style$Merge> set) {
        if (style$Merge$Strategy == Style$Merge$Strategy.NEVER) {
            return true;
        }
        if (style.isEmpty()) {
            return true;
        }
        return set.isEmpty();
    }

    @Override
    public boolean isEmpty() {
        return this == EMPTY;
    }

    @Override
    @NotNull
    public Style$Builder toBuilder() {
        return new StyleImpl$BuilderImpl(this);
    }

    @Override
    @NotNull
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.concat(this.decorations.examinableProperties(), Stream.of(ExaminableProperty.of("color", this.color), ExaminableProperty.of("shadowColor", this.shadowColor), ExaminableProperty.of("clickEvent", this.clickEvent), ExaminableProperty.of("hoverEvent", this.hoverEvent), ExaminableProperty.of("insertion", this.insertion), ExaminableProperty.of("font", this.font)));
    }

    @NotNull
    public String toString() {
        return Internals.toString(this);
    }

    public boolean equals(@Nullable Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof StyleImpl)) {
            return false;
        }
        StyleImpl styleImpl = (StyleImpl)object;
        return Objects.equals(this.color, styleImpl.color) && this.decorations.equals(styleImpl.decorations) && Objects.equals(this.shadowColor, styleImpl.shadowColor) && Objects.equals(this.clickEvent, styleImpl.clickEvent) && Objects.equals(this.hoverEvent, styleImpl.hoverEvent) && Objects.equals(this.insertion, styleImpl.insertion) && Objects.equals(this.font, styleImpl.font);
    }

    public int hashCode() {
        int n2 = Objects.hashCode(this.color);
        n2 = 31 * n2 + Objects.hashCode(this.shadowColor);
        n2 = 31 * n2 + this.decorations.hashCode();
        n2 = 31 * n2 + Objects.hashCode(this.clickEvent);
        n2 = 31 * n2 + Objects.hashCode(this.hoverEvent);
        n2 = 31 * n2 + Objects.hashCode(this.insertion);
        n2 = 31 * n2 + Objects.hashCode(this.font);
        return n2;
    }
}

