/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.eJ;

final class eI {
    private final long Nu;
    private final long Nv;
    private final String Nw;
    private final long Nx;
    private final long Ny;
    private final long Nz;
    private final long NA;

    eI(eJ eJ2) {
        this.Nw = eJ2.NB;
        this.NA = eJ2.NA;
        this.Nv = eJ2.Nv;
        this.Nx = eJ2.Nx;
        this.Nu = eJ2.Nu;
        this.Ny = eJ2.Ny;
        this.Nz = eJ2.Nz;
    }

    long ga() {
        return this.Nu;
    }

    double gb() {
        return this.Ny <= 0L ? 0.0 : (double)this.Nz * 100.0 / (double)this.Ny;
    }

    long gc() {
        return this.Nv;
    }

    String gd() {
        return this.Nw;
    }

    long ge() {
        return this.Nx;
    }

    long gf() {
        return this.Ny;
    }

    long gg() {
        return this.Nz;
    }

    long gh() {
        return this.NA;
    }
}

