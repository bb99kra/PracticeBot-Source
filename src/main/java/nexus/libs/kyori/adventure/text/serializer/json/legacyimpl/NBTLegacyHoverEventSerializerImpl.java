/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.serializer.json.legacyimpl;

import java.io.IOException;
import java.util.UUID;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.nbt.CompoundBinaryTag;
import nexus.libs.kyori.adventure.nbt.CompoundBinaryTag$Builder;
import nexus.libs.kyori.adventure.nbt.TagStringIO;
import nexus.libs.kyori.adventure.nbt.api.BinaryTagHolder;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.TextComponent;
import nexus.libs.kyori.adventure.text.event.HoverEvent$ShowEntity;
import nexus.libs.kyori.adventure.text.event.HoverEvent$ShowItem;
import nexus.libs.kyori.adventure.text.serializer.json.LegacyHoverEventSerializer;
import nexus.libs.kyori.adventure.util.Codec;
import nexus.libs.kyori.adventure.util.Codec$Decoder;
import nexus.libs.kyori.adventure.util.Codec$Encoder;
import org.jetbrains.annotations.NotNull;

final class NBTLegacyHoverEventSerializerImpl
implements LegacyHoverEventSerializer {
    static final NBTLegacyHoverEventSerializerImpl INSTANCE = new NBTLegacyHoverEventSerializerImpl();
    private static final TagStringIO SNBT_IO = TagStringIO.get();
    private static final Codec<CompoundBinaryTag, String, IOException, IOException> SNBT_CODEC = Codec.codec(SNBT_IO::asCompound, SNBT_IO::asString);
    static final String ITEM_TYPE = "id";
    static final String ITEM_COUNT = "Count";
    static final String ITEM_TAG = "tag";
    static final String ENTITY_NAME = "name";
    static final String ENTITY_TYPE = "type";
    static final String ENTITY_ID = "id";

    private NBTLegacyHoverEventSerializerImpl() {
    }

    @Override
    public HoverEvent$ShowItem deserializeShowItem(@NotNull Component component) {
        NBTLegacyHoverEventSerializerImpl.assertTextComponent(component);
        CompoundBinaryTag compoundBinaryTag = SNBT_CODEC.decode(((TextComponent)component).content());
        CompoundBinaryTag compoundBinaryTag2 = compoundBinaryTag.getCompound(ITEM_TAG);
        return HoverEvent$ShowItem.showItem(Key.key(compoundBinaryTag.getString("id")), (int)compoundBinaryTag.getByte(ITEM_COUNT, (byte)1), compoundBinaryTag2 == CompoundBinaryTag.empty() ? null : BinaryTagHolder.encode(compoundBinaryTag2, SNBT_CODEC));
    }

    @Override
    @NotNull
    public Component serializeShowItem(HoverEvent$ShowItem hoverEvent$ShowItem) {
        CompoundBinaryTag$Builder compoundBinaryTag$Builder = (CompoundBinaryTag$Builder)((CompoundBinaryTag$Builder)CompoundBinaryTag.builder().putString("id", hoverEvent$ShowItem.item().asString())).putByte(ITEM_COUNT, (byte)hoverEvent$ShowItem.count());
        BinaryTagHolder binaryTagHolder = hoverEvent$ShowItem.nbt();
        if (binaryTagHolder != null) {
            compoundBinaryTag$Builder.put(ITEM_TAG, binaryTagHolder.get(SNBT_CODEC));
        }
        return Component.text(SNBT_CODEC.encode(compoundBinaryTag$Builder.build()));
    }

    @Override
    public HoverEvent$ShowEntity deserializeShowEntity(@NotNull Component component, Codec$Decoder<Component, String, ? extends RuntimeException> codec$Decoder) {
        NBTLegacyHoverEventSerializerImpl.assertTextComponent(component);
        CompoundBinaryTag compoundBinaryTag = SNBT_CODEC.decode(((TextComponent)component).content());
        return HoverEvent$ShowEntity.showEntity(Key.key(compoundBinaryTag.getString(ENTITY_TYPE)), UUID.fromString(compoundBinaryTag.getString("id")), codec$Decoder.decode(compoundBinaryTag.getString(ENTITY_NAME)));
    }

    @Override
    @NotNull
    public Component serializeShowEntity(HoverEvent$ShowEntity hoverEvent$ShowEntity, Codec$Encoder<Component, String, ? extends RuntimeException> codec$Encoder) {
        CompoundBinaryTag$Builder compoundBinaryTag$Builder = (CompoundBinaryTag$Builder)((CompoundBinaryTag$Builder)CompoundBinaryTag.builder().putString("id", hoverEvent$ShowEntity.id().toString())).putString(ENTITY_TYPE, hoverEvent$ShowEntity.type().asString());
        Component component = hoverEvent$ShowEntity.name();
        if (component != null) {
            compoundBinaryTag$Builder.putString(ENTITY_NAME, codec$Encoder.encode(component));
        }
        return Component.text(SNBT_CODEC.encode(compoundBinaryTag$Builder.build()));
    }

    private static void assertTextComponent(Component component) {
        if (!(component instanceof TextComponent) || !component.children().isEmpty()) {
            throw new IllegalArgumentException("Legacy events must be single Component instances");
        }
    }
}

