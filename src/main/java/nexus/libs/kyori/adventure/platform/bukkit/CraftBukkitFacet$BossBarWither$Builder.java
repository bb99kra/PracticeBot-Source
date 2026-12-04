package nexus.libs.kyori.adventure.platform.bukkit;

import java.util.Collection;
import nexus.libs.kyori.adventure.platform.facet.Facet$BossBar$Builder;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class CraftBukkitFacet$BossBarWither$Builder extends CraftBukkitFacet<Player> implements Facet$BossBar$Builder<Player, CraftBukkitFacet$BossBarWither> {
   protected CraftBukkitFacet$BossBarWither$Builder() {
      super(Player.class);
   }

   @NotNull
   public CraftBukkitFacet$BossBarWither createBossBar(@NotNull Collection<Player> var1) {
      return new CraftBukkitFacet$BossBarWither(var1, null);
   }
}
