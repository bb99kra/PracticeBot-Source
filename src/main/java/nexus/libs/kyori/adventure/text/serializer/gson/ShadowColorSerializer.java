/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonParseException
 *  com.google.gson.TypeAdapter
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonToken
 *  com.google.gson.stream.JsonWriter
 */
package nexus.libs.kyori.adventure.text.serializer.gson;

import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import nexus.libs.kyori.adventure.text.format.ShadowColor;
import nexus.libs.kyori.adventure.text.serializer.json.JSONOptions;
import nexus.libs.kyori.adventure.text.serializer.json.JSONOptions$ShadowColorEmitMode;
import nexus.libs.kyori.option.OptionState;

final class ShadowColorSerializer
extends TypeAdapter<ShadowColor> {
    private final boolean emitArray;

    static TypeAdapter<ShadowColor> create(OptionState optionState) {
        return new ShadowColorSerializer(optionState.value(JSONOptions.SHADOW_COLOR_MODE) == JSONOptions$ShadowColorEmitMode.EMIT_ARRAY).nullSafe();
    }

    private ShadowColorSerializer(boolean bl2) {
        this.emitArray = bl2;
    }

    public void write(JsonWriter jsonWriter, ShadowColor shadowColor) {
        if (this.emitArray) {
            jsonWriter.beginArray().value((double)ShadowColorSerializer.componentAsFloat(shadowColor.red())).value((double)ShadowColorSerializer.componentAsFloat(shadowColor.green())).value((double)ShadowColorSerializer.componentAsFloat(shadowColor.blue())).value((double)ShadowColorSerializer.componentAsFloat(shadowColor.alpha())).endArray();
        } else {
            jsonWriter.value((long)shadowColor.value());
        }
    }

    public ShadowColor read(JsonReader jsonReader) {
        if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
            jsonReader.beginArray();
            double d2 = jsonReader.nextDouble();
            double d3 = jsonReader.nextDouble();
            double d4 = jsonReader.nextDouble();
            double d5 = jsonReader.nextDouble();
            if (jsonReader.peek() != JsonToken.END_ARRAY) {
                throw new JsonParseException("Failed to parse shadow colour at " + jsonReader.getPath() + ": expected end of 4-element array but got " + jsonReader.peek() + " instead.");
            }
            jsonReader.endArray();
            return ShadowColor.shadowColor(ShadowColorSerializer.componentFromFloat(d2), ShadowColorSerializer.componentFromFloat(d3), ShadowColorSerializer.componentFromFloat(d4), ShadowColorSerializer.componentFromFloat(d5));
        }
        return ShadowColor.shadowColor(jsonReader.nextInt());
    }

    static float componentAsFloat(int n2) {
        return (float)n2 / 255.0f;
    }

    static int componentFromFloat(double d2) {
        return (int)((float)d2 * 255.0f);
    }
}

