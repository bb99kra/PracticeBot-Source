/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang.builder.EqualsBuilder
 *  org.apache.commons.lang.builder.HashCodeBuilder
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nL;
import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;
import org.bukkit.Bukkit;
import org.bukkit.Location;

public class kR {
    private Location location;
    private final String byZ;
    private final String bza;
    private static final /* synthetic */ String bzb;
    private static final /* synthetic */ String bzc;
    private static final /* synthetic */ String bzd;
    private static final /* synthetic */ String bze;
    private static final /* synthetic */ String bzf;

    public kR(String string, Location location) {
        this.location = location;
        this.byZ = string;
        this.bza = location.getWorld().getName() + ';' + location.getX() + ';' + location.getY() + ';' + location.getZ();
    }

    public kR(String string, String string2) {
        this.location = null;
        this.bza = string2;
        this.byZ = string;
    }

    public boolean equals(Object object) {
        if (object == null) {
            return false;
        }
        if (object == this) {
            return true;
        }
        if (object.getClass() != this.getClass()) {
            return false;
        }
        kR kR2 = (kR)object;
        return new EqualsBuilder().append((Object)this.byZ, (Object)kR2.byZ).isEquals();
    }

    public Location getLocation() {
        return this.location;
    }

    public String jx() {
        return this.byZ;
    }

    public String[] sz() {
        return this.bza.split(bzb);
    }

    public int hashCode() {
        return new HashCodeBuilder(13, 21).append((Object)this.byZ).toHashCode();
    }

    public boolean sA() {
        return this.location != null;
    }

    public boolean oJ() {
        try {
            String[] stringArray = this.sz();
            this.location = new Location(Bukkit.getWorld((String)stringArray[0]), Double.parseDouble(stringArray[1]), Double.parseDouble(stringArray[2]), Double.parseDouble(stringArray[3]));
        }
        catch (Exception exception) {
            // empty catch block
        }
        return this.location != null;
    }

    public String sB() {
        return this.byZ + ';' + this.bza;
    }

    public String toString() {
        String[] stringArray = this.sz();
        return bzc + this.byZ + bzd + stringArray[0] + bze + stringArray[1] + ',' + stringArray[2] + ',' + stringArray[3] + bzf;
    }

    static {
        bzb = nL.h("2A==", -1923816952);
        bzc = nL.h("F1itu4cTkuASk9wihA==", 364650272);
        bzd = nL.h("uIZLpn8Jkrij", 858872441);
        bze = nL.h("UhK9PK+VJ1e5t6JI", -1298279856);
        bzf = nL.h("B1Dh", 292614360);
    }
}

