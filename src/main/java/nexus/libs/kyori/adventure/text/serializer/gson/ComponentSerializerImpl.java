/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 *  com.google.gson.TypeAdapter
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonToken
 *  com.google.gson.stream.JsonWriter
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.serializer.gson;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.BlockNBTComponent;
import nexus.libs.kyori.adventure.text.BlockNBTComponent$Pos;
import nexus.libs.kyori.adventure.text.BuildableComponent;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.EntityNBTComponent;
import nexus.libs.kyori.adventure.text.KeybindComponent;
import nexus.libs.kyori.adventure.text.NBTComponent;
import nexus.libs.kyori.adventure.text.NBTComponentBuilder;
import nexus.libs.kyori.adventure.text.ObjectComponent;
import nexus.libs.kyori.adventure.text.ScoreComponent;
import nexus.libs.kyori.adventure.text.SelectorComponent;
import nexus.libs.kyori.adventure.text.StorageNBTComponent;
import nexus.libs.kyori.adventure.text.TextComponent;
import nexus.libs.kyori.adventure.text.TranslatableComponent;
import nexus.libs.kyori.adventure.text.format.Style;
import nexus.libs.kyori.adventure.text.object.ObjectContents;
import nexus.libs.kyori.adventure.text.object.PlayerHeadObjectContents;
import nexus.libs.kyori.adventure.text.object.PlayerHeadObjectContents$Builder;
import nexus.libs.kyori.adventure.text.object.PlayerHeadObjectContents$ProfileProperty;
import nexus.libs.kyori.adventure.text.object.SpriteObjectContents;
import nexus.libs.kyori.adventure.text.serializer.gson.ComponentSerializerImpl$1;
import nexus.libs.kyori.adventure.text.serializer.gson.ComponentSerializerImpl$2;
import nexus.libs.kyori.adventure.text.serializer.gson.ComponentSerializerImpl$3;
import nexus.libs.kyori.adventure.text.serializer.gson.GsonHacks;
import nexus.libs.kyori.adventure.text.serializer.gson.SerializerFactory;
import nexus.libs.kyori.adventure.text.serializer.json.JSONOptions;
import nexus.libs.kyori.adventure.util.Buildable$Builder;
import nexus.libs.kyori.option.OptionState;
import org.jetbrains.annotations.Nullable;

