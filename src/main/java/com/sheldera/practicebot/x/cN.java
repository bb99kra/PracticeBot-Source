/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sheldera.practicebot.x.cK$com.sheldera.practicebot.x.cM
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.E;
import com.sheldera.practicebot.x.cK;
import com.sheldera.practicebot.x.cL;
import com.sheldera.practicebot.x.cM;

class cN {
    private final cK.cM[] lj = E.a(cM.class, 64);
    private int size = 0;
    final /* synthetic */ cK lk;

    private cN(cK cK2) {
        this.lk = cK2;
    }

    cK.cM dK() {
        Object object;
        if ((object = this.lj[this.size++]) == null) {
            this.lj[this.size - 1] = object = new cM(this.lk, null);
        }
        return object;
    }

    cK.cM dL() {
        return this.lj[--this.size];
    }

    /* synthetic */ cN(cK cK2, cL cL2) {
        this(cK2);
    }
}

