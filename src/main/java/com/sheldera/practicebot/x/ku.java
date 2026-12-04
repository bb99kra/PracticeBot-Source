/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ForwardingList
 *  org.bukkit.Location
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.ForwardingList;
import com.sheldera.practicebot.x.ks;
import java.util.Collection;
import java.util.List;
import org.bukkit.Location;

class ku
extends ForwardingList<Location> {
    final /* synthetic */ ks bwQ;

    ku(ks ks2) {
        this.bwQ = ks2;
    }

    public void a(int n2, Location location) {
        super.add(n2, (Object)location);
        this.bwQ.sq();
    }

    public boolean v(Location location) {
        boolean bl2 = super.add((Object)location);
        this.bwQ.sq();
        return bl2;
    }

    protected List<Location> st() {
        return this.bwQ.regionCentres;
    }

    public Location aN(int n2) {
        Location location = (Location)super.remove(n2);
        this.bwQ.sq();
        return location;
    }

    public Location b(int n2, Location location) {
        Location location2 = (Location)super.set(n2, (Object)location);
        this.bwQ.sq();
        return location2;
    }

    public /* synthetic */ Object set(int n2, Object object) {
        return this.b(n2, (Location)object);
    }

    public /* synthetic */ Object remove(int n2) {
        return this.aN(n2);
    }

    public /* synthetic */ void add(int n2, Object object) {
        this.a(n2, (Location)object);
    }

    public /* synthetic */ boolean add(Object object) {
        return this.v((Location)object);
    }

    protected /* synthetic */ Collection delegate() {
        return this.st();
    }

    protected /* synthetic */ Object delegate() {
        return this.st();
    }
}

