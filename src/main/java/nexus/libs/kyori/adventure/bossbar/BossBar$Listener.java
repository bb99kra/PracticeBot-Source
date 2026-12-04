package nexus.libs.kyori.adventure.bossbar;

import java.util.Set;
import nexus.libs.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.OverrideOnly;
import org.jetbrains.annotations.ApiStatus.ScheduledForRemoval;

@OverrideOnly
public interface BossBar$Listener {
   default void bossBarNameChanged(@NotNull BossBar var1, @NotNull Component var2, @NotNull Component var3) {
   }

   default void bossBarProgressChanged(@NotNull BossBar var1, float var2, float var3) {
      this.bossBarPercentChanged(var1, var2, var3);
   }

   @Deprecated
   @ScheduledForRemoval(
      inVersion = "5.0.0"
   )
   default void bossBarPercentChanged(@NotNull BossBar var1, float var2, float var3) {
   }

   default void bossBarColorChanged(@NotNull BossBar var1, @NotNull BossBar$Color var2, @NotNull BossBar$Color var3) {
   }

   default void bossBarOverlayChanged(@NotNull BossBar var1, @NotNull BossBar$Overlay var2, @NotNull BossBar$Overlay var3) {
   }

   default void bossBarFlagsChanged(@NotNull BossBar var1, @NotNull Set<BossBar$Flag> var2, @NotNull Set<BossBar$Flag> var3) {
   }
}
