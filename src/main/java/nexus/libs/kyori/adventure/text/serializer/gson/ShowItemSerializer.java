/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonNull
 *  com.google.gson.JsonParseException
 *  com.google.gson.TypeAdapter
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonToken
 *  com.google.gson.stream.JsonWriter
 */
package nexus.libs.kyori.adventure.text.serializer.gson;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.util.HashMap;
import java.util.Map;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.nbt.api.BinaryTagHolder;
import nexus.libs.kyori.adventure.text.event.DataComponentValue;
import nexus.libs.kyori.adventure.text.event.DataComponentValue$Removed;
import nexus.libs.kyori.adventure.text.event.HoverEvent$ShowItem;
import nexus.libs.kyori.adventure.text.serializer.gson.GsonDataComponentValue;
import nexus.libs.kyori.adventure.text.serializer.gson.SerializerFactory;
import nexus.libs.kyori.adventure.text.serializer.json.JSONOptions;
import nexus.libs.kyori.adventure.text.serializer.json.JSONOptions$ShowItemHoverDataMode;
import nexus.libs.kyori.option.OptionState;

final class ShowItemSerializer
extends TypeAdapter<HoverEvent$ShowItem> {
    private static final String LEGACY_SHOW_ITEM_TAG = "tag";
    private static final String DATA_COMPONENT_REMOVAL_PREFIX = "!";
    private final Gson gson;
    private final boolean emitDefaultQuantity;
    private final JSONOptions$ShowItemHoverDataMode itemDataMode;

    static TypeAdapter<HoverEvent$ShowItem> create(Gson gson, OptionState optionState) {
        return new ShowItemSerializer(gson, optionState.value(JSONOptions.EMIT_DEFAULT_ITEM_HOVER_QUANTITY), optionState.value(JSONOptions.SHOW_ITEM_HOVER_DATA_MODE)).nullSafe();
    }

    private ShowItemSerializer(Gson gson, boolean bl2, JSONOptions$ShowItemHoverDataMode jSONOptions$ShowItemHoverDataMode) {
        this.gson = gson;
        this.emitDefaultQuantity = bl2;
        this.itemDataMode = jSONOptions$ShowItemHoverDataMode;
    }

    public HoverEvent$ShowItem read(JsonReader jsonReader) {
        jsonReader.beginObject();
        Key key = null;
        int n2 = 1;
        BinaryTagHolder binaryTagHolder = null;
        HashMap<Key, DataComponentValue$Removed> hashMap = null;
        while (jsonReader.hasNext()) {
            Object object;
            String string = jsonReader.nextName();
            if (string.equals("id")) {
                key = (Key)this.gson.fromJson(jsonReader, SerializerFactory.KEY_TYPE);
                continue;
            }
            if (string.equals("count")) {
                n2 = jsonReader.nextInt();
                continue;
            }
            if (string.equals(LEGACY_SHOW_ITEM_TAG)) {
                object = jsonReader.peek();
                if (object == JsonToken.STRING || object == JsonToken.NUMBER) {
                    binaryTagHolder = BinaryTagHolder.binaryTagHolder(jsonReader.nextString());
                    continue;
                }
                if (object == JsonToken.BOOLEAN) {
                    binaryTagHolder = BinaryTagHolder.binaryTagHolder(String.valueOf(jsonReader.nextBoolean()));
                    continue;
                }
                if (object == JsonToken.NULL) {
                    jsonReader.nextNull();
                    continue;
                }
                throw new JsonParseException("Expected tag to be a string");
            }
            if (string.equals("components")) {
                jsonReader.beginObject();
                while (jsonReader.peek() != JsonToken.END_OBJECT) {
                    boolean bl2;
                    Key key2;
                    object = jsonReader.nextName();
                    if (((String)object).startsWith(DATA_COMPONENT_REMOVAL_PREFIX)) {
                        key2 = Key.key(((String)object).substring(1));
                        bl2 = true;
                    } else {
                        key2 = Key.key((String)object);
                        bl2 = false;
                    }
                    JsonElement jsonElement = (JsonElement)this.gson.fromJson(jsonReader, JsonElement.class);
                    if (hashMap == null) {
                        hashMap = new HashMap<Key, DataComponentValue$Removed>();
                    }
                    hashMap.put(key2, (DataComponentValue$Removed)(bl2 ? DataComponentValue.removed() : GsonDataComponentValue.gsonDataComponentValue(jsonElement)));
                }
                jsonReader.endObject();
                continue;
            }
            jsonReader.skipValue();
        }
        if (key == null) {
            throw new JsonParseException("Not sure how to deserialize show_item hover event");
        }
        jsonReader.endObject();
        if (hashMap != null) {
            return HoverEvent$ShowItem.showItem(key, n2, hashMap);
        }
        return HoverEvent$ShowItem.showItem(key, n2, binaryTagHolder);
    }

    public void write(JsonWriter jsonWriter, HoverEvent$ShowItem hoverEvent$ShowItem) {
        Map<Key, DataComponentValue> map;
        jsonWriter.beginObject();
        jsonWriter.name("id");
        this.gson.toJson((Object)hoverEvent$ShowItem.item(), SerializerFactory.KEY_TYPE, jsonWriter);
        int n2 = hoverEvent$ShowItem.count();
        if (n2 != 1 || this.emitDefaultQuantity) {
            jsonWriter.name("count");
            jsonWriter.value((long)n2);
        }
        if (!(map = hoverEvent$ShowItem.dataComponents()).isEmpty() && this.itemDataMode != JSONOptions$ShowItemHoverDataMode.EMIT_LEGACY_NBT) {
            jsonWriter.name("components");
            jsonWriter.beginObject();
            for (Map.Entry<Key, GsonDataComponentValue> entry : hoverEvent$ShowItem.dataComponentsAs(GsonDataComponentValue.class).entrySet()) {
                JsonElement jsonElement = entry.getValue().element();
                if (jsonElement instanceof JsonNull) {
                    jsonWriter.name(DATA_COMPONENT_REMOVAL_PREFIX + entry.getKey().asString());
                    jsonWriter.beginObject().endObject();
                    continue;
                }
                jsonWriter.name(entry.getKey().asString());
                this.gson.toJson(jsonElement, jsonWriter);
            }
            jsonWriter.endObject();
        } else if (this.itemDataMode != JSONOptions$ShowItemHoverDataMode.EMIT_DATA_COMPONENTS) {
            ShowItemSerializer.maybeWriteLegacy(jsonWriter, hoverEvent$ShowItem);
        }
        jsonWriter.endObject();
    }

    private static void maybeWriteLegacy(JsonWriter jsonWriter, HoverEvent$ShowItem hoverEvent$ShowItem) {
        BinaryTagHolder binaryTagHolder = hoverEvent$ShowItem.nbt();
        if (binaryTagHolder != null) {
            jsonWriter.name(LEGACY_SHOW_ITEM_TAG);
            jsonWriter.value(binaryTagHolder.string());
        }
    }
}

