package nexus.libs.kyori.adventure.platform.bukkit;

import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.connection.UserConnection;
import java.util.function.Function;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

final class BukkitFacet$ViaHook implements Function<Player, UserConnection> {
   public UserConnection apply(@NotNull Player var1) {
      return Via.getManager().getConnectionManager().getConnectedClient(var1.getUniqueId());
   }
}
