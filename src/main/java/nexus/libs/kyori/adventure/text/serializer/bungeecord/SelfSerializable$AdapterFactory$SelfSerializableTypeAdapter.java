/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.TypeAdapter
 *  com.google.gson.reflect.TypeToken
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonWriter
 */
package nexus.libs.kyori.adventure.text.serializer.bungeecord;

import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import nexus.libs.kyori.adventure.text.serializer.bungeecord.SelfSerializable;

class SelfSerializable$AdapterFactory$SelfSerializableTypeAdapter<T>
extends TypeAdapter<T> {
    private final TypeToken<T> type;

    SelfSerializable$AdapterFactory$SelfSerializableTypeAdapter(TypeToken<T> typeToken) {
        this.type = typeToken;
    }

    public void write(JsonWriter jsonWriter, T t2) {
        ((SelfSerializable)t2).write(jsonWriter);
    }

    public T read(JsonReader jsonReader) {
        throw new UnsupportedOperationException("Cannot load values of type " + this.type.getType().getTypeName());
    }
}

