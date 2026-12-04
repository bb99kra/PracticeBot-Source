/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.nexusnpc.api.ai.tree.Precondition;
import java.util.function.Supplier;

class Precondition$RunPrecondition
extends Precondition {
    public Precondition$RunPrecondition(Supplier<Boolean> supplier) {
        super(supplier);
    }

    @Override
    public void reset() {
    }

    @Override
    public BehaviorStatus run() {
        return (Boolean)this.asv.get() != false ? BehaviorStatus.SUCCESS : BehaviorStatus.FAILURE;
    }

    @Override
    public boolean shouldExecute() {
        return true;
    }
}

