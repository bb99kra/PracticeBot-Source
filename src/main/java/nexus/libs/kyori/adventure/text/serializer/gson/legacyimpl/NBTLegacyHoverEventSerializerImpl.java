/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.serializer.gson.legacyimpl;

import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.event.HoverEvent$ShowEntity;
import nexus.libs.kyori.adventure.text.event.HoverEvent$ShowItem;
import nexus.libs.kyori.adventure.text.serializer.gson.LegacyHoverEventSerializer;
import nexus.libs.kyori.adventure.text.serializer.json.legacyimpl.NBTLegacyHoverEventSerializer;
import nexus.libs.kyori.adventure.util.Codec$Decoder;
import nexus.libs.kyori.adventure.util.Codec$Encoder;
import org.jetbrains.annotations.NotNull;

@Deprecated
final class NBTLegacyHoverEventSerializerImpl
implements LegacyHoverEventSerializer {
    static final NBTLegacyHoverEventSerializerImpl INSTANCE = new NBTLegacyHoverEventSerializerImpl();
    static final nexus.libs.kyori.adventure.text.serializer.json.LegacyHoverEventSerializer NEW_INSTANCE = NBTLegacyHoverEventSerializer.get();

    private NBTLegacyHoverEventSerializerImpl() {
    }

    @Override
    public HoverEvent$ShowItem deserializeShowItem(@NotNull Component component) {
        return NEW_INSTANCE.deserializeShowItem(component);
    }

    @Override
    public HoverEvent$ShowEntity deserializeShowEntity(@NotNull Component component, Codec$Decoder<Component, String, ? extends RuntimeException> codec$Decoder) {
        return NEW_INSTANCE.deserializeShowEntity(component, codec$Decoder);
    }

    @Override
    @NotNull
    public Component serializeShowItem(HoverEvent$ShowItem hoverEvent$ShowItem) {
        return NEW_INSTANCE.serializeShowItem(hoverEvent$ShowItem);
    }

    @Override
    @NotNull
    public Component serializeShowEntity(HoverEvent$ShowEntity hoverEvent$ShowEntity, Codec$Encoder<Component, String, ? extends RuntimeException> codec$Encoder) {
        return NEW_INSTANCE.serializeShowEntity(hoverEvent$ShowEntity, codec$Encoder);
    }
}

