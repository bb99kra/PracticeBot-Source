/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Contract
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.format;

import java.util.Map;
import java.util.Set;
import nexus.libs.kyori.adventure.builder.AbstractBuilder;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.event.ClickEvent;
import nexus.libs.kyori.adventure.text.event.HoverEventSource;
import nexus.libs.kyori.adventure.text.format.MutableStyleSetter;
import nexus.libs.kyori.adventure.text.format.Style;
import nexus.libs.kyori.adventure.text.format.Style$Merge;
import nexus.libs.kyori.adventure.text.format.Style$Merge$Strategy;
import nexus.libs.kyori.adventure.text.format.StyleBuilderApplicable;
import nexus.libs.kyori.adventure.text.format.TextColor;
import nexus.libs.kyori.adventure.text.format.TextDecoration;
import nexus.libs.kyori.adventure.text.format.TextDecoration$State;
import nexus.libs.kyori.adventure.util.Buildable$Builder;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface Style$Builder
extends AbstractBuilder<Style>,
MutableStyleSetter<Style$Builder>,
Buildable$Builder<Style> {
    @Override
    @Contract(value="_ -> this")
    @NotNull
    public Style$Builder font(@Nullable Key var1);

    @Override
    @Contract(value="_ -> this")
    @NotNull
    public Style$Builder color(@Nullable TextColor var1);

    @Override
    @Contract(value="_ -> this")
    @NotNull
    public Style$Builder colorIfAbsent(@Nullable TextColor var1);

    @Override
    @Contract(value="_ -> this")
    @NotNull
    default public Style$Builder decorate(@NotNull TextDecoration textDecoration) {
        return (Style$Builder)MutableStyleSetter.super.decorate(textDecoration);
    }

    @Override
    @Contract(value="_ -> this")
    @NotNull
    default public Style$Builder decorate(TextDecoration ... textDecorationArray) {
        return (Style$Builder)MutableStyleSetter.super.decorate(textDecorationArray);
    }

    @Override
    @Contract(value="_, _ -> this")
    @NotNull
    default public Style$Builder decoration(@NotNull TextDecoration textDecoration, boolean bl2) {
        return (Style$Builder)MutableStyleSetter.super.decoration(textDecoration, bl2);
    }

    @Override
    @Contract(value="_ -> this")
    @NotNull
    default public Style$Builder decorations(@NotNull Map<TextDecoration, TextDecoration$State> map) {
        return (Style$Builder)MutableStyleSetter.super.decorations((Map)map);
    }

    @Override
    @Contract(value="_, _ -> this")
    @NotNull
    public Style$Builder decoration(@NotNull TextDecoration var1, TextDecoration$State var2);

    @Override
    @Contract(value="_, _ -> this")
    @NotNull
    public Style$Builder decorationIfAbsent(@NotNull TextDecoration var1, TextDecoration$State var2);

    @Override
    @Contract(value="_ -> this")
    @NotNull
    public Style$Builder clickEvent(@Nullable ClickEvent var1);

    @Override
    @Contract(value="_ -> this")
    @NotNull
    public Style$Builder hoverEvent(@Nullable HoverEventSource<?> var1);

    @Override
    @Contract(value="_ -> this")
    @NotNull
    public Style$Builder insertion(@Nullable String var1);

    @Contract(value="_ -> this")
    @NotNull
    default public Style$Builder merge(@NotNull Style style) {
        return this.merge(style, Style$Merge.all());
    }

    @Contract(value="_, _ -> this")
    @NotNull
    default public Style$Builder merge(@NotNull Style style, Style$Merge$Strategy style$Merge$Strategy) {
        return this.merge(style, style$Merge$Strategy, Style$Merge.all());
    }

    @Contract(value="_, _ -> this")
    @NotNull
    default public Style$Builder merge(@NotNull Style style, Style$Merge ... style$MergeArray) {
        if (style$MergeArray.length == 0) {
            return this;
        }
        return this.merge(style, Style$Merge.merges(style$MergeArray));
    }

    @Contract(value="_, _, _ -> this")
    @NotNull
    default public Style$Builder merge(@NotNull Style style, Style$Merge$Strategy style$Merge$Strategy, Style$Merge ... style$MergeArray) {
        if (style$MergeArray.length == 0) {
            return this;
        }
        return this.merge(style, style$Merge$Strategy, Style$Merge.merges(style$MergeArray));
    }

    @Contract(value="_, _ -> this")
    @NotNull
    default public Style$Builder merge(@NotNull Style style, @NotNull Set<Style$Merge> set) {
        return this.merge(style, Style$Merge$Strategy.ALWAYS, set);
    }

    @Contract(value="_, _, _ -> this")
    @NotNull
    public Style$Builder merge(@NotNull Style var1, Style$Merge$Strategy var2, @NotNull Set<Style$Merge> var3);

    @Contract(value="_ -> this")
    @NotNull
    default public Style$Builder apply(@NotNull StyleBuilderApplicable styleBuilderApplicable) {
        styleBuilderApplicable.styleApply(this);
        return this;
    }

    @Override
    @NotNull
    public Style build();
}

