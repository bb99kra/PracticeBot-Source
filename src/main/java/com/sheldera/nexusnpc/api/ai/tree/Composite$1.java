/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;

class Composite$1 {
    static final /* synthetic */ int[] asf;

    static {
        asf = new int[BehaviorStatus.values().length];
        try {
            Composite$1.asf[BehaviorStatus.RESET_AND_REMOVE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Composite$1.asf[BehaviorStatus.FAILURE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Composite$1.asf[BehaviorStatus.SUCCESS.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

