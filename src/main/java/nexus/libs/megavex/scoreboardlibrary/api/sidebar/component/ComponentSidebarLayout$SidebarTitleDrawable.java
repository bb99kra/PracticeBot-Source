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
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ScoreFormat;
import nexus.libs.megavex.scoreboardlibrary.api.sidebar.component.ComponentSidebarLayout$1;
import nexus.libs.megavex.scoreboardlibrary.api.sidebar.component.LineDrawable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class ComponentSidebarLayout$SidebarTitleDrawable
implements LineDrawable {
    private Component title;

    private ComponentSidebarLayout$SidebarTitleDrawable() {
    }

    @Override
    public void drawLine(@NotNull ComponentLike componentLike, @Nullable ScoreFormat scoreFormat) {
        Preconditions.checkNotNull((Object)componentLike);
        if (this.title == null) {
            this.title = componentLike.asComponent();
        }
    }

    /* synthetic */ ComponentSidebarLayout$SidebarTitleDrawable(ComponentSidebarLayout$1 componentSidebarLayout$1) {
        this();
    }

    static /* synthetic */ Component access$100(ComponentSidebarLayout$SidebarTitleDrawable componentSidebarLayout$SidebarTitleDrawable) {
        return componentSidebarLayout$SidebarTitleDrawable.title;
    }
}

