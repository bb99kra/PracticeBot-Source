/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.viaversion.viaversion.api.ViaAPI
 *  com.viaversion.viaversion.api.connection.UserConnection
 *  com.viaversion.viaversion.api.protocol.Protocol
 *  com.viaversion.viaversion.api.protocol.packet.PacketType
 *  com.viaversion.viaversion.api.protocol.packet.State
 *  com.viaversion.viaversion.api.protocol.packet.provider.PacketTypeMap
 *  com.viaversion.viaversion.api.protocol.version.ProtocolVersion
 *  com.viaversion.viaversion.api.type.Types
 *  io.netty.buffer.ByteBuf
 *  io.netty.buffer.Unpooled
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.team;

import com.viaversion.viaversion.api.ViaAPI;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.api.protocol.packet.State;
import com.viaversion.viaversion.api.protocol.packet.provider.PacketTypeMap;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import java.util.Collection;
import nexus.libs.megavex.scoreboardlibrary.implementation.commons.LegacyFormatUtil;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.ImmutableTeamProperties;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.PropertiesPacketType;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.PacketAdapterProviderImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team.EntriesPacketType;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamConstants;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamDisplayPacketAdapter;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public final class LegacyTeamDisplayPacketAdapter
implements TeamDisplayPacketAdapter {
    private final PacketAdapterProviderImpl provider;
    private final String teamName;
    private final ImmutableTeamProperties<String> properties;

    public LegacyTeamDisplayPacketAdapter(PacketAdapterProviderImpl packetAdapterProviderImpl, String string, ImmutableTeamProperties<String> immutableTeamProperties) {
        this.provider = packetAdapterProviderImpl;
        this.teamName = string;
        this.properties = immutableTeamProperties;
    }

    @Override
    public void removeTeam(@NotNull Iterable<Player> iterable) {
        ViaAPI<Player> viaAPI = this.provider.via();
        assert (viaAPI != null);
        for (Player player : iterable) {
            UserConnection userConnection = viaAPI.getConnection(player.getUniqueId());
            if (userConnection == null) continue;
            ByteBuf byteBuf = Unpooled.buffer((int)128);
            Types.VAR_INT.writePrimitive(byteBuf, this.teamsPacketId(player, userConnection).intValue());
            Types.STRING.write(byteBuf, (Object)this.teamName);
            Types.BYTE.writePrimitive(byteBuf, (byte)1);
            viaAPI.sendRawPacket(player.getUniqueId(), byteBuf);
        }
    }

    @Override
    public void sendEntries(@NotNull EntriesPacketType entriesPacketType, @NotNull Collection<Player> collection, @NotNull Collection<String> collection2) {
        ViaAPI<Player> viaAPI = this.provider.via();
        assert (viaAPI != null);
        for (Player player : collection) {
            UserConnection userConnection = viaAPI.getConnection(player.getUniqueId());
            if (userConnection == null) continue;
            ByteBuf byteBuf = Unpooled.buffer((int)128);
            Types.VAR_INT.writePrimitive(byteBuf, this.teamsPacketId(player, userConnection).intValue());
            Types.STRING.write(byteBuf, (Object)this.teamName);
            Types.BYTE.writePrimitive(byteBuf, (byte)TeamConstants.mode(entriesPacketType));
            if (userConnection.getProtocolInfo().protocolVersion().olderThanOrEqualTo(ProtocolVersion.v1_7_6)) {
                Types.SHORT.writePrimitive(byteBuf, (short)this.properties.syncedEntries().size());
            } else {
                Types.VAR_INT.writePrimitive(byteBuf, this.properties.syncedEntries().size());
            }
            for (String string : collection2) {
                Types.STRING.write(byteBuf, (Object)string);
            }
            viaAPI.sendRawPacket(player.getUniqueId(), byteBuf);
        }
    }

    @Override
    public void sendProperties(@NotNull PropertiesPacketType propertiesPacketType, @NotNull Collection<Player> collection) {
        ViaAPI<Player> viaAPI = this.provider.via();
        assert (viaAPI != null);
        for (Player player : collection) {
            UserConnection userConnection = viaAPI.getConnection(player.getUniqueId());
            if (userConnection == null) continue;
            ByteBuf byteBuf = Unpooled.buffer((int)128);
            Types.VAR_INT.writePrimitive(byteBuf, this.teamsPacketId(player, userConnection).intValue());
            Types.STRING.write(byteBuf, (Object)this.teamName);
            Types.BYTE.writePrimitive(byteBuf, (byte)TeamConstants.mode(propertiesPacketType));
            String string = LegacyFormatUtil.limitLegacyText(this.properties.displayName(), 32);
            String string2 = LegacyFormatUtil.limitLegacyText(this.properties.prefix(), 16);
            String string3 = LegacyFormatUtil.limitLegacyText(this.properties.suffix(), 16);
            Types.STRING.write(byteBuf, (Object)string);
            Types.STRING.write(byteBuf, (Object)string2);
            Types.STRING.write(byteBuf, (Object)string3);
            Types.BYTE.writePrimitive(byteBuf, (byte)this.properties.packOptions());
            boolean bl2 = userConnection.getProtocolInfo().protocolVersion().olderThanOrEqualTo(ProtocolVersion.v1_7_6);
            if (!bl2) {
                Types.STRING.write(byteBuf, (Object)this.properties.nameTagVisibility().key());
            }
            if (userConnection.getProtocolInfo().protocolVersion().newerThanOrEqualTo(ProtocolVersion.v1_9)) {
                Types.STRING.write(byteBuf, (Object)this.properties.collisionRule().key());
            }
            if (!bl2) {
                Types.BYTE.writePrimitive(byteBuf, (byte)LegacyFormatUtil.getIndex(this.properties.playerColor()));
            }
            if (propertiesPacketType == PropertiesPacketType.CREATE) {
                if (bl2) {
                    Types.SHORT.writePrimitive(byteBuf, (short)this.properties.syncedEntries().size());
                } else {
                    Types.VAR_INT.writePrimitive(byteBuf, this.properties.syncedEntries().size());
                }
                for (String string4 : this.properties.syncedEntries()) {
                    Types.STRING.write(byteBuf, (Object)string4);
                }
            }
            viaAPI.sendRawPacket(player.getUniqueId(), byteBuf);
        }
    }

    @NotNull
    private Integer teamsPacketId(Player player, UserConnection userConnection) {
        ViaAPI<Player> viaAPI = this.provider.via();
        assert (viaAPI != null);
        Integer n2 = this.provider.viaTeamPacketIds().get(player);
        if (n2 != null) {
            return n2;
        }
        for (Protocol protocol : userConnection.getProtocolInfo().getPipeline().pipes()) {
            PacketType packetType;
            PacketTypeMap packetTypeMap = (PacketTypeMap)protocol.getPacketTypesProvider().mappedClientboundPacketTypes().get(State.PLAY);
            if (packetTypeMap == null || (packetType = packetTypeMap.typeByName("SET_PLAYER_TEAM")) == null) continue;
            n2 = packetType.getId();
            break;
        }
        if (n2 == null) {
            throw new IllegalStateException("team packet id for " + userConnection.getProtocolInfo().protocolVersion() + " not found");
        }
        this.provider.viaTeamPacketIds().put(player, n2);
        return n2;
    }
}

