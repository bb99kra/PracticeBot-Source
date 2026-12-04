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
import nexus.libs.kyori.adventure.text.BlockNBTComponent$Pos;

final class BlockNBTComponentPosSerializer
extends TypeAdapter<BlockNBTComponent$Pos> {
    static final TypeAdapter<BlockNBTComponent$Pos> INSTANCE = new BlockNBTComponentPosSerializer().nullSafe();

    private BlockNBTComponentPosSerializer() {
    }

    public BlockNBTComponent$Pos read(JsonReader jsonReader) {
        String string = jsonReader.nextString();
        try {
            return BlockNBTComponent$Pos.fromString(string);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw new JsonParseException("Don't know how to turn " + string + " into a Position");
        }
    }

    public void write(JsonWriter jsonWriter, BlockNBTComponent$Pos blockNBTComponent$Pos) {
        jsonWriter.value(blockNBTComponent$Pos.asString());
    }
}

