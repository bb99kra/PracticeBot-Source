/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.ic;

class hR {
    static final /* synthetic */ int[] bmb;

    static {
        bmb = new int[ic.values().length];
        try {
            hR.bmb[ic.NOT_FOUND.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hR.bmb[ic.TOO_MANY_REQUESTS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hR.bmb[ic.SUCCESS.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

