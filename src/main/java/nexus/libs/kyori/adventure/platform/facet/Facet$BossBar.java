/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.platform.facet;

import java.io.Closeable;
import java.util.Collections;
import nexus.libs.kyori.adventure.bossbar.BossBar;
import nexus.libs.kyori.adventure.bossbar.BossBar$Listener;
import org.jetbrains.annotations.NotNull;

public interface Facet$BossBar<V>
extends Closeable,
BossBar$Listener {
    public static final int PROTOCOL_BOSS_BAR = 356;

    default public void bossBarInitialized(BossBar bossBar) {
        this.bossBarNameChanged(bossBar, bossBar.name(), bossBar.name());
        this.bossBarColorChanged(bossBar, bossBar.color(), bossBar.color());
        this.bossBarProgressChanged(bossBar, bossBar.progress(), bossBar.progress());
        this.bossBarFlagsChanged(bossBar, bossBar.flags(), Collections.emptySet());
        this.bossBarOverlayChanged(bossBar, bossBar.overlay(), bossBar.overlay());
    }

    public void addViewer(@NotNull V var1);

    public void removeViewer(@NotNull V var1);

    public boolean isEmpty();

    @Override
    public void close();
}

