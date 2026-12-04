/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.platform.facet;

import nexus.libs.kyori.adventure.platform.facet.Facet$Message;
import org.jetbrains.annotations.Nullable;

public interface Facet$TabList<V, M>
extends Facet$Message<V, M> {
    public void send(V var1, @Nullable M var2, @Nullable M var3);
}

