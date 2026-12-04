/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.ko;
import com.sheldera.practicebot.x.kv;
import java.util.ListIterator;

class kp
implements ListIterator<kv> {
    int apO;
    final /* synthetic */ ko bwl;

    kp(ko ko2) {
        this.bwl = ko2;
        this.apO = this.bwl.bwg ? 0 : this.bwl.bwk.waypoints.size() - 1;
    }

    public void h(kv kv2) {
        this.bwl.bwk.waypoints.add(kv2);
    }

    @Override
    public boolean hasNext() {
        return this.bwl.bwg ? this.apO < this.bwl.bwk.waypoints.size() : this.apO > 0;
    }

    @Override
    public boolean hasPrevious() {
        return this.bwl.bwg ? this.apO > 0 : this.apO < this.bwl.bwk.waypoints.size();
    }

    public kv sg() {
        return this.bwl.bwg ? this.bwl.bwk.waypoints.get(this.apO++) : this.bwl.bwk.waypoints.get(this.apO--);
    }

    @Override
    public int nextIndex() {
        return this.bwl.bwg ? this.apO + 1 : this.apO - 1;
    }

    public kv sh() {
        return this.bwl.bwg ? this.bwl.bwk.waypoints.get(--this.apO) : this.bwl.bwk.waypoints.get(++this.apO);
    }

    @Override
    public int previousIndex() {
        return this.bwl.bwg ? this.apO - 1 : this.apO + 1;
    }

    @Override
    public void remove() {
        this.bwl.bwk.waypoints.remove(Math.max(0, this.bwl.bwg ? this.apO - 1 : this.apO + 1));
    }

    public void i(kv kv2) {
        this.bwl.bwk.waypoints.set(this.apO, kv2);
    }

    @Override
    public /* synthetic */ void add(Object object) {
        this.h((kv)object);
    }

    @Override
    public /* synthetic */ void set(Object object) {
        this.i((kv)object);
    }

    @Override
    public /* synthetic */ Object previous() {
        return this.sh();
    }

    @Override
    public /* synthetic */ Object next() {
        return this.sg();
    }
}

