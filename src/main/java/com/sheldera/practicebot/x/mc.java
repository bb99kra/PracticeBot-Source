/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.level.pathfinder.PathEntity
 *  net.minecraft.world.level.pathfinder.PathPoint
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.mb;
import java.util.Iterator;
import net.minecraft.world.level.pathfinder.PathEntity;
import net.minecraft.world.level.pathfinder.PathPoint;
import org.bukkit.util.Vector;

public class mc
implements Iterator<Vector> {
    PathPoint bRy;
    int dB;
    final /* synthetic */ int bRz;
    final /* synthetic */ PathEntity bRA;

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    mc(mb mb2, int n2, PathEntity pathEntity) {
        this.bRz = n2;
        this.bRA = pathEntity;
        this.bRy = this.bRz > 0 ? this.bRA.a(0) : null;
        this.dB = 0;
    }

    @Override
    public boolean hasNext() {
        return this.bRy != null;
    }

    @Override
    public Vector next() {
        PathPoint pathPoint = this.bRy;
        this.bRy = this.dB + 1 < this.bRz ? this.bRA.a(++this.dB) : null;
        return new Vector(pathPoint.a, pathPoint.b, pathPoint.c);
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException();
    }
}

