package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.team;

import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Locale;
import java.util.Optional;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.ImmutableTeamProperties;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.PropertiesPacketType;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.PacketAccessors;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.util.ModernComponentProvider;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamConstants;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.util.LocalePacketUtil;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

class SpigotTeamsPacketAdapter$TeamDisplayPacketAdapterImpl extends AbstractTeamsPacketAdapterImpl$TeamDisplayPacketAdapterImpl {
   public SpigotTeamsPacketAdapter$TeamDisplayPacketAdapterImpl(ImmutableTeamProperties<Component> var1, ImmutableTeamProperties var2) {
      super(var1, var2);
      this.this$0 = var1;
   }

   @Override
   public void sendProperties(@NotNull PropertiesPacketType var1, @NotNull Collection<Player> var2) {
      ImmutableList var3 = ImmutableList.copyOf(this.properties.syncedEntries());
      LocalePacketUtil.sendLocalePackets(this.this$0.provider.packetSender(), var2, var3x -> {
         if (PacketAccessors.IS_1_17_OR_ABOVE) {
            if (!$assertionsDisabled && PacketAccessors.PARAMETERS_CONSTRUCTOR == null) {
               throw new AssertionError();
            } else {
               Object var5 = PacketAccessors.PARAMETERS_CONSTRUCTOR.invoke();
               this.fillParameters(var5, var3x);
               return PacketAccessors.TEAM_PACKET_CONSTRUCTOR.invoke(this.this$0.teamName, TeamConstants.mode(var1), Optional.of(var5), var3);
            }
         } else if (!$assertionsDisabled && PacketAccessors.TEAM_NAME_FIELD == null) {
            throw new AssertionError();
         } else if (!$assertionsDisabled && PacketAccessors.TEAM_MODE_FIELD == null) {
            throw new AssertionError();
         } else if (!$assertionsDisabled && PacketAccessors.TEAM_ENTRIES_FIELD == null) {
            throw new AssertionError();
         } else {
            Object var4 = PacketAccessors.TEAM_PACKET_CONSTRUCTOR.invoke();
            PacketAccessors.TEAM_NAME_FIELD.set(var4, this.this$0.teamName);
            PacketAccessors.TEAM_MODE_FIELD.set(var4, TeamConstants.mode(var1));
            PacketAccessors.TEAM_ENTRIES_FIELD.set(var4, var3);
            this.fillParameters(var4, var3x);
            return var4;
         }
      });
   }

   @Override
   protected void fillParameters(@NotNull Object var1, Locale var2) {
      super.fillParameters(var1, var2);
      PacketAccessors.DISPLAY_NAME_FIELD.set(var1, ModernComponentProvider.fromAdventure(this.properties.displayName(), var2));
      PacketAccessors.PREFIX_FIELD.set(var1, ModernComponentProvider.fromAdventure(this.properties.prefix(), var2));
      PacketAccessors.SUFFIX_FIELD.set(var1, ModernComponentProvider.fromAdventure(this.properties.suffix(), var2));
   }
}
