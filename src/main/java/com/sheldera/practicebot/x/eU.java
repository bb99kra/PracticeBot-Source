/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.eS;
import com.sheldera.practicebot.x.eT;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

final class eU {
    private final List<eS> PT;

    eU(List<eS> list) {
        this.PT = Collections.unmodifiableList(new ArrayList<eS>(list));
    }

    int gx() {
        return this.a(eT.FAIL);
    }

    List<eS> gy() {
        return this.PT;
    }

    int gz() {
        return this.a(eT.WARN);
    }

    private int a(eT eT2) {
        int n2 = 0;
        for (eS eS2 : this.PT) {
            if (eS2.PR != eT2) continue;
            ++n2;
        }
        return n2;
    }
}

