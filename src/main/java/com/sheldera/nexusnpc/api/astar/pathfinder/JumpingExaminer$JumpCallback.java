/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.block.Block
 *  org.bukkit.util.Vector
 */
package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.astar.pathfinder.PathPoint$PathCallback;
import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.List;
import org.bukkit.block.Block;
import org.bukkit.util.Vector;

class JumpingExaminer$JumpCallback
implements PathPoint$PathCallback {
    private final Vector avb;
    private boolean avc;

    public JumpingExaminer$JumpCallback(Vector vector) {
        this.avb = vector;
    }

    @Override
    public void b(NPC nPC, Block block) {
        this.avc = true;
    }

    @Override
    public void a(NPC nPC, Block block, List<Block> list, int n2) {
        if (!this.avc || nPC.jw().getLocation().toVector().distance(this.avb) > 0.2) {
            return;
        }
        this.avc = false;
        nPC.jw().setVelocity(nPC.jw().getVelocity().setY(0.42));
    }
}

