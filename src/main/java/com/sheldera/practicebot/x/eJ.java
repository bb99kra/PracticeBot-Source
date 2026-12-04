/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.eI;
import com.sheldera.practicebot.x.nL;

final class eJ {
    long Nu;
    long Nv;
    final String NB;
    long Nx;
    long Ny;
    long Nz;
    long NA;
    private static final /* synthetic */ String NC;
    private static final /* synthetic */ String ND;
    private static final /* synthetic */ String NE;
    private static final /* synthetic */ String NF;
    private static final /* synthetic */ String NG;
    private static final /* synthetic */ String NH;

    eJ(String string) {
        this.NB = string;
    }

    void b(String string, long l2) {
        if (string.equals(NC)) {
            this.NA += l2;
        } else if (string.equals(ND)) {
            this.Nv += l2;
        } else if (string.equals(NE)) {
            this.Nx += l2;
        } else if (string.startsWith(NF)) {
            this.Nu += l2;
        } else if (string.equals(NG)) {
            this.Ny += l2;
        } else if (string.equals(NH)) {
            this.Nz += l2;
        }
    }

    eI gi() {
        return new eI(this);
    }

    static {
        NC = nL.h("7bayjHKZ9sRiNRff", -338627986);
        ND = nL.h("eUW1KqCsIhyERQY=", 402184132);
        NE = nL.h("Z2VpKcWXGh8JWITk", 415146982);
        NF = nL.h("WZD5DuSF5t4=", -787856447);
        NG = nL.h("tefE664/vzVgYg==", 953233043);
        NH = nL.h("VEoQJTiF2IoEnKsxmNI=", -1641120968);
    }
}

