/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.api.sidebar.component.animation;

import org.jetbrains.annotations.NotNull;

public interface SidebarAnimation<T> {
    @NotNull
    public T currentFrame();

    public void nextFrame();
}

