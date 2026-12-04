/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.block.Block
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import org.bukkit.block.Block;

final class oG
extends Record {
    final Block cyw;
    final Block cyx;
    final double cyy;
    final double cyz;
    final boolean cyA;
    final boolean cyB;
    final boolean cyC;

    oG(Block block, Block block2, double d2, double d3, boolean bl2, boolean bl3, boolean bl4) {
        this.cyw = block;
        this.cyx = block2;
        this.cyy = d2;
        this.cyz = d3;
        this.cyA = bl2;
        this.cyB = bl3;
        this.cyC = bl4;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{oG.class, "rail;support;score;botDistance;ledge;projectileLane;safeEscape", "cyw", "cyx", "cyy", "cyz", "cyA", "cyB", "cyC"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{oG.class, "rail;support;score;botDistance;ledge;projectileLane;safeEscape", "cyw", "cyx", "cyy", "cyz", "cyA", "cyB", "cyC"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{oG.class, "rail;support;score;botDistance;ledge;projectileLane;safeEscape", "cyw", "cyx", "cyy", "cyz", "cyA", "cyB", "cyC"}, this, object);
    }

    public Block Di() {
        return this.cyw;
    }

    public Block Dj() {
        return this.cyx;
    }

    public double Dk() {
        return this.cyy;
    }

    public double Dl() {
        return this.cyz;
    }

    public boolean Dm() {
        return this.cyA;
    }

    public boolean Dn() {
        return this.cyB;
    }

    public boolean Do() {
        return this.cyC;
    }
}

