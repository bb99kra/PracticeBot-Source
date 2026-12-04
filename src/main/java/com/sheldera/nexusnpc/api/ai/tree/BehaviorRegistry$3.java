/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorRegistry$BehaviorContext;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.nexusnpc.api.expr.ExpressionRegistry$ExpressionValue;

class BehaviorRegistry$3
implements Behavior {
    private int ij;
    private int arv;
    final /* synthetic */ ExpressionRegistry$ExpressionValue arw;
    final /* synthetic */ BehaviorRegistry$BehaviorContext arx;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    BehaviorRegistry$3() {
        void var3_-1;
        void var2_-1;
        this.arw = var2_-1;
        this.arx = var3_-1;
    }

    @Override
    public void reset() {
        this.ij = this.arv = (int)this.arw.c(this.arx.jF());
    }

    @Override
    public BehaviorStatus run() {
        if (this.ij <= 0) {
            return BehaviorStatus.SUCCESS;
        }
        --this.ij;
        return BehaviorStatus.RUNNING;
    }

    @Override
    public boolean shouldExecute() {
        this.ij = this.arv = (int)this.arw.c(this.arx.jF());
        return this.arv > 0;
    }
}

