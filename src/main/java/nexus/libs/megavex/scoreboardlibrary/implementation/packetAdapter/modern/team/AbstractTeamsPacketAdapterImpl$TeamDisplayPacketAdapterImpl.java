package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.team;

import java.util.Collection;
import java.util.Collections;
import java.util.Locale;
import java.util.Optional;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.format.NamedTextColor;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.ImmutableTeamProperties;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.PacketAccessors;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team.EntriesPacketType;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamConstants;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamDisplayPacketAdapter;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public abstract class AbstractTeamsPacketAdapterImpl$TeamDisplayPacketAdapterImpl implements TeamDisplayPacketAdapter {
   protected final ImmutableTeamProperties<Component> properties;

   public AbstractTeamsPacketAdapterImpl$TeamDisplayPacketAdapterImpl(ImmutableTeamProperties<Component> var1, ImmutableTeamProperties var2) {
      this.this$0 = var1;
      this.properties = var2;
   }

   @Override
   public void removeTeam(@NotNull Iterable<Player> var1) {
      if (AbstractTeamsPacketAdapterImpl.access$000(this.this$0) == null) {
         if (PacketAccessors.IS_1_17_OR_ABOVE) {
            AbstractTeamsPacketAdapterImpl.access$002(
               this.this$0, PacketAccessors.TEAM_PACKET_CONSTRUCTOR.invoke(this.this$0.teamName, 1, null, Collections.emptyList())
            );
         } else {
            if (!$assertionsDisabled && PacketAccessors.TEAM_NAME_FIELD == null) {
               throw new AssertionError();
            }

            if (!$assertionsDisabled && PacketAccessors.TEAM_MODE_FIELD == null) {
               throw new AssertionError();
            }

            AbstractTeamsPacketAdapterImpl.access$002(this.this$0, PacketAccessors.TEAM_PACKET_CONSTRUCTOR.invoke());
            PacketAccessors.TEAM_NAME_FIELD.set(AbstractTeamsPacketAdapterImpl.access$000(this.this$0), this.this$0.teamName);
            PacketAccessors.TEAM_MODE_FIELD.set(AbstractTeamsPacketAdapterImpl.access$000(this.this$0), 1);
         }
      }

      this.this$0.provider.packetSender().sendPacket(var1, AbstractTeamsPacketAdapterImpl.access$000(this.this$0));
   }

   @Override
   public void sendEntries(@NotNull EntriesPacketType var1, @NotNull Collection<Player> var2, @NotNull Collection<String> var3) {
      if (PacketAccessors.IS_1_17_OR_ABOVE) {
         Object var4 = PacketAccessors.TEAM_PACKET_CONSTRUCTOR.invoke(this.this$0.teamName, TeamConstants.mode(var1), Optional.empty(), var3);
         this.this$0.provider.packetSender().sendPacket(var2, var4);
      } else {
         if (!$assertionsDisabled && PacketAccessors.TEAM_NAME_FIELD == null) {
            throw new AssertionError();
         }

         if (!$assertionsDisabled && PacketAccessors.TEAM_MODE_FIELD == null) {
            throw new AssertionError();
         }

         if (!$assertionsDisabled && PacketAccessors.TEAM_ENTRIES_FIELD == null) {
            throw new AssertionError();
         }

         Object var5 = PacketAccessors.TEAM_PACKET_CONSTRUCTOR.invoke();
         PacketAccessors.TEAM_NAME_FIELD.set(var5, this.this$0.teamName);
         PacketAccessors.TEAM_MODE_FIELD.set(var5, TeamConstants.mode(var1));
         PacketAccessors.TEAM_ENTRIES_FIELD.set(var5, var3);
         this.this$0.provider.packetSender().sendPacket(var2, var5);
      }
   }

   protected void fillParameters(@NotNull Object var1, Locale var2) {
      if (PacketAccessors.IS_1_21_5_OR_ABOVE) {
         PacketAccessors.NAME_TAG_VISIBILITY_FIELD.set(var1, PacketAccessors.nameTagVisibility(this.properties.nameTagVisibility()));
         PacketAccessors.COLLISION_RULE_FIELD.set(var1, PacketAccessors.collisionRule(this.properties.collisionRule()));
      } else {
         PacketAccessors.NAME_TAG_VISIBILITY_FIELD.set(var1, this.properties.nameTagVisibility().key());
         PacketAccessors.COLLISION_RULE_FIELD.set(var1, this.properties.collisionRule().key());
      }

      Object var3 = PacketAccessors.NMS_CHAT_FORMATTING_MAP.get(this.properties.playerColor() != null ? this.properties.playerColor() : NamedTextColor.WHITE);
      PacketAccessors.COLOR_FIELD.set(var1, var3);
      PacketAccessors.OPTIONS_FIELD.set(var1, this.properties.packOptions());
   }
}
