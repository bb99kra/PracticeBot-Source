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
import nexus.libs.kyori.adventure.util.Index;

final class IndexedSerializer<E>
extends TypeAdapter<E> {
    private final String name;
    private final Index<String, E> map;
    private final boolean throwOnUnknownKey;

    public static <E> TypeAdapter<E> strict(String string, Index<String, E> index) {
        return new IndexedSerializer<E>(string, index, true).nullSafe();
    }

    public static <E> TypeAdapter<E> lenient(String string, Index<String, E> index) {
        return new IndexedSerializer<E>(string, index, false).nullSafe();
    }

    private IndexedSerializer(String string, Index<String, E> index, boolean bl2) {
        this.name = string;
        this.map = index;
        this.throwOnUnknownKey = bl2;
    }

    public void write(JsonWriter jsonWriter, E e2) {
        jsonWriter.value(this.map.key(e2));
    }

    public E read(JsonReader jsonReader) {
        String string = jsonReader.nextString();
        E e2 = this.map.value(string);
        if (e2 != null) {
            return e2;
        }
        if (this.throwOnUnknownKey) {
            throw new JsonParseException("invalid " + this.name + ":  " + string);
        }
        return null;
    }
}

