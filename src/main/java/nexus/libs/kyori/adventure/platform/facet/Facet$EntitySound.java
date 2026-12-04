package nexus.libs.kyori.adventure.platform.facet;

import nexus.libs.kyori.adventure.sound.Sound;
import nexus.libs.kyori.adventure.sound.Sound$Emitter;
import org.jetbrains.annotations.NotNull;

public interface Facet$EntitySound<V, M> extends Facet<V> {
   M createForSelf(V var1, Sound var2);

   M createForEmitter(Sound var1, Sound$Emitter var2);

   void playSound(@NotNull V var1, M var2);
}
