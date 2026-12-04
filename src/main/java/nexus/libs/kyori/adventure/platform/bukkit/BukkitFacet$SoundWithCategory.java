package nexus.libs.kyori.adventure.platform.bukkit;

import nexus.libs.kyori.adventure.platform.facet.Knob;
import nexus.libs.kyori.adventure.sound.Sound;
import nexus.libs.kyori.adventure.sound.Sound$Source;
import nexus.libs.kyori.adventure.sound.SoundStop;
import org.bukkit.SoundCategory;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class BukkitFacet$SoundWithCategory extends BukkitFacet$Sound {
   private static final boolean SUPPORTED = MinecraftReflection.hasMethod(
      Player.class, "stopSound", String.class, MinecraftReflection.findClass("org.bukkit.SoundCategory")
   );

   @Override
   public boolean isSupported() {
      return super.isSupported() && SUPPORTED;
   }

   @Override
   public void playSound(@NotNull Player var1, Sound var2, @NotNull Vector var3) {
      SoundCategory var4 = this.category(var2.source());
      if (var4 == null) {
         super.playSound(var1, var2, var3);
      } else {
         String var5 = name(var2.name());
         var1.playSound(var3.toLocation(var1.getWorld()), var5, var4, var2.volume(), var2.pitch());
      }
   }

   @Override
   public void stopSound(@NotNull Player var1, @NotNull SoundStop var2) {
      SoundCategory var3 = this.category(var2.source());
      if (var3 == null) {
         super.stopSound(var1, var2);
      } else {
         String var4 = name(var2.sound());
         var1.stopSound(var4, var3);
      }
   }

   @Nullable
   private SoundCategory category(Sound$Source var1) {
      if (var1 == null) {
         return null;
      } else if (var1 == Sound$Source.MASTER) {
         return SoundCategory.MASTER;
      } else if (var1 == Sound$Source.MUSIC) {
         return SoundCategory.MUSIC;
      } else if (var1 == Sound$Source.RECORD) {
         return SoundCategory.RECORDS;
      } else if (var1 == Sound$Source.WEATHER) {
         return SoundCategory.WEATHER;
      } else if (var1 == Sound$Source.BLOCK) {
         return SoundCategory.BLOCKS;
      } else if (var1 == Sound$Source.HOSTILE) {
         return SoundCategory.HOSTILE;
      } else if (var1 == Sound$Source.NEUTRAL) {
         return SoundCategory.NEUTRAL;
      } else if (var1 == Sound$Source.PLAYER) {
         return SoundCategory.PLAYERS;
      } else if (var1 == Sound$Source.AMBIENT) {
         return SoundCategory.AMBIENT;
      } else if (var1 == Sound$Source.VOICE) {
         return SoundCategory.VOICE;
      } else {
         Knob.logUnsupported(this, var1);
         return null;
      }
   }
}
