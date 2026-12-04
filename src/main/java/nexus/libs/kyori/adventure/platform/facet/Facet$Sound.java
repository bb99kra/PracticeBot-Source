package nexus.libs.kyori.adventure.platform.facet;

import nexus.libs.kyori.adventure.sound.Sound;
import nexus.libs.kyori.adventure.sound.SoundStop;
import org.jetbrains.annotations.NotNull;

public interface Facet$Sound<V, P> extends Facet$Position<V, P> {
   void playSound(@NotNull V var1, Sound var2, @NotNull P var3);

   void stopSound(@NotNull V var1, @NotNull SoundStop var2);
}
