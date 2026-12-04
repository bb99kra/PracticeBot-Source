/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.api.sidebar.component.animation;

import java.util.List;
import nexus.libs.megavex.scoreboardlibrary.api.sidebar.component.animation.SidebarAnimation;
import org.jetbrains.annotations.NotNull;

public interface FramedSidebarAnimation<T>
extends SidebarAnimation<T> {
    @NotNull
    public List<T> frames();

    public int currentFrameIndex();

    public void switchFrame(int var1);
}

