package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.team;

import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.ImmutableTeamProperties;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.PacketAdapterProviderImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamDisplayPacketAdapter;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamsPacketAdapter;
import org.jetbrains.annotations.NotNull;

public abstract class AbstractTeamsPacketAdapterImpl implements TeamsPacketAdapter {
   protected final PacketAdapterProviderImpl provider;
   protected final String teamName;
   private Object removePacket;

   public AbstractTeamsPacketAdapterImpl(@NotNull PacketAdapterProviderImpl var1, @NotNull String var2) {
      this.provider = var1;
      this.teamName = var2;
   }

   @NotNull
   @Override
   public TeamDisplayPacketAdapter createLegacyTeamDisplayAdapter(@NotNull ImmutableTeamProperties<String> var1) {
      return new LegacyTeamDisplayPacketAdapter(this.provider, this.teamName, var1);
   }
}