final class ComponentSerializerImpl
extends TypeAdapter<Component> {
    static final Type COMPONENT_LIST_TYPE = new ComponentSerializerImpl$1().getType();
    static final Type TRANSLATABLE_ARGUMENT_LIST_TYPE = new ComponentSerializerImpl$2().getType();
    static final Type PROPERTY_LIST_TYPE = new ComponentSerializerImpl$3().getType();
    private final boolean emitCompactTextComponent;
    private final Gson gson;

    static TypeAdapter<Component> create(OptionState optionState, Gson gson) {
        return new ComponentSerializerImpl(optionState.value(JSONOptions.EMIT_COMPACT_TEXT_COMPONENT), gson).nullSafe();
    }

    private ComponentSerializerImpl(boolean bl2, Gson gson) {
        this.emitCompactTextComponent = bl2;
        this.gson = gson;
    }

    /*
     * WARNING - void declaration
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public BuildableComponent<?, ?> read(JsonReader jsonReader) {
        Object object;
        JsonToken jsonToken = jsonReader.peek();
        if (jsonToken == JsonToken.STRING || jsonToken == JsonToken.NUMBER || jsonToken == JsonToken.BOOLEAN) {
            return Component.text(GsonHacks.readString(jsonReader));
        }
        if (jsonToken == JsonToken.BEGIN_ARRAY) {
            void var3_4;
            Object var3_3 = null;
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                Object object2 = this.read(jsonReader);
                if (var3_4 == null) {
                    Buildable$Builder buildable$Builder = object2.toBuilder();
                    continue;
                }
                var3_4.append((Component)object2);
            }
            if (var3_4 == null) {
                throw ComponentSerializerImpl.notSureHowToDeserialize(jsonReader.getPath());
            }
            jsonReader.endArray();
            return var3_4.build();
        }
        if (jsonToken != JsonToken.BEGIN_OBJECT) {
            throw ComponentSerializerImpl.notSureHowToDeserialize(jsonReader.getPath());
        }
        JsonObject jsonObject = new JsonObject();
        List list = Collections.emptyList();
        String string = null;
        String string2 = null;
        String string3 = null;
        List list2 = null;
        String string4 = null;
        String string5 = null;
        String string6 = null;
        String string7 = null;
        String string8 = null;
        String string9 = null;
        boolean bl2 = false;
        BlockNBTComponent$Pos blockNBTComponent$Pos = null;
        String string10 = null;
        Key key = null;
        Object object3 = null;
        Key key2 = null;
        Key key3 = null;
        PlayerHeadObjectContents$Builder playerHeadObjectContents$Builder = null;
        boolean bl3 = false;
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String string11;
            object = jsonReader.nextName();
            if (((String)object).equals("text")) {
                string = GsonHacks.readString(jsonReader);
                continue;
            }
            if (((String)object).equals("translate")) {
                string2 = jsonReader.nextString();
                continue;
            }
            if (((String)object).equals("fallback")) {
                string3 = jsonReader.nextString();
                continue;
            }
            if (((String)object).equals("with")) {
                list2 = (List)this.gson.fromJson(jsonReader, TRANSLATABLE_ARGUMENT_LIST_TYPE);
                continue;
            }
            if (((String)object).equals("score")) {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    string11 = jsonReader.nextName();
                    if (string11.equals("name")) {
                        string4 = jsonReader.nextString();
                        continue;
                    }
                    if (string11.equals("objective")) {
                        string5 = jsonReader.nextString();
                        continue;
                    }
                    if (string11.equals("value")) {
                        string6 = jsonReader.nextString();
                        continue;
                    }
                    jsonReader.skipValue();
                }
                if (string4 == null || string5 == null) {
                    throw new JsonParseException("A score component requires a name and objective");
                }
                jsonReader.endObject();
                continue;
            }
            if (((String)object).equals("selector")) {
                string7 = jsonReader.nextString();
                continue;
            }
            if (((String)object).equals("keybind")) {
                string8 = jsonReader.nextString();
                continue;
            }
            if (((String)object).equals("nbt")) {
                string9 = jsonReader.nextString();
                continue;
            }
            if (((String)object).equals("interpret")) {
                bl2 = jsonReader.nextBoolean();
                continue;
            }
            if (((String)object).equals("block")) {
                blockNBTComponent$Pos = (BlockNBTComponent$Pos)this.gson.fromJson(jsonReader, SerializerFactory.BLOCK_NBT_POS_TYPE);
                continue;
            }
            if (((String)object).equals("entity")) {
                string10 = jsonReader.nextString();
                continue;
            }
            if (((String)object).equals("storage")) {
                key = (Key)this.gson.fromJson(jsonReader, SerializerFactory.KEY_TYPE);
                continue;
            }
            if (((String)object).equals("extra")) {
                list = (List)this.gson.fromJson(jsonReader, COMPONENT_LIST_TYPE);
                continue;
            }
            if (((String)object).equals("separator")) {
                object3 = this.read(jsonReader);
                continue;
            }
            if (((String)object).equals("atlas")) {
                key2 = (Key)this.gson.fromJson(jsonReader, SerializerFactory.KEY_TYPE);
                continue;
            }
            if (((String)object).equals("sprite")) {
                key3 = (Key)this.gson.fromJson(jsonReader, SerializerFactory.KEY_TYPE);
                continue;
            }
            if (((String)object).equals("player")) {
                if (playerHeadObjectContents$Builder == null) {
                    playerHeadObjectContents$Builder = ObjectContents.playerHead();
                }
                if ((string11 = jsonReader.peek()) == JsonToken.STRING) {
                    bl3 = true;
                    playerHeadObjectContents$Builder.name(jsonReader.nextString());
                    continue;
                }
                if (string11 == JsonToken.BEGIN_OBJECT) {
                    bl3 = true;
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String string12 = jsonReader.nextName();
                        if (string12.equals("name")) {
                            playerHeadObjectContents$Builder.name(jsonReader.nextString());
                            continue;
                        }
                        if (string12.equals("id")) {
                            playerHeadObjectContents$Builder.id((UUID)this.gson.fromJson(jsonReader, SerializerFactory.UUID_TYPE));
                            continue;
                        }
                        if (string12.equals("properties")) {
                            JsonToken jsonToken2 = jsonReader.peek();
                            if (jsonToken2 == JsonToken.BEGIN_ARRAY) {
                                playerHeadObjectContents$Builder.profileProperties((Collection)this.gson.fromJson(jsonReader, PROPERTY_LIST_TYPE));
                                continue;
                            }
                            if (jsonToken2 == JsonToken.BEGIN_OBJECT) {
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String string13 = jsonReader.nextName();
                                    jsonReader.beginArray();
                                    while (jsonReader.hasNext()) {
                                        playerHeadObjectContents$Builder.profileProperty(PlayerHeadObjectContents.property(string13, jsonReader.nextString()));
                                    }
                                    jsonReader.endArray();
                                }
                                jsonReader.endObject();
                                continue;
                            }
                            jsonReader.skipValue();
                            continue;
                        }
                        if (string12.equals("texture")) {
                            playerHeadObjectContents$Builder.texture((Key)this.gson.fromJson(jsonReader, SerializerFactory.KEY_TYPE));
                            continue;
                        }
                        jsonReader.skipValue();
                    }
                    jsonReader.endObject();
                    continue;
                }
                jsonReader.skipValue();
                continue;
            }
            if (((String)object).equals("hat")) {
                if (playerHeadObjectContents$Builder == null) {
                    playerHeadObjectContents$Builder = ObjectContents.playerHead();
                }
                playerHeadObjectContents$Builder.hat(jsonReader.nextBoolean());
                continue;
            }
            jsonObject.add((String)object, (JsonElement)this.gson.fromJson(jsonReader, JsonElement.class));
        }
        if (string != null) {
            object = Component.text().content(string);
        } else if (string2 != null) {
            object = list2 != null ? Component.translatable().key(string2).fallback(string3).arguments(list2) : Component.translatable().key(string2).fallback(string3);
        } else if (string4 != null && string5 != null) {
            object = string6 == null ? Component.score().name(string4).objective(string5) : Component.score().name(string4).objective(string5).value(string6);
        } else if (string7 != null) {
            object = Component.selector().pattern(string7).separator((ComponentLike)object3);
        } else if (string8 != null) {
            object = Component.keybind().keybind(string8);
        } else if (string9 != null) {
            if (blockNBTComponent$Pos != null) {
                object = ComponentSerializerImpl.nbt(Component.blockNBT(), string9, bl2, object3).pos(blockNBTComponent$Pos);
            } else if (string10 != null) {
                object = ComponentSerializerImpl.nbt(Component.entityNBT(), string9, bl2, object3).selector(string10);
            } else {
                if (key == null) throw ComponentSerializerImpl.notSureHowToDeserialize(jsonReader.getPath());
                object = ComponentSerializerImpl.nbt(Component.storageNBT(), string9, bl2, object3).storage(key);
            }
        } else if (key3 != null) {
            object = Component.object().contents(ObjectContents.sprite(key2 != null ? key2 : SpriteObjectContents.DEFAULT_ATLAS, key3));
        } else {
            if (playerHeadObjectContents$Builder == null || !bl3) throw ComponentSerializerImpl.notSureHowToDeserialize(jsonReader.getPath());
            object = Component.object().contents(playerHeadObjectContents$Builder.build());
        }
        object.style((Style)this.gson.fromJson((JsonElement)jsonObject, SerializerFactory.STYLE_TYPE)).append(list);
        jsonReader.endObject();
        return object.build();
    }

    private static <C extends NBTComponent<C, B>, B extends NBTComponentBuilder<C, B>> B nbt(B b2, String string, boolean bl2, @Nullable Component component) {
        return b2.nbtPath(string).interpret(bl2).separator(component);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void write(JsonWriter jsonWriter, Component component) {
        Object object;
        Object object2;
        if (component instanceof TextComponent && component.children().isEmpty() && !component.hasStyling() && this.emitCompactTextComponent) {
            jsonWriter.value(((TextComponent)component).content());
            return;
        }
        jsonWriter.beginObject();
        if (component.hasStyling() && (object2 = this.gson.toJsonTree((Object)component.style(), SerializerFactory.STYLE_TYPE)).isJsonObject()) {
            for (Object object3 : object2.getAsJsonObject().entrySet()) {
                jsonWriter.name((String)object3.getKey());
                this.gson.toJson((JsonElement)object3.getValue(), jsonWriter);
            }
        }
        if (!component.children().isEmpty()) {
            jsonWriter.name("extra");
            this.gson.toJson(component.children(), COMPONENT_LIST_TYPE, jsonWriter);
        }
        if (component instanceof TextComponent) {
            jsonWriter.name("text");
            jsonWriter.value(((TextComponent)component).content());
        } else if (component instanceof TranslatableComponent) {
            object2 = (TranslatableComponent)component;
            jsonWriter.name("translate");
            jsonWriter.value(object2.key());
            object = object2.fallback();
            if (object != null) {
                jsonWriter.name("fallback");
                jsonWriter.value((String)object);
            }
            if (!object2.arguments().isEmpty()) {
                jsonWriter.name("with");
                this.gson.toJson(object2.arguments(), TRANSLATABLE_ARGUMENT_LIST_TYPE, jsonWriter);
            }
        } else if (component instanceof ScoreComponent) {
            object2 = (ScoreComponent)component;
            jsonWriter.name("score");
            jsonWriter.beginObject();
            jsonWriter.name("name");
            jsonWriter.value(object2.name());
            jsonWriter.name("objective");
            jsonWriter.value(object2.objective());
            if (object2.value() != null) {
                jsonWriter.name("value");
                jsonWriter.value(object2.value());
            }
            jsonWriter.endObject();
        } else if (component instanceof SelectorComponent) {
            object2 = (SelectorComponent)component;
            jsonWriter.name("selector");
            jsonWriter.value(object2.pattern());
            this.serializeSeparator(jsonWriter, object2.separator());
        } else if (component instanceof KeybindComponent) {
            jsonWriter.name("keybind");
            jsonWriter.value(((KeybindComponent)component).keybind());
        } else if (component instanceof NBTComponent) {
            object2 = (NBTComponent)component;
            jsonWriter.name("nbt");
            jsonWriter.value(object2.nbtPath());
            jsonWriter.name("interpret");
            jsonWriter.value(object2.interpret());
            this.serializeSeparator(jsonWriter, object2.separator());
            if (component instanceof BlockNBTComponent) {
                jsonWriter.name("block");
                this.gson.toJson((Object)((BlockNBTComponent)component).pos(), SerializerFactory.BLOCK_NBT_POS_TYPE, jsonWriter);
            } else if (component instanceof EntityNBTComponent) {
                jsonWriter.name("entity");
                jsonWriter.value(((EntityNBTComponent)component).selector());
            } else {
                if (!(component instanceof StorageNBTComponent)) throw ComponentSerializerImpl.notSureHowToSerialize(component);
                jsonWriter.name("storage");
                this.gson.toJson((Object)((StorageNBTComponent)component).storage(), SerializerFactory.KEY_TYPE, jsonWriter);
            }
        } else {
            Object object3;
            if (!(component instanceof ObjectComponent)) throw ComponentSerializerImpl.notSureHowToSerialize(component);
            object2 = (ObjectComponent)component;
            object = object2.contents();
            if (object instanceof SpriteObjectContents) {
                object3 = (SpriteObjectContents)object;
                if (!object3.atlas().equals(SpriteObjectContents.DEFAULT_ATLAS)) {
                    jsonWriter.name("atlas");
                    this.gson.toJson((Object)object3.atlas(), SerializerFactory.KEY_TYPE, jsonWriter);
                }
                jsonWriter.name("sprite");
                this.gson.toJson((Object)object3.sprite(), SerializerFactory.KEY_TYPE, jsonWriter);
            } else {
                if (!(object instanceof PlayerHeadObjectContents)) throw ComponentSerializerImpl.notSureHowToSerialize(component);
                object3 = (PlayerHeadObjectContents)object;
                jsonWriter.name("hat");
                jsonWriter.value(object3.hat());
                String string = object3.name();
                UUID uUID = object3.id();
                List<PlayerHeadObjectContents$ProfileProperty> list = object3.profileProperties();
                Key key = object3.texture();
                jsonWriter.name("player");
                if (string != null && uUID == null && list.isEmpty() && key == null) {
                    jsonWriter.value(string);
                } else {
                    jsonWriter.beginObject();
                    if (string != null) {
                        jsonWriter.name("name");
                        jsonWriter.value(string);
                    }
                    if (uUID != null) {
                        jsonWriter.name("id");
                        this.gson.toJson((Object)uUID, SerializerFactory.UUID_TYPE, jsonWriter);
                    }
                    if (!list.isEmpty()) {
                        jsonWriter.name("properties");
                        this.gson.toJson(list, PROPERTY_LIST_TYPE, jsonWriter);
                    }
                    if (key != null) {
                        jsonWriter.name("texture");
                        this.gson.toJson((Object)key, SerializerFactory.KEY_TYPE, jsonWriter);
                    }
                    jsonWriter.endObject();
                }
            }
        }
        jsonWriter.endObject();
    }

    private void serializeSeparator(JsonWriter jsonWriter, @Nullable Component component) {
        if (component != null) {
            jsonWriter.name("separator");
            this.write(jsonWriter, component);
        }
    }

    static JsonParseException notSureHowToDeserialize(Object object) {
        return new JsonParseException("Don't know how to turn " + object + " into a Component");
    }

    private static IllegalArgumentException notSureHowToSerialize(Component component) {
        return new IllegalArgumentException("Don't know how to serialize " + component + " as a Component");
    }
}

