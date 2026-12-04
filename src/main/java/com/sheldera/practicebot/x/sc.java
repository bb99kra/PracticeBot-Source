/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.block.Block
 *  org.bukkit.entity.EnderCrystal
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.sd;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.EnderCrystal;

public final class sc
extends Record {
    private final sd cUI;
    private final String cUJ;
    private final Block cUK;
    private final Block cUL;
    private final Block cUM;
    private final Block cUN;
    private final Location cUO;
    private final double cUP;
    private final double cUQ;
    private final double cUR;
    private final double cUS;
    private final double cUT;
    private final boolean cUU;
    private final boolean cUV;
    private final boolean cUW;
    private final boolean cUX;
    private final boolean cUY;
    private final boolean cUZ;
    private final EnderCrystal cVa;

    public sc(sd sd2, String string, Block block, Block block2, Block block3, Block block4, Location location, double d2, double d3, double d4, double d5, double d6, boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7, EnderCrystal enderCrystal) {
        this.cUI = sd2;
        this.cUJ = string;
        this.cUK = block;
        this.cUL = block2;
        this.cUM = block3;
        this.cUN = block4;
        this.cUO = location;
        this.cUP = d2;
        this.cUQ = d3;
        this.cUR = d4;
        this.cUS = d5;
        this.cUT = d6;
        this.cUU = bl2;
        this.cUV = bl3;
        this.cUW = bl4;
        this.cUX = bl5;
        this.cUY = bl6;
        this.cUZ = bl7;
        this.cVa = enderCrystal;
    }

    public static sc dZ(String string) {
        return new sc(sd.NONE, string, null, null, null, null, null, 0.0, 0.0, 0.0, 0.0, 0.0, false, false, false, false, false, false, null);
    }

    public boolean Kt() {
        return this.cUI == sd.PLACE_SAFE || this.cUI == sd.BREAK_SAFE || this.cUI == sd.CREATE_OBSIDIAN_PRESSURE || this.cUI == sd.SELF_DAMAGE_UNSAFE_RECOVERY;
    }

    public boolean Ku() {
        return this.Kv();
    }

    public boolean Kv() {
        return this.Kt();
    }

    public boolean Kw() {
        return this.cUI == sd.SELF_DAMAGE_UNSAFE_RECOVERY;
    }

    public boolean Kx() {
        return sc.aj(this.cUM);
    }

    public boolean Ky() {
        return this.cUN != null;
    }

    public Location Kz() {
        if (this.cUO != null) {
            return this.cUO.clone();
        }
        if (this.cUM != null) {
            return this.cUM.getLocation().add(0.5, 1.0, 0.5);
        }
        if (this.cUN != null) {
            return this.cUN.getLocation().add(0.5, 1.0, 0.5);
        }
        return this.cUL == null ? null : this.cUL.getLocation().add(0.5, 0.5, 0.5);
    }

    public boolean KA() {
        return this.cUM == null || sc.aj(this.cUM);
    }

    public static boolean aj(Block block) {
        return block != null && sc.t(block.getType());
    }

    public static boolean t(Material material) {
        return material == Material.OBSIDIAN || material == Material.BEDROCK;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{sc.class, "state;reason;targetSupportBlock;pressurePlaneBlock;crystalBaseBlock;plannedObsidianBlock;crystalLocation;selfDamage;enemyDamage;botHealth;absorption;maxAllowedSelfDamage;los;fov;verticalValid;reachValid;placeSpaceValid;resourcesValid;breakCrystalEntity", "cUI", "cUJ", "cUK", "cUL", "cUM", "cUN", "cUO", "cUP", "cUQ", "cUR", "cUS", "cUT", "cUU", "cUV", "cUW", "cUX", "cUY", "cUZ", "cVa"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{sc.class, "state;reason;targetSupportBlock;pressurePlaneBlock;crystalBaseBlock;plannedObsidianBlock;crystalLocation;selfDamage;enemyDamage;botHealth;absorption;maxAllowedSelfDamage;los;fov;verticalValid;reachValid;placeSpaceValid;resourcesValid;breakCrystalEntity", "cUI", "cUJ", "cUK", "cUL", "cUM", "cUN", "cUO", "cUP", "cUQ", "cUR", "cUS", "cUT", "cUU", "cUV", "cUW", "cUX", "cUY", "cUZ", "cVa"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{sc.class, "state;reason;targetSupportBlock;pressurePlaneBlock;crystalBaseBlock;plannedObsidianBlock;crystalLocation;selfDamage;enemyDamage;botHealth;absorption;maxAllowedSelfDamage;los;fov;verticalValid;reachValid;placeSpaceValid;resourcesValid;breakCrystalEntity", "cUI", "cUJ", "cUK", "cUL", "cUM", "cUN", "cUO", "cUP", "cUQ", "cUR", "cUS", "cUT", "cUU", "cUV", "cUW", "cUX", "cUY", "cUZ", "cVa"}, this, object);
    }

    public sd KB() {
        return this.cUI;
    }

    public String hk() {
        return this.cUJ;
    }

    public Block KC() {
        return this.cUK;
    }

    public Block KD() {
        return this.cUL;
    }

    public Block KE() {
        return this.cUM;
    }

    public Block KF() {
        return this.cUN;
    }

    public Location Jq() {
        return this.cUO;
    }

    public double Js() {
        return this.cUP;
    }

    public double Jr() {
        return this.cUQ;
    }

    public double xn() {
        return this.cUR;
    }

    public double Eo() {
        return this.cUS;
    }

    public double Ji() {
        return this.cUT;
    }

    public boolean KG() {
        return this.cUU;
    }

    public boolean KH() {
        return this.cUV;
    }

    public boolean KI() {
        return this.cUW;
    }

    public boolean KJ() {
        return this.cUX;
    }

    public boolean KK() {
        return this.cUY;
    }

    public boolean KL() {
        return this.cUZ;
    }

    public EnderCrystal KM() {
        return this.cVa;
    }
}

