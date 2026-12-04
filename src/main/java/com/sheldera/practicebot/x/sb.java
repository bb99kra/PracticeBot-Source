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

public final class sb
extends Record {
    private final Block cUx;
    private final Block cUy;
    private final Location cUz;
    private final double cUA;
    private final double cUB;
    private final double cUC;
    private final boolean cUD;
    private final boolean cUE;
    private final boolean cUF;
    private final boolean cUG;
    private final boolean cUH;

    public sb(Block block, Block block2, Location location, double d2, double d3, double d4, boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6) {
        this.cUx = block;
        this.cUy = block2;
        this.cUz = location;
        this.cUA = d2;
        this.cUB = d3;
        this.cUC = d4;
        this.cUD = bl2;
        this.cUE = bl3;
        this.cUF = bl4;
        this.cUG = bl5;
        this.cUH = bl6;
    }

    public boolean Kj() {
        return this.cUG && this.cUx != null;
    }

    public Location Kk() {
        return this.cUx.getLocation().add(0.5, 0.5, 0.5);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{sb.class, "shieldBlock;anchorBlock;anchorCenter;enemyDamage;selfDamage;score;defensive;chain;holePressure;shielded;breach", "cUx", "cUy", "cUz", "cUA", "cUB", "cUC", "cUD", "cUE", "cUF", "cUG", "cUH"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{sb.class, "shieldBlock;anchorBlock;anchorCenter;enemyDamage;selfDamage;score;defensive;chain;holePressure;shielded;breach", "cUx", "cUy", "cUz", "cUA", "cUB", "cUC", "cUD", "cUE", "cUF", "cUG", "cUH"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{sb.class, "shieldBlock;anchorBlock;anchorCenter;enemyDamage;selfDamage;score;defensive;chain;holePressure;shielded;breach", "cUx", "cUy", "cUz", "cUA", "cUB", "cUC", "cUD", "cUE", "cUF", "cUG", "cUH"}, this, object);
    }

    public Block Kl() {
        return this.cUx;
    }

    public Block Km() {
        return this.cUy;
    }

    public Location Kn() {
        return this.cUz;
    }

    public double Jr() {
        return this.cUA;
    }

    public double Js() {
        return this.cUB;
    }

    public double Dk() {
        return this.cUC;
    }

    public boolean Ko() {
        return this.cUD;
    }

    public boolean Kp() {
        return this.cUE;
    }

    public boolean Kq() {
        return this.cUF;
    }

    public boolean Kr() {
        return this.cUG;
    }

    public boolean Ks() {
        return this.cUH;
    }
}

