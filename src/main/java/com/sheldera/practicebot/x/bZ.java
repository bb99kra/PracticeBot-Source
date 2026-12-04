/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sheldera.practicebot.x.bW$com.sheldera.practicebot.x.bY
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.E;
import com.sheldera.practicebot.x.bW;
import com.sheldera.practicebot.x.bX;
import com.sheldera.practicebot.x.bY;

class bZ {
    private final bW.bY[] je = E.a(bY.class, 64);
    private int size = 0;
    final /* synthetic */ bW jf;

    private bZ(bW bW2) {
        this.jf = bW2;
    }

    bW.bY dk() {
        Object object;
        if ((object = this.je[this.size++]) == null) {
            this.je[this.size - 1] = object = new bY(this.jf, null);
        }
        return object;
    }

    bW.bY dl() {
        return this.je[--this.size];
    }

    /* synthetic */ bZ(bW bW2, bX bX2) {
        this(bW2);
    }
}

