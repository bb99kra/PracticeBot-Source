/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorRegistry;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorRegistry$BehaviorContext;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorSignals$SignalListener;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.nexusnpc.api.expr.ExpressionRegistry$ExpressionValue;

class BehaviorRegistry$2
implements Behavior {
    private String aro;
    private BehaviorSignals$SignalListener arp;
    private boolean arq = false;
    final /* synthetic */ BehaviorRegistry$BehaviorContext arr;
    final /* synthetic */ ExpressionRegistry$ExpressionValue ars;
    final /* synthetic */ BehaviorRegistry aru;

    BehaviorRegistry$2() {
        this.arr = var2_2;
        this.ars = var3_3;
        this.aru = var1_1;
    }

    @Override
    public void reset() {
        this.arq = false;
        if (this.arp != null && this.aro != null) {
            this.aru.aqt.b(this.arr.getNPC(), this.aro, this.arp);
            this.arp = null;
            this.aro = null;
        }
    }

    @Override
    public BehaviorStatus run() {
        if (this.arq) {
            this.aru.aqt.b(this.arr.getNPC(), this.aro, this.arp);
            this.arp = null;
            return BehaviorStatus.SUCCESS;
        }
        return BehaviorStatus.RUNNING;
    }

    @Override
    public boolean shouldExecute() {
        this.aro = this.ars.d(this.arr.jF());
        this.arp = () -> {
            this.arq = true;
        };
        this.aru.aqt.a(this.arr.getNPC(), this.aro, this.arp);
        return true;
    }
}

