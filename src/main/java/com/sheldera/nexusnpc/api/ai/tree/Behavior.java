/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;

public interface Behavior {
    public void reset();

    public BehaviorStatus run();

    public boolean shouldExecute();
}

