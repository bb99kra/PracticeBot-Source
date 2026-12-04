/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.E;
import com.sheldera.practicebot.x.cB;
import com.sheldera.practicebot.x.cv;
import com.sheldera.practicebot.x.cz;

class cw {
    private final cB<T>[] ks;
    private int size = 0;
    final /* synthetic */ cv kt;

    public cw(cv cv2, int n2) {
        this.kt = cv2;
        this.ks = E.a(cB.class, n2);
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public cB<T> a(cz<T> cz2, long l2) {
        cB cB2;
        if ((cB2 = this.ks[this.size++]) == null) {
            cB2 = new cB();
            this.ks[this.size - 1] = cB2;
        }
        cB2.a(cv.a(this.kt), cv.b(this.kt), l2, cz2);
        return cB2;
    }

    public cB<T> dw() {
        return this.ks[this.size - 1];
    }

    public cB<T> dx() {
        return this.ks[--this.size];
    }

    static /* synthetic */ int a(cw cw2, int n2) {
        cw2.size = n2;
        return cw2.size;
    }

    static /* synthetic */ int a(cw cw2) {
        return cw2.size;
    }
}

