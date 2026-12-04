/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.util.Vector
 */
package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.astar.AStarGoal;
import com.sheldera.nexusnpc.api.astar.AStarNode;
import com.sheldera.nexusnpc.api.astar.pathfinder.VectorNode;
import org.bukkit.Location;
import org.bukkit.util.Vector;

public class VectorGoal
implements AStarGoal<VectorNode> {
    private final Vector avY;
    private final float avZ;

    public VectorGoal(Location location, float f2) {
        this.avZ = f2;
        this.avY = location.toVector().setX(location.getBlockX()).setY(location.getBlockY()).setZ(location.getBlockZ());
    }

    @Override
    public float a(VectorNode vectorNode, VectorNode vectorNode2) {
        return vectorNode.e(vectorNode2);
    }

    public Vector kg() {
        return this.avY.clone();
    }

    @Override
    public float b(VectorNode vectorNode) {
        return vectorNode.g(this.avY);
    }

    public float c(VectorNode vectorNode) {
        return vectorNode.h(this.avY);
    }

    public boolean d(VectorNode vectorNode) {
        return this.avY.equals((Object)vectorNode.awc) || (double)vectorNode.g(this.avY) <= (double)this.avZ;
    }

    @Override
    public /* synthetic */ boolean c(AStarNode aStarNode) {
        return this.d((VectorNode)aStarNode);
    }

    @Override
    public /* synthetic */ float b(AStarNode aStarNode) {
        return this.c((VectorNode)aStarNode);
    }

    @Override
    public /* synthetic */ float a(AStarNode aStarNode) {
        return this.b((VectorNode)aStarNode);
    }
}

