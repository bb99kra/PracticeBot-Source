/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;

class StatusMapper$2 {
    static final /* synthetic */ int[] asV;

    static {
        asV = new int[BehaviorStatus.values().length];
        try {
            StatusMapper$2.asV[BehaviorStatus.FAILURE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            StatusMapper$2.asV[BehaviorStatus.SUCCESS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

