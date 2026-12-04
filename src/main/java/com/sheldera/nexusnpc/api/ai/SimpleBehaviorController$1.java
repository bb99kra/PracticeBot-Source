/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai;

import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;

class SimpleBehaviorController$1 {
    static final /* synthetic */ int[] apn;

    static {
        apn = new int[BehaviorStatus.values().length];
        try {
            SimpleBehaviorController$1.apn[BehaviorStatus.FAILURE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            SimpleBehaviorController$1.apn[BehaviorStatus.SUCCESS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

