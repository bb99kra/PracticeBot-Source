/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sheldera.practicebot.x.U$com.sheldera.practicebot.x.W
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.E;
import com.sheldera.practicebot.x.U;
import com.sheldera.practicebot.x.V;
import com.sheldera.practicebot.x.W;

class X {
    private final U.W[] ft = E.a(W.class, 64);
    private int size = 0;
    final /* synthetic */ U fu;

    private X(U u2) {
        this.fu = u2;
    }

    U.W bW() {
        Object object;
        if ((object = this.ft[this.size++]) == null) {
            this.ft[this.size - 1] = object = new W(this.fu, null);
        }
        return object;
    }

    U.W bX() {
        return this.ft[--this.size];
    }

    /* synthetic */ X(U u2, V v2) {
        this(u2);
    }
}

