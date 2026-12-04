/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.TypeAdapter
 *  com.google.gson.TypeAdapterFactory
 *  com.google.gson.reflect.TypeToken
 */
package nexus.libs.kyori.adventure.text.serializer.bungeecord;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import nexus.libs.kyori.adventure.text.serializer.bungeecord.SelfSerializable;
import nexus.libs.kyori.adventure.text.serializer.bungeecord.SelfSerializable$AdapterFactory$SelfSerializableTypeAdapter;

public class SelfSerializable$AdapterFactory
implements TypeAdapterFactory {
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        if (!SelfSerializable.class.isAssignableFrom(typeToken.getRawType())) {
            return null;
        }
        return new SelfSerializable$AdapterFactory$SelfSerializableTypeAdapter<T>(typeToken);
    }

    static {
        SelfSerializable$AdapterFactory$SelfSerializableTypeAdapter.class.getName();
    }
}

