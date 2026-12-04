/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.block.Block
 */
package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.List;
import org.bukkit.block.Block;

public interface PathPoint$PathCallback {
    default public void b(NPC nPC, Block block) {
    }

    public void a(NPC var1, Block var2, List<Block> var3, int var4);
}

