/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.auto.service.AutoService
 *  org.jetbrains.annotations.ApiStatus$Internal
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.serializer.gson.impl;

import com.google.auto.service.AutoService;
import java.util.function.Supplier;
import nexus.libs.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import nexus.libs.kyori.adventure.text.serializer.json.JSONComponentSerializer;
import nexus.libs.kyori.adventure.text.serializer.json.JSONComponentSerializer$Builder;
import nexus.libs.kyori.adventure.text.serializer.json.JSONComponentSerializer$Provider;
import nexus.libs.kyori.adventure.util.Services$Fallback;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.Internal
@AutoService(value={JSONComponentSerializer$Provider.class})
public final class JSONComponentSerializerProviderImpl
implements JSONComponentSerializer$Provider,
Services$Fallback {
    @Override
    @NotNull
    public JSONComponentSerializer instance() {
        return GsonComponentSerializer.gson();
    }

    @Override
    @NotNull
    public Supplier<JSONComponentSerializer$Builder> builder() {
        return GsonComponentSerializer::builder;
    }

    public String toString() {
        return "JSONComponentSerializerProviderImpl[GsonComponentSerializer]";
    }
}

