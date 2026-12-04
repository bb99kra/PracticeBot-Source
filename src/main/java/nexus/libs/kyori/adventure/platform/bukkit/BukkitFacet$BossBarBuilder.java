package nexus.libs.kyori.adventure.platform.bukkit;

import java.util.Collection;
import nexus.libs.kyori.adventure.platform.facet.Facet$BossBar$Builder;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

class BukkitFacet$BossBarBuilder extends BukkitFacet<Player> implements Facet$BossBar$Builder<Player, BukkitFacet$BossBar> {
   private static final boolean SUPPORTED = MinecraftReflection.hasClass("org.bukkit.boss.BossBar");

   protected BukkitFacet$BossBarBuilder() {
      super(Player.class);
   }

   @Override
   public boolean isSupported() {
      return super.isSupported() && SUPPORTED;
   }

   public BukkitFacet$BossBar createBossBar(@NotNull Collection<Player> var1) {
      return new BukkitFacet$BossBar(var1);
   }
}
