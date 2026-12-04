/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.sidebar;

import nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.SidebarTask;

public final class SidebarTask$UpdateLine
extends SidebarTask {
    private final int line;
    private final boolean updateValue;
    private final boolean updateScore;

    public SidebarTask$UpdateLine(int n2, boolean bl2, boolean bl3) {
        super(null);
        this.line = n2;
        this.updateValue = bl2;
        this.updateScore = bl3;
    }

    public int line() {
        return this.line;
    }

    public boolean updateValue() {
        return this.updateValue;
    }

    public boolean updateScore() {
        return this.updateScore;
    }
}

