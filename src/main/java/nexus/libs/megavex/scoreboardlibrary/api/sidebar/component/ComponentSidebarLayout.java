/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Preconditions
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.api.sidebar.component;

import com.google.common.base.Preconditions;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.megavex.scoreboardlibrary.api.sidebar.Sidebar;
import nexus.libs.megavex.scoreboardlibrary.api.sidebar.component.ComponentSidebarLayout$SidebarLineDrawable;
import nexus.libs.megavex.scoreboardlibrary.api.sidebar.component.ComponentSidebarLayout$SidebarTitleDrawable;
import nexus.libs.megavex.scoreboardlibrary.api.sidebar.component.SidebarComponent;
import org.jetbrains.annotations.NotNull;

public final class ComponentSidebarLayout {
    private final SidebarComponent titleComponent;
    private final SidebarComponent linesComponent;

    public ComponentSidebarLayout(@NotNull SidebarComponent sidebarComponent, @NotNull SidebarComponent sidebarComponent2) {
        Preconditions.checkNotNull((Object)sidebarComponent);
        Preconditions.checkNotNull((Object)sidebarComponent2);
        this.titleComponent = sidebarComponent;
        this.linesComponent = sidebarComponent2;
    }

    @NotNull
    public SidebarComponent titleComponent() {
        return this.titleComponent;
    }

    @NotNull
    public SidebarComponent linesComponent() {
        return this.linesComponent;
    }

    public void apply(@NotNull Sidebar sidebar) {
        Preconditions.checkNotNull((Object)sidebar);
        ComponentSidebarLayout$SidebarTitleDrawable componentSidebarLayout$SidebarTitleDrawable = new ComponentSidebarLayout$SidebarTitleDrawable(null);
        this.titleComponent.draw(componentSidebarLayout$SidebarTitleDrawable);
        sidebar.title(ComponentSidebarLayout$SidebarTitleDrawable.access$100(componentSidebarLayout$SidebarTitleDrawable) == null ? Component.empty() : ComponentSidebarLayout$SidebarTitleDrawable.access$100(componentSidebarLayout$SidebarTitleDrawable));
        ComponentSidebarLayout$SidebarLineDrawable componentSidebarLayout$SidebarLineDrawable = new ComponentSidebarLayout$SidebarLineDrawable(sidebar);
        this.linesComponent.draw(componentSidebarLayout$SidebarLineDrawable);
        for (int i2 = ComponentSidebarLayout$SidebarLineDrawable.access$200(componentSidebarLayout$SidebarLineDrawable); i2 < 15; ++i2) {
            sidebar.line(i2, null);
        }
    }
}

