/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.practicebot.x.nL;

class AsyncChunkCache$Rect {
    final int aug;
    final int auh;
    final int aui;
    final int auj;
    private static final /* synthetic */ String auk;
    private static final /* synthetic */ String aul;
    private static final /* synthetic */ String aum;
    private static final /* synthetic */ String aun;
    private static final /* synthetic */ String auo;

    AsyncChunkCache$Rect(int n2, int n3, int n4, int n5) {
        this.aug = n2;
        this.auh = n3;
        this.aui = n4;
        this.auj = n5;
    }

    boolean a(AsyncChunkCache$Rect asyncChunkCache$Rect) {
        return this.aui >= asyncChunkCache$Rect.aug && asyncChunkCache$Rect.aui >= this.aug && this.auj >= asyncChunkCache$Rect.auh && asyncChunkCache$Rect.auj >= this.auh;
    }

    public String toString() {
        return auk + this.aug + aul + this.auh + aum + this.aui + aun + this.auj + auo;
    }

    static {
        auk = nL.h("zVZF28I3", -760996598);
        aul = nL.h("rzVQACgjRw==", -82535579);
        aum = nL.h("6DhRSAEuoA==", 2060276294);
        aun = nL.h("XMhLcLphIg==", -1677190684);
        auo = nL.h("LA==", -41426522);
    }
}

