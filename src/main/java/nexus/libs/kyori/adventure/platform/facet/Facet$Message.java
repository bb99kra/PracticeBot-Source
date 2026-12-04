/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.platform.facet;

import nexus.libs.kyori.adventure.platform.facet.Facet;
import nexus.libs.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface Facet$Message<V, M>
extends Facet<V> {
    public static final int PROTOCOL_HEX_COLOR = 713;
    public static final int PROTOCOL_JSON = 5;

    @Nullable
    public M createMessage(@NotNull V var1, @NotNull Component var2);
}

