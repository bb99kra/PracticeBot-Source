package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.util.reflect;

import org.bukkit.Bukkit;
import org.jetbrains.annotations.NotNull;

public final class MinecraftClasses {
   private static final String CB_PACKAGE = Bukkit.getServer().getClass().getPackage().getName();

   private MinecraftClasses() {
   }

   @NotNull
   public static String craftBukkit(String var0) {
      return CB_PACKAGE + '.' + var0;
   }
}
