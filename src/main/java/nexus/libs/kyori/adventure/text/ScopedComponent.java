/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentBuilder;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.event.ClickEvent;
import nexus.libs.kyori.adventure.text.event.HoverEventSource;
import nexus.libs.kyori.adventure.text.format.Style;
import nexus.libs.kyori.adventure.text.format.Style$Builder;
import nexus.libs.kyori.adventure.text.format.Style$Merge;
import nexus.libs.kyori.adventure.text.format.Style$Merge$Strategy;
import nexus.libs.kyori.adventure.text.format.StyleBuilderApplicable;
import nexus.libs.kyori.adventure.text.format.TextColor;
import nexus.libs.kyori.adventure.text.format.TextDecoration;
import nexus.libs.kyori.adventure.text.format.TextDecoration$State;
import nexus.libs.kyori.adventure.util.ARGBLike;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface ScopedComponent<C extends Component>
extends Component {
    @NotNull
    default public C asComponent() {
        return (C)Component.super.asComponent();
    }

    @NotNull
    public C children(@NotNull List<? extends ComponentLike> var1);

    @NotNull
    public C style(@NotNull Style var1);

    @NotNull
    default public C style(@NotNull Consumer<Style$Builder> consumer) {
        return (C)Component.super.style(consumer);
    }

    @NotNull
    default public C style(Style$Builder style$Builder) {
        return (C)Component.super.style(style$Builder);
    }

    @NotNull
    default public C style(@NotNull Consumer<Style$Builder> consumer, Style$Merge$Strategy style$Merge$Strategy) {
        return (C)Component.super.style(consumer, style$Merge$Strategy);
    }

    @NotNull
    default public C mergeStyle(@NotNull Component component) {
        return (C)Component.super.mergeStyle(component);
    }

    @NotNull
    default public C mergeStyle(@NotNull Component component, Style$Merge ... style$MergeArray) {
        return (C)Component.super.mergeStyle(component, style$MergeArray);
    }

    @NotNull
    default public C append(@NotNull Component component) {
        return (C)Component.super.append(component);
    }

    @NotNull
    default public C append(@NotNull ComponentLike componentLike) {
        return (C)Component.super.append(componentLike);
    }

    @NotNull
    default public C append(@NotNull ComponentBuilder<?, ?> componentBuilder) {
        return (C)Component.super.append(componentBuilder);
    }

    @NotNull
    default public C append(@NotNull List<? extends ComponentLike> list) {
        return (C)Component.super.append(list);
    }

    @NotNull
    default public C append(ComponentLike ... componentLikeArray) {
        return (C)Component.super.append(componentLikeArray);
    }

    @NotNull
    default public C appendNewline() {
        return (C)Component.super.appendNewline();
    }

    @NotNull
    default public C appendSpace() {
        return (C)Component.super.appendSpace();
    }

    @NotNull
    default public C applyFallbackStyle(StyleBuilderApplicable ... styleBuilderApplicableArray) {
        return (C)Component.super.applyFallbackStyle(styleBuilderApplicableArray);
    }

    @NotNull
    default public C applyFallbackStyle(@NotNull Style style) {
        return (C)Component.super.applyFallbackStyle(style);
    }

    @NotNull
    default public C mergeStyle(@NotNull Component component, @NotNull Set<Style$Merge> set) {
        return (C)Component.super.mergeStyle(component, set);
    }

    @Override
    @NotNull
    default public C color(@Nullable TextColor textColor) {
        return (C)Component.super.color(textColor);
    }

    @Override
    @NotNull
    default public C colorIfAbsent(@Nullable TextColor textColor) {
        return (C)Component.super.colorIfAbsent(textColor);
    }

    @Override
    @NotNull
    default public C shadowColor(@Nullable ARGBLike aRGBLike) {
        return (C)Component.super.shadowColor(aRGBLike);
    }

    @Override
    @NotNull
    default public C shadowColorIfAbsent(@Nullable ARGBLike aRGBLike) {
        return (C)Component.super.shadowColorIfAbsent(aRGBLike);
    }

    @Override
    @NotNull
    default public C decorate(@NotNull TextDecoration textDecoration) {
        return (C)Component.super.decorate(textDecoration);
    }

    @Override
    @NotNull
    default public C decoration(@NotNull TextDecoration textDecoration, boolean bl2) {
        return (C)Component.super.decoration(textDecoration, bl2);
    }

    @Override
    @NotNull
    default public C decoration(@NotNull TextDecoration textDecoration, TextDecoration$State textDecoration$State) {
        return (C)Component.super.decoration(textDecoration, textDecoration$State);
    }

    @Override
    @NotNull
    default public C decorationIfAbsent(@NotNull TextDecoration textDecoration, TextDecoration$State textDecoration$State) {
        return (C)Component.super.decorationIfAbsent(textDecoration, textDecoration$State);
    }

    @Override
    @NotNull
    default public C decorations(@NotNull Map<TextDecoration, TextDecoration$State> map) {
        return (C)Component.super.decorations((Map)map);
    }

    @Override
    @NotNull
    default public C clickEvent(@Nullable ClickEvent clickEvent) {
        return (C)Component.super.clickEvent(clickEvent);
    }

    @Override
    @NotNull
    default public C hoverEvent(@Nullable HoverEventSource<?> hoverEventSource) {
        return (C)Component.super.hoverEvent((HoverEventSource)hoverEventSource);
    }

    @Override
    @NotNull
    default public C insertion(@Nullable String string) {
        return (C)Component.super.insertion(string);
    }

    @Override
    @NotNull
    default public C font(@Nullable Key key) {
        return (C)Component.super.font(key);
    }
}

