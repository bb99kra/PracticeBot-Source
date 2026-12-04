/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.TypeAdapter
 *  com.google.gson.TypeAdapterFactory
 *  com.google.gson.reflect.TypeToken
 */
package nexus.libs.kyori.adventure.text.serializer.gson;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import java.util.UUID;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.BlockNBTComponent$Pos;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.TranslationArgument;
import nexus.libs.kyori.adventure.text.event.ClickEvent$Action;
import nexus.libs.kyori.adventure.text.event.HoverEvent$Action;
import nexus.libs.kyori.adventure.text.event.HoverEvent$ShowEntity;
import nexus.libs.kyori.adventure.text.event.HoverEvent$ShowItem;
import nexus.libs.kyori.adventure.text.format.ShadowColor;
import nexus.libs.kyori.adventure.text.format.Style;
import nexus.libs.kyori.adventure.text.format.TextColor;
import nexus.libs.kyori.adventure.text.format.TextDecoration;
import nexus.libs.kyori.adventure.text.object.PlayerHeadObjectContents$ProfileProperty;
import nexus.libs.kyori.adventure.text.serializer.gson.BlockNBTComponentPosSerializer;
import nexus.libs.kyori.adventure.text.serializer.gson.ClickEventActionSerializer;
import nexus.libs.kyori.adventure.text.serializer.gson.ComponentSerializerImpl;
import nexus.libs.kyori.adventure.text.serializer.gson.HoverEventActionSerializer;
import nexus.libs.kyori.adventure.text.serializer.gson.KeySerializer;
import nexus.libs.kyori.adventure.text.serializer.gson.ProfilePropertySerializer;
import nexus.libs.kyori.adventure.text.serializer.gson.ShadowColorSerializer;
import nexus.libs.kyori.adventure.text.serializer.gson.ShowEntitySerializer;
import nexus.libs.kyori.adventure.text.serializer.gson.ShowItemSerializer;
import nexus.libs.kyori.adventure.text.serializer.gson.StyleSerializer;
import nexus.libs.kyori.adventure.text.serializer.gson.TextColorSerializer;
import nexus.libs.kyori.adventure.text.serializer.gson.TextColorWrapper;
import nexus.libs.kyori.adventure.text.serializer.gson.TextColorWrapper$Serializer;
import nexus.libs.kyori.adventure.text.serializer.gson.TextDecorationSerializer;
import nexus.libs.kyori.adventure.text.serializer.gson.TranslationArgumentSerializer;
import nexus.libs.kyori.adventure.text.serializer.gson.UUIDSerializer;
import nexus.libs.kyori.adventure.text.serializer.json.JSONOptions;
import nexus.libs.kyori.adventure.text.serializer.json.LegacyHoverEventSerializer;
import nexus.libs.kyori.option.OptionState;

final class SerializerFactory
implements TypeAdapterFactory {
    static final Class<Key> KEY_TYPE = Key.class;
    static final Class<Component> COMPONENT_TYPE = Component.class;
    static final Class<Style> STYLE_TYPE = Style.class;
    static final Class<ClickEvent$Action> CLICK_ACTION_TYPE = ClickEvent$Action.class;
    static final Class<HoverEvent$Action> HOVER_ACTION_TYPE = HoverEvent$Action.class;
    static final Class<HoverEvent$ShowItem> SHOW_ITEM_TYPE = HoverEvent$ShowItem.class;
    static final Class<HoverEvent$ShowEntity> SHOW_ENTITY_TYPE = HoverEvent$ShowEntity.class;
    static final Class<String> STRING_TYPE = String.class;
    static final Class<TextColorWrapper> COLOR_WRAPPER_TYPE = TextColorWrapper.class;
    static final Class<TextColor> COLOR_TYPE = TextColor.class;
    static final Class<ShadowColor> SHADOW_COLOR_TYPE = ShadowColor.class;
    static final Class<TextDecoration> TEXT_DECORATION_TYPE = TextDecoration.class;
    static final Class<BlockNBTComponent$Pos> BLOCK_NBT_POS_TYPE = BlockNBTComponent$Pos.class;
    static final Class<UUID> UUID_TYPE = UUID.class;
    static final Class<TranslationArgument> TRANSLATION_ARGUMENT_TYPE = TranslationArgument.class;
    static final Class<PlayerHeadObjectContents$ProfileProperty> PROFILE_PROPERTY_TYPE = PlayerHeadObjectContents$ProfileProperty.class;
    private final OptionState features;
    private final LegacyHoverEventSerializer legacyHoverSerializer;

    SerializerFactory(OptionState optionState, LegacyHoverEventSerializer legacyHoverEventSerializer) {
        this.features = optionState;
        this.legacyHoverSerializer = legacyHoverEventSerializer;
    }

    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        Class clazz = typeToken.getRawType();
        if (COMPONENT_TYPE.isAssignableFrom(clazz)) {
            return ComponentSerializerImpl.create(this.features, gson);
        }
        if (KEY_TYPE.isAssignableFrom(clazz)) {
            return KeySerializer.INSTANCE;
        }
        if (STYLE_TYPE.isAssignableFrom(clazz)) {
            return StyleSerializer.create(this.legacyHoverSerializer, this.features, gson);
        }
        if (CLICK_ACTION_TYPE.isAssignableFrom(clazz)) {
            return ClickEventActionSerializer.INSTANCE;
        }
        if (HOVER_ACTION_TYPE.isAssignableFrom(clazz)) {
            return HoverEventActionSerializer.INSTANCE;
        }
        if (SHOW_ITEM_TYPE.isAssignableFrom(clazz)) {
            return ShowItemSerializer.create(gson, this.features);
        }
        if (SHOW_ENTITY_TYPE.isAssignableFrom(clazz)) {
            return ShowEntitySerializer.create(gson, this.features);
        }
        if (COLOR_WRAPPER_TYPE.isAssignableFrom(clazz)) {
            return TextColorWrapper$Serializer.INSTANCE;
        }
        if (COLOR_TYPE.isAssignableFrom(clazz)) {
            return this.features.value(JSONOptions.EMIT_RGB) != false ? TextColorSerializer.INSTANCE : TextColorSerializer.DOWNSAMPLE_COLOR;
        }
        if (SHADOW_COLOR_TYPE.isAssignableFrom(clazz)) {
            return ShadowColorSerializer.create(this.features);
        }
        if (TEXT_DECORATION_TYPE.isAssignableFrom(clazz)) {
            return TextDecorationSerializer.INSTANCE;
        }
        if (BLOCK_NBT_POS_TYPE.isAssignableFrom(clazz)) {
            return BlockNBTComponentPosSerializer.INSTANCE;
        }
        if (UUID_TYPE.isAssignableFrom(clazz)) {
            return UUIDSerializer.uuidSerializer(this.features);
        }
        if (TRANSLATION_ARGUMENT_TYPE.isAssignableFrom(clazz)) {
            return TranslationArgumentSerializer.create(gson);
        }
        if (PROFILE_PROPERTY_TYPE.isAssignableFrom(clazz)) {
            return ProfilePropertySerializer.INSTANCE;
        }
        return null;
    }
}

