/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.kl;
import com.sheldera.practicebot.x.kv;
import java.util.AbstractList;

class km
extends AbstractList<kv> {
    final /* synthetic */ kl bvF;

    km(kl kl2) {
        this.bvF = kl2;
    }

    public void a(int n2, kv kv2) {
        this.bvF.waypoints.add(n2, kv2);
        this.rX();
    }

    public boolean g(kv kv2) {
        boolean bl2 = this.bvF.waypoints.add(kv2);
        this.rX();
        return bl2;
    }

    @Override
    public void clear() {
        this.bvF.waypoints.clear();
        this.rX();
    }

    public kv aK(int n2) {
        return this.bvF.waypoints.get(n2);
    }

    private void rX() {
        if (this.bvF.bvC != null) {
            this.bvF.bvC.rT();
        }
    }

    public kv aL(int n2) {
        kv kv2 = this.bvF.waypoints.remove(n2);
        this.rX();
        return kv2;
    }

    @Override
    public boolean remove(Object object) {
        boolean bl2 = this.bvF.waypoints.remove(object);
        this.rX();
        return bl2;
    }

    public kv b(int n2, kv kv2) {
        kv kv3 = this.bvF.waypoints.set(n2, kv2);
        this.rX();
        return kv3;
    }

    @Override
    public int size() {
        return this.bvF.waypoints.size();
    }

    @Override
    public /* synthetic */ Object remove(int n2) {
        return this.aL(n2);
    }

    @Override
    public /* synthetic */ void add(int n2, Object object) {
        this.a(n2, (kv)object);
    }

    @Override
    public /* synthetic */ Object set(int n2, Object object) {
        return this.b(n2, (kv)object);
    }

    @Override
    public /* synthetic */ Object get(int n2) {
        return this.aK(n2);
    }

    @Override
    public /* synthetic */ boolean add(Object object) {
        return this.g((kv)object);
    }
}

