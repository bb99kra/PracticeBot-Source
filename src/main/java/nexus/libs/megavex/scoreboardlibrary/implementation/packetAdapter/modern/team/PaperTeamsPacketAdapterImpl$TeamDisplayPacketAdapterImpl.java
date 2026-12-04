package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.team;

import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Locale;
import java.util.Optional;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.ImmutableTeamProperties;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.PropertiesPacketType;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.PacketAccessors;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

class PaperTeamsPacketAdapterImpl$TeamDisplayPacketAdapterImpl extends AbstractTeamsPacketAdapterImpl$TeamDisplayPacketAdapterImpl {
   private final Object parameters;
   private Object createPacket;
   private Object updatePacket;

   public PaperTeamsPacketAdapterImpl$TeamDisplayPacketAdapterImpl(@NotNull ImmutableTeamProperties<Component> var1, ImmutableTeamProperties var2) {
      super(var1, var2);
      this.this$0 = var1;
      this.createPacket = null;
      this.updatePacket = null;
      if (PacketAccessors.IS_1_17_OR_ABOVE) {
         this.parameters = PacketAccessors.PARAMETERS_CONSTRUCTOR.invoke();
      } else {
         this.parameters = null;
      }
   }

   @Override
   public void updateTeamPackets() {
      if (this.parameters != null) {
         this.fillParameters(this.parameters, null);
      }

      this.createPacket = null;
      this.updatePacket = null;
   }

   @Override
   public void sendProperties(@NotNull PropertiesPacketType var1, @NotNull Collection<Player> var2) {
      if (this.createPacket == null || this.updatePacket == null) {
         ImmutableList var3 = ImmutableList.copyOf(this.properties.syncedEntries());
         if (this.parameters != null) {
            this.createPacket = PacketAccessors.TEAM_PACKET_CONSTRUCTOR.invoke(this.this$0.teamName, 0, Optional.of(this.parameters), var3);
            this.updatePacket = PacketAccessors.TEAM_PACKET_CONSTRUCTOR.invoke(this.this$0.teamName, 2, Optional.of(this.parameters), var3);
         } else {
            if (!$assertionsDisabled && PacketAccessors.TEAM_NAME_FIELD == null) {
               throw new AssertionError();
            }

            if (!$assertionsDisabled && PacketAccessors.TEAM_MODE_FIELD == null) {
               throw new AssertionError();
            }

            this.createPacket = PacketAccessors.TEAM_PACKET_CONSTRUCTOR.invoke();
            PacketAccessors.TEAM_NAME_FIELD.set(this.createPacket, this.this$0.teamName);
            PacketAccessors.TEAM_MODE_FIELD.set(this.createPacket, 0);
            PacketAccessors.TEAM_ENTRIES_FIELD.set(this.createPacket, var3);
            this.fillParameters(this.createPacket, null);
            this.updatePacket = PacketAccessors.TEAM_PACKET_CONSTRUCTOR.invoke();
            PacketAccessors.TEAM_NAME_FIELD.set(this.updatePacket, this.this$0.teamName);
            PacketAccessors.TEAM_MODE_FIELD.set(this.updatePacket, 2);
            PacketAccessors.TEAM_ENTRIES_FIELD.set(this.updatePacket, var3);
            this.fillParameters(this.updatePacket, null);
         }
      }

      switch (var1) {
         case CREATE:
            this.this$0.provider.packetSender().sendPacket(var2, this.createPacket);
            break;
         case UPDATE:
            this.this$0.provider.packetSender().sendPacket(var2, this.updatePacket);
      }
   }

   @Override
   protected void fillParameters(@NotNull Object var1, Locale var2) {
      super.fillParameters(var1, var2);
      PacketAccessors.DISPLAY_NAME_FIELD.set(var1, PacketAccessors.fromAdventureComponent(this.properties.displayName()));
      PacketAccessors.PREFIX_FIELD.set(var1, PacketAccessors.fromAdventureComponent(this.properties.prefix()));
      PacketAccessors.SUFFIX_FIELD.set(var1, PacketAccessors.fromAdventureComponent(this.properties.suffix()));
   }
}
