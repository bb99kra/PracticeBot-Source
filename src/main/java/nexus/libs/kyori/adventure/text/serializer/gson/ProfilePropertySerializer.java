/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonParseException
 *  com.google.gson.TypeAdapter
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonWriter
 */
package nexus.libs.kyori.adventure.text.serializer.gson;

import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import nexus.libs.kyori.adventure.text.object.PlayerHeadObjectContents;
import nexus.libs.kyori.adventure.text.object.PlayerHeadObjectContents$ProfileProperty;

final class ProfilePropertySerializer
extends TypeAdapter<PlayerHeadObjectContents$ProfileProperty> {
    static final TypeAdapter<PlayerHeadObjectContents$ProfileProperty> INSTANCE = new ProfilePropertySerializer().nullSafe();

    private ProfilePropertySerializer() {
    }

    public void write(JsonWriter jsonWriter, PlayerHeadObjectContents$ProfileProperty playerHeadObjectContents$ProfileProperty) {
        jsonWriter.beginObject();
        jsonWriter.name("name");
        jsonWriter.value(playerHeadObjectContents$ProfileProperty.name());
        jsonWriter.name("value");
        jsonWriter.value(playerHeadObjectContents$ProfileProperty.value());
        if (playerHeadObjectContents$ProfileProperty.signature() != null) {
            jsonWriter.name("signature");
            jsonWriter.value(playerHeadObjectContents$ProfileProperty.signature());
        }
        jsonWriter.endObject();
    }

    public PlayerHeadObjectContents$ProfileProperty read(JsonReader jsonReader) {
        jsonReader.beginObject();
        String string = null;
        String string2 = null;
        String string3 = null;
        while (jsonReader.hasNext()) {
            String string4 = jsonReader.nextName();
            if (string4.equals("name")) {
                string = jsonReader.nextString();
                continue;
            }
            if (string4.equals("value")) {
                string2 = jsonReader.nextString();
                continue;
            }
            if (string4.equals("signature")) {
                string3 = jsonReader.nextString();
                continue;
            }
            jsonReader.skipValue();
        }
        jsonReader.endObject();
        if (string == null || string2 == null) {
            throw new JsonParseException("A profile property requires both a name and value");
        }
        return PlayerHeadObjectContents.property(string, string2, string3);
    }
}

