/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.block.Block
 *  org.bukkit.util.Vector
 */
package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.astar.pathfinder.Path;
import com.sheldera.nexusnpc.api.astar.pathfinder.PathPoint$PathCallback;
import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import org.bukkit.block.Block;
import org.bukkit.util.Vector;

class Path$PathEntry {
    Block avO;
    final List<PathPoint$PathCallback> avP;
    final Vector avQ;
    final /* synthetic */ Path avR;

    Path$PathEntry(Path path, Vector vector, List<PathPoint$PathCallback> list) {
        this.avR = path;
        this.avQ = vector;
        this.avP = list;
    }

    public void ae(NPC nPC) {
        if (this.avP == null) {
            return;
        }
        if (this.avO == null) {
            this.avO = nPC.jw().getWorld().getBlockAt(this.avQ.getBlockX(), this.avQ.getBlockY(), this.avQ.getBlockZ());
        }
        for (PathPoint$PathCallback pathPoint$PathCallback : this.avP) {
            pathPoint$PathCallback.b(nPC, this.avO);
        }
    }

    public void run(NPC nPC) {
        if (this.avP == null) {
            return;
        }
        if (this.avR.avM == null) {
            this.avR.avM = Arrays.stream(this.avR.avN).map(path$PathEntry -> nPC.jw().getWorld().getBlockAt(path$PathEntry.avQ.getBlockX(), path$PathEntry.avQ.getBlockY(), path$PathEntry.avQ.getBlockZ())).collect(Collectors.toList());
            this.avO = nPC.jw().getWorld().getBlockAt(this.avQ.getBlockX(), this.avQ.getBlockY(), this.avQ.getBlockZ());
        }
        for (PathPoint$PathCallback pathPoint$PathCallback : this.avP) {
            pathPoint$PathCallback.a(nPC, this.avO, this.avR.avM, this.avR.index);
        }
    }

    public String toString() {
        return this.avQ.toString();
    }
}

