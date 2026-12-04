/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.adventure.text.serializer.gson;

import nexus.libs.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import nexus.libs.kyori.adventure.text.serializer.gson.GsonComponentSerializer$Provider;
import nexus.libs.kyori.adventure.text.serializer.gson.GsonComponentSerializerImpl;
import nexus.libs.kyori.adventure.text.serializer.json.JSONOptions;

final class GsonComponentSerializerImpl$Instances {
    static final GsonComponentSerializer INSTANCE = GsonComponentSerializerImpl.access$000().map(GsonComponentSerializer$Provider::gson).orElseGet(() -> new GsonComponentSerializerImpl(JSONOptions.byDataVersion(), null));
    static final GsonComponentSerializer LEGACY_INSTANCE = GsonComponentSerializerImpl.access$000().map(GsonComponentSerializer$Provider::gsonLegacy).orElseGet(() -> new GsonComponentSerializerImpl(JSONOptions.byDataVersion().at(2525), null));

    GsonComponentSerializerImpl$Instances() {
    }
}

