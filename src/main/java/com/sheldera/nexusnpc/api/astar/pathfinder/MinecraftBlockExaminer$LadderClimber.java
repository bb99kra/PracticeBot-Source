/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.block.Block
 */
package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.astar.pathfinder.MinecraftBlockExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.MinecraftBlockExaminer$LadderClimber$1;
import com.sheldera.nexusnpc.api.astar.pathfinder.PathPoint$PathCallback;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.practicebot.x.nL;
import java.util.List;
import org.bukkit.block.Block;

class MinecraftBlockExaminer$LadderClimber
implements PathPoint$PathCallback {
    boolean avC = false;
    final /* synthetic */ MinecraftBlockExaminer avD;
    private static final /* synthetic */ String avE;

    MinecraftBlockExaminer$LadderClimber(MinecraftBlockExaminer minecraftBlockExaminer) {
        this.avD = minecraftBlockExaminer;
    }

    @Override
    public void a(NPC nPC, Block block, List<Block> list, int n2) {
        if (this.avC || nPC.mU().b(avE, false).booleanValue()) {
            this.avC = true;
            return;
        }
        nPC.jn().iK().a(new MinecraftBlockExaminer$LadderClimber$1(this, n2, list, nPC));
        nPC.jn().iK().a(cancelReason -> {
            nPC.mU().a(avE, (Object)false);
            nPC.setSneaking(false);
        });
        this.avC = true;
    }

    static {
        avE = nL.h("GmK3bHTvmGMPbwir7/I=", -2086140900);
    }
}

