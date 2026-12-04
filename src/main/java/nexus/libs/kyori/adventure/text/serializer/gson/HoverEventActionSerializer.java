/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.TypeAdapter
 */
package nexus.libs.kyori.adventure.text.serializer.gson;

import com.google.gson.TypeAdapter;
import nexus.libs.kyori.adventure.text.event.HoverEvent$Action;
import nexus.libs.kyori.adventure.text.serializer.gson.IndexedSerializer;

final class HoverEventActionSerializer {
    static final TypeAdapter<HoverEvent$Action<?>> INSTANCE = IndexedSerializer.lenient("hover action", HoverEvent$Action.NAMES);

    private HoverEventActionSerializer() {
    }
}

