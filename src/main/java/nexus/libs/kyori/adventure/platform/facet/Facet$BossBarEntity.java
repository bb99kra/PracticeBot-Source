/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.platform.facet;

import nexus.libs.kyori.adventure.bossbar.BossBar;
import nexus.libs.kyori.adventure.platform.facet.Facet$BossBar;
import nexus.libs.kyori.adventure.platform.facet.Facet$FakeEntity;
import nexus.libs.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;

public interface Facet$BossBarEntity<V, P>
extends Facet$BossBar<V>,
Facet$FakeEntity<V, P> {
    public static final int OFFSET_PITCH = 30;
    public static final int OFFSET_YAW = 0;
    public static final int OFFSET_MAGNITUDE = 40;
    public static final int INVULNERABLE_KEY = 20;
    public static final int INVULNERABLE_TICKS = 890;

    @Override
    default public void bossBarProgressChanged(BossBar bossBar, float f2, float f3) {
        this.health(f3);
    }

    @Override
    default public void bossBarNameChanged(BossBar bossBar, @NotNull Component component, @NotNull Component component2) {
        this.name(component2);
    }

    @Override
    default public void addViewer(@NotNull V v2) {
        this.teleport(v2, this.createPosition(v2));
    }

    @Override
    default public void removeViewer(@NotNull V v2) {
        this.teleport(v2, null);
    }
}

