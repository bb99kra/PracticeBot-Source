/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.nexusnpc.api.ai.tree.ParallelBehavior;

public class ParallelBehaviorWrapper
implements Behavior,
ParallelBehavior {
    private final Behavior asu;

    public ParallelBehaviorWrapper(Behavior behavior) {
        this.asu = behavior;
    }

    @Override
    public void reset() {
        this.asu.reset();
    }

    @Override
    public BehaviorStatus run() {
        return this.asu.run();
    }

    @Override
    public boolean shouldExecute() {
        return this.asu.shouldExecute();
    }

    public Behavior jJ() {
        return this.asu;
    }
}

