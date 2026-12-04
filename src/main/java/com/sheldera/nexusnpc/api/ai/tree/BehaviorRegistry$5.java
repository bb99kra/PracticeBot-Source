/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 */
package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorRegistry$BehaviorContext;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.nexusnpc.api.expr.ExpressionRegistry$ExpressionValue;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.Location;

class BehaviorRegistry$5
implements Behavior {
    private boolean arA = false;
    final /* synthetic */ BehaviorRegistry$BehaviorContext arB;
    final /* synthetic */ ExpressionRegistry$ExpressionValue arC;
    final /* synthetic */ ExpressionRegistry$ExpressionValue arD;
    final /* synthetic */ ExpressionRegistry$ExpressionValue arE;
    final /* synthetic */ ExpressionRegistry$ExpressionValue arF;
    final /* synthetic */ ExpressionRegistry$ExpressionValue arG;
    final /* synthetic */ ExpressionRegistry$ExpressionValue arH;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    BehaviorRegistry$5() {
        void var8_-1;
        void var7_-1;
        void var6_-1;
        void var5_-1;
        void var4_-1;
        void var3_-1;
        void var2_-1;
        this.arB = var2_-1;
        this.arC = var3_-1;
        this.arD = var4_-1;
        this.arE = var5_-1;
        this.arF = var6_-1;
        this.arG = var7_-1;
        this.arH = var8_-1;
    }

    @Override
    public void reset() {
        this.arA = false;
    }

    @Override
    public BehaviorStatus run() {
        NPC nPC = this.arB.getNPC();
        if (!this.arA) {
            double d2 = this.arC.c(this.arB.jF());
            double d3 = this.arD.c(this.arB.jF());
            double d4 = this.arE.c(this.arB.jF());
            Location location = new Location(nPC.nr().getWorld(), d2, d3, d4);
            nPC.jn().setTarget(location);
            if (this.arF != null) {
                nPC.jn().iK().g((float)this.arF.c(this.arB.jF()));
            }
            if (this.arG != null) {
                nPC.jn().iK().e((float)this.arG.c(this.arB.jF()));
            }
            if (this.arH != null) {
                nPC.jn().iK().j(this.arH.c(this.arB.jF()));
            }
            this.arA = true;
        }
        return nPC.jn().isNavigating() ? BehaviorStatus.RUNNING : BehaviorStatus.SUCCESS;
    }

    @Override
    public boolean shouldExecute() {
        return this.arB.getNPC().nv() && !this.arB.getNPC().jn().isNavigating();
    }
}

