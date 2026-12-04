/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.viaversion.viaversion.api.connection.UserConnection
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.platform.viaversion;

import com.viaversion.viaversion.api.connection.UserConnection;
import java.util.Collection;
import java.util.function.Function;
import nexus.libs.kyori.adventure.platform.facet.Facet$BossBar;
import nexus.libs.kyori.adventure.platform.facet.Facet$BossBar$Builder;
import nexus.libs.kyori.adventure.platform.viaversion.ViaFacet;
import nexus.libs.kyori.adventure.platform.viaversion.ViaFacet$BossBar;
import org.jetbrains.annotations.NotNull;

public class ViaFacet$BossBar$Builder1_9_To_1_15<V>
extends ViaFacet<V>
implements Facet$BossBar$Builder<V, Facet$BossBar<V>> {
    public ViaFacet$BossBar$Builder1_9_To_1_15(@NotNull Class<? extends V> clazz, @NotNull Function<V, UserConnection> function) {
        super(clazz, function, 356);
    }

    @Override
    public Facet$BossBar<V> createBossBar(@NotNull Collection<V> collection) {
        return new ViaFacet$BossBar("1_9", "1_8", this.viewerClass, this::findConnection, collection, null);
    }
}

