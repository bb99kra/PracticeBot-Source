/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.TargetType;

class hB {
    static final /* synthetic */ int[] bjl;

    static {
        bjl = new int[TargetType.values().length];
        try {
            hB.bjl[TargetType.ENTITY.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hB.bjl[TargetType.LOCATION.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

