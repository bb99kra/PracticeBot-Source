/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.nexusnpc.api.ai.tree.Precondition;
import java.util.function.Supplier;

class Precondition$WrappingPrecondition
extends Precondition {
    private final Behavior asw;

    public Precondition$WrappingPrecondition(Behavior behavior, Supplier<Boolean> supplier) {
        super(supplier);
        this.asw = behavior;
    }

    @Override
    public void reset() {
        this.asw.reset();
    }

    @Override
    public BehaviorStatus run() {
        return this.asw.run();
    }

    @Override
    public boolean shouldExecute() {
        return (Boolean)this.asv.get() != false ? this.asw.shouldExecute() : false;
    }
}

