/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Preconditions
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.api.sidebar.component;

import com.google.common.base.Preconditions;
import java.util.function.Supplier;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ScoreFormat;
import nexus.libs.megavex.scoreboardlibrary.api.sidebar.component.LineDrawable;
import nexus.libs.megavex.scoreboardlibrary.api.sidebar.component.SidebarComponent$Builder;
import nexus.libs.megavex.scoreboardlibrary.api.sidebar.component.animation.SidebarAnimation;
import org.jetbrains.annotations.NotNull;

public interface SidebarComponent {
    @NotNull
    public static SidebarComponent staticLine(@NotNull ComponentLike componentLike) {
        Preconditions.checkNotNull((Object)componentLike);
        return lineDrawable -> lineDrawable.drawLine(componentLike);
    }

    @NotNull
    public static SidebarComponent staticLine(@NotNull ComponentLike componentLike, @NotNull ScoreFormat scoreFormat) {
        Preconditions.checkNotNull((Object)componentLike);
        return lineDrawable -> lineDrawable.drawLine(componentLike, scoreFormat);
    }

    @NotNull
    public static SidebarComponent blankLine() {
        return lineDrawable -> lineDrawable.drawLine(Component.empty());
    }

    @NotNull
    public static <T extends ComponentLike> SidebarComponent dynamicLine(@NotNull Supplier<T> supplier) {
        return lineDrawable -> lineDrawable.drawLine((ComponentLike)supplier.get());
    }

    @NotNull
    public static <T extends ComponentLike> SidebarComponent animatedLine(@NotNull SidebarAnimation<T> sidebarAnimation) {
        Preconditions.checkNotNull(sidebarAnimation);
        return lineDrawable -> lineDrawable.drawLine((ComponentLike)sidebarAnimation.currentFrame());
    }

    @NotNull
    public static <T extends SidebarComponent> SidebarComponent animatedComponent(@NotNull SidebarAnimation<T> sidebarAnimation) {
        Preconditions.checkNotNull(sidebarAnimation);
        return lineDrawable -> ((SidebarComponent)sidebarAnimation.currentFrame()).draw(lineDrawable);
    }

    @NotNull
    public static SidebarComponent$Builder builder() {
        return new SidebarComponent$Builder(null);
    }

    public void draw(@NotNull LineDrawable var1);
}

