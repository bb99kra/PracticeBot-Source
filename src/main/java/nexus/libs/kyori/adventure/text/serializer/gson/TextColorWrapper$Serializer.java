/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonParseException
 *  com.google.gson.JsonSyntaxException
 *  com.google.gson.TypeAdapter
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonWriter
 */
package nexus.libs.kyori.adventure.text.serializer.gson;

import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import nexus.libs.kyori.adventure.text.format.TextColor;
import nexus.libs.kyori.adventure.text.format.TextDecoration;
import nexus.libs.kyori.adventure.text.serializer.gson.TextColorSerializer;
import nexus.libs.kyori.adventure.text.serializer.gson.TextColorWrapper;

final class TextColorWrapper$Serializer
extends TypeAdapter<TextColorWrapper> {
    static final TextColorWrapper$Serializer INSTANCE = new TextColorWrapper$Serializer();

    private TextColorWrapper$Serializer() {
    }

    public void write(JsonWriter jsonWriter, TextColorWrapper textColorWrapper) {
        throw new JsonSyntaxException("Cannot write TextColorWrapper instances");
    }

    public TextColorWrapper read(JsonReader jsonReader) {
        boolean bl2;
        String string = jsonReader.nextString();
        TextColor textColor = TextColorSerializer.fromString(string);
        TextDecoration textDecoration = TextDecoration.NAMES.value(string);
        boolean bl3 = bl2 = textDecoration == null && string.equals("reset");
        if (textColor == null && textDecoration == null && !bl2) {
            throw new JsonParseException("Don't know how to parse " + string + " at " + jsonReader.getPath());
        }
        return new TextColorWrapper(textColor, textDecoration, bl2);
    }
}

