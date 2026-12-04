/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api;

import java.util.UUID;

public final class NexusInteractionStats {
    private final long aok;
    private final long aol;
    private final UUID aom;
    private final long aon;
    private final long aoo;
    private final long aop;
    private final long aoq;

    public NexusInteractionStats(UUID uUID, long l2, long l3, long l4, long l5, long l6, long l7) {
        this.aom = uUID;
        this.aoq = l2;
        this.aol = l3;
        this.aon = l4;
        this.aok = l5;
        this.aoo = l6;
        this.aop = l7;
    }

    public long is() {
        return this.aok;
    }

    public double it() {
        return this.aoo <= 0L ? 0.0 : (double)this.aop * 100.0 / (double)this.aoo;
    }

    public long iu() {
        return this.aol;
    }

    public UUID iv() {
        return this.aom;
    }

    public long iw() {
        return this.aon;
    }

    public long ix() {
        return this.aoo;
    }

    public long iy() {
        return this.aop;
    }

    public long iz() {
        return this.aoq;
    }
}

