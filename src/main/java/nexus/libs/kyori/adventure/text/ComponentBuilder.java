/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.Contract
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import nexus.libs.kyori.adventure.builder.AbstractBuilder;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.BuildableComponent;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentBuilderApplicable;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.event.ClickEvent;
import nexus.libs.kyori.adventure.text.event.HoverEventSource;
import nexus.libs.kyori.adventure.text.format.MutableStyleSetter;
import nexus.libs.kyori.adventure.text.format.Style;
import nexus.libs.kyori.adventure.text.format.Style$Builder;
import nexus.libs.kyori.adventure.text.format.Style$Merge;
import nexus.libs.kyori.adventure.text.format.TextColor;
import nexus.libs.kyori.adventure.text.format.TextDecoration;
import nexus.libs.kyori.adventure.text.format.TextDecoration$State;
import nexus.libs.kyori.adventure.util.Buildable$Builder;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface ComponentBuilder<C extends BuildableComponent<C, B>, B extends ComponentBuilder<C, B>>
extends AbstractBuilder<C>,
ComponentBuilderApplicable,
ComponentLike,
MutableStyleSetter<B>,
Buildable$Builder<C> {
    @Contract(value="_ -> this")
    @NotNull
    public B append(@NotNull Component var1);

    @Contract(value="_ -> this")
    @NotNull
    default public B append(@NotNull ComponentLike componentLike) {
        return this.append(componentLike.asComponent());
    }

    @Contract(value="_ -> this")
    @NotNull
    default public B append(@NotNull ComponentBuilder<?, ?> componentBuilder) {
        return this.append((Component)componentBuilder.build());
    }

    @Contract(value="_ -> this")
    @NotNull
    public B append(Component ... var1);

    @Contract(value="_ -> this")
    @NotNull
    public B append(ComponentLike ... var1);

    @Contract(value="_ -> this")
    @NotNull
    public B append(@NotNull Iterable<? extends ComponentLike> var1);

    @NotNull
    default public B appendNewline() {
        return this.append((Component)Component.newline());
    }

    @NotNull
    default public B appendSpace() {
        return this.append((Component)Component.space());
    }

    @Contract(value="_ -> this")
    @NotNull
    default public B apply(@NotNull Consumer<? super ComponentBuilder<?, ?>> consumer) {
        consumer.accept(this);
        return (B)this;
    }

    @Contract(value="_ -> this")
    @NotNull
    public B applyDeep(@NotNull Consumer<? super ComponentBuilder<?, ?>> var1);

    @Contract(value="_ -> this")
    @NotNull
    public B mapChildren(@NotNull Function<BuildableComponent<?, ?>, ? extends BuildableComponent<?, ?>> var1);

    @Contract(value="_ -> this")
    @NotNull
    public B mapChildrenDeep(@NotNull Function<BuildableComponent<?, ?>, ? extends BuildableComponent<?, ?>> var1);

    @NotNull
    public List<Component> children();

    @Contract(value="_ -> this")
    @NotNull
    public B style(@NotNull Style var1);

    @Contract(value="_ -> this")
    @NotNull
    public B style(@NotNull Consumer<Style$Builder> var1);

    @Override
    @Contract(value="_ -> this")
    @NotNull
    public B font(@Nullable Key var1);

    @Override
    @Contract(value="_ -> this")
    @NotNull
    public B color(@Nullable TextColor var1);

    @Override
    @Contract(value="_ -> this")
    @NotNull
    public B colorIfAbsent(@Nullable TextColor var1);

    @Override
    @Contract(value="_, _ -> this")
    @NotNull
    default public B decorations(@NotNull Set<TextDecoration> set, boolean bl2) {
        return (B)((ComponentBuilder)MutableStyleSetter.super.decorations((Set)set, bl2));
    }

    @Override
    @Contract(value="_ -> this")
    @NotNull
    default public B decorate(@NotNull TextDecoration textDecoration) {
        return (B)this.decoration(textDecoration, TextDecoration$State.TRUE);
    }

    @Override
    @Contract(value="_ -> this")
    @NotNull
    default public B decorate(TextDecoration ... textDecorationArray) {
        return (B)((ComponentBuilder)MutableStyleSetter.super.decorate(textDecorationArray));
    }

    @Override
    @Contract(value="_, _ -> this")
    @NotNull
    default public B decoration(@NotNull TextDecoration textDecoration, boolean bl2) {
        return (B)this.decoration(textDecoration, TextDecoration$State.byBoolean(bl2));
    }

    @Override
    @Contract(value="_ -> this")
    @NotNull
    default public B decorations(@NotNull Map<TextDecoration, TextDecoration$State> map) {
        return (B)((ComponentBuilder)MutableStyleSetter.super.decorations((Map)map));
    }

    @Override
    @Contract(value="_, _ -> this")
    @NotNull
    public B decoration(@NotNull TextDecoration var1, TextDecoration$State var2);

    @Override
    @Contract(value="_, _ -> this")
    @NotNull
    public B decorationIfAbsent(@NotNull TextDecoration var1, TextDecoration$State var2);

    @Override
    @Contract(value="_ -> this")
    @NotNull
    public B clickEvent(@Nullable ClickEvent var1);

    @Override
    @Contract(value="_ -> this")
    @NotNull
    public B hoverEvent(@Nullable HoverEventSource<?> var1);

    @Override
    @Contract(value="_ -> this")
    @NotNull
    public B insertion(@Nullable String var1);

    @Contract(value="_ -> this")
    @NotNull
    default public B mergeStyle(@NotNull Component component) {
        return this.mergeStyle(component, Style$Merge.all());
    }

    @Contract(value="_, _ -> this")
    @NotNull
    default public B mergeStyle(@NotNull Component component, Style$Merge ... style$MergeArray) {
        return this.mergeStyle(component, Style$Merge.merges(style$MergeArray));
    }

    @Contract(value="_, _ -> this")
    @NotNull
    public B mergeStyle(@NotNull Component var1, @NotNull Set<Style$Merge> var2);

    @NotNull
    public B resetStyle();

    @Override
    @NotNull
    public C build();

    @Contract(value="_ -> this")
    @NotNull
    default public B applicableApply(@NotNull ComponentBuilderApplicable componentBuilderApplicable) {
        componentBuilderApplicable.componentBuilderApply(this);
        return (B)this;
    }

    @Override
    default public void componentBuilderApply(@NotNull ComponentBuilder<?, ?> componentBuilder) {
        componentBuilder.append(this);
    }

    @Override
    @NotNull
    default public Component asComponent() {
        return this.build();
    }
}

