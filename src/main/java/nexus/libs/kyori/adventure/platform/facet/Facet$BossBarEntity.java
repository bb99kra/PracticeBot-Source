package nexus.libs.kyori.adventure.platform.facet;

import nexus.libs.kyori.adventure.bossbar.BossBar;
import nexus.libs.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;

public interface Facet$BossBarEntity<V, P> extends Facet$BossBar<V>, Facet$FakeEntity<V, P> {
   int OFFSET_PITCH = 30;
   int OFFSET_YAW = 0;
   int OFFSET_MAGNITUDE = 40;
   int INVULNERABLE_KEY = 20;
   int INVULNERABLE_TICKS = 890;

   @Override
   default void bossBarProgressChanged(BossBar var1, float var2, float var3) {
      this.health(var3);
   }

   @Override
   default void bossBarNameChanged(BossBar var1, @NotNull Component var2, @NotNull Component var3) {
      this.name(var3);
   }

   @Override
   default void addViewer(@NotNull V var1) {
      this.teleport((V)var1, this.createPosition((V)var1));
   }

   @Override
   default void removeViewer(@NotNull V var1) {
      this.teleport((V)var1, null);
   }
}
