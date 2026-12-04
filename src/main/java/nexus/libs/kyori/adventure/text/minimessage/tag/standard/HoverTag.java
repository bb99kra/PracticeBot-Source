/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.minimessage.tag.standard;

import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.event.HoverEvent;
import nexus.libs.kyori.adventure.text.event.HoverEvent$Action;
import nexus.libs.kyori.adventure.text.format.Style;
import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.SerializableResolver;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.StyleClaim;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.TokenEmitter;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import nexus.libs.kyori.adventure.text.minimessage.tag.standard.HoverTag$ActionHandler;
import nexus.libs.kyori.adventure.text.minimessage.tag.standard.HoverTag$ShowEntity;
import nexus.libs.kyori.adventure.text.minimessage.tag.standard.HoverTag$ShowItem;
import nexus.libs.kyori.adventure.text.minimessage.tag.standard.HoverTag$ShowText;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class HoverTag {
    private static final String HOVER = "hover";
    static final TagResolver RESOLVER = SerializableResolver.claimingStyle("hover", HoverTag::create, StyleClaim.claim("hover", Style::hoverEvent, HoverTag::emit));

    private HoverTag() {
    }

    static Tag create(ArgumentQueue argumentQueue, Context context) {
        String string = argumentQueue.popOr("Hover event requires an action as its first argument").value();
        HoverEvent$Action<?> hoverEvent$Action = HoverEvent$Action.NAMES.value(string);
        HoverTag$ActionHandler<?> hoverTag$ActionHandler = HoverTag.actionHandler(hoverEvent$Action);
        if (hoverTag$ActionHandler == null) {
            throw context.newException("Don't know how to turn '" + argumentQueue + "' into a hover event", argumentQueue);
        }
        return Tag.styling(HoverEvent.hoverEvent(hoverEvent$Action, hoverTag$ActionHandler.parse(argumentQueue, context)));
    }

    static void emit(HoverEvent<?> hoverEvent, TokenEmitter tokenEmitter) {
        HoverTag$ActionHandler<?> hoverTag$ActionHandler = HoverTag.actionHandler(hoverEvent.action());
        tokenEmitter.tag(HOVER).argument(HoverEvent$Action.NAMES.key(hoverEvent.action()));
        hoverTag$ActionHandler.emit(hoverEvent.value(), tokenEmitter);
    }

    @Nullable
    static <V> HoverTag$ActionHandler<V> actionHandler(HoverEvent$Action<V> hoverEvent$Action) {
        HoverTag$ActionHandler<Component> hoverTag$ActionHandler = null;
        if (hoverEvent$Action == HoverEvent$Action.SHOW_TEXT) {
            hoverTag$ActionHandler = HoverTag$ShowText.access$000();
        } else if (hoverEvent$Action == HoverEvent$Action.SHOW_ITEM) {
            hoverTag$ActionHandler = HoverTag$ShowItem.access$100();
        } else if (hoverEvent$Action == HoverEvent$Action.SHOW_ENTITY) {
            hoverTag$ActionHandler = HoverTag$ShowEntity.INSTANCE;
        }
        return hoverTag$ActionHandler;
    }

    @NotNull
    static String compactAsString(@NotNull Key key) {
        if (key.namespace().equals("minecraft")) {
            return key.value();
        }
        return key.asString();
    }
}

