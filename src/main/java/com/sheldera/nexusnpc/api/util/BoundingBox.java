/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.util.BoundingBox
 */
package com.sheldera.nexusnpc.api.util;

import com.sheldera.nexusnpc.api.util.EntityDim;
import com.sheldera.practicebot.x.nL;
import org.bukkit.Location;

public class BoundingBox {
    public final double aIo;
    public final double aIp;
    public final double aIq;
    public final double aIr;
    public final double aIs;
    public final double aIt;
    public static final BoundingBox aIu;
    public static final BoundingBox aIv;
    private static final /* synthetic */ String aIw;
    private static final /* synthetic */ String aIx;
    private static final /* synthetic */ String aIy;

    public BoundingBox(double d2, double d3, double d4, double d5, double d6, double d7) {
        this.aIr = d2;
        this.aIs = d3;
        this.aIt = d4;
        this.aIo = d5;
        this.aIp = d6;
        this.aIq = d7;
    }

    public BoundingBox y(int n2, int n3, int n4) {
        return new BoundingBox(this.aIr + (double)n2, this.aIs + (double)n3, this.aIt + (double)n4, this.aIo + (double)n2, this.aIp + (double)n3, this.aIq + (double)n4);
    }

    public BoundingBox j(Location location) {
        return new BoundingBox(this.aIr + location.getX(), this.aIs + location.getY(), this.aIt + location.getZ(), this.aIo + location.getX(), this.aIp + location.getY(), this.aIq + location.getZ());
    }

    public BoundingBox og() {
        return new BoundingBox(this.aIr, this.aIs, this.aIt, this.aIo, this.aIp, this.aIq);
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        BoundingBox boundingBox = (BoundingBox)object;
        if (Double.doubleToLongBits(this.aIo) != Double.doubleToLongBits(boundingBox.aIo) || Double.doubleToLongBits(this.aIp) != Double.doubleToLongBits(boundingBox.aIp) || Double.doubleToLongBits(this.aIq) != Double.doubleToLongBits(boundingBox.aIq) || Double.doubleToLongBits(this.aIr) != Double.doubleToLongBits(boundingBox.aIr)) {
            return false;
        }
        return Double.doubleToLongBits(this.aIs) == Double.doubleToLongBits(boundingBox.aIs) && Double.doubleToLongBits(this.aIt) == Double.doubleToLongBits(boundingBox.aIt);
    }

    public int hashCode() {
        int n2 = 31;
        int n3 = 1;
        long l2 = Double.doubleToLongBits(this.aIo);
        n3 = 31 + (int)(l2 ^ l2 >>> 32);
        l2 = Double.doubleToLongBits(this.aIp);
        n3 = 31 * n3 + (int)(l2 ^ l2 >>> 32);
        l2 = Double.doubleToLongBits(this.aIq);
        n3 = 31 * n3 + (int)(l2 ^ l2 >>> 32);
        l2 = Double.doubleToLongBits(this.aIr);
        n3 = 31 * n3 + (int)(l2 ^ l2 >>> 32);
        l2 = Double.doubleToLongBits(this.aIs);
        n3 = 31 * n3 + (int)(l2 ^ l2 >>> 32);
        l2 = Double.doubleToLongBits(this.aIt);
        n3 = 31 * n3 + (int)(l2 ^ l2 >>> 32);
        return n3;
    }

    public BoundingBox q(double d2) {
        return new BoundingBox(this.aIr * d2, this.aIs * d2, this.aIt * d2, this.aIo * d2, this.aIp * d2, this.aIq * d2);
    }

    public BoundingBox c(double d2, double d3, double d4) {
        return new BoundingBox(this.aIr * d2, this.aIs * d3, this.aIt * d4, this.aIo * d2, this.aIp * d3, this.aIq * d4);
    }

    public org.bukkit.util.BoundingBox oh() {
        return new org.bukkit.util.BoundingBox(this.aIr, this.aIs, this.aIt, this.aIo, this.aIp, this.aIq);
    }

    public EntityDim oi() {
        return new EntityDim(Math.abs(this.aIo - this.aIr) * 2.0, Math.abs(this.aIp - this.aIs));
    }

    public String toString() {
        return aIw + this.aIr + aIx + this.aIs + aIx + this.aIt + aIx + this.aIo + aIx + this.aIp + aIx + this.aIq + aIy;
    }

    public static BoundingBox a(org.bukkit.util.BoundingBox boundingBox) {
        return new BoundingBox(boundingBox.getMinX(), boundingBox.getMinY(), boundingBox.getMinZ(), boundingBox.getMaxX(), boundingBox.getMaxY(), boundingBox.getMaxZ());
    }

    public /* synthetic */ Object clone() {
        return this.og();
    }

    static {
        aIw = nL.h("OwPL2sIPl/y2Vt6Aow==", -1581027424);
        aIx = nL.h("u6o=", 725694863);
        aIy = nL.h("Mw==", -323827842);
        aIu = new BoundingBox(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
        aIv = new BoundingBox(0.0, 0.0, 0.0, 1.0, 1.0, 1.0);
    }
}

