/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.ai.tree.Behavior;

public interface InstantBehavior
extends Behavior {
    @Override
    default public void reset() {
    }

    @Override
    default public boolean shouldExecute() {
        return true;
    }
}

