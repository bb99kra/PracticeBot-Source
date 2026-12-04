/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import org.bukkit.util.Vector;

public final class se {
    public final Vector cVb;
    public final double cVc;
    public final boolean cVd;
    public final int cVe;
    public final int cVf;
    public final boolean cVg;

    public se(Vector vector, double d2, boolean bl2, int n2, int n3) {
        this.cVb = vector;
        this.cVc = d2;
        this.cVd = bl2;
        this.cVe = n2;
        this.cVf = n3;
        this.cVg = n3 > 0 && n3 < n2 - 2;
    }
}

