/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;

class InverterDecorator$1 {
    static final /* synthetic */ int[] asr;

    static {
        asr = new int[BehaviorStatus.values().length];
        try {
            InverterDecorator$1.asr[BehaviorStatus.SUCCESS.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            InverterDecorator$1.asr[BehaviorStatus.FAILURE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

