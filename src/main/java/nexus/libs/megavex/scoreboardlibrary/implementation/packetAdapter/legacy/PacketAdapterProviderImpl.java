package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.legacy;

import nexus.libs.megavex.scoreboardlibrary.implementation.commons.LineRenderingStrategy;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.PacketAdapterProvider;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.objective.ObjectivePacketAdapter;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamsPacketAdapter;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

public final class PacketAdapterProviderImpl implements PacketAdapterProvider {
   public PacketAdapterProviderImpl(Plugin var1) {
   }

   @NotNull
   @Override
   public TeamsPacketAdapter createTeamPacketAdapter(@NotNull String var1) {
      return new TeamsPacketAdapterImpl(var1);
   }

   @NotNull
   @Override
   public ObjectivePacketAdapter createObjectiveAdapter(@NotNull String var1) {
      return new ObjectivePacketAdapterImpl(var1);
   }

   @NotNull
   @Override
   public LineRenderingStrategy lineRenderingStrategy(@NotNull Player var1) {
      return LineRenderingStrategy.LEGACY;
   }
}
