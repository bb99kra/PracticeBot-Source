/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.platform.facet;

import nexus.libs.kyori.adventure.platform.facet.Facet;
import org.jetbrains.annotations.NotNull;

public interface FacetComponentFlattener$Translator<V>
extends Facet<V> {
    @NotNull
    public String valueOrDefault(@NotNull V var1, @NotNull String var2);
}

