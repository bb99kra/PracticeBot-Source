package nexus.libs.kyori.adventure.platform.facet;

import java.io.Closeable;
import java.util.Collections;
import nexus.libs.kyori.adventure.bossbar.BossBar;
import nexus.libs.kyori.adventure.bossbar.BossBar$Listener;
import org.jetbrains.annotations.NotNull;

public interface Facet$BossBar<V> extends Closeable, BossBar$Listener {
   int PROTOCOL_BOSS_BAR = 356;

   default void bossBarInitialized(BossBar var1) {
      this.bossBarNameChanged(var1, var1.name(), var1.name());
      this.bossBarColorChanged(var1, var1.color(), var1.color());
      this.bossBarProgressChanged(var1, var1.progress(), var1.progress());
      this.bossBarFlagsChanged(var1, var1.flags(), Collections.emptySet());
      this.bossBarOverlayChanged(var1, var1.overlay(), var1.overlay());
   }

   void addViewer(@NotNull V var1);

   void removeViewer(@NotNull V var1);

   boolean isEmpty();

   @Override
   void close();
}
