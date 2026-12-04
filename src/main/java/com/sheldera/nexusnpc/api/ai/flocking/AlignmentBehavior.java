/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.util.Vector
 */
package com.sheldera.nexusnpc.api.ai.flocking;

import com.sheldera.nexusnpc.api.ai.flocking.FlockBehavior;
import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.Collection;
import org.bukkit.util.Vector;

public class AlignmentBehavior
implements FlockBehavior {
    private final double apz;

    public AlignmentBehavior(double d2) {
        this.apz = d2;
    }

    @Override
    public Vector a(NPC nPC, Collection<NPC> collection) {
        Vector vector = new Vector(0, 0, 0);
        for (NPC nPC2 : collection) {
            vector = vector.add(nPC2.jw().getVelocity());
        }
        Vector vector2 = vector.multiply(1.0 / (double)collection.size());
        return vector2.subtract(nPC.jw().getVelocity()).multiply(this.apz);
    }
}

