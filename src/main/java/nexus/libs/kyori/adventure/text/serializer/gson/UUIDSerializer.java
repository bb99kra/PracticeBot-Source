/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.TypeAdapter
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonToken
 *  com.google.gson.stream.JsonWriter
 */
package nexus.libs.kyori.adventure.text.serializer.gson;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.util.UUID;
import nexus.libs.kyori.adventure.text.serializer.json.JSONOptions;
import nexus.libs.kyori.option.OptionState;

final class UUIDSerializer
extends TypeAdapter<UUID> {
    private final boolean emitIntArray;

    static TypeAdapter<UUID> uuidSerializer(OptionState optionState) {
        return new UUIDSerializer(optionState.value(JSONOptions.EMIT_HOVER_SHOW_ENTITY_ID_AS_INT_ARRAY)).nullSafe();
    }

    private UUIDSerializer(boolean bl2) {
        this.emitIntArray = bl2;
    }

    public void write(JsonWriter jsonWriter, UUID uUID) {
        if (this.emitIntArray) {
            int n2 = (int)(uUID.getMostSignificantBits() >> 32);
            int n3 = (int)(uUID.getMostSignificantBits() & 0xFFFFFFFFL);
            int n4 = (int)(uUID.getLeastSignificantBits() >> 32);
            int n5 = (int)(uUID.getLeastSignificantBits() & 0xFFFFFFFFL);
            jsonWriter.beginArray().value((long)n2).value((long)n3).value((long)n4).value((long)n5).endArray();
        } else {
            jsonWriter.value(uUID.toString());
        }
    }

    public UUID read(JsonReader jsonReader) {
        if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
            jsonReader.beginArray();
            int n2 = jsonReader.nextInt();
            int n3 = jsonReader.nextInt();
            int n4 = jsonReader.nextInt();
            int n5 = jsonReader.nextInt();
            jsonReader.endArray();
            return new UUID((long)n2 << 32 | (long)n3 & 0xFFFFFFFFL, (long)n4 << 32 | (long)n5 & 0xFFFFFFFFL);
        }
        return UUID.fromString(jsonReader.nextString());
    }
}

