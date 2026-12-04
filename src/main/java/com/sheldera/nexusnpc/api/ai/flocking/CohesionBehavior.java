/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.util.Vector
 */
package com.sheldera.nexusnpc.api.ai.flocking;

import com.sheldera.nexusnpc.api.ai.flocking.FlockBehavior;
import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.Collection;
import org.bukkit.Location;
import org.bukkit.util.Vector;

public class CohesionBehavior
implements FlockBehavior {
    private final double apA;

    public CohesionBehavior(double d2) {
        this.apA = d2;
    }

    @Override
    public Vector a(NPC nPC, Collection<NPC> collection) {
        NPC nPC22;
        Vector vector = new Vector(0, 0, 0);
        Location location = new Location(null, 0.0, 0.0, 0.0);
        for (NPC nPC22 : collection) {
            vector = vector.add(nPC22.jw().getLocation(location).toVector());
        }
        Vector vector2 = vector.multiply(1.0 / (double)collection.size());
        nPC22 = nPC.jw().getLocation(location).toVector().subtract(vector2);
        if (nPC22.length() == 0.0) {
            return new Vector(0, 0, 0);
        }
        return nPC22.normalize().multiply(this.apA);
    }
}

