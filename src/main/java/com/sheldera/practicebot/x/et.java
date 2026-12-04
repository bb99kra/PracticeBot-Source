/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.ec;
import com.sheldera.practicebot.x.t;
import java.util.concurrent.locks.ReentrantLock;

final class et<T>
extends t<T> {
    transient ReentrantLock pY;
    ec<T> oy;

    et(long[] lArray, T t2, boolean bl2) {
        super(lArray, t2);
        this.oy = null;
        this.pY = bl2 ? new ReentrantLock() : null;
    }

    et(ec<T> ec2, boolean bl2) {
        super(null, null);
        this.oy = ec2;
        this.pY = bl2 ? new ReentrantLock() : null;
    }

    void f(ec<T> ec2) {
        this.b(null, null);
        this.oy = ec2;
    }

    void j(long[] lArray, T t2) {
        this.b(lArray, t2);
        this.oy = null;
    }
}

