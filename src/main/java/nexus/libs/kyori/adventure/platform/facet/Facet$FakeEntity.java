/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.platform.facet;

import java.io.Closeable;
import nexus.libs.kyori.adventure.platform.facet.Facet$Position;
import nexus.libs.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface Facet$FakeEntity<V, P>
extends Closeable,
Facet$Position<V, P> {
    public void teleport(@NotNull V var1, @Nullable P var2);

    public void metadata(int var1, @NotNull Object var2);

    public void invisible(boolean var1);

    public void health(float var1);

    public void name(@NotNull Component var1);

    @Override
    public void close();
}

