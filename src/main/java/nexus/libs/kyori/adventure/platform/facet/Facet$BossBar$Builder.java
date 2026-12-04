/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.platform.facet;

import java.util.Collection;
import nexus.libs.kyori.adventure.platform.facet.Facet;
import nexus.libs.kyori.adventure.platform.facet.Facet$BossBar;
import org.jetbrains.annotations.NotNull;

@FunctionalInterface
public interface Facet$BossBar$Builder<V, B extends Facet$BossBar<V>>
extends Facet<V> {
    @NotNull
    public B createBossBar(@NotNull Collection<V> var1);
}

