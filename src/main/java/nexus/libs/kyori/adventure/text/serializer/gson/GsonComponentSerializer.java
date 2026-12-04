/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.JsonElement
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.serializer.gson;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import java.util.function.UnaryOperator;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.serializer.gson.GsonComponentSerializer$Builder;
import nexus.libs.kyori.adventure.text.serializer.gson.GsonComponentSerializerImpl$BuilderImpl;
import nexus.libs.kyori.adventure.text.serializer.gson.GsonComponentSerializerImpl$Instances;
import nexus.libs.kyori.adventure.text.serializer.json.JSONComponentSerializer;
import nexus.libs.kyori.adventure.util.Buildable;
import org.jetbrains.annotations.NotNull;

public interface GsonComponentSerializer
extends JSONComponentSerializer,
Buildable<GsonComponentSerializer, GsonComponentSerializer$Builder> {
    @NotNull
    public static GsonComponentSerializer gson() {
        return GsonComponentSerializerImpl$Instances.INSTANCE;
    }

    @NotNull
    public static GsonComponentSerializer colorDownsamplingGson() {
        return GsonComponentSerializerImpl$Instances.LEGACY_INSTANCE;
    }

    public static GsonComponentSerializer$Builder builder() {
        return new GsonComponentSerializerImpl$BuilderImpl();
    }

    @NotNull
    public Gson serializer();

    @NotNull
    public UnaryOperator<GsonBuilder> populator();

    @NotNull
    public Component deserializeFromTree(@NotNull JsonElement var1);

    @NotNull
    public JsonElement serializeToTree(@NotNull Component var1);
}

