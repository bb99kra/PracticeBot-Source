/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sheldera.practicebot.x.ef$com.sheldera.practicebot.x.eh
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.E;
import com.sheldera.practicebot.x.ec;
import com.sheldera.practicebot.x.ef;
import com.sheldera.practicebot.x.eh;
import com.sheldera.practicebot.x.es;

public class ei {
    private final ef.eh[] pf = E.a(eh.class, 64);
    private int size = 0;
    final /* synthetic */ ef pg;

    public ei(ef ef2) {
        this.pg = ef2;
    }

    public ef.eh c(ec<T> ec2) {
        Object object;
        if (!es.a(ec2, ef.a(this.pg), ef.b(this.pg), ef.c(this.pg))) {
            return null;
        }
        if ((object = this.pf[this.size++]) == null) {
            this.pf[this.size - 1] = object = new eh(this.pg, null);
        }
        return object;
    }

    public ef.eh fz() {
        return this.pf[--this.size];
    }
}

