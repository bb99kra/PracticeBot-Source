package nexus.libs.kyori.adventure.platform.facet;

import java.util.Set;
import java.util.function.Function;
import nexus.libs.kyori.adventure.bossbar.BossBar;
import nexus.libs.kyori.adventure.bossbar.BossBar$Color;
import nexus.libs.kyori.adventure.bossbar.BossBar$Flag;
import nexus.libs.kyori.adventure.bossbar.BossBar$Overlay;
import nexus.libs.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;

class FacetBossBarListener<V> implements Facet$BossBar<V> {
   private final Facet$BossBar<V> facet;
   private final Function<Component, Component> translator;

   FacetBossBarListener(Facet$BossBar<V> var1, @NotNull Function<Component, Component> var2) {
      this.facet = var1;
      this.translator = var2;
   }

   @Override
   public void bossBarInitialized(@NotNull BossBar var1) {
      this.facet.bossBarInitialized(var1);
      this.bossBarNameChanged(var1, var1.name(), var1.name());
   }

   @Override
   public void bossBarNameChanged(@NotNull BossBar var1, @NotNull Component var2, @NotNull Component var3) {
      this.facet.bossBarNameChanged(var1, var2, this.translator.apply(var3));
   }

   @Override
   public void bossBarProgressChanged(@NotNull BossBar var1, float var2, float var3) {
      this.facet.bossBarProgressChanged(var1, var2, var3);
   }

   @Override
   public void bossBarColorChanged(@NotNull BossBar var1, BossBar$Color var2, BossBar$Color var3) {
      this.facet.bossBarColorChanged(var1, var2, var3);
   }

   @Override
   public void bossBarOverlayChanged(@NotNull BossBar var1, BossBar$Overlay var2, BossBar$Overlay var3) {
      this.facet.bossBarOverlayChanged(var1, var2, var3);
   }

   @Override
   public void bossBarFlagsChanged(@NotNull BossBar var1, @NotNull Set<BossBar$Flag> var2, @NotNull Set<BossBar$Flag> var3) {
      this.facet.bossBarFlagsChanged(var1, var2, var3);
   }

   @Override
   public void addViewer(@NotNull V var1) {
      this.facet.addViewer((V)var1);
   }

   @Override
   public void removeViewer(@NotNull V var1) {
      this.facet.removeViewer((V)var1);
   }

   @Override
   public boolean isEmpty() {
      return this.facet.isEmpty();
   }

   @Override
   public void close() {
      this.facet.close();
   }
}
