/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.fq;
import com.sheldera.practicebot.x.fs;
import com.sheldera.practicebot.x.ft;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

final class fr {
    final int aiO;
    final List<fq> aiP;
    final File aiQ;
    final AtomicBoolean aiR = new AtomicBoolean(true);
    final fs aiS;
    volatile ft aiT = ft.RENAME;
    final int aiU;

    fr(fs fs2, File file, List<fq> list, int n2, int n3) {
        this.aiS = fs2;
        this.aiQ = file;
        this.aiP = Collections.unmodifiableList(new ArrayList<fq>(list));
        this.aiO = n2;
        this.aiU = n3;
    }

    int ho() {
        return this.aiO;
    }

    int count() {
        return this.aiP.size();
    }

    File hp() {
        return this.aiQ;
    }

    fs hq() {
        return this.aiS;
    }

    ft hr() {
        return this.aiT;
    }

    int gz() {
        return this.aiU;
    }
}

