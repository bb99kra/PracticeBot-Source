/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.E;
import com.sheldera.practicebot.x.aY;
import com.sheldera.practicebot.x.aZ;
import com.sheldera.practicebot.x.bF;

class bG {
    private final aZ<T>[] hW = E.a(aZ.class, 64);
    private int size = 0;
    final /* synthetic */ bF hX;

    bG(bF bF2) {
        this.hX = bF2;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public aZ<T> b(aY aY2) {
        aZ aZ2;
        if ((aZ2 = this.hW[this.size++]) == null) {
            aZ2 = new aZ(bF.a(this.hX), bF.b(this.hX));
            this.hW[this.size - 1] = aZ2;
        }
        aZ2.b(aY2, bF.c(this.hX));
        return aZ2;
    }

    public aZ<T> cX() {
        return this.hW[this.size - 1];
    }

    public aZ<T> cY() {
        return this.hW[--this.size];
    }

    static /* synthetic */ int a(bG bG2, int n2) {
        bG2.size = n2;
        return bG2.size;
    }
}

