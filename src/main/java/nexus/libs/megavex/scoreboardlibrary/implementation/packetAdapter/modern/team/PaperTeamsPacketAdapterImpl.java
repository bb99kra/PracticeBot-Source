package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.team;

import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.ImmutableTeamProperties;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.PacketAdapterProviderImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamDisplayPacketAdapter;
import org.jetbrains.annotations.NotNull;

public final class PaperTeamsPacketAdapterImpl extends AbstractTeamsPacketAdapterImpl {
   public PaperTeamsPacketAdapterImpl(PacketAdapterProviderImpl var1, @NotNull String var2) {
      super(var1, var2);
   }

   @NotNull
   @Override
   public TeamDisplayPacketAdapter createTeamDisplayAdapter(@NotNull ImmutableTeamProperties<Component> var1) {
      return new PaperTeamsPacketAdapterImpl$TeamDisplayPacketAdapterImpl(this, var1);
   }
}
