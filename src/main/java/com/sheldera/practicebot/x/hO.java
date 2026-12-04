/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.tree.BehaviorRegistry$BehaviorContext;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.nexusnpc.api.ai.tree.InstantBehavior;
import com.sheldera.nexusnpc.api.expr.ExpressionRegistry$ExpressionValue;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.practicebot.x.hN;
import org.bukkit.Location;

class hO
implements InstantBehavior {
    final /* synthetic */ BehaviorRegistry$BehaviorContext bls;
    final /* synthetic */ ExpressionRegistry$ExpressionValue blt;
    final /* synthetic */ ExpressionRegistry$ExpressionValue blu;
    final /* synthetic */ ExpressionRegistry$ExpressionValue blv;

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    hO(hN hN2, BehaviorRegistry$BehaviorContext behaviorRegistry$BehaviorContext, ExpressionRegistry$ExpressionValue expressionRegistry$ExpressionValue, ExpressionRegistry$ExpressionValue expressionRegistry$ExpressionValue2, ExpressionRegistry$ExpressionValue expressionRegistry$ExpressionValue3) {
        this.bls = behaviorRegistry$BehaviorContext;
        this.blt = expressionRegistry$ExpressionValue;
        this.blu = expressionRegistry$ExpressionValue2;
        this.blv = expressionRegistry$ExpressionValue3;
    }

    @Override
    public BehaviorStatus run() {
        NPC nPC = this.bls.getNPC();
        double d2 = this.blt.c(this.bls.jF());
        double d3 = this.blu.c(this.bls.jF());
        double d4 = this.blv.c(this.bls.jF());
        Location location = new Location(nPC.nr().getWorld(), d2, d3, d4);
        nPC.g(location);
        return BehaviorStatus.SUCCESS;
    }

    @Override
    public boolean shouldExecute() {
        return this.bls.getNPC().nv();
    }
}

