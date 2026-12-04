package nexus.libs.kyori.adventure.platform.bukkit;

import nexus.libs.kyori.adventure.platform.facet.Facet$Position;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;
import org.jetbrains.annotations.NotNull;

class BukkitFacet$Position extends BukkitFacet<Player> implements Facet$Position<Player, Vector> {
   protected BukkitFacet$Position() {
      super(Player.class);
   }

   @NotNull
   public Vector createPosition(@NotNull Player var1) {
      return var1.getLocation().toVector();
   }

   @NotNull
   public Vector createPosition(double var1, double var3, double var5) {
      return new Vector(var1, var3, var5);
   }
}
