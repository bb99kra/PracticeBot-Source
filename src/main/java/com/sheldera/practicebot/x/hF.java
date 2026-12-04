/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.tree.BehaviorRegistry$BehaviorContext;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.nexusnpc.api.ai.tree.InstantBehavior;
import com.sheldera.nexusnpc.api.expr.ExpressionRegistry$ExpressionValue;
import com.sheldera.practicebot.x.hD;
import com.sheldera.practicebot.x.nL;

class hF
implements InstantBehavior {
    final /* synthetic */ ExpressionRegistry$ExpressionValue bjR;
    final /* synthetic */ BehaviorRegistry$BehaviorContext bjS;
    final /* synthetic */ String bjT;
    private static final /* synthetic */ String bjU;
    private static final /* synthetic */ String bjV;

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    hF(hD hD2, ExpressionRegistry$ExpressionValue expressionRegistry$ExpressionValue, BehaviorRegistry$BehaviorContext behaviorRegistry$BehaviorContext, String string) {
        this.bjR = expressionRegistry$ExpressionValue;
        this.bjS = behaviorRegistry$BehaviorContext;
        this.bjT = string;
    }

    @Override
    public BehaviorStatus run() {
        this.bjR.a(this.bjS.jF());
        return BehaviorStatus.SUCCESS;
    }

    public String toString() {
        return bjU + this.bjT + bjV;
    }

    static {
        bjU = nL.h("GQf65/vaOQMZTkKHzhpgmsO0gA==", 966458470);
        bjV = nL.h("9w==", -1486706648);
    }
}

