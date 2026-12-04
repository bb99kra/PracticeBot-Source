/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;

class Sequence$1 {
    static final /* synthetic */ int[] asR;

    static {
        asR = new int[BehaviorStatus.values().length];
        try {
            Sequence$1.asR[BehaviorStatus.FAILURE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Sequence$1.asR[BehaviorStatus.RESET_AND_REMOVE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Sequence$1.asR[BehaviorStatus.SUCCESS.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

