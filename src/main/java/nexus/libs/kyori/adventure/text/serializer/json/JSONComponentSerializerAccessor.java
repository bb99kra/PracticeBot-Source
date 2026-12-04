/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.adventure.text.serializer.json;

import java.util.Optional;
import nexus.libs.kyori.adventure.text.serializer.json.JSONComponentSerializer$Provider;
import nexus.libs.kyori.adventure.util.Services;

final class JSONComponentSerializerAccessor {
    private static final Optional<JSONComponentSerializer$Provider> SERVICE = Services.serviceWithFallback(JSONComponentSerializer$Provider.class);

    private JSONComponentSerializerAccessor() {
    }

    static /* synthetic */ Optional access$000() {
        return SERVICE;
    }
}

