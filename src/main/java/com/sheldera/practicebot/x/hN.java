/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.tree.BehaviorRegistry;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorRegistry$BehaviorContext;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorSignals;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.nexusnpc.api.expr.ExpressionRegistry;
import com.sheldera.nexusnpc.api.expr.ExpressionRegistry$ExpressionValue;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.hO;
import com.sheldera.practicebot.x.hP;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;

public class hN
extends BehaviorRegistry {
    private static final /* synthetic */ String blj;
    private static final /* synthetic */ String blk;
    private static final /* synthetic */ String bll;
    private static final /* synthetic */ String blm;
    private static final /* synthetic */ String bln;
    private static final /* synthetic */ String blo;
    private static final /* synthetic */ String blp;
    private static final /* synthetic */ String blq;
    private static final /* synthetic */ String blr;

    public hN(ExpressionRegistry expressionRegistry) {
        super(expressionRegistry);
    }

    public hN(ExpressionRegistry expressionRegistry, BehaviorSignals behaviorSignals) {
        super(expressionRegistry, behaviorSignals);
    }

    @Override
    public void jA() {
        super.jA();
        this.a(blj, (DataKey dataKey, BehaviorRegistry$BehaviorContext behaviorRegistry$BehaviorContext) -> {
            String string = behaviorRegistry$BehaviorContext.a(0, blq, dataKey, null);
            if (string == null && dataKey != null) {
                string = dataKey.getString("");
            }
            if (string == null) {
                return null;
            }
            ExpressionRegistry$ExpressionValue expressionRegistry$ExpressionValue = this.ig().k1(string);
            return () -> {
                String string = expressionRegistry$ExpressionValue.d(behaviorRegistry$BehaviorContext.jF());
                Messaging.e(string);
                return BehaviorStatus.SUCCESS;
            };
        });
        this.a(blk, (DataKey dataKey, BehaviorRegistry$BehaviorContext behaviorRegistry$BehaviorContext) -> {
            String string = behaviorRegistry$BehaviorContext.a(0, blq, dataKey, null);
            if (string == null && dataKey != null) {
                string = dataKey.getString("");
            }
            if (string == null) {
                return null;
            }
            ExpressionRegistry$ExpressionValue expressionRegistry$ExpressionValue = this.ig().k1(string);
            return () -> {
                NPC nPC = behaviorRegistry$BehaviorContext.getNPC();
                String string = expressionRegistry$ExpressionValue.d(behaviorRegistry$BehaviorContext.jF());
                lp.a(nPC, null, blr + string, false, false);
                return BehaviorStatus.SUCCESS;
            };
        });
        this.a(bll, (DataKey dataKey, BehaviorRegistry$BehaviorContext behaviorRegistry$BehaviorContext) -> {
            String string = behaviorRegistry$BehaviorContext.a(0, bln, dataKey, null);
            String string2 = behaviorRegistry$BehaviorContext.a(1, blo, dataKey, null);
            String string3 = behaviorRegistry$BehaviorContext.a(2, blp, dataKey, null);
            if (string == null || string2 == null || string3 == null) {
                return null;
            }
            ExpressionRegistry$ExpressionValue expressionRegistry$ExpressionValue = this.ig().k1(string);
            ExpressionRegistry$ExpressionValue expressionRegistry$ExpressionValue2 = this.ig().k1(string2);
            ExpressionRegistry$ExpressionValue expressionRegistry$ExpressionValue3 = this.ig().k1(string3);
            return new hO(this, behaviorRegistry$BehaviorContext, expressionRegistry$ExpressionValue, expressionRegistry$ExpressionValue2, expressionRegistry$ExpressionValue3);
        });
        this.a(blm, (DataKey dataKey, BehaviorRegistry$BehaviorContext behaviorRegistry$BehaviorContext) -> {
            String string = behaviorRegistry$BehaviorContext.a(0, bln, dataKey, null);
            String string2 = behaviorRegistry$BehaviorContext.a(1, blo, dataKey, null);
            String string3 = behaviorRegistry$BehaviorContext.a(2, blp, dataKey, null);
            String string4 = behaviorRegistry$BehaviorContext.a(3, blp, dataKey, null);
            if (string == null || string2 == null || string3 == null) {
                return null;
            }
            ExpressionRegistry$ExpressionValue expressionRegistry$ExpressionValue = this.ig().k1(string);
            ExpressionRegistry$ExpressionValue expressionRegistry$ExpressionValue2 = this.ig().k1(string2);
            ExpressionRegistry$ExpressionValue expressionRegistry$ExpressionValue3 = this.ig().k1(string3);
            ExpressionRegistry$ExpressionValue expressionRegistry$ExpressionValue4 = string4 == null ? null : this.ig().k1(string4);
            return new hP(this, behaviorRegistry$BehaviorContext, expressionRegistry$ExpressionValue, expressionRegistry$ExpressionValue2, expressionRegistry$ExpressionValue3, expressionRegistry$ExpressionValue4);
        });
    }

    static {
        blj = nL.h("oePQ1YY=", 1725532154);
        blk = nL.h("wxKG", -313162729);
        bll = nL.h("gA0Nfg==", 19749617);
        blm = nL.h("LV+SE0ZMCr8=", -1517837374);
        bln = nL.h("0Q==", 2044311533);
        blo = nL.h("xw==", 2097927246);
        blp = nL.h("OQ==", -1683182379);
        blq = nL.h("fFpionFMiw==", 361469923);
        blr = nL.h("CIeTkQ==", -877224584);
    }
}

