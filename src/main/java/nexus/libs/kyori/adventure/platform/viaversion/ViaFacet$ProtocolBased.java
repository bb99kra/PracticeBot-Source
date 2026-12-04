/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.viaversion.viaversion.api.connection.UserConnection
 *  com.viaversion.viaversion.api.protocol.Protocol
 *  com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType
 *  com.viaversion.viaversion.api.protocol.packet.PacketWrapper
 *  com.viaversion.viaversion.libs.gson.JsonElement
 *  com.viaversion.viaversion.libs.gson.JsonParser
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.platform.viaversion;

import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.viaversion.libs.gson.JsonParser;
import java.text.MessageFormat;
import java.util.function.Function;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import nexus.libs.kyori.adventure.platform.viaversion.ViaFacet;
import org.jetbrains.annotations.NotNull;

public class ViaFacet$ProtocolBased<V>
extends ViaFacet<V> {
    private final Class<? extends Protocol<?, ?, ?, ?>> protocolClass;
    private final Class<? extends ClientboundPacketType> packetClass;
    private final int packetId;

    protected ViaFacet$ProtocolBased(@NotNull String string, @NotNull String string2, int n2, @NotNull String string3, @NotNull Class<? extends V> clazz, @NotNull Function<V, UserConnection> function) {
        super(clazz, function, n2);
        String string4 = MessageFormat.format("{0}.protocols.protocol{1}to{2}.Protocol{1}To{2}", "com.viaversion.viaversion", string, string2);
        String string5 = MessageFormat.format("{0}.protocols.protocol{1}to{2}.ClientboundPackets{1}", "com.viaversion.viaversion", string, string2);
        Class<?> clazz2 = null;
        Class<?> clazz3 = null;
        int n3 = -1;
        try {
            clazz2 = Class.forName(string4);
            clazz3 = Class.forName(string5);
            for (ClientboundPacketType clientboundPacketType : (ClientboundPacketType[])clazz3.getEnumConstants()) {
                if (!clientboundPacketType.getName().equals(string3)) continue;
                n3 = clientboundPacketType.getId();
                break;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        this.protocolClass = clazz2;
        this.packetClass = clazz3;
        this.packetId = n3;
    }

    @Override
    public boolean isSupported() {
        return super.isSupported() && this.protocolClass != null && this.packetClass != null && this.packetId >= 0;
    }

    public PacketWrapper createPacket(@NotNull V v2) {
        return PacketWrapper.create((int)this.packetId, null, (UserConnection)this.findConnection(v2));
    }

    public void sendPacket(@NotNull PacketWrapper packetWrapper) {
        if (packetWrapper.user() == null) {
            return;
        }
        try {
            packetWrapper.scheduleSend(this.protocolClass);
        }
        catch (Throwable throwable) {
            Knob.logError(throwable, "Failed to send ViaVersion packet: %s %s", packetWrapper.user(), packetWrapper);
        }
    }

    @NotNull
    public JsonElement parse(@NotNull String string) {
        return JsonParser.parseString((String)string);
    }
}

