/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Preconditions
 *  com.google.common.collect.ImmutableList
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.api.sidebar.component;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ScoreFormat;
import nexus.libs.megavex.scoreboardlibrary.api.sidebar.component.SidebarComponent;
import nexus.libs.megavex.scoreboardlibrary.api.sidebar.component.SidebarComponent$1;
import nexus.libs.megavex.scoreboardlibrary.api.sidebar.component.animation.SidebarAnimation;
import org.jetbrains.annotations.NotNull;

public final class SidebarComponent$Builder {
    private final List<SidebarComponent> children = new ArrayList<SidebarComponent>(4);

    private SidebarComponent$Builder() {
    }

    @NotNull
    public SidebarComponent$Builder addComponent(@NotNull SidebarComponent sidebarComponent) {
        Preconditions.checkNotNull((Object)sidebarComponent);
        this.children.add(sidebarComponent);
        return this;
    }

    @NotNull
    public SidebarComponent$Builder addStaticLine(@NotNull ComponentLike componentLike) {
        return this.addComponent(SidebarComponent.staticLine(componentLike));
    }

    @NotNull
    public SidebarComponent$Builder addStaticLine(@NotNull ComponentLike componentLike, @NotNull ScoreFormat scoreFormat) {
        return this.addComponent(SidebarComponent.staticLine(componentLike, scoreFormat));
    }

    @NotNull
    public SidebarComponent$Builder addBlankLine() {
        return this.addComponent(SidebarComponent.blankLine());
    }

    @NotNull
    public <T extends ComponentLike> SidebarComponent$Builder addDynamicLine(@NotNull Supplier<T> supplier) {
        return this.addComponent(SidebarComponent.dynamicLine(supplier));
    }

    @NotNull
    public <T extends ComponentLike> SidebarComponent$Builder addAnimatedLine(@NotNull SidebarAnimation<T> sidebarAnimation) {
        return this.addComponent(SidebarComponent.animatedLine(sidebarAnimation));
    }

    @NotNull
    public <T extends SidebarComponent> SidebarComponent$Builder addAnimatedComponent(@NotNull SidebarAnimation<T> sidebarAnimation) {
        return this.addComponent(SidebarComponent.animatedComponent(sidebarAnimation));
    }

    @NotNull
    public SidebarComponent build() {
        ImmutableList immutableList = ImmutableList.copyOf(this.children);
        return lineDrawable -> {
            for (SidebarComponent sidebarComponent : immutableList) {
                sidebarComponent.draw(lineDrawable);
            }
        };
    }

    /* synthetic */ SidebarComponent$Builder(SidebarComponent$1 sidebarComponent$1) {
        this();
    }
}

