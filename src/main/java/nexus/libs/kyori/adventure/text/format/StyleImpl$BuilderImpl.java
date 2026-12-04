/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.format;

import java.util.Objects;
import java.util.Set;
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
import nexus.libs.kyori.adventure.text.format.StyleBuilderApplicable;
import nexus.libs.kyori.adventure.text.format.StyleImpl;
import nexus.libs.kyori.adventure.text.format.TextColor;
import nexus.libs.kyori.adventure.text.format.TextDecoration;
import nexus.libs.kyori.adventure.text.format.TextDecoration$State;
import nexus.libs.kyori.adventure.util.ARGBLike;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class StyleImpl$BuilderImpl
implements Style$Builder {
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

    StyleImpl$BuilderImpl(@NotNull StyleImpl styleImpl) {
        this.color = styleImpl.color;
        this.shadowColor = styleImpl.shadowColor;
        this.decorations = styleImpl.decorations;
        this.clickEvent = styleImpl.clickEvent;
        this.hoverEvent = styleImpl.hoverEvent;
        this.insertion = styleImpl.insertion;
        this.font = styleImpl.font;
    }

    @Override
    @NotNull
    public Style$Builder font(@Nullable Key key) {
        this.font = key;
        return this;
    }

    @Override
    @NotNull
    public Style$Builder color(@Nullable TextColor textColor) {
        this.color = textColor;
        return this;
    }

    @Override
    @NotNull
    public Style$Builder colorIfAbsent(@Nullable TextColor textColor) {
        if (this.color == null) {
            this.color = textColor;
        }
        return this;
    }

    @Override
    @NotNull
    public Style$Builder shadowColor(@Nullable ARGBLike aRGBLike) {
        this.shadowColor = aRGBLike == null ? null : ShadowColor.shadowColor(aRGBLike);
        return this;
    }

    @Override
    @NotNull
    public Style$Builder shadowColorIfAbsent(@Nullable ARGBLike aRGBLike) {
        if (this.shadowColor == null) {
            this.shadowColor = aRGBLike == null ? null : ShadowColor.shadowColor(aRGBLike);
        }
        return this;
    }

    @Override
    @NotNull
    public Style$Builder decoration(@NotNull TextDecoration textDecoration, TextDecoration$State textDecoration$State) {
        Objects.requireNonNull(textDecoration$State, "state");
        Objects.requireNonNull(textDecoration, "decoration");
        this.decorations = this.decorations.with(textDecoration, textDecoration$State);
        return this;
    }

    @Override
    @NotNull
    public Style$Builder decorationIfAbsent(@NotNull TextDecoration textDecoration, TextDecoration$State textDecoration$State) {
        Objects.requireNonNull(textDecoration$State, "state");
        TextDecoration$State textDecoration$State2 = this.decorations.get(textDecoration);
        if (textDecoration$State2 == TextDecoration$State.NOT_SET) {
            this.decorations = this.decorations.with(textDecoration, textDecoration$State);
        }
        if (textDecoration$State2 != null) {
            return this;
        }
        throw new IllegalArgumentException(String.format("unknown decoration '%s'", textDecoration));
    }

    @Override
    @NotNull
    public Style$Builder clickEvent(@Nullable ClickEvent clickEvent) {
        this.clickEvent = clickEvent;
        return this;
    }

    @Override
    @NotNull
    public Style$Builder hoverEvent(@Nullable HoverEventSource<?> hoverEventSource) {
        this.hoverEvent = HoverEventSource.unbox(hoverEventSource);
        return this;
    }

    @Override
    @NotNull
    public Style$Builder insertion(@Nullable String string) {
        this.insertion = string;
        return this;
    }

    @Override
    @NotNull
    public Style$Builder merge(@NotNull Style style, Style$Merge$Strategy style$Merge$Strategy, @NotNull Set<Style$Merge> set) {
        Key key;
        String string;
        StyleBuilderApplicable styleBuilderApplicable;
        Objects.requireNonNull(style, "style");
        Objects.requireNonNull(style$Merge$Strategy, "strategy");
        Objects.requireNonNull(set, "merges");
        if (StyleImpl.nothingToMerge(style, style$Merge$Strategy, set)) {
            return this;
        }
        if (set.contains((Object)Style$Merge.COLOR) && (styleBuilderApplicable = style.color()) != null && (style$Merge$Strategy == Style$Merge$Strategy.ALWAYS || style$Merge$Strategy == Style$Merge$Strategy.IF_ABSENT_ON_TARGET && this.color == null)) {
            this.color((TextColor)styleBuilderApplicable);
        }
        if (set.contains((Object)Style$Merge.SHADOW_COLOR) && (styleBuilderApplicable = style.shadowColor()) != null && (style$Merge$Strategy == Style$Merge$Strategy.ALWAYS || style$Merge$Strategy == Style$Merge$Strategy.IF_ABSENT_ON_TARGET && this.shadowColor == null)) {
            this.shadowColor((ARGBLike)((Object)styleBuilderApplicable));
        }
        if (set.contains((Object)Style$Merge.DECORATIONS)) {
            for (TextDecoration textDecoration : DecorationMap.DECORATIONS) {
                TextDecoration$State textDecoration$State = style.decoration(textDecoration);
                if (textDecoration$State == TextDecoration$State.NOT_SET) continue;
                if (style$Merge$Strategy == Style$Merge$Strategy.ALWAYS) {
                    this.decoration(textDecoration, textDecoration$State);
                    continue;
                }
                if (style$Merge$Strategy != Style$Merge$Strategy.IF_ABSENT_ON_TARGET) continue;
                this.decorationIfAbsent(textDecoration, textDecoration$State);
            }
        }
        if (set.contains((Object)Style$Merge.EVENTS)) {
            HoverEvent<?> hoverEvent;
            ClickEvent clickEvent = style.clickEvent();
            if (clickEvent != null && (style$Merge$Strategy == Style$Merge$Strategy.ALWAYS || style$Merge$Strategy == Style$Merge$Strategy.IF_ABSENT_ON_TARGET && this.clickEvent == null)) {
                this.clickEvent(clickEvent);
            }
            if ((hoverEvent = style.hoverEvent()) != null && (style$Merge$Strategy == Style$Merge$Strategy.ALWAYS || style$Merge$Strategy == Style$Merge$Strategy.IF_ABSENT_ON_TARGET && this.hoverEvent == null)) {
                this.hoverEvent(hoverEvent);
            }
        }
        if (set.contains((Object)Style$Merge.INSERTION) && (string = style.insertion()) != null && (style$Merge$Strategy == Style$Merge$Strategy.ALWAYS || style$Merge$Strategy == Style$Merge$Strategy.IF_ABSENT_ON_TARGET && this.insertion == null)) {
            this.insertion(string);
        }
        if (set.contains((Object)Style$Merge.FONT) && (key = style.font()) != null && (style$Merge$Strategy == Style$Merge$Strategy.ALWAYS || style$Merge$Strategy == Style$Merge$Strategy.IF_ABSENT_ON_TARGET && this.font == null)) {
            this.font(key);
        }
        return this;
    }

    @Override
    @NotNull
    public StyleImpl build() {
        if (this.isEmpty()) {
            return StyleImpl.EMPTY;
        }
        return new StyleImpl(this.font, this.color, this.shadowColor, this.decorations, this.clickEvent, this.hoverEvent, this.insertion);
    }

    private boolean isEmpty() {
        return this.color == null && this.shadowColor == null && this.decorations == DecorationMap.EMPTY && this.clickEvent == null && this.hoverEvent == null && this.insertion == null && this.font == null;
    }
}

