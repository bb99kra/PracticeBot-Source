/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.minimessage.tag.standard;

import java.util.UUID;
import nexus.libs.kyori.adventure.key.InvalidKeyException;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.event.HoverEvent$ShowEntity;
import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.TokenEmitter;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import nexus.libs.kyori.adventure.text.minimessage.tag.standard.HoverTag;
import nexus.libs.kyori.adventure.text.minimessage.tag.standard.HoverTag$ActionHandler;
import org.jetbrains.annotations.NotNull;

final class HoverTag$ShowEntity
implements HoverTag$ActionHandler<HoverEvent$ShowEntity> {
    static final HoverTag$ShowEntity INSTANCE = new HoverTag$ShowEntity();

    private HoverTag$ShowEntity() {
    }

    @Override
    public HoverEvent$ShowEntity parse(@NotNull ArgumentQueue argumentQueue, @NotNull Context context) {
        try {
            Key key = Key.key(argumentQueue.popOr("Show entity needs a type argument").value());
            UUID uUID = UUID.fromString(argumentQueue.popOr("Show entity needs an entity UUID").value());
            if (argumentQueue.hasNext()) {
                Component component = context.deserialize(argumentQueue.pop().value());
                return HoverEvent$ShowEntity.showEntity(key, uUID, component);
            }
            return HoverEvent$ShowEntity.showEntity(key, uUID);
        }
        catch (IllegalArgumentException | InvalidKeyException runtimeException) {
            throw context.newException("Exception parsing show_entity hover", runtimeException, argumentQueue);
        }
    }

    @Override
    public void emit(HoverEvent$ShowEntity hoverEvent$ShowEntity, TokenEmitter tokenEmitter) {
        tokenEmitter.argument(HoverTag.compactAsString(hoverEvent$ShowEntity.type())).argument(hoverEvent$ShowEntity.id().toString());
        if (hoverEvent$ShowEntity.name() != null) {
            tokenEmitter.argument(hoverEvent$ShowEntity.name());
        }
    }
}

