package nexus.libs.kyori.adventure.platform.bukkit;

import java.lang.invoke.MethodHandle;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.platform.facet.Facet$Sound;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import nexus.libs.kyori.adventure.sound.Sound;
import nexus.libs.kyori.adventure.sound.SoundStop;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class BukkitFacet$Sound extends BukkitFacet$Position implements Facet$Sound<Player, Vector> {
   private static final boolean KEY_SUPPORTED = MinecraftReflection.hasClass("org.bukkit.NamespacedKey");
   private static final boolean STOP_SUPPORTED = MinecraftReflection.hasMethod(Player.class, "stopSound", String.class);
   private static final MethodHandle STOP_ALL_SUPPORTED = MinecraftReflection.findMethod(Player.class, "stopAllSounds", void.class);

   public void playSound(@NotNull Player var1, Sound var2, @NotNull Vector var3) {
      String var4 = name(var2.name());
      Location var5 = var3.toLocation(var1.getWorld());
      var1.playSound(var5, var4, var2.volume(), var2.pitch());
   }

   public void stopSound(@NotNull Player var1, @NotNull SoundStop var2) {
      if (STOP_SUPPORTED) {
         String var3 = name(var2.sound());
         if (var3.isEmpty() && STOP_ALL_SUPPORTED != null) {
            try {
               STOP_ALL_SUPPORTED.invoke((Player)var1);
            } catch (Throwable var5) {
               Knob.logError(var5, "Could not invoke stopAllSounds on %s", var1);
            }

            return;
         }

         var1.stopSound(var3);
      }
   }

   @NotNull
   protected static String name(@Nullable Key var0) {
      if (var0 == null) {
         return "";
      } else {
         return KEY_SUPPORTED ? var0.asString() : var0.value();
      }
   }
}
