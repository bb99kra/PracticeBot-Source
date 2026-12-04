/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.bossbar;

import nexus.libs.kyori.adventure.bossbar.BossBar;
import org.jetbrains.annotations.NotNull;

public interface BossBarViewer {
    @NotNull
    public Iterable<? extends BossBar> activeBossBars();
}

