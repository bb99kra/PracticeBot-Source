/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.event.player.PlayerTeleportEvent$TeleportCause
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.tree.BehaviorRegistry$BehaviorContext;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.nexusnpc.api.ai.tree.InstantBehavior;
import com.sheldera.nexusnpc.api.expr.ExpressionRegistry$ExpressionValue;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.practicebot.x.hN;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.event.player.PlayerTeleportEvent;

class hP
implements InstantBehavior {
    final /* synthetic */ BehaviorRegistry$BehaviorContext blw;
    final /* synthetic */ ExpressionRegistry$ExpressionValue blx;
    final /* synthetic */ ExpressionRegistry$ExpressionValue bly;
    final /* synthetic */ ExpressionRegistry$ExpressionValue blz;
    final /* synthetic */ ExpressionRegistry$ExpressionValue blA;

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    hP(hN hN2, BehaviorRegistry$BehaviorContext behaviorRegistry$BehaviorContext, ExpressionRegistry$ExpressionValue expressionRegistry$ExpressionValue, ExpressionRegistry$ExpressionValue expressionRegistry$ExpressionValue2, ExpressionRegistry$ExpressionValue expressionRegistry$ExpressionValue3, ExpressionRegistry$ExpressionValue expressionRegistry$ExpressionValue4) {
        this.blw = behaviorRegistry$BehaviorContext;
        this.blx = expressionRegistry$ExpressionValue;
        this.bly = expressionRegistry$ExpressionValue2;
        this.blz = expressionRegistry$ExpressionValue3;
        this.blA = expressionRegistry$ExpressionValue4;
    }

    @Override
    public BehaviorStatus run() {
        NPC nPC = this.blw.getNPC();
        double d2 = this.blx.c(this.blw.jF());
        double d3 = this.bly.c(this.blw.jF());
        double d4 = this.blz.c(this.blw.jF());
        Location location = new Location(this.blA == null ? nPC.nr().getWorld() : Bukkit.getWorld((String)this.blA.d(this.blw.jF())), d2, d3, d4);
        nPC.a(location, PlayerTeleportEvent.TeleportCause.PLUGIN);
        return BehaviorStatus.SUCCESS;
    }

    @Override
    public boolean shouldExecute() {
        return this.blw.getNPC().nv();
    }
}

