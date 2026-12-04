/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai.flocking;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.ai.flocking.NPCFlock;
import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.ArrayList;
import java.util.Collection;

public class RadiusNPCFlock
implements NPCFlock {
    private Collection<NPC> apI;
    private int apJ = 0;
    private final int apK;
    private final double apL;

    public RadiusNPCFlock(double d2) {
        this(d2, 30);
    }

    public RadiusNPCFlock(double d2, int n2) {
        this.apL = d2;
        this.apK = n2;
    }

    @Override
    public Collection<NPC> z(NPC nPC) {
        if (this.apI != null && this.apJ++ < this.apK) {
            return this.apI;
        }
        this.apI = null;
        this.apJ = 0;
        ArrayList<NPC> arrayList = new ArrayList<NPC>();
        for (NPC nPC2 : NexusCoreAPI.ii().a(nPC.jw().getLocation(), this.apL)) {
            if (!nPC2.jn().isNavigating()) continue;
            arrayList.add(nPC2);
        }
        if (this.apK <= 0) {
            return arrayList;
        }
        this.apI = arrayList;
        return this.apI;
    }
}

