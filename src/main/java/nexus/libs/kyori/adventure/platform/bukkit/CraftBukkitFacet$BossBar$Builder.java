package nexus.libs.kyori.adventure.platform.bukkit;

import java.util.Collection;
import nexus.libs.kyori.adventure.platform.facet.Facet$BossBar$Builder;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class CraftBukkitFacet$BossBar$Builder extends CraftBukkitFacet<Player> implements Facet$BossBar$Builder<Player, CraftBukkitFacet$BossBar> {
   protected CraftBukkitFacet$BossBar$Builder() {
      super(Player.class);
   }

   @Override
   public boolean isSupported() {
      return super.isSupported()
         && CraftBukkitFacet$BossBar.access$1800() != null
         && CraftBukkitFacet$BossBar.access$1900() != null
         && CraftBukkitFacet$BossBar.access$2000() != null
         && CraftBukkitFacet$BossBar.access$2100() != null;
   }

   public CraftBukkitFacet$BossBar createBossBar(@NotNull Collection<Player> var1) {
      return new CraftBukkitFacet$BossBar(var1, null);
   }
}
