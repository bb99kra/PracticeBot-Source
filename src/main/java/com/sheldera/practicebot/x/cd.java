/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.E;
import com.sheldera.practicebot.x.bT;
import com.sheldera.practicebot.x.bU;
import com.sheldera.practicebot.x.cc;

class cd {
    private final bU<T>[] jo = E.a(bU.class, 64);
    private int size = 0;
    final /* synthetic */ cc jp;

    public cd(cc cc2) {
        this.jp = cc2;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public bU<T> d(bT bT2) {
        bU bU2;
        if ((bU2 = this.jo[this.size++]) == null) {
            bU2 = new bU(cc.a(this.jp), cc.b(this.jp));
            this.jo[this.size - 1] = bU2;
        }
        bU2.b(bT2, cc.c(this.jp));
        return bU2;
    }

    public bU<T> dp() {
        return this.jo[this.size - 1];
    }

    public bU<T> dq() {
        return this.jo[--this.size];
    }

    static /* synthetic */ int a(cd cd2, int n2) {
        cd2.size = n2;
        return cd2.size;
    }
}

