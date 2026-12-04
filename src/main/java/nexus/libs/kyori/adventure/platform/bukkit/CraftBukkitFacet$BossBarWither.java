package nexus.libs.kyori.adventure.platform.bukkit;

import java.util.Collection;
import nexus.libs.kyori.adventure.bossbar.BossBar;
import nexus.libs.kyori.adventure.platform.facet.Facet$BossBarEntity;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.entity.Wither;
import org.jetbrains.annotations.NotNull;

final class CraftBukkitFacet$BossBarWither extends CraftBukkitFacet$FakeEntity<Wither> implements Facet$BossBarEntity<Player, Location> {
   private volatile boolean initialized = false;

   private CraftBukkitFacet$BossBarWither(@NotNull Collection<Player> var1) {
      super(Wither.class, ((Player)var1.iterator().next()).getWorld().getSpawnLocation());
      this.invisible(true);
      this.metadata(20, 890);
   }

   @Override
   public void bossBarInitialized(BossBar var1) {
      Facet$BossBarEntity.super.bossBarInitialized(var1);
      this.initialized = true;
   }

   @NotNull
   @Override
   public Location createPosition(@NotNull Player var1) {
      Location var2 = super.createPosition(var1);
      var2.setPitch(var2.getPitch() - 30.0F);
      var2.setYaw(var2.getYaw() + 0.0F);
      var2.add(var2.getDirection().multiply(40));
      return var2;
   }

   @Override
   public boolean isEmpty() {
      return !this.initialized || this.viewers.isEmpty();
   }
}
