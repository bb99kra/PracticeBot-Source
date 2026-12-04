package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.legacy;

import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.ImmutableTeamProperties;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamDisplayPacketAdapter;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamsPacketAdapter;
import org.jetbrains.annotations.NotNull;

public final class TeamsPacketAdapterImpl implements TeamsPacketAdapter {
   private final String teamName;
   private Object removePacket;

   public TeamsPacketAdapterImpl(@NotNull String var1) {
      this.teamName = var1;
   }

   @NotNull
   @Override
   public TeamDisplayPacketAdapter createTeamDisplayAdapter(@NotNull ImmutableTeamProperties<Component> var1) {
      return new TeamsPacketAdapterImpl$AdventureTeamDisplayPacketAdapter(this, var1);
   }

   @NotNull
   @Override
   public TeamDisplayPacketAdapter createLegacyTeamDisplayAdapter(@NotNull ImmutableTeamProperties<String> var1) {
      return new TeamsPacketAdapterImpl$LegacyTeamDisplayPacketAdapter(this, var1);
   }
}
