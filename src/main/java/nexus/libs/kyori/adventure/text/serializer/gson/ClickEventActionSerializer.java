/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.TypeAdapter
 */
package nexus.libs.kyori.adventure.text.serializer.gson;

import com.google.gson.TypeAdapter;
import nexus.libs.kyori.adventure.text.event.ClickEvent$Action;
import nexus.libs.kyori.adventure.text.serializer.gson.IndexedSerializer;

final class ClickEventActionSerializer {
    static final TypeAdapter<ClickEvent$Action> INSTANCE = IndexedSerializer.lenient("click action", ClickEvent$Action.NAMES);

    private ClickEventActionSerializer() {
    }
}

