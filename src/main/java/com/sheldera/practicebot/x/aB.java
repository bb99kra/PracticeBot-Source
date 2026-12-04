/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.E;
import com.sheldera.practicebot.x.S;
import com.sheldera.practicebot.x.T;
import com.sheldera.practicebot.x.aA;

class aB {
    private final T<T>[] fJ = E.a(T.class, 64);
    private int size = 0;
    final /* synthetic */ aA fK;

    public aB(aA aA2) {
        this.fK = aA2;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public T<T> d(S s2) {
        T t2;
        if ((t2 = this.fJ[this.size++]) == null) {
            t2 = new T(aA.a(this.fK), aA.b(this.fK));
            this.fJ[this.size - 1] = t2;
        }
        t2.b(s2, aA.c(this.fK));
        return t2;
    }

    public T<T> ch() {
        return this.fJ[this.size - 1];
    }

    public T<T> ci() {
        return this.fJ[--this.size];
    }

    static /* synthetic */ int a(aB aB2, int n2) {
        aB2.size = n2;
        return aB2.size;
    }
}

