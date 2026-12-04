/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.bukkit.util.BoundingBox
 */
package com.sheldera.practicebot.x;

import org.bukkit.entity.Player;
import org.bukkit.util.BoundingBox;

final class ql {
    private Player OM;
    private Object cHM;
    private int tick;
    private boolean cHN;
    private boolean cHO;
    private double aIr;
    private double aIs;
    private double aIt;
    private double aIo;
    private double aIp;
    private double aIq;
    boolean cHP;
    boolean cHQ;
    boolean cHR;
    boolean cHS;

    private ql() {
    }

    boolean a(Player player, Object object, int n2, BoundingBox boundingBox, boolean bl2, boolean bl3) {
        return this.OM == player && this.cHM == object && this.tick == n2 && this.cHN == bl2 && this.cHO == bl3 && Double.doubleToLongBits(this.aIr) == Double.doubleToLongBits(boundingBox.getMinX()) && Double.doubleToLongBits(this.aIs) == Double.doubleToLongBits(boundingBox.getMinY()) && Double.doubleToLongBits(this.aIt) == Double.doubleToLongBits(boundingBox.getMinZ()) && Double.doubleToLongBits(this.aIo) == Double.doubleToLongBits(boundingBox.getMaxX()) && Double.doubleToLongBits(this.aIp) == Double.doubleToLongBits(boundingBox.getMaxY()) && Double.doubleToLongBits(this.aIq) == Double.doubleToLongBits(boundingBox.getMaxZ());
    }

    void b(Player player, Object object, int n2, BoundingBox boundingBox, boolean bl2, boolean bl3) {
        this.OM = player;
        this.cHM = object;
        this.tick = n2;
        this.cHN = bl2;
        this.cHO = bl3;
        this.aIr = boundingBox.getMinX();
        this.aIs = boundingBox.getMinY();
        this.aIt = boundingBox.getMinZ();
        this.aIo = boundingBox.getMaxX();
        this.aIp = boundingBox.getMaxY();
        this.aIq = boundingBox.getMaxZ();
        this.cHP = false;
        this.cHR = false;
    }
}

