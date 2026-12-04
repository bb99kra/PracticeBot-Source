package nexus.libs.kyori.adventure.bossbar;

import org.jetbrains.annotations.NotNull;

public interface BossBarViewer {
   @NotNull
   Iterable<? extends BossBar> activeBossBars();
}
