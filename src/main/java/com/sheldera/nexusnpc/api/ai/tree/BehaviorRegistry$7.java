/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.block.Block
 */
package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorRegistry$BehaviorContext;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.nexusnpc.api.expr.ExpressionRegistry$ExpressionValue;
import com.sheldera.nexusnpc.api.npc.BlockBreaker;
import com.sheldera.nexusnpc.api.npc.BlockBreaker$BlockBreakerConfiguration;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.block.Block;

class BehaviorRegistry$7
implements Behavior {
    private BlockBreaker arM = null;
    final /* synthetic */ BehaviorRegistry$BehaviorContext arN;
    final /* synthetic */ ExpressionRegistry$ExpressionValue arO;
    final /* synthetic */ ExpressionRegistry$ExpressionValue arP;
    final /* synthetic */ ExpressionRegistry$ExpressionValue arQ;
    final /* synthetic */ ExpressionRegistry$ExpressionValue arR;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    BehaviorRegistry$7() {
        void var6_-1;
        void var5_-1;
        void var4_-1;
        void var3_-1;
        void var2_-1;
        this.arN = var2_-1;
        this.arO = var3_-1;
        this.arP = var4_-1;
        this.arQ = var5_-1;
        this.arR = var6_-1;
    }

    @Override
    public void reset() {
        if (this.arM != null) {
            this.arM.reset();
            this.arM = null;
        }
    }

    @Override
    public BehaviorStatus run() {
        NPC nPC = this.arN.getNPC();
        if (!nPC.nv()) {
            return BehaviorStatus.FAILURE;
        }
        if (this.arM == null) {
            int n2 = (int)this.arO.c(this.arN.jF());
            int n3 = (int)this.arP.c(this.arN.jF());
            int n4 = (int)this.arQ.c(this.arN.jF());
            double d2 = this.arR.c(this.arN.jF());
            Block block = nPC.jw().getWorld().getBlockAt(n2, n3, n4);
            if (block.isEmpty()) {
                return BehaviorStatus.SUCCESS;
            }
            BlockBreaker$BlockBreakerConfiguration blockBreaker$BlockBreakerConfiguration = new BlockBreaker$BlockBreakerConfiguration();
            if (d2 > 0.0) {
                blockBreaker$BlockBreakerConfiguration.o(d2);
            }
            this.arM = nPC.a(block, blockBreaker$BlockBreakerConfiguration);
        }
        return this.arM.run();
    }

    @Override
    public boolean shouldExecute() {
        return this.arN.getNPC().nv();
    }
}

