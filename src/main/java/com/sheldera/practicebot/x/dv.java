/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.dV;
import com.sheldera.practicebot.x.dr;
import com.sheldera.practicebot.x.ds;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.y;

public class dv<T> {
    private final dV mH = new dV();
    private y fd;

    void a(dr dr2, y y2) {
        this.fd = y2;
        this.mH.b(dr2.et());
    }

    boolean i(t<T> t2) {
        while (this.mH.dX()) {
            ds ds2 = this.mH.eI();
            if (!this.a(ds2, t2)) continue;
            return true;
        }
        return false;
    }

    private boolean a(ds ds2, t<T> t2) {
        long[] lArray = ds2.af();
        Object object = ds2.ag();
        if (object instanceof dr) {
            dr dr2 = (dr)object;
            if (this.fd != null && !this.fd.a(dr2.cP() + 1, lArray)) {
                return false;
            }
            t2.h(lArray);
            t2.i(dr2);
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

