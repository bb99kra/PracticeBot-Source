/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.viaversion.viaversion.api.connection.UserConnection
 *  com.viaversion.viaversion.api.protocol.packet.PacketWrapper
 *  com.viaversion.viaversion.api.type.Type
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.platform.viaversion;

import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.type.Type;
import java.util.function.Function;
import nexus.libs.kyori.adventure.platform.facet.Facet$TabList;
import nexus.libs.kyori.adventure.platform.viaversion.ViaFacet$ProtocolBased;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ViaFacet$TabList<V>
extends ViaFacet$ProtocolBased<V>
implements Facet$TabList<V, String> {
    public ViaFacet$TabList(@NotNull Class<? extends V> clazz, @NotNull Function<V, UserConnection> function) {
        super("1_16", "1_15_2", 713, "TAB_LIST", clazz, function);
    }

    @Override
    public void send(V v2, @Nullable String string, @Nullable String string2) {
        PacketWrapper packetWrapper = this.createPacket(v2);
        packetWrapper.write(Type.COMPONENT, (Object)this.parse(string));
        packetWrapper.write(Type.COMPONENT, (Object)this.parse(string2));
        this.sendPacket(packetWrapper);
    }
}

