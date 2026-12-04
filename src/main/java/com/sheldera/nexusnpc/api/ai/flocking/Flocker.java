/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Collections2
 *  org.bukkit.util.Vector
 */
package com.sheldera.nexusnpc.api.ai.flocking;

import com.google.common.collect.Collections2;
import com.sheldera.nexusnpc.api.ai.flocking.FlockBehavior;
import com.sheldera.nexusnpc.api.ai.flocking.NPCFlock;
import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import org.bukkit.util.Vector;

public class Flocker
implements Runnable {
    private final List<FlockBehavior> apB;
    private final NPCFlock apC;
    private double apD = 1.5;
    private final NPC apE;
    public static double apF = 0.05;
    public static double apG = 0.005;

    public Flocker(NPC nPC, NPCFlock nPCFlock, FlockBehavior ... flockBehaviorArray) {
        this.apE = nPC;
        this.apC = nPCFlock;
        this.apB = Arrays.asList(flockBehaviorArray);
    }

    @Override
    public void run() {
        Collection collection = Collections2.filter(this.apC.z(this.apE), NPC::nv);
        if (collection.isEmpty()) {
            return;
        }
        Vector vector = new Vector(0, 0, 0);
        for (FlockBehavior flockBehavior : this.apB) {
            vector.add(flockBehavior.a(this.apE, collection));
        }
        vector = Flocker.a(this.apD, vector);
        this.apE.jw().setVelocity(this.apE.jw().getVelocity().add(vector));
    }

    public void l(double d2) {
        if (d2 == 0.0) {
            throw new IllegalArgumentException();
        }
        this.apD = d2;
    }

    private static Vector a(double d2, Vector vector) {
        if (vector.length() > d2) {
            return vector.normalize().multiply(d2);
        }
        return vector;
    }
}

