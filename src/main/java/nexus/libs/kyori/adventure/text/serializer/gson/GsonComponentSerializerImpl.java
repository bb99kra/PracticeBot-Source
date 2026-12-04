/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.JsonElement
 *  com.google.gson.TypeAdapterFactory
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.serializer.gson;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.TypeAdapterFactory;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.UnaryOperator;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.serializer.gson.ComponentSerializerImpl;
import nexus.libs.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import nexus.libs.kyori.adventure.text.serializer.gson.GsonComponentSerializer$Builder;
import nexus.libs.kyori.adventure.text.serializer.gson.GsonComponentSerializer$Provider;
import nexus.libs.kyori.adventure.text.serializer.gson.GsonComponentSerializerImpl$BuilderImpl;
import nexus.libs.kyori.adventure.text.serializer.gson.SerializerFactory;
import nexus.libs.kyori.adventure.text.serializer.json.LegacyHoverEventSerializer;
import nexus.libs.kyori.adventure.util.Services;
import nexus.libs.kyori.option.OptionState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class GsonComponentSerializerImpl
implements GsonComponentSerializer {
    private static final Optional<GsonComponentSerializer$Provider> SERVICE = Services.service(GsonComponentSerializer$Provider.class);
    static final Consumer<GsonComponentSerializer$Builder> BUILDER = SERVICE.map(GsonComponentSerializer$Provider::builder).orElseGet(() -> gsonComponentSerializer$Builder -> {});
    private final Gson serializer;
    private final UnaryOperator<GsonBuilder> populator;
    private final LegacyHoverEventSerializer legacyHoverSerializer;
    private final OptionState flags;

    GsonComponentSerializerImpl(OptionState optionState, LegacyHoverEventSerializer legacyHoverEventSerializer) {
        this.flags = optionState;
        this.legacyHoverSerializer = legacyHoverEventSerializer;
        this.populator = gsonBuilder -> {
            gsonBuilder.registerTypeAdapterFactory((TypeAdapterFactory)new SerializerFactory(optionState, legacyHoverEventSerializer));
            return gsonBuilder;
        };
        this.serializer = ((GsonBuilder)this.populator.apply(new GsonBuilder().disableHtmlEscaping())).create();
    }

    @Override
    @NotNull
    public Gson serializer() {
        return this.serializer;
    }

    @Override
    @NotNull
    public UnaryOperator<GsonBuilder> populator() {
        return this.populator;
    }

    @Override
    @NotNull
    public Component deserialize(@NotNull String string) {
        Component component = (Component)this.serializer().fromJson(string, Component.class);
        if (component == null) {
            throw ComponentSerializerImpl.notSureHowToDeserialize(string);
        }
        return component;
    }

    @Override
    @Nullable
    public Component deserializeOr(@Nullable String string, @Nullable Component component) {
        if (string == null) {
            return component;
        }
        Component component2 = (Component)this.serializer().fromJson(string, Component.class);
        if (component2 == null) {
            return component;
        }
        return component2;
    }

    @Override
    @NotNull
    public String serialize(@NotNull Component component) {
        return this.serializer().toJson((Object)component);
    }

    @Override
    @NotNull
    public Component deserializeFromTree(@NotNull JsonElement jsonElement) {
        Component component = (Component)this.serializer().fromJson(jsonElement, Component.class);
        if (component == null) {
            throw ComponentSerializerImpl.notSureHowToDeserialize(jsonElement);
        }
        return component;
    }

    @Override
    @NotNull
    public JsonElement serializeToTree(@NotNull Component component) {
        return this.serializer().toJsonTree((Object)component);
    }

    @Override
    @NotNull
    public GsonComponentSerializer$Builder toBuilder() {
        return new GsonComponentSerializerImpl$BuilderImpl(this);
    }

    static /* synthetic */ Optional access$000() {
        return SERVICE;
    }

    static /* synthetic */ OptionState access$100(GsonComponentSerializerImpl gsonComponentSerializerImpl) {
        return gsonComponentSerializerImpl.flags;
    }

    static /* synthetic */ LegacyHoverEventSerializer access$200(GsonComponentSerializerImpl gsonComponentSerializerImpl) {
        return gsonComponentSerializerImpl.legacyHoverSerializer;
    }
}

