package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team;

import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.ImmutableTeamProperties;
import org.jetbrains.annotations.NotNull;

public interface TeamsPacketAdapter {
   @NotNull
   TeamDisplayPacketAdapter createTeamDisplayAdapter(@NotNull ImmutableTeamProperties<Component> var1);

   @NotNull
   default TeamDisplayPacketAdapter createLegacyTeamDisplayAdapter(@NotNull ImmutableTeamProperties<String> var1) {
      throw new UnsupportedOperationException();
   }
}
