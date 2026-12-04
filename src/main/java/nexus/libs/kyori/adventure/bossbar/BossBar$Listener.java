/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$OverrideOnly
 *  org.jetbrains.annotations.ApiStatus$ScheduledForRemoval
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.bossbar;

import java.util.Set;
import nexus.libs.kyori.adventure.bossbar.BossBar;
import nexus.libs.kyori.adventure.bossbar.BossBar$Color;
import nexus.libs.kyori.adventure.bossbar.BossBar$Flag;
import nexus.libs.kyori.adventure.bossbar.BossBar$Overlay;
import nexus.libs.kyori.adventure.text.Component;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.OverrideOnly
public interface BossBar$Listener {
    default public void bossBarNameChanged(@NotNull BossBar bossBar, @NotNull Component component, @NotNull Component component2) {
    }

    default public void bossBarProgressChanged(@NotNull BossBar bossBar, float f2, float f3) {
        this.bossBarPercentChanged(bossBar, f2, f3);
    }

    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion="5.0.0")
    default public void bossBarPercentChanged(@NotNull BossBar bossBar, float f2, float f3) {
    }

    default public void bossBarColorChanged(@NotNull BossBar bossBar, @NotNull BossBar$Color bossBar$Color, @NotNull BossBar$Color bossBar$Color2) {
    }

    default public void bossBarOverlayChanged(@NotNull BossBar bossBar, @NotNull BossBar.Overlay overlay, @NotNull BossBar.Overlay overlay2) {
    }

    default public void bossBarFlagsChanged(@NotNull BossBar bossBar, @NotNull Set<BossBar$Flag> set, @NotNull Set<BossBar$Flag> set2) {
    }
}

