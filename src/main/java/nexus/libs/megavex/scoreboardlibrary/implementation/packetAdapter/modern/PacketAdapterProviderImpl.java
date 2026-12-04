package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern;

import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.ViaAPI;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import java.util.WeakHashMap;
import nexus.libs.megavex.scoreboardlibrary.implementation.commons.LineRenderingStrategy;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.PacketAdapterProvider;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.objective.PaperObjectivePacketAdapter;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.objective.SpigotObjectivePacketAdapter;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.team.PaperTeamsPacketAdapterImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.team.SpigotTeamsPacketAdapter;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.util.ModernComponentProvider;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.util.ModernPacketSender;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.objective.ObjectivePacketAdapter;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamsPacketAdapter;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PacketAdapterProviderImpl implements PacketAdapterProvider {
   private final ViaAPI<Player> via;
   private final ModernPacketSender packetSender;
   private final WeakHashMap<Player, Integer> viaTeamPacketIds = new WeakHashMap<>();

   public PacketAdapterProviderImpl(Plugin var1) {
      String var2 = "ViaVersion";
      boolean var3 = var1.getServer().getPluginManager().isPluginEnabled("ViaVersion");
      boolean var4 = var1.getDescription().getSoftDepend().contains("ViaVersion") || var1.getDescription().getDepend().contains("ViaVersion");
      if (var3 && var4) {
         this.via = Via.getAPI();
      } else {
         this.via = null;
      }

      this.packetSender = new ModernPacketSender(this.via);
   }

   @NotNull
   @Override
   public ObjectivePacketAdapter createObjectiveAdapter(@NotNull String var1) {
      return (ObjectivePacketAdapter)(ModernComponentProvider.IS_NATIVE_ADVENTURE
         ? new PaperObjectivePacketAdapter(this, var1)
         : new SpigotObjectivePacketAdapter(this, var1));
   }

   @NotNull
   @Override
   public TeamsPacketAdapter createTeamPacketAdapter(@NotNull String var1) {
      return (TeamsPacketAdapter)(ModernComponentProvider.IS_NATIVE_ADVENTURE
         ? new PaperTeamsPacketAdapterImpl(this, var1)
         : new SpigotTeamsPacketAdapter(this, var1));
   }

   @NotNull
   @Override
   public LineRenderingStrategy lineRenderingStrategy(@NotNull Player var1) {
      if (this.via != null) {
         ProtocolVersion var2 = this.via.getPlayerProtocolVersion(var1);
         if (var2.olderThan(ProtocolVersion.v1_13)) {
            return LineRenderingStrategy.LEGACY;
         }
      }

      return LineRenderingStrategy.MODERN;
   }

   @Nullable
   public ViaAPI<Player> via() {
      return this.via;
   }

   @NotNull
   public ModernPacketSender packetSender() {
      return this.packetSender;
   }

   @NotNull
   public WeakHashMap<Player, Integer> viaTeamPacketIds() {
      return this.viaTeamPacketIds;
   }
}
