/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.BuildableComponent;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentBuilder;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.event.ClickEvent;
import nexus.libs.kyori.adventure.text.event.HoverEventSource;
import nexus.libs.kyori.adventure.text.format.Style;
import nexus.libs.kyori.adventure.text.format.Style$Builder;
import nexus.libs.kyori.adventure.text.format.Style$Merge;
import nexus.libs.kyori.adventure.text.format.TextColor;
import nexus.libs.kyori.adventure.text.format.TextDecoration;
import nexus.libs.kyori.adventure.text.format.TextDecoration$State;
import nexus.libs.kyori.adventure.util.ARGBLike;
import nexus.libs.kyori.adventure.util.Buildable$Builder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

abstract class AbstractComponentBuilder<C extends BuildableComponent<C, B>, B extends ComponentBuilder<C, B>>
implements ComponentBuilder<C, B> {
    protected List<Component> children = Collections.emptyList();
    @Nullable
    private Style style;
    private Style$Builder styleBuilder;

    protected AbstractComponentBuilder() {
    }

    protected AbstractComponentBuilder(@NotNull C c2) {
        List<Component> list = c2.children();
        if (!list.isEmpty()) {
            this.children = new ArrayList<Component>(list);
        }
        if (c2.hasStyling()) {
            this.style = c2.style();
        }
    }

    @Override
    @NotNull
    public B append(@NotNull Component component) {
        if (component == Component.empty()) {
            return (B)this;
        }
        this.prepareChildren();
        this.children.add(Objects.requireNonNull(component, "component"));
        return (B)this;
    }

    @Override
    @NotNull
    public B append(Component ... componentArray) {
        return this.append((ComponentLike[])componentArray);
    }

    @Override
    @NotNull
    public B append(ComponentLike ... componentLikeArray) {
        Objects.requireNonNull(componentLikeArray, "components");
        boolean bl2 = false;
        int n2 = componentLikeArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            Component component = Objects.requireNonNull(componentLikeArray[i2], "components[?]").asComponent();
            if (component == Component.empty()) continue;
            if (!bl2) {
                this.prepareChildren();
                bl2 = true;
            }
            this.children.add(Objects.requireNonNull(component, "components[?]"));
        }
        return (B)this;
    }

    @Override
    @NotNull
    public B append(@NotNull Iterable<? extends ComponentLike> iterable) {
        Objects.requireNonNull(iterable, "components");
        boolean bl2 = false;
        for (ComponentLike componentLike : iterable) {
            Component component = Objects.requireNonNull(componentLike, "components[?]").asComponent();
            if (component == Component.empty()) continue;
            if (!bl2) {
                this.prepareChildren();
                bl2 = true;
            }
            this.children.add(Objects.requireNonNull(component, "components[?]"));
        }
        return (B)this;
    }

    private void prepareChildren() {
        if (this.children == Collections.emptyList()) {
            this.children = new ArrayList<Component>();
        }
    }

    @Override
    @NotNull
    public B applyDeep(@NotNull Consumer<? super ComponentBuilder<?, ?>> consumer) {
        this.apply(consumer);
        if (this.children == Collections.emptyList()) {
            return (B)this;
        }
        ListIterator<Component> listIterator = this.children.listIterator();
        while (listIterator.hasNext()) {
            Component component = listIterator.next();
            if (!(component instanceof BuildableComponent)) continue;
            Buildable$Builder buildable$Builder = ((BuildableComponent)component).toBuilder();
            buildable$Builder.applyDeep(consumer);
            listIterator.set((Component)buildable$Builder.build());
        }
        return (B)this;
    }

    @Override
    @NotNull
    public B mapChildren(@NotNull Function<BuildableComponent<?, ?>, ? extends BuildableComponent<?, ?>> function) {
        if (this.children == Collections.emptyList()) {
            return (B)this;
        }
        ListIterator<Component> listIterator = this.children.listIterator();
        while (listIterator.hasNext()) {
            BuildableComponent<?, ?> buildableComponent;
            Component component = listIterator.next();
            if (!(component instanceof BuildableComponent) || component == (buildableComponent = Objects.requireNonNull(function.apply((BuildableComponent)component), "mappedChild"))) continue;
            listIterator.set(buildableComponent);
        }
        return (B)this;
    }

    @Override
    @NotNull
    public B mapChildrenDeep(@NotNull Function<BuildableComponent<?, ?>, ? extends BuildableComponent<?, ?>> function) {
        if (this.children == Collections.emptyList()) {
            return (B)this;
        }
        ListIterator<Component> listIterator = this.children.listIterator();
        while (listIterator.hasNext()) {
            Component component = listIterator.next();
            if (!(component instanceof BuildableComponent)) continue;
            BuildableComponent<?, ?> buildableComponent = Objects.requireNonNull(function.apply((BuildableComponent)component), "mappedChild");
            if (buildableComponent.children().isEmpty()) {
                if (component == buildableComponent) continue;
                listIterator.set(buildableComponent);
                continue;
            }
            Buildable$Builder buildable$Builder = buildableComponent.toBuilder();
            buildable$Builder.mapChildrenDeep(function);
            listIterator.set((Component)buildable$Builder.build());
        }
        return (B)this;
    }

    @Override
    @NotNull
    public List<Component> children() {
        return Collections.unmodifiableList(this.children);
    }

    @Override
    @NotNull
    public B style(@NotNull Style style) {
        this.style = style;
        this.styleBuilder = null;
        return (B)this;
    }

    @Override
    @NotNull
    public B style(@NotNull Consumer<Style$Builder> consumer) {
        consumer.accept(this.styleBuilder());
        return (B)this;
    }

    @Override
    @NotNull
    public B font(@Nullable Key key) {
        this.styleBuilder().font(key);
        return (B)this;
    }

    @Override
    @NotNull
    public B color(@Nullable TextColor textColor) {
        this.styleBuilder().color(textColor);
        return (B)this;
    }

    @Override
    @NotNull
    public B colorIfAbsent(@Nullable TextColor textColor) {
        this.styleBuilder().colorIfAbsent(textColor);
        return (B)this;
    }

    @Override
    @NotNull
    public B shadowColor(@Nullable ARGBLike aRGBLike) {
        this.styleBuilder().shadowColor(aRGBLike);
        return (B)this;
    }

    @Override
    @NotNull
    public B shadowColorIfAbsent(@Nullable ARGBLike aRGBLike) {
        this.styleBuilder().shadowColorIfAbsent(aRGBLike);
        return (B)this;
    }

    @Override
    @NotNull
    public B decoration(@NotNull TextDecoration textDecoration, TextDecoration$State textDecoration$State) {
        this.styleBuilder().decoration(textDecoration, textDecoration$State);
        return (B)this;
    }

    @Override
    @NotNull
    public B decorationIfAbsent(@NotNull TextDecoration textDecoration, TextDecoration$State textDecoration$State) {
        this.styleBuilder().decorationIfAbsent(textDecoration, textDecoration$State);
        return (B)this;
    }

    @Override
    @NotNull
    public B clickEvent(@Nullable ClickEvent clickEvent) {
        this.styleBuilder().clickEvent(clickEvent);
        return (B)this;
    }

    @Override
    @NotNull
    public B hoverEvent(@Nullable HoverEventSource<?> hoverEventSource) {
        this.styleBuilder().hoverEvent((HoverEventSource)hoverEventSource);
        return (B)this;
    }

    @Override
    @NotNull
    public B insertion(@Nullable String string) {
        this.styleBuilder().insertion(string);
        return (B)this;
    }

    @Override
    @NotNull
    public B mergeStyle(@NotNull Component component, @NotNull Set<Style.Merge> set) {
        Style style = Objects.requireNonNull(component, "that").style();
        if (style.isEmpty() && set.isEmpty()) {
            return (B)this;
        }
        this.styleBuilder().merge(style, set);
        return (B)this;
    }

    @Override
    @NotNull
    public B resetStyle() {
        this.style = null;
        this.styleBuilder = null;
        return (B)this;
    }

    private Style$Builder styleBuilder() {
        if (this.styleBuilder == null) {
            if (this.style != null) {
                this.styleBuilder = this.style.toBuilder();
                this.style = null;
            } else {
                this.styleBuilder = Style.style();
            }
        }
        return this.styleBuilder;
    }

    protected final boolean hasStyle() {
        return this.styleBuilder != null || this.style != null;
    }

    @NotNull
    protected Style buildStyle() {
        if (this.styleBuilder != null) {
            return this.styleBuilder.build();
        }
        if (this.style != null) {
            return this.style;
        }
        return Style.empty();
    }
}

