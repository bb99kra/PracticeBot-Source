/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sheldera.practicebot.x.dw$com.sheldera.practicebot.x.dy
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.E;
import com.sheldera.practicebot.x.dw;
import com.sheldera.practicebot.x.dx;
import com.sheldera.practicebot.x.dy;

class dz {
    private final dw.dy[] mP = E.a(dy.class, 64);
    private int size = 0;
    final /* synthetic */ dw mQ;

    private dz(dw dw2) {
        this.mQ = dw2;
    }

    dw.dy ex() {
        Object object;
        if ((object = this.mP[this.size++]) == null) {
            this.mP[this.size - 1] = object = new dy(this.mQ, dw.a(this.mQ), null);
        }
        return object;
    }

    dw.dy ey() {
        return this.mP[--this.size];
    }

    /* synthetic */ dz(dw dw2, dx dx2) {
        this(dw2);
    }
}

