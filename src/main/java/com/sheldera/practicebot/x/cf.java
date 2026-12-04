/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.E;
import com.sheldera.practicebot.x.bT;
import com.sheldera.practicebot.x.ca;
import com.sheldera.practicebot.x.ce;

class cf {
    private final ca<T>[] ju = E.a(ca.class, 64);
    private int size = 0;
    final /* synthetic */ ce jv;

    public cf(ce ce2) {
        this.jv = ce2;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public ca<T> e(bT bT2) {
        ca ca2;
        if ((ca2 = this.ju[this.size++]) == null) {
            ca2 = new ca(ce.a(this.jv), ce.b(this.jv));
            this.ju[this.size - 1] = ca2;
        }
        ca2.a(ce.c(this.jv), ce.d(this.jv), bT2, ce.e(this.jv));
        return ca2;
    }

    public ca<T> dr() {
        return this.ju[this.size - 1];
    }

    public ca<T> ds() {
        return this.ju[--this.size];
    }

    static /* synthetic */ int a(cf cf2, int n2) {
        cf2.size = n2;
        return cf2.size;
    }

    static /* synthetic */ int a(cf cf2) {
        return cf2.size;
    }
}

