package nexus.libs.kyori.adventure.platform.bukkit;

import nexus.libs.kyori.adventure.platform.facet.Facet$TabList;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;

final class BukkitFacet$TabList extends BukkitFacet$Message<Player> implements Facet$TabList<Player, String> {
   private static final boolean SUPPORTED = MinecraftReflection.hasMethod(Player.class, "setPlayerListHeader", String.class);

   BukkitFacet$TabList() {
      super(Player.class);
   }

   @Override
   public boolean isSupported() {
      return SUPPORTED && super.isSupported();
   }

   public void send(Player var1, @Nullable String var2, @Nullable String var3) {
      if (var2 != null && var3 != null) {
         var1.setPlayerListHeaderFooter(var2, var3);
      } else if (var2 != null) {
         var1.setPlayerListHeader(var2);
      } else if (var3 != null) {
         var1.setPlayerListFooter(var3);
      }
   }
}
