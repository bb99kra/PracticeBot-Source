/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.flattener;

import java.util.ArrayDeque;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.KeybindComponent;
import nexus.libs.kyori.adventure.text.ObjectComponent;
import nexus.libs.kyori.adventure.text.ScoreComponent;
import nexus.libs.kyori.adventure.text.SelectorComponent;
import nexus.libs.kyori.adventure.text.TextComponent;
import nexus.libs.kyori.adventure.text.TranslatableComponent;
import nexus.libs.kyori.adventure.text.flattener.ComponentFlattener;
import nexus.libs.kyori.adventure.text.flattener.ComponentFlattener$Builder;
import nexus.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl$BuilderImpl;
import nexus.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl$Handler;
import nexus.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl$StackEntry;
import nexus.libs.kyori.adventure.text.flattener.FlattenerListener;
import nexus.libs.kyori.adventure.text.format.Style;
import nexus.libs.kyori.adventure.text.object.ObjectContents;
import nexus.libs.kyori.adventure.text.object.PlayerHeadObjectContents;
import nexus.libs.kyori.adventure.text.object.SpriteObjectContents;
import nexus.libs.kyori.adventure.util.InheritanceAwareMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class ComponentFlattenerImpl
implements ComponentFlattener {
    static final ComponentFlattener BASIC = (ComponentFlattener)new ComponentFlattenerImpl$BuilderImpl().mapper(KeybindComponent.class, keybindComponent -> keybindComponent.keybind()).mapper(ScoreComponent.class, scoreComponent -> {
        String string = scoreComponent.value();
        return string != null ? string : "";
    }).mapper(SelectorComponent.class, SelectorComponent::pattern).mapper(TextComponent.class, TextComponent::content).mapper(TranslatableComponent.class, translatableComponent -> {
        String string = translatableComponent.fallback();
        return string != null ? string : translatableComponent.key();
    }).mapper(ObjectComponent.class, objectComponent -> {
        ObjectContents objectContents = objectComponent.contents();
        if (objectContents instanceof SpriteObjectContents) {
            SpriteObjectContents spriteObjectContents = (SpriteObjectContents)objectContents;
            Key key = spriteObjectContents.atlas();
            return "[" + spriteObjectContents.sprite().asMinimalString() + (!key.equals(SpriteObjectContents.DEFAULT_ATLAS) ? "@" + key.asMinimalString() : "") + "]";
        }
        if (objectContents instanceof PlayerHeadObjectContents) {
            PlayerHeadObjectContents playerHeadObjectContents = (PlayerHeadObjectContents)objectContents;
            return "[" + (playerHeadObjectContents.name() != null ? playerHeadObjectContents.name() : "unknown player") + " head]";
        }
        return "";
    }).build();
    static final ComponentFlattener TEXT_ONLY = (ComponentFlattener)new ComponentFlattenerImpl$BuilderImpl().mapper(TextComponent.class, TextComponent::content).build();
    private static final int MAX_DEPTH = 512;
    private final InheritanceAwareMap<Component, ComponentFlattenerImpl$Handler> flatteners;
    private final Function<Component, String> unknownHandler;
    private final int maxNestedDepth;

    ComponentFlattenerImpl(InheritanceAwareMap<Component, ComponentFlattenerImpl$Handler> inheritanceAwareMap, @Nullable Function<Component, String> function, int n2) {
        this.flatteners = inheritanceAwareMap;
        this.unknownHandler = function;
        this.maxNestedDepth = n2;
    }

    @Override
    public void flatten(@NotNull Component component, @NotNull FlattenerListener flattenerListener) {
        this.flatten0(component, flattenerListener, 0, 0);
    }

    private void flatten0(@NotNull Component component, @NotNull FlattenerListener flattenerListener, int n2, int n3) {
        Object object;
        Objects.requireNonNull(component, "input");
        Objects.requireNonNull(flattenerListener, "listener");
        if (component == Component.empty()) {
            return;
        }
        if (this.maxNestedDepth != -1 && n3 > this.maxNestedDepth) {
            throw new IllegalStateException("Exceeded maximum nesting depth of " + this.maxNestedDepth + " while attempting to flatten components!");
        }
        ArrayDeque<ComponentFlattenerImpl$StackEntry> arrayDeque = new ArrayDeque<ComponentFlattenerImpl$StackEntry>();
        ArrayDeque<Style> arrayDeque2 = new ArrayDeque<Style>();
        arrayDeque.push(new ComponentFlattenerImpl$StackEntry(component, n2, 1));
        while (!arrayDeque.isEmpty()) {
            object = (ComponentFlattenerImpl$StackEntry)arrayDeque.pop();
            int n4 = ((ComponentFlattenerImpl$StackEntry)object).depth;
            if (n4 > 512) {
                throw new IllegalStateException("Exceeded maximum depth of 512 while attempting to flatten components!");
            }
            Component component2 = ((ComponentFlattenerImpl$StackEntry)object).component;
            ComponentFlattenerImpl$Handler componentFlattenerImpl$Handler = this.flattener(component2);
            Style style = component2.style();
            flattenerListener.pushStyle(style);
            arrayDeque2.push(style);
            if (componentFlattenerImpl$Handler != null) {
                componentFlattenerImpl$Handler.handle(this, component2, flattenerListener, n4, n3);
            }
            if (!component2.children().isEmpty() && flattenerListener.shouldContinue()) {
                List<Component> list = component2.children();
                for (int i2 = list.size() - 1; i2 >= 0; --i2) {
                    if (i2 == list.size() - 1) {
                        arrayDeque.push(new ComponentFlattenerImpl$StackEntry(list.get(i2), n4 + 1, ((ComponentFlattenerImpl$StackEntry)object).stylesToPop + 1));
                        continue;
                    }
                    arrayDeque.push(new ComponentFlattenerImpl$StackEntry(list.get(i2), n4 + 1, 1));
                }
                continue;
            }
            for (int i3 = ((ComponentFlattenerImpl$StackEntry)object).stylesToPop; i3 > 0; --i3) {
                Style style2 = (Style)arrayDeque2.pop();
                flattenerListener.popStyle(style2);
            }
        }
        while (!arrayDeque2.isEmpty()) {
            object = (Style)arrayDeque2.pop();
            flattenerListener.popStyle((Style)object);
        }
    }

    @Nullable
    private <T extends Component> ComponentFlattenerImpl$Handler flattener(T t2) {
        ComponentFlattenerImpl$Handler componentFlattenerImpl$Handler = this.flatteners.get(t2.getClass());
        if (componentFlattenerImpl$Handler == null && this.unknownHandler != null) {
            return (componentFlattenerImpl, component, flattenerListener, n2, n3) -> flattenerListener.component(this.unknownHandler.apply(component));
        }
        return componentFlattenerImpl$Handler;
    }

    @Override
    public ComponentFlattener$Builder toBuilder() {
        return new ComponentFlattenerImpl$BuilderImpl(this.flatteners, this.unknownHandler, this.maxNestedDepth);
    }

    static /* synthetic */ void access$000(ComponentFlattenerImpl componentFlattenerImpl, Component component, FlattenerListener flattenerListener, int n2, int n3) {
        componentFlattenerImpl.flatten0(component, flattenerListener, n2, n3);
    }
}

