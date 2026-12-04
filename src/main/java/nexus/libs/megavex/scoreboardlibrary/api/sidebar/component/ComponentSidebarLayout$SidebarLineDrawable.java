/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Preconditions
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.megavex.scoreboardlibrary.api.sidebar.component;

import com.google.common.base.Preconditions;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ScoreFormat;
import nexus.libs.megavex.scoreboardlibrary.api.sidebar.Sidebar;
import nexus.libs.megavex.scoreboardlibrary.api.sidebar.component.LineDrawable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class ComponentSidebarLayout$SidebarLineDrawable
implements LineDrawable {
    private final Sidebar sidebar;
    private int index = 0;

    public ComponentSidebarLayout$SidebarLineDrawable(@NotNull Sidebar sidebar) {
        this.sidebar = sidebar;
    }

    @Override
    public void drawLine(@NotNull ComponentLike componentLike, @Nullable ScoreFormat scoreFormat) {
        Preconditions.checkNotNull((Object)componentLike);
        if (this.index < this.sidebar.maxLines()) {
            this.sidebar.line(this.index++, componentLike, scoreFormat);
        }
    }

    static /* synthetic */ int access$200(ComponentSidebarLayout$SidebarLineDrawable componentSidebarLayout$SidebarLineDrawable) {
        return componentSidebarLayout$SidebarLineDrawable.index;
    }
}

