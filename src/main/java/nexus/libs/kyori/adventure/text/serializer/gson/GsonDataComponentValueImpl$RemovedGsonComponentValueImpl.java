/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonNull
 */
package nexus.libs.kyori.adventure.text.serializer.gson;

import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import nexus.libs.kyori.adventure.text.event.DataComponentValue$Removed;
import nexus.libs.kyori.adventure.text.serializer.gson.GsonDataComponentValueImpl;

final class GsonDataComponentValueImpl$RemovedGsonComponentValueImpl
extends GsonDataComponentValueImpl
implements DataComponentValue$Removed {
    static final GsonDataComponentValueImpl$RemovedGsonComponentValueImpl INSTANCE = new GsonDataComponentValueImpl$RemovedGsonComponentValueImpl();

    private GsonDataComponentValueImpl$RemovedGsonComponentValueImpl() {
        super((JsonElement)JsonNull.INSTANCE);
    }
}

