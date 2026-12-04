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

public class SeparationBehavior
implements FlockBehavior {
    private double apM = 0.5;
    private final double apN;

    public SeparationBehavior(double d2) {
        this.apN = d2;
    }

    public SeparationBehavior(double d2, double d3) {
        this.apM = d3;
        this.apN = d2;
    }

    @Override
    public Vector a(NPC nPC, Collection<NPC> collection) {
        Vector vector = new Vector(0, 0, 0);
        Vector vector2 = nPC.jw().getLocation().toVector();
        int n2 = 0;
        for (NPC nPC2 : collection) {
            Vector vector3 = vector2.subtract(nPC2.jw().getLocation().toVector()).setY(0);
            double d2 = vector3.length();
            if (d2 > this.apM || d2 == 0.0) continue;
            vector = vector.add(vector3.normalize().multiply(1.0 / (d2 * 50.0)));
            ++n2;
        }
        n2 = Math.max(1, n2);
        vector = vector.divide(new Vector(n2, n2, n2));
        return vector.setY(0).multiply(this.apN);
    }
}

