/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.E;
import com.sheldera.practicebot.x.ec;
import com.sheldera.practicebot.x.ee;
import com.sheldera.practicebot.x.ek;

class el {
    private final ee<T>[] py = E.a(ee.class, 64);
    private int size = 0;
    final /* synthetic */ ek pz;

    public el(ek ek2) {
        this.pz = ek2;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public boolean d(ec<T> ec2) {
        ec2.ae(ek.a(this.pz));
        ee ee2 = this.py[this.size++];
        if (ee2 == null) {
            ee2 = new ee(ek.b(this.pz), ek.a(this.pz));
            this.py[this.size - 1] = ee2;
        }
        ee2.b(ec2, ek.c(this.pz));
        return true;
    }

    public ee<T> fB() {
        return this.py[this.size - 1];
    }

    public ee<T> fC() {
        return this.py[--this.size];
    }

    static /* synthetic */ int a(el el2, int n2) {
        el2.size = n2;
        return el2.size;
    }
}

