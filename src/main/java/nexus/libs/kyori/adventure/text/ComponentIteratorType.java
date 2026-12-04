/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text;

import java.util.Deque;
import java.util.List;
import java.util.Set;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentIteratorFlag;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.TranslatableComponent;
import nexus.libs.kyori.adventure.text.TranslationArgument;
import nexus.libs.kyori.adventure.text.event.HoverEvent;
import nexus.libs.kyori.adventure.text.event.HoverEvent$Action;
import nexus.libs.kyori.adventure.text.event.HoverEvent$ShowEntity;
import nexus.libs.kyori.examination.Examinable;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@FunctionalInterface
@ApiStatus.NonExtendable
public interface ComponentIteratorType {
    public static final ComponentIteratorType DEPTH_FIRST = (component, deque, set) -> {
        int n2;
        List<TranslationArgument> list;
        Examinable examinable;
        if (set.contains((Object)ComponentIteratorFlag.INCLUDE_TRANSLATABLE_COMPONENT_ARGUMENTS) && component instanceof TranslatableComponent) {
            examinable = (TranslatableComponent)component;
            list = examinable.arguments();
            for (n2 = list.size() - 1; n2 >= 0; --n2) {
                deque.addFirst(((ComponentLike)list.get(n2)).asComponent());
            }
        }
        if ((examinable = component.hoverEvent()) != null) {
            list = ((HoverEvent)examinable).action();
            if (set.contains((Object)ComponentIteratorFlag.INCLUDE_HOVER_SHOW_ENTITY_NAME) && list == HoverEvent$Action.SHOW_ENTITY) {
                deque.addFirst(((HoverEvent$ShowEntity)((HoverEvent)examinable).value()).name());
            } else if (set.contains((Object)ComponentIteratorFlag.INCLUDE_HOVER_SHOW_TEXT_COMPONENT) && list == HoverEvent$Action.SHOW_TEXT) {
                deque.addFirst((Component)((HoverEvent)examinable).value());
            }
        }
        list = component.children();
        for (n2 = list.size() - 1; n2 >= 0; --n2) {
            deque.addFirst((Component)((Object)list.get(n2)));
        }
    };
    public static final ComponentIteratorType BREADTH_FIRST = (component, deque, set) -> {
        Object object;
        Object object2;
        if (set.contains((Object)ComponentIteratorFlag.INCLUDE_TRANSLATABLE_COMPONENT_ARGUMENTS) && component instanceof TranslatableComponent) {
            object2 = ((TranslatableComponent)component).arguments().iterator();
            while (object2.hasNext()) {
                object = (TranslationArgument)object2.next();
                deque.add(object.asComponent());
            }
        }
        if ((object2 = component.hoverEvent()) != null) {
            object = ((HoverEvent)object2).action();
            if (set.contains((Object)ComponentIteratorFlag.INCLUDE_HOVER_SHOW_ENTITY_NAME) && object == HoverEvent$Action.SHOW_ENTITY) {
                deque.addLast(((HoverEvent$ShowEntity)((HoverEvent)object2).value()).name());
            } else if (set.contains((Object)ComponentIteratorFlag.INCLUDE_HOVER_SHOW_TEXT_COMPONENT) && object == HoverEvent$Action.SHOW_TEXT) {
                deque.addLast((Component)((HoverEvent)object2).value());
            }
        }
        deque.addAll(component.children());
    };

    public void populate(@NotNull Component var1, @NotNull Deque<Component> var2, @NotNull Set<ComponentIteratorFlag> var3);
}

