/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.cF;
import com.sheldera.practicebot.x.cG;
import com.sheldera.practicebot.x.dj;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.y;

public class cJ<T> {
    private final dj le = new dj();
    private y fd;

    void a(cF cF2, y y2) {
        this.fd = y2;
        this.le.c(cF2.dE());
    }

    boolean i(t<T> t2) {
        while (this.le.dX()) {
            cG cG2 = this.le.dY();
            if (!this.a(cG2, t2)) continue;
            return true;
        }
        return false;
    }

    private boolean a(cG cG2, t<T> t2) {
        long[] lArray = cG2.af();
        Object object = cG2.ag();
        if (object instanceof cF) {
            cF cF2 = (cF)object;
            if (this.fd != null && !this.fd.a(cF2.cP() + 1, lArray)) {
                return false;
            }
            t2.h(lArray);
            t2.i(cF2);
        } else {
            if (this.fd != null && !this.fd.j(lArray)) {
                return false;
            }
            t2.h(lArray);
            t2.h(object);
        }
        return true;
    }
}

