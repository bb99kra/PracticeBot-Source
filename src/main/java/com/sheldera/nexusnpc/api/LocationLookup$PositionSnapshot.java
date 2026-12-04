/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api;

import java.util.UUID;

final class LocationLookup$PositionSnapshot<T> {
    final double[] aoa;
    final T aob;
    final UUID aoc;

    LocationLookup$PositionSnapshot(UUID uUID, double d2, double d3, double d4, T t2) {
        this.aoc = uUID;
        this.aoa = new double[]{d2, d3, d4};
        this.aob = t2;
    }
}

