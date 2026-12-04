/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorRegistry;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorRegistry$BehaviorContext;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.nexusnpc.api.expr.ExpressionRegistry$ExpressionValue;
import com.sheldera.nexusnpc.api.util.SpigotUtil;

class BehaviorRegistry$1
implements Behavior {
    private int arj;
    final /* synthetic */ ExpressionRegistry$ExpressionValue ark;
    final /* synthetic */ BehaviorRegistry$BehaviorContext arl;
    final /* synthetic */ String arm;
    final /* synthetic */ BehaviorRegistry arn;

    BehaviorRegistry$1() {
        this.ark = var2_2;
        this.arl = var3_3;
        this.arm = var4_4;
        this.arn = var1_1;
    }

    @Override
    public void reset() {
        this.arj = SpigotUtil.d1(this.ark.d(this.arl.jF()));
    }

    @Override
    public BehaviorStatus run() {
        if (--this.arj <= 0) {
            return BehaviorStatus.SUCCESS;
        }
        return BehaviorStatus.RUNNING;
    }

    @Override
    public boolean shouldExecute() {
        this.arj = this.arn.a(this.arm, this.arl.jF());
        return this.arj > 0;
    }
}

