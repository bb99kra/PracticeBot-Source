/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.serializer.json;

import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.serializer.ComponentSerializer;
import nexus.libs.kyori.adventure.text.serializer.json.JSONComponentSerializer$Builder;
import nexus.libs.kyori.adventure.text.serializer.json.JSONComponentSerializerAccessor$Instances;
import org.jetbrains.annotations.NotNull;

public interface JSONComponentSerializer
extends ComponentSerializer<Component, Component, String> {
    @NotNull
    public static JSONComponentSerializer json() {
        return JSONComponentSerializerAccessor$Instances.INSTANCE;
    }

    public static JSONComponentSerializer$Builder builder() {
        return JSONComponentSerializerAccessor$Instances.BUILDER_SUPPLIER.get();
    }
}

