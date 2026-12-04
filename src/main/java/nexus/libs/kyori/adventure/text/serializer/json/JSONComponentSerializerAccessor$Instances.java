/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.adventure.text.serializer.json;

import java.util.function.Supplier;
import nexus.libs.kyori.adventure.text.serializer.json.DummyJSONComponentSerializer;
import nexus.libs.kyori.adventure.text.serializer.json.DummyJSONComponentSerializer$BuilderImpl;
import nexus.libs.kyori.adventure.text.serializer.json.JSONComponentSerializer;
import nexus.libs.kyori.adventure.text.serializer.json.JSONComponentSerializer$Builder;
import nexus.libs.kyori.adventure.text.serializer.json.JSONComponentSerializer$Provider;
import nexus.libs.kyori.adventure.text.serializer.json.JSONComponentSerializerAccessor;

final class JSONComponentSerializerAccessor$Instances {
    static final JSONComponentSerializer INSTANCE = JSONComponentSerializerAccessor.access$000().map(JSONComponentSerializer$Provider::instance).orElse(DummyJSONComponentSerializer.INSTANCE);
    static final Supplier<JSONComponentSerializer$Builder> BUILDER_SUPPLIER = JSONComponentSerializerAccessor.access$000().map(JSONComponentSerializer$Provider::builder).orElse(DummyJSONComponentSerializer$BuilderImpl::new);

    JSONComponentSerializerAccessor$Instances() {
    }
}

