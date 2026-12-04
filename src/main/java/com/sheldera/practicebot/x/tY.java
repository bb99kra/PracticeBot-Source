/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.tT;
import java.util.ArrayDeque;
import java.util.UUID;
import org.bukkit.Location;
import org.bukkit.util.Vector;

public final class tY {
    final ArrayDeque<tT> don = new ArrayDeque();
    UUID doo;
    Location dop;
    long doq;
    long dor;
    Location dos;
    long dot;
    int dou;
    int dov;
    long cAs;
    Vector dow;

    public boolean bx(long l2) {
        return l2 < this.cAs || !this.don.isEmpty();
    }

    public void reset() {
        this.don.clear();
        this.doo = null;
        this.dop = null;
        this.doq = 0L;
        this.dor = 0L;
        this.dos = null;
        this.dot = 0L;
        this.dou = 0;
        this.cAs = 0L;
        this.dow = null;
    }
}

