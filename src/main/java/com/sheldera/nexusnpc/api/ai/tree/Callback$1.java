/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;

class Callback$1 {
    static final /* synthetic */ int[] asa;

    static {
        asa = new int[BehaviorStatus.values().length];
        try {
            Callback$1.asa[BehaviorStatus.FAILURE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Callback$1.asa[BehaviorStatus.SUCCESS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Callback$1.asa[BehaviorStatus.RESET_AND_REMOVE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

