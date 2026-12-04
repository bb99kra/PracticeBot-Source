/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.JsonParseException
 *  com.google.gson.TypeAdapter
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonToken
 *  com.google.gson.stream.JsonWriter
 */
package nexus.libs.kyori.adventure.text.serializer.gson;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.util.UUID;
import nexus.libs.kyori.adventure.key.InvalidKeyException;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.event.HoverEvent$ShowEntity;
import nexus.libs.kyori.adventure.text.serializer.gson.SerializerFactory;
import nexus.libs.kyori.adventure.text.serializer.json.JSONOptions;
import nexus.libs.kyori.option.OptionState;

final class ShowEntitySerializer
extends TypeAdapter<HoverEvent$ShowEntity> {
    private final Gson gson;
    private final boolean emitKeyAsTypeAndUuidAsId;

    static TypeAdapter<HoverEvent$ShowEntity> create(Gson gson, OptionState optionState) {
        return new ShowEntitySerializer(gson, optionState.value(JSONOptions.EMIT_HOVER_SHOW_ENTITY_KEY_AS_TYPE_AND_UUID_AS_ID)).nullSafe();
    }

    private ShowEntitySerializer(Gson gson, boolean bl2) {
        this.gson = gson;
        this.emitKeyAsTypeAndUuidAsId = bl2;
    }

    public HoverEvent$ShowEntity read(JsonReader jsonReader) {
        jsonReader.beginObject();
        Key key = null;
        UUID uUID = null;
        Component component = null;
        while (jsonReader.hasNext()) {
            String string;
            switch (string = jsonReader.nextName()) {
                case "id": {
                    if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
                        uUID = (UUID)this.gson.fromJson(jsonReader, UUID.class);
                        break;
                    }
                    String string2 = jsonReader.nextString();
                    if (string2.contains(":")) {
                        key = Key.key(string2);
                    }
                    try {
                        uUID = UUID.fromString(string2);
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        try {
                            key = Key.key(string2);
                        }
                        catch (InvalidKeyException invalidKeyException) {}
                    }
                    break;
                }
                case "type": {
                    key = (Key)this.gson.fromJson(jsonReader, Key.class);
                    break;
                }
                case "uuid": {
                    uUID = (UUID)this.gson.fromJson(jsonReader, UUID.class);
                    break;
                }
                case "name": {
                    component = (Component)this.gson.fromJson(jsonReader, SerializerFactory.COMPONENT_TYPE);
                    break;
                }
                default: {
                    jsonReader.skipValue();
                }
            }
        }
        if (key == null || uUID == null) {
            throw new JsonParseException("A show entity hover event needs type and id fields to be deserialized");
        }
        jsonReader.endObject();
        return HoverEvent$ShowEntity.showEntity(key, uUID, component);
    }

    public void write(JsonWriter jsonWriter, HoverEvent$ShowEntity hoverEvent$ShowEntity) {
        jsonWriter.beginObject();
        jsonWriter.name(this.emitKeyAsTypeAndUuidAsId ? "type" : "id");
        this.gson.toJson((Object)hoverEvent$ShowEntity.type(), SerializerFactory.KEY_TYPE, jsonWriter);
        jsonWriter.name(this.emitKeyAsTypeAndUuidAsId ? "id" : "uuid");
        this.gson.toJson((Object)hoverEvent$ShowEntity.id(), SerializerFactory.UUID_TYPE, jsonWriter);
        Component component = hoverEvent$ShowEntity.name();
        if (component != null) {
            jsonWriter.name("name");
            this.gson.toJson((Object)component, SerializerFactory.COMPONENT_TYPE, jsonWriter);
        }
        jsonWriter.endObject();
    }
}

