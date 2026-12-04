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
import java.util.Locale;
import org.bukkit.Location;
import org.bukkit.block.Block;

public final class rF
extends Record {
    private final Block cQT;
    private final Location cQU;
    private final double cQV;
    private final double cQW;
    private final double cQX;
    private final double cQY;
    private final double cQZ;
    private final double cRa;
    private final double cRb;
    private final boolean cRc;
    private final String cRd;
    private final boolean cRe;
    private final String cRf;

    public rF(Block block, Location location, double d2, double d3, double d4, double d5, double d6, double d7, double d8, boolean bl2, String string, boolean bl3, String string2) {
        this.cQT = block;
        this.cQU = location;
        this.cQV = d2;
        this.cQW = d3;
        this.cQX = d4;
        this.cQY = d5;
        this.cQZ = d6;
        this.cRa = d7;
        this.cRb = d8;
        this.cRc = bl2;
        this.cRd = string;
        this.cRe = bl3;
        this.cRf = string2;
    }

    public boolean Jh() {
        return this.cRc && this.cRe;
    }

    public double Ji() {
        double d2 = rF.aq(this.cRa);
        double d3 = rF.aq(this.cRb);
        return Math.min(d2, d3);
    }

    public String Jm() {
        if (!this.cRc) {
            return "isSelfDamageSafe";
        }
        if (!this.cRe) {
            return "isCrystalSafeForBot";
        }
        return "SAFE";
    }

    public String Jn() {
        if (!this.cRc) {
            return rF.i(this.cRd);
        }
        if (!this.cRe) {
            return rF.i(this.cRf);
        }
        return "SAFE";
    }

    public String Jo() {
        return "method=" + this.Jm() + " reason=" + this.Jn() + " health=" + rF.ap(this.cQX) + " absorption=" + rF.ap(this.cQY) + " effectiveHealth=" + rF.ap(this.cQZ) + " maxSelf=" + rF.ap(this.Ji()) + " self=" + rF.ap(this.cQW) + " enemy=" + rF.ap(this.cQV) + " crystal=" + rF.al(this.cQU);
    }

    private static double aq(double d2) {
        return Double.isFinite(d2) ? d2 : Double.MAX_VALUE;
    }

    private static String i(String string) {
        return string == null || string.isBlank() ? "UNKNOWN" : string;
    }

    private static String ap(double d2) {
        if (!Double.isFinite(d2)) {
            return "nan";
        }
        return String.format(Locale.US, "%.2f", d2);
    }

    private static String al(Location location) {
        if (location == null) {
            return "null";
        }
        return String.format(Locale.US, "%.2f,%.2f,%.2f", location.getX(), location.getY(), location.getZ());
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{rF.class, "baseBlock;crystalLocation;enemyDamage;selfDamage;botHealth;botAbsorption;effectiveHealth;selfDamageMaxAllowed;crystalSafetyMaxAllowed;selfDamageSafe;selfDamageReason;crystalSafeForBot;crystalSafetyReason", "cQT", "cQU", "cQV", "cQW", "cQX", "cQY", "cQZ", "cRa", "cRb", "cRc", "cRd", "cRe", "cRf"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{rF.class, "baseBlock;crystalLocation;enemyDamage;selfDamage;botHealth;botAbsorption;effectiveHealth;selfDamageMaxAllowed;crystalSafetyMaxAllowed;selfDamageSafe;selfDamageReason;crystalSafeForBot;crystalSafetyReason", "cQT", "cQU", "cQV", "cQW", "cQX", "cQY", "cQZ", "cRa", "cRb", "cRc", "cRd", "cRe", "cRf"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{rF.class, "baseBlock;crystalLocation;enemyDamage;selfDamage;botHealth;botAbsorption;effectiveHealth;selfDamageMaxAllowed;crystalSafetyMaxAllowed;selfDamageSafe;selfDamageReason;crystalSafeForBot;crystalSafetyReason", "cQT", "cQU", "cQV", "cQW", "cQX", "cQY", "cQZ", "cRa", "cRb", "cRc", "cRd", "cRe", "cRf"}, this, object);
    }

    public Block Jp() {
        return this.cQT;
    }

    public Location Jq() {
        return this.cQU;
    }

    public double Jr() {
        return this.cQV;
    }

    public double Js() {
        return this.cQW;
    }

    public double xn() {
        return this.cQX;
    }

    public double Jt() {
        return this.cQY;
    }

    public double Ju() {
        return this.cQZ;
    }

    public double Jv() {
        return this.cRa;
    }

    public double Jw() {
        return this.cRb;
    }

    public boolean Jx() {
        return this.cRc;
    }

    public String Jy() {
        return this.cRd;
    }

    public boolean Jz() {
        return this.cRe;
    }

    public String JA() {
        return this.cRf;
    }
}

