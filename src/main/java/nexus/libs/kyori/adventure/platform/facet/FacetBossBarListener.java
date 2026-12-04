/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.platform.facet;

import java.util.Set;
import java.util.function.Function;
import nexus.libs.kyori.adventure.bossbar.BossBar;
import nexus.libs.kyori.adventure.bossbar.BossBar$Color;
import nexus.libs.kyori.adventure.bossbar.BossBar$Flag;
import nexus.libs.kyori.adventure.bossbar.BossBar$Overlay;
import nexus.libs.kyori.adventure.platform.facet.Facet$BossBar;
import nexus.libs.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;

class FacetBossBarListener<V>
implements Facet$BossBar<V> {
    private final Facet$BossBar<V> facet;
    private final Function<Component, Component> translator;

    FacetBossBarListener(Facet$BossBar<V> facet$BossBar, @NotNull Function<Component, Component> function) {
        this.facet = facet$BossBar;
        this.translator = function;
    }

    @Override
    public void bossBarInitialized(@NotNull BossBar bossBar) {
        this.facet.bossBarInitialized(bossBar);
        this.bossBarNameChanged(bossBar, bossBar.name(), bossBar.name());
    }

    @Override
    public void bossBarNameChanged(@NotNull BossBar bossBar, @NotNull Component component, @NotNull Component component2) {
        this.facet.bossBarNameChanged(bossBar, component, this.translator.apply(component2));
    }

    @Override
    public void bossBarProgressChanged(@NotNull BossBar bossBar, float f2, float f3) {
        this.facet.bossBarProgressChanged(bossBar, f2, f3);
    }

    @Override
    public void bossBarColorChanged(@NotNull BossBar bossBar, BossBar$Color bossBar$Color, BossBar$Color bossBar$Color2) {
        this.facet.bossBarColorChanged(bossBar, bossBar$Color, bossBar$Color2);
    }

    @Override
    public void bossBarOverlayChanged(@NotNull BossBar bossBar, BossBar$Overlay bossBar$Overlay, BossBar$Overlay bossBar$Overlay2) {
        this.facet.bossBarOverlayChanged(bossBar, bossBar$Overlay, bossBar$Overlay2);
    }

    @Override
    public void bossBarFlagsChanged(@NotNull BossBar bossBar, @NotNull Set<BossBar$Flag> set, @NotNull Set<BossBar$Flag> set2) {
        this.facet.bossBarFlagsChanged(bossBar, set, set2);
    }

    @Override
    public void addViewer(@NotNull V v2) {
        this.facet.addViewer(v2);
    }

    @Override
    public void removeViewer(@NotNull V v2) {
        this.facet.removeViewer(v2);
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

