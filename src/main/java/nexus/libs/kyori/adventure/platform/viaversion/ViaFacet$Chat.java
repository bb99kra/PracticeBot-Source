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
import nexus.libs.kyori.adventure.audience.MessageType;
import nexus.libs.kyori.adventure.identity.Identity;
import nexus.libs.kyori.adventure.platform.facet.Facet$ChatPacket;
import nexus.libs.kyori.adventure.platform.viaversion.ViaFacet$ProtocolBased;
import org.jetbrains.annotations.NotNull;

public class ViaFacet$Chat<V>
extends ViaFacet$ProtocolBased<V>
implements Facet$ChatPacket<V, String> {
    public ViaFacet$Chat(@NotNull Class<? extends V> clazz, @NotNull Function<V, UserConnection> function) {
        super("1_16", "1_15_2", 713, "CHAT_MESSAGE", clazz, function);
    }

    @Override
    public void sendMessage(@NotNull V v2, @NotNull Identity identity, @NotNull String string, @NotNull Object object) {
        PacketWrapper packetWrapper = this.createPacket(v2);
        packetWrapper.write(Type.COMPONENT, (Object)this.parse(string));
        packetWrapper.write((Type)Type.BYTE, (Object)this.createMessageType(object instanceof MessageType ? (MessageType)((Object)object) : MessageType.SYSTEM));
        packetWrapper.write(Type.UUID, (Object)identity.uuid());
        this.sendPacket(packetWrapper);
    }
}

