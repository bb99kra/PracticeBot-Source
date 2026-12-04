/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.serializer.json;

import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.event.HoverEvent$ShowEntity;
import nexus.libs.kyori.adventure.text.event.HoverEvent$ShowItem;
import nexus.libs.kyori.adventure.util.Codec$Decoder;
import nexus.libs.kyori.adventure.util.Codec$Encoder;
import org.jetbrains.annotations.NotNull;

public interface LegacyHoverEventSerializer {
    public HoverEvent$ShowItem deserializeShowItem(@NotNull Component var1);

    @NotNull
    public Component serializeShowItem(HoverEvent$ShowItem var1);

    public HoverEvent$ShowEntity deserializeShowEntity(@NotNull Component var1, Codec$Decoder<Component, String, ? extends RuntimeException> var2);

    @NotNull
    public Component serializeShowEntity(HoverEvent$ShowEntity var1, Codec$Encoder<Component, String, ? extends RuntimeException> var2);
}

