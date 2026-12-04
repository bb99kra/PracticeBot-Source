/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.nexusnpc.api.expr.ExpressionScope;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.nL;

public class ii
implements Behavior {
    boolean bnh;
    BehaviorStatus bni;
    final Behavior bnj;
    final ExpressionScope bnk;
    private static final /* synthetic */ String bnl;

    public ii(Behavior behavior, ExpressionScope expressionScope) {
        this.bnj = behavior;
        this.bnk = expressionScope;
    }

    @Override
    public void reset() {
        this.bnj.reset();
        this.bni = null;
    }

    @Override
    public BehaviorStatus run() {
        this.bnk.lS();
        try {
            this.bni = this.bnj.run();
        }
        catch (Throwable throwable) {
            if (!this.bnh) {
                Messaging.f(bnl);
                throwable.printStackTrace();
                this.bnh = true;
            }
            this.bni = BehaviorStatus.FAILURE;
        }
        if (this.bni == BehaviorStatus.SUCCESS || this.bni == BehaviorStatus.FAILURE) {
            this.bnj.reset();
        }
        return this.bni;
    }

    @Override
    public boolean shouldExecute() {
        return !this.bnh && this.bnj != null && this.bnj.shouldExecute();
    }

    static {
        bnl = nL.h("XR0lSbduiur+USYJTYX9NYptRfMcWPKO6M+qM6d3+/nEBA==", 2041018336);
    }
}

