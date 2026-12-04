/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.viaversion.viaversion.api.connection.UserConnection
 *  com.viaversion.viaversion.api.protocol.packet.PacketWrapper
 *  com.viaversion.viaversion.api.type.Type
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.platform.viaversion;

import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.type.Type;
import java.util.function.Function;
import nexus.libs.kyori.adventure.platform.facet.Facet$ActionBar;
import nexus.libs.kyori.adventure.platform.viaversion.ViaFacet$ProtocolBased;
import org.jetbrains.annotations.NotNull;

public class ViaFacet$ActionBarTitle<V>
extends ViaFacet$ProtocolBased<V>
implements Facet$ActionBar<V, String> {
    public ViaFacet$ActionBarTitle(@NotNull Class<? extends V> clazz, @NotNull Function<V, UserConnection> function) {
        super("1_11", "1_10", 310, "TITLE", clazz, function);
    }

    @Override
    public void sendMessage(@NotNull V v2, @NotNull String string) {
        PacketWrapper packetWrapper = this.createPacket(v2);
        packetWrapper.write((Type)Type.VAR_INT, (Object)2);
        packetWrapper.write(Type.COMPONENT, (Object)this.parse(string));
        this.sendPacket(packetWrapper);
    }
}

