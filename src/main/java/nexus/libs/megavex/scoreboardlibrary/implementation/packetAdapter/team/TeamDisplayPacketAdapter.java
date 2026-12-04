package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team;

import java.util.Collection;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.PropertiesPacketType;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public interface TeamDisplayPacketAdapter {
   void removeTeam(@NotNull Iterable<Player> var1);

   default void updateTeamPackets() {
   }

   void sendEntries(@NotNull EntriesPacketType var1, @NotNull Collection<Player> var2, @NotNull Collection<String> var3);

   void sendProperties(@NotNull PropertiesPacketType var1, @NotNull Collection<Player> var2);
}
