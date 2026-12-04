/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.ai.goals.WanderGoal;
import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorRegistry$BehaviorContext;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.nexusnpc.api.expr.ExpressionRegistry$ExpressionValue;
import com.sheldera.nexusnpc.api.npc.NPC;

class BehaviorRegistry$6
implements Behavior {
    private WanderGoal arI = null;
    final /* synthetic */ BehaviorRegistry$BehaviorContext arJ;
    final /* synthetic */ ExpressionRegistry$ExpressionValue arK;
    final /* synthetic */ ExpressionRegistry$ExpressionValue arL;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    BehaviorRegistry$6() {
        void var4_-1;
        void var3_-1;
        void var2_-1;
        this.arJ = var2_-1;
        this.arK = var3_-1;
        this.arL = var4_-1;
    }

    @Override
    public void reset() {
        this.arI = null;
    }

    @Override
    public BehaviorStatus run() {
        NPC nPC = this.arJ.getNPC();
        if (!nPC.nv()) {
            return BehaviorStatus.FAILURE;
        }
        if (this.arI == null) {
            int n2 = (int)this.arK.c(this.arJ.jF());
            this.arI = WanderGoal.ab(nPC).z1(n2).A(n2).w(this.arL.b(this.arJ.jF())).jt();
        }
        return this.arI.run();
    }

    @Override
    public boolean shouldExecute() {
        return this.arJ.getNPC().nv();
    }
}

