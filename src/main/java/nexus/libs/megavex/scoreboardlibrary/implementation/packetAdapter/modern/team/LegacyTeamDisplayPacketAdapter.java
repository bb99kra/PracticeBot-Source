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

public final class LegacyTeamDisplayPacketAdapter implements TeamDisplayPacketAdapter {
   private final PacketAdapterProviderImpl provider;
   private final String teamName;
   private final ImmutableTeamProperties<String> properties;

   public LegacyTeamDisplayPacketAdapter(PacketAdapterProviderImpl var1, String var2, ImmutableTeamProperties<String> var3) {
      this.provider = var1;
      this.teamName = var2;
      this.properties = var3;
   }

   @Override
   public void removeTeam(@NotNull Iterable<Player> var1) {
      ViaAPI var2 = this.provider.via();

      assert var2 != null;

      for (Player var4 : var1) {
         UserConnection var5 = var2.getConnection(var4.getUniqueId());
         if (var5 != null) {
            ByteBuf var6 = Unpooled.buffer(128);
            Types.VAR_INT.writePrimitive(var6, this.teamsPacketId(var4, var5));
            Types.STRING.write(var6, this.teamName);
            Types.BYTE.writePrimitive(var6, (byte)1);
            var2.sendRawPacket(var4.getUniqueId(), var6);
         }
      }
   }

   @Override
   public void sendEntries(@NotNull EntriesPacketType var1, @NotNull Collection<Player> var2, @NotNull Collection<String> var3) {
      ViaAPI var4 = this.provider.via();

      assert var4 != null;

      for (Player var6 : var2) {
         UserConnection var7 = var4.getConnection(var6.getUniqueId());
         if (var7 != null) {
            ByteBuf var8 = Unpooled.buffer(128);
            Types.VAR_INT.writePrimitive(var8, this.teamsPacketId(var6, var7));
            Types.STRING.write(var8, this.teamName);
            Types.BYTE.writePrimitive(var8, (byte)TeamConstants.mode(var1));
            if (var7.getProtocolInfo().protocolVersion().olderThanOrEqualTo(ProtocolVersion.v1_7_6)) {
               Types.SHORT.writePrimitive(var8, (short)this.properties.syncedEntries().size());
            } else {
               Types.VAR_INT.writePrimitive(var8, this.properties.syncedEntries().size());
            }

            for (String var10 : var3) {
               Types.STRING.write(var8, var10);
            }

            var4.sendRawPacket(var6.getUniqueId(), var8);
         }
      }
   }

   @Override
   public void sendProperties(@NotNull PropertiesPacketType var1, @NotNull Collection<Player> var2) {
      ViaAPI var3 = this.provider.via();

      assert var3 != null;

      for (Player var5 : var2) {
         UserConnection var6 = var3.getConnection(var5.getUniqueId());
         if (var6 != null) {
            ByteBuf var7 = Unpooled.buffer(128);
            Types.VAR_INT.writePrimitive(var7, this.teamsPacketId(var5, var6));
            Types.STRING.write(var7, this.teamName);
            Types.BYTE.writePrimitive(var7, (byte)TeamConstants.mode(var1));
            String var8 = LegacyFormatUtil.limitLegacyText(this.properties.displayName(), 32);
            String var9 = LegacyFormatUtil.limitLegacyText(this.properties.prefix(), 16);
            String var10 = LegacyFormatUtil.limitLegacyText(this.properties.suffix(), 16);
            Types.STRING.write(var7, var8);
            Types.STRING.write(var7, var9);
            Types.STRING.write(var7, var10);
            Types.BYTE.writePrimitive(var7, (byte)this.properties.packOptions());
            boolean var11 = var6.getProtocolInfo().protocolVersion().olderThanOrEqualTo(ProtocolVersion.v1_7_6);
            if (!var11) {
               Types.STRING.write(var7, this.properties.nameTagVisibility().key());
            }

            if (var6.getProtocolInfo().protocolVersion().newerThanOrEqualTo(ProtocolVersion.v1_9)) {
               Types.STRING.write(var7, this.properties.collisionRule().key());
            }

            if (!var11) {
               Types.BYTE.writePrimitive(var7, (byte)LegacyFormatUtil.getIndex(this.properties.playerColor()));
            }

            if (var1 == PropertiesPacketType.CREATE) {
               if (var11) {
                  Types.SHORT.writePrimitive(var7, (short)this.properties.syncedEntries().size());
               } else {
                  Types.VAR_INT.writePrimitive(var7, this.properties.syncedEntries().size());
               }

               for (String var13 : this.properties.syncedEntries()) {
                  Types.STRING.write(var7, var13);
               }
            }

            var3.sendRawPacket(var5.getUniqueId(), var7);
         }
      }
   }

   @NotNull
   private Integer teamsPacketId(Player var1, UserConnection var2) {
      ViaAPI var3 = this.provider.via();

      assert var3 != null;

      Integer var4 = this.provider.viaTeamPacketIds().get(var1);
      if (var4 != null) {
         return var4;
      } else {
         for (Protocol var6 : var2.getProtocolInfo().getPipeline().pipes()) {
            PacketTypeMap var7 = (PacketTypeMap)var6.getPacketTypesProvider().mappedClientboundPacketTypes().get(State.PLAY);
            if (var7 != null) {
               PacketType var8 = var7.typeByName("SET_PLAYER_TEAM");
               if (var8 != null) {
                  var4 = var8.getId();
                  break;
               }
            }
         }

         if (var4 == null) {
            throw new IllegalStateException("team packet id for " + var2.getProtocolInfo().protocolVersion() + " not found");
         } else {
            this.provider.viaTeamPacketIds().put(var1, var4);
            return var4;
         }
      }
   }
}
