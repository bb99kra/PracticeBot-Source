/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;

class Selector$1 {
    static final /* synthetic */ int[] asH;

    static {
        asH = new int[BehaviorStatus.values().length];
        try {
            Selector$1.asH[BehaviorStatus.RESET_AND_REMOVE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Selector$1.asH[BehaviorStatus.SUCCESS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Selector$1.asH[BehaviorStatus.FAILURE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

