/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.util.Vector
 */
package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.astar.pathfinder.PathPoint$PathCallback;
import java.util.List;
import org.bukkit.util.Vector;

public interface PathPoint {
    public void a(PathPoint$PathCallback var1);

    default public PathPoint e(Vector vector) {
        return this.r(vector.getBlockX(), vector.getBlockY(), vector.getBlockZ());
    }

    default public PathPoint a(Vector vector, float f2) {
        return this.a(vector.getBlockX(), vector.getBlockY(), vector.getBlockZ(), f2);
    }

    public PathPoint r(int var1, int var2, int var3);

    public PathPoint a(int var1, int var2, int var3, float var4);

    public Vector kb();

    public PathPoint kc();

    public List<Vector> kd();

    public Vector ke();

    public void g(List<Vector> var1);

    public void f(Vector var1);
}

