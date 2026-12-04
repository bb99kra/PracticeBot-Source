/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.E;
import com.sheldera.practicebot.x.cC;
import com.sheldera.practicebot.x.cx;
import com.sheldera.practicebot.x.cz;

class cy {
    private final cC<T>[] ky;
    private int size = 0;
    final /* synthetic */ cx kz;

    public cy(cx cx2, int n2) {
        this.kz = cx2;
        this.ky = E.a(cC.class, n2);
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public cC<T> b(cz<T> cz2, long l2) {
        cC cC2;
        if ((cC2 = this.ky[this.size++]) == null) {
            cC2 = new cC();
            this.ky[this.size - 1] = cC2;
        }
        cC2.a(cx.a(this.kz), cx.b(this.kz), l2, cz2, cx.c(this.kz) && this.size == 1);
        return cC2;
    }

    public cC<T> dy() {
        return this.ky[this.size - 1];
    }

    public cC<T> dz() {
        return this.ky[--this.size];
    }

    static /* synthetic */ int a(cy cy2, int n2) {
        cy2.size = n2;
        return cy2.size;
    }
}

