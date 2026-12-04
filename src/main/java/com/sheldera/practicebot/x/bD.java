/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sheldera.practicebot.x.bA$com.sheldera.practicebot.x.bC
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.E;
import com.sheldera.practicebot.x.bA;
import com.sheldera.practicebot.x.bB;
import com.sheldera.practicebot.x.bC;

class bD {
    private final bA.bC[] hN = E.a(bC.class, 64);
    private int size = 0;
    final /* synthetic */ bA hO;

    private bD(bA bA2) {
        this.hO = bA2;
    }

    bA.bC cS() {
        Object object;
        if ((object = this.hN[this.size++]) == null) {
            this.hN[this.size - 1] = object = new bC(this.hO, null);
        }
        return object;
    }

    bA.bC cT() {
        return this.hN[--this.size];
    }

    /* synthetic */ bD(bA bA2, bB bB2) {
        this(bA2);
    }
}

