/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.block.Block
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import org.bukkit.Location;
import org.bukkit.block.Block;

final class oN
extends Record {
    final Block czh;
    final Block czi;
    final Block czj;
    final Block czk;
    final Block czl;
    final Block czm;
    final Location czn;
    final boolean czo;
    final boolean czp;
    final boolean czq;
    final boolean czr;

    oN(Block block, Block block2, Block block3, Block block4, Block block5, Block block6, Location location, boolean bl2, boolean bl3, boolean bl4, boolean bl5) {
        this.czh = block;
        this.czi = block2;
        this.czj = block3;
        this.czk = block4;
        this.czl = block5;
        this.czm = block6;
        this.czn = location;
        this.czo = bl2;
        this.czp = bl3;
        this.czq = bl4;
        this.czr = bl5;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{oN.class, "primary;support;secondary;secondarySupport;fire;cover;pearlLanding;ledge;liquidSafe;projectileLaneClear;safeEscape", "czh", "czi", "czj", "czk", "czl", "czm", "czn", "czo", "czp", "czq", "czr"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{oN.class, "primary;support;secondary;secondarySupport;fire;cover;pearlLanding;ledge;liquidSafe;projectileLaneClear;safeEscape", "czh", "czi", "czj", "czk", "czl", "czm", "czn", "czo", "czp", "czq", "czr"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{oN.class, "primary;support;secondary;secondarySupport;fire;cover;pearlLanding;ledge;liquidSafe;projectileLaneClear;safeEscape", "czh", "czi", "czj", "czk", "czl", "czm", "czn", "czo", "czp", "czq", "czr"}, this, object);
    }

    public Block Dv() {
        return this.czh;
    }

    public Block Dj() {
        return this.czi;
    }

    public Block Dw() {
        return this.czj;
    }

    public Block Dx() {
        return this.czk;
    }

    public Block Dy() {
        return this.czl;
    }

    public Block Dz() {
        return this.czm;
    }

    public Location DA() {
        return this.czn;
    }

    public boolean Dm() {
        return this.czo;
    }

    public boolean DB() {
        return this.czp;
    }

    public boolean DC() {
        return this.czq;
    }

    public boolean Do() {
        return this.czr;
    }
}

