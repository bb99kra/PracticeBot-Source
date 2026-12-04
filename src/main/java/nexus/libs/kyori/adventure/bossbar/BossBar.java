/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.ApiStatus$ScheduledForRemoval
 *  org.jetbrains.annotations.Contract
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.bossbar;

import java.util.Set;
import nexus.libs.kyori.adventure.audience.Audience;
import nexus.libs.kyori.adventure.bossbar.BossBar$Color;
import nexus.libs.kyori.adventure.bossbar.BossBar$Flag;
import nexus.libs.kyori.adventure.bossbar.BossBar$Listener;
import nexus.libs.kyori.adventure.bossbar.BossBar$Overlay;
import nexus.libs.kyori.adventure.bossbar.BossBarImpl;
import nexus.libs.kyori.adventure.bossbar.BossBarViewer;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.examination.Examinable;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface BossBar
extends Examinable {
    public static final float MIN_PROGRESS = 0.0f;
    public static final float MAX_PROGRESS = 1.0f;
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion="5.0.0")
    public static final float MIN_PERCENT = 0.0f;
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion="5.0.0")
    public static final float MAX_PERCENT = 1.0f;

    @NotNull
    public static BossBar bossBar(@NotNull ComponentLike componentLike, float f2, @NotNull BossBar$Color bossBar$Color, @NotNull BossBar$Overlay bossBar$Overlay) {
        BossBarImpl.checkProgress(f2);
        return BossBar.bossBar(componentLike.asComponent(), f2, bossBar$Color, bossBar$Overlay);
    }

    @NotNull
    public static BossBar bossBar(@NotNull Component component, float f2, @NotNull BossBar$Color bossBar$Color, @NotNull BossBar$Overlay bossBar$Overlay) {
        BossBarImpl.checkProgress(f2);
        return new BossBarImpl(component, f2, bossBar$Color, bossBar$Overlay);
    }

    @NotNull
    public static BossBar bossBar(@NotNull ComponentLike componentLike, float f2, @NotNull BossBar$Color bossBar$Color, @NotNull BossBar$Overlay bossBar$Overlay, @NotNull Set<BossBar$Flag> set) {
        BossBarImpl.checkProgress(f2);
        return BossBar.bossBar(componentLike.asComponent(), f2, bossBar$Color, bossBar$Overlay, set);
    }

    @NotNull
    public static BossBar bossBar(@NotNull Component component, float f2, @NotNull BossBar$Color bossBar$Color, @NotNull BossBar$Overlay bossBar$Overlay, @NotNull Set<BossBar$Flag> set) {
        BossBarImpl.checkProgress(f2);
        return new BossBarImpl(component, f2, bossBar$Color, bossBar$Overlay, set);
    }

    @NotNull
    public Component name();

    @Contract(value="_ -> this")
    @NotNull
    default public BossBar name(@NotNull ComponentLike componentLike) {
        return this.name(componentLike.asComponent());
    }

    @Contract(value="_ -> this")
    @NotNull
    public BossBar name(@NotNull Component var1);

    public float progress();

    @Contract(value="_ -> this")
    @NotNull
    public BossBar progress(float var1);

    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion="5.0.0")
    default public float percent() {
        return this.progress();
    }

    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion="5.0.0")
    @Contract(value="_ -> this")
    @NotNull
    default public BossBar percent(float f2) {
        return this.progress(f2);
    }

    @NotNull
    public BossBar$Color color();

    @Contract(value="_ -> this")
    @NotNull
    public BossBar color(@NotNull BossBar$Color var1);

    @NotNull
    public BossBar$Overlay overlay();

    @Contract(value="_ -> this")
    @NotNull
    public BossBar overlay(@NotNull BossBar$Overlay var1);

    @NotNull
    public Set<BossBar$Flag> flags();

    @Contract(value="_ -> this")
    @NotNull
    public BossBar flags(@NotNull Set<BossBar$Flag> var1);

    public boolean hasFlag(@NotNull BossBar$Flag var1);

    @Contract(value="_ -> this")
    @NotNull
    public BossBar addFlag(@NotNull BossBar$Flag var1);

    @Contract(value="_ -> this")
    @NotNull
    public BossBar removeFlag(@NotNull BossBar$Flag var1);

    @Contract(value="_ -> this")
    @NotNull
    public BossBar addFlags(BossBar$Flag ... var1);

    @Contract(value="_ -> this")
    @NotNull
    public BossBar removeFlags(BossBar$Flag ... var1);

    @Contract(value="_ -> this")
    @NotNull
    public BossBar addFlags(@NotNull Iterable<BossBar$Flag> var1);

    @Contract(value="_ -> this")
    @NotNull
    public BossBar removeFlags(@NotNull Iterable<BossBar$Flag> var1);

    @Contract(value="_ -> this")
    @NotNull
    public BossBar addListener(@NotNull BossBar$Listener var1);

    @Contract(value="_ -> this")
    @NotNull
    public BossBar removeListener(@NotNull BossBar$Listener var1);

    @NotNull
    public Iterable<? extends BossBarViewer> viewers();

    @NotNull
    default public BossBar addViewer(@NotNull Audience audience) {
        audience.showBossBar(this);
        return this;
    }

    @NotNull
    default public BossBar removeViewer(@NotNull Audience audience) {
        audience.hideBossBar(this);
        return this;
    }
}

