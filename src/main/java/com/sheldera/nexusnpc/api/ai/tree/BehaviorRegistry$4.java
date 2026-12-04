/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorRegistry$BehaviorContext;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.nexusnpc.api.expr.ExpressionRegistry$ExpressionValue;

class BehaviorRegistry$4
implements Behavior {
    final /* synthetic */ ExpressionRegistry$ExpressionValue ary;
    final /* synthetic */ BehaviorRegistry$BehaviorContext arz;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    BehaviorRegistry$4() {
        void var3_-1;
        void var2_-1;
        this.ary = var2_-1;
        this.arz = var3_-1;
    }

    @Override
    public void reset() {
    }

    @Override
    public BehaviorStatus run() {
        if (this.ary.b(this.arz.jF())) {
            return BehaviorStatus.SUCCESS;
        }
        return BehaviorStatus.RUNNING;
    }

    @Override
    public boolean shouldExecute() {
        return true;
    }
}

