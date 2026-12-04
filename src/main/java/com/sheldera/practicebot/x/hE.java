/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.tree.BehaviorRegistry$BehaviorContext;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.nexusnpc.api.ai.tree.InstantBehavior;
import com.sheldera.nexusnpc.api.expr.ExpressionRegistry$ExpressionValue;
import com.sheldera.practicebot.x.hD;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import org.bukkit.entity.Player;

class hE
implements InstantBehavior {
    final /* synthetic */ ExpressionRegistry$ExpressionValue bjK;
    final /* synthetic */ BehaviorRegistry$BehaviorContext bjL;
    final /* synthetic */ String bjM;
    private static final /* synthetic */ String bjN;
    private static final /* synthetic */ String bjO;
    private static final /* synthetic */ String bjP;
    private static final /* synthetic */ String bjQ;

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    hE(hD hD2, ExpressionRegistry$ExpressionValue expressionRegistry$ExpressionValue, BehaviorRegistry$BehaviorContext behaviorContext, String string) {
        this.bjK = expressionRegistry$ExpressionValue;
        this.bjL = behaviorContext;
        this.bjM = string;
    }

    @Override
    public BehaviorStatus run() {
        String string = this.bjK.d(this.bjL.jF());
        lp.a(this.bjL.getNPC(), this.bjL.getNPC().jw() instanceof Player ? (Player)this.bjL.getNPC().jw() : null, string, string.contains(bjN), string.contains(bjO));
        return BehaviorStatus.SUCCESS;
    }

    public String toString() {
        return bjP + this.bjM + bjQ;
    }

    static {
        bjN = nL.h("ZSo=", 1197415855);
        bjO = nL.h("mxs=", -799525443);
        bjP = nL.h("M1KWe+DpJbqaRlmtln36wQ==", 1410753763);
        bjQ = nL.h("kA==", -22060287);
    }
}

